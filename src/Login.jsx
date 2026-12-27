import { useState } from "react";
import { useNavigate } from "react-router-dom";
import axios from "axios";

function Login() {
    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");
    const [error, setError] = useState("");
    const navigate = useNavigate();

    const handleLogin = async (event) => {
        event.preventDefault();
        setError("");

        try {
            const response = await axios.post(
                "http://localhost:8080/api/login",
                { username, password }
            );

            if (response.data.message === "Login Successful") {
                navigate("/dashboard");
            } else {
                setError("Invalid username or password");
            }
        } catch (err) {
            setError(
                err.response
                    ? "Login failed. Check your credentials."
                    : "Cannot connect to backend."
            );
        }
    };

    return (
        <form onSubmit={handleLogin}>
            <h2>Admin Login</h2>

            <input
                type="text"
                placeholder="Enter Username"
                value={username}
                onChange={(e) => setUsername(e.target.value)}
                required
            />

            <br /><br />

            <input
                type="password"
                placeholder="Enter Password"
                value={password}
                onChange={(e) => setPassword(e.target.value)}
                required
            />

            <br /><br />

            <button type="submit">Login</button>

            {error && <p style={{ color: "red" }}>{error}</p>}
        </form>
    );
}

export default Login;