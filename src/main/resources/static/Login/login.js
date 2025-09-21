document.getElementById('loginForm').addEventListener('submit', async function(event) {
    event.preventDefault();

    const name = document.getElementById('name').value;
    const email = document.getElementById('email').value;
    const password = document.getElementById('password').value;
    const errorMessage = document.getElementById('errorMessage');

    // Basic validation
    if (!name || !email || !password) {
        errorMessage.textContent = 'Please fill in both fields';
        return;
    }

    try {
        const response = await fetch('http://localhost:8080/api/login', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({name,email, password }),
            credentials: 'include' // Include cookies if needed for session
        });

        if (response.ok) {
            const data = await response.json();
            // Handle successful login (e.g., redirect or show success message)
            errorMessage.style.color = '#ffffff';
            errorMessage.textContent = 'Login successful!';
            // Example: redirect to a dashboard
            // window.location.href = '/dashboard';
        } else {
            const errorData = await response.json();
            errorMessage.textContent = errorData.message || 'Login failed';
        }
    } catch (error) {
        errorMessage.textContent = 'Error connecting to server';
        console.error('Error:', error);
    }
});