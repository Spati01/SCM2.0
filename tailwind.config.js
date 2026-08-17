/** @type {import('tailwindcss').Config} */
export default {
 content: [
    // Point to your HTML files location
    "./src/main/resources/static/**/*.html",
    "./src/main/resources/templates/**/*.html" // If using Thymeleaf
  ],


  theme: {
    extend: {},
  },
  plugins: [],
  darkMode: "selector",
}

