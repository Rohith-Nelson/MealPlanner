#!/bin/bash

echo "🚀 Starting MealPlanner Application..."

# Function to check if a port is in use
check_port() {
    if lsof -Pi :$1 -sTCP:LISTEN -t >/dev/null ; then
        echo "⚠️  Port $1 is already in use. Please stop the application using port $1 first."
        return 1
    fi
    return 0
}

# Check if MySQL is running
echo "📊 Checking MySQL connection..."
if ! mysqladmin ping -h localhost -u root -p 2>/dev/null; then
    echo "❌ MySQL is not running. Please start MySQL first."
    echo "💡 You can start MySQL with: brew services start mysql (on macOS)"
    exit 1
fi
echo "✅ MySQL is running"

# Check ports
echo "🔍 Checking ports..."
if ! check_port 8080; then
    exit 1
fi
if ! check_port 5173; then
    exit 1
fi

echo "✅ Ports are available"

# Start backend
echo "🔧 Starting Spring Boot backend..."
cd backend
./mvnw spring-boot:run &
BACKEND_PID=$!
cd ..

# Wait for backend to start
echo "⏳ Waiting for backend to start..."
sleep 10

# Start frontend
echo "⚛️  Starting React frontend..."
cd frontend
npm run dev &
FRONTEND_PID=$!
cd ..

echo "🎉 MealPlanner is starting up!"
echo "📱 Frontend: http://localhost:5173"
echo "🔧 Backend: http://localhost:8080"
echo ""
echo "Press Ctrl+C to stop both applications"

# Wait for user to stop
trap "echo '🛑 Stopping applications...'; kill $BACKEND_PID $FRONTEND_PID; exit" INT
wait 