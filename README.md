# Mandelbrot-Set
Fractal project for CS III. I chose the Mandelbrot Set because of it's simplicity but also because of it's beauty. It has many hidden shapes and fractals such as the Julia Set. Adding a zoom and keyboard controls was completely my choice and took me down a huge rabbit hole. 

# What is the Mandelbrot set?
The Mandelbrot set is a fractal, a very special shape that has many details even while zooming in. Unlike some simpler fractals such as Sierpinski's triangle or Barnsley's fern, the Mandelbrot set contains many more shapes than just simple triangles or ferns. The Mandelbrot set also shows how complex numbers, while in theory should seem pretty simple, can not only be surprisingly complex, but beautiful. 

The Mandelbrot set takes a starting complex number (a + bi where i is the square root of -1) and repeatedly squares it where the formula can be shown as: 

$z_{n+1} = z_n^2 + c$

This recursive formula decides if each complex number on the complex plane (real on x, imaginary on y) falls in the set based on how fast it blows up to infinity. 

# The Algorithm
In the program, the Mandelbrot algorithm repeats a number of times until the number has passed a threshold. The user can set the depth, or how many recursions. (more recursions = more depth)

Complex numbers are separated into their real and imaginary parts. We can do this by factoring (Zn)^2 which is equal to (a+bi)^2.

$$
(a + bi)^2 = a^2 + 2abi - b^2
$$

Real: $a^2 - b^2 + c$

Imaginary: $2abi + c_i$

Now we can check if the real or imaginary part of z is in bounds and repeat 

# Other functionality
I also added movement using WASD and zoom with - and +. Without AI or any external help using just Java Oracle and a few days of class time, a lot of it was rushed. Each movement shifts the axis by 5 percent. I had to use a panel and a card layout instead of just a frame to draw over the past graphs, otherwise, the current and past graphs would overlap. Each new frame would add a panel to the card layout which would recalculate every single pixel of the set. 

# My thoughts
Overall, this project taught me a lot on how to read documentation and it was my first ever project using java swing. Some things I want to improve is the general structure and formatting. I think I can improve the depth system to automatically scale with zoom and try to add color based on how fast the algorithm blows up. 
