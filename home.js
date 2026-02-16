// Add your custom JavaScript functionality here

// Example: Add a functionality to toggle active class on navigation links
const navLinks = document.querySelectorAll('.nav-bar ul li a');

navLinks.forEach(link => {
    link.addEventListener('click', () => {
        navLinks.forEach(l => l.classList.remove('active'));
        link.classList.add('active');
    });
});
