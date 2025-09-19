# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a collection of browser-based educational games designed for young children (ages 3-6). The project consists entirely of self-contained HTML files with embedded CSS and JavaScript - no build process, dependencies, or external libraries are required.

## Architecture

### Single-File Structure
Each game is implemented as a standalone HTML file containing:
- Complete CSS styling embedded in `<style>` tags
- All JavaScript functionality embedded in `<script>` tags
- No external dependencies or imports
- Self-contained assets (using emojis for icons, CSS gradients for graphics)

### Game Collection Entry Point
- `index.html` serves as the main landing page displaying all available games
- Uses a responsive grid layout to showcase game tiles
- Each game tile links directly to its respective HTML file
- Includes interactive animations and hover effects

### Common Game Patterns
All games follow similar architectural patterns:
- **Start Screen**: Modal overlay with game instructions and start button
- **Game Loop**: Main game mechanics with continuous interaction
- **Scoring System**: Visual score display with celebration animations
- **Responsive Design**: Works on both desktop and mobile/tablet devices
- **Child-Friendly UI**: Large buttons, bright colors, emoji-based feedback

### Game Categories
1. **Action Games**: Bubble popping, helicopter navigation, cloud jumping
2. **Educational Games**: Color matching, shape sorting, counting
3. **Discovery Games**: Animal safari with recognition elements

## Development Commands

### Running the Games
```bash
# Open main menu
open index.html

# Open specific game
open [game-name].html

# Serve locally for development
python -m http.server 8000
# Then visit http://localhost:8000
```

### Testing
- No automated tests - games are tested manually by playing them
- Test on multiple browsers (Chrome, Firefox, Safari, Edge)
- Test on mobile devices and tablets for touch interaction
- Verify games work offline (no internet connection required)

## Code Conventions

### CSS Styling
- Use CSS custom animations for engaging visual effects
- Implement responsive design with CSS Grid and Flexbox
- Bright, child-friendly color palettes using CSS gradients
- Large, touch-friendly UI elements (minimum 80px for interactive elements)

### JavaScript Patterns
- Pure vanilla JavaScript (no frameworks or libraries)
- Event-driven game loops using `setInterval` and `setTimeout`
- Touch and mouse event handling for cross-platform compatibility
- Particle systems for celebration effects using DOM manipulation

### Game Design Principles
- **No Failure States**: Games provide positive reinforcement only
- **Self-Paced**: No time pressure or forced progression
- **Immediate Feedback**: Visual and audio responses to all interactions
- **Accessibility**: Large fonts, high contrast, simple instructions
- **Safety**: No external links, ads, or data collection

## File Organization

- `index.html` - Main game selection menu
- `README.md` - Documentation for parents and educators
- Individual game files follow pattern: `[game-name].html`
- No external assets, configuration files, or build artifacts

## Adding New Games

When creating new games:
1. Follow the single-file HTML structure
2. Include start screen with clear instructions
3. Implement touch and mouse event handling
4. Add celebration animations for positive feedback
5. Update `index.html` to include the new game tile
6. Update `README.md` with game description and educational benefits
7. Test across different devices and browsers
8. Ensure games work offline

## Target Audience Considerations

- Games designed for ages 3-6 years
- No reading skills required (emoji and icon-based interfaces)
- Large UI elements for small fingers
- Bright, engaging visual design
- Educational focus on basic skills (colors, shapes, counting, coordination)
- Safe content with no violence or inappropriate themes