# WESTERN GOVERNORS UNIVERSITY 
## D287 – JAVA FRAMEWORKS

→ My name is Aliyah Crowe. My student ID is 011883239. My instructor is Mel Tomeo. I have completed this Project on October 8th, 2025. **

# TASK REQUIREMENTS:
> ## A.  Create your subgroup and project by logging into GitLab using the web link provided and using the “GitLab How-To” web link, and do the following: 
> - ### Clone the project to the IDE.
> - ### Commit with a message and push when you complete each of the tasks listed below (e.g., parts C to J).

→ For part A, I was able to log into GitLab and successfully create a subgroup and project. From there, I had no issues cloning my project into intelliJIdea. 

> ## B.  Create a README file that includes notes describing where in the code to find the changes you made for each of parts C to J. 
> - ### Each note should include the prompt, file name, line number, and change.

→ For part B, a README file was created as well as a new branch, called 'working_branch', that all of my work will be commited and pushed to. This is a more common method in a working environment as opposed to doing all work directly under the main branch and is something I have done (and was required) in all of my previous classes here with WGU. I have included all the task instructions that include Parts A through Parts J. Throughout the project, I will be detailing under each prompt the changes I made and the reasoning behind them to display my level of competency. Additionally, I will be identifying the specific files where the changes were made and the exact line numbers where those changes are incorporated. 

> ## C.  Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts. 
> - ### Note: Do not remove any elements that were included in the screen. You may add any additional elements you would like or any images, colors, and styles, although it is not required.

→ For Part C, I have decided that my shop name will be "String Theory Guitars". This shop will sell five different guitars and six different parts. All parts can be used to create the guitars. My five guitar products are Acoustic, Electric, Classical, Travel, and Bass. My six guitar products are body, neck, strings, pickups, tuners, and picks.

→ I edited mainscreen.html. You can locate this file by clicking d287-java-frameworks→ src→ main→ resources→ templates→ mainscreen.html.

→ Regarding the shop name, I edited lines 14 and 19 on mainscreen.html. On line 14, I changed the title from "My Bicycle Shop" to "String Theory Guitars". I made the same change on line 19. In addition to changing the shop name on line 19, I also added an inline styling to change the font to Brush Script MT, which is a cursive font. I take pride in my projects and as a student that will be seeking a job after graduation, I would love to showcase this project in my personal portfolio for future employers as that was allowed in the instructions on the task page.  I ran the application and ensured the change went into effect. 

→ Regarding the shops part names, I edited line 43 followed by lines 50-90 on mainscreen.html. On line 43, I changed the name of the 1st part, that was already provided, to "Guitar Body". Regarding lines 50-90, I proceeded to copy and paste the snippet of code, in which it was already provided, located on lines 42-29. I pasted this specific code five times (code snippets pasted were pasted to lines 50-90) to reflect the five additional parts I wished to add. Between lines 50-90, I specifically edited lines 43, 51, 60, 68, 76, and 84. I updated these lines to reflect name changes for the following part names: Guitar Neck, Guitar Strings (6-pack), Guitar Pickups, Guitar Tuners, and Guitar Picks. In total, I have six part names listed. I am aware the instructions called for five parts, however, it would be ludicrous to sell guitars and parts for them without including a Guitar pick to the list. 

→ Regarding the shops product names, I edited line 119 followed by lines 126-162 on mainscreen.html. On line 119, I changed the name of the 1st product name to "Acoustic Guitar". Regarding lines 126-162, I proceeded to copy and paste the code snippet located on lines 118-125. The code was already provided. I pasted this snippet four more times (spans over lines 126-162) to reflect the four additional products I wished to add. Between lines 126-162, I specifically edited lines 119, 128, 137, 146, and 155. These lines were updated to reflect the four remaining product names which are as follows: Electric Guitar, Classical Guitar, Travel Guitar, and Bass Guitar. In total, there are five products listed. 

→ I have added in additional styling to certain lines within mainscreen.html. On lines 21 and 93, I added styling in the form of a different font to the headers 'Parts' and 'Products'. I changed the font to Times New Roman which is a Serif. This font compliments the styling I did with the shop name. Additionally, on line 16, I have added a few other inline styles. I added in a background color of beige and centered all the text on the page so it appears more uniform. From here, I thought a background image would look nice. I went into my personal Canva account and created a musical note background. I transformed the file to a .svg file so the background is transparent and it would allow the background color to still show. Properly recalling the svg took me a few tries to get right, specifically the issue being where to place the image in the directory. In the end, and after a few displacements of the file, I placed it in the 'templates file' located directly under mainscreen.html. The file path for this is d287-java-frameworks→ src→ resources→ templates. I added in styling for the background image as well to include no repeat, fixed and cover. These were necessary so when the program is run, the background image (music.svg) would not repeat the image itself or move when the user scrolls, and so it would cover the entire webpage. 

> ## D.  Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.

→ 

> ## E.  Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database. 
> - ### Note: Make sure the sample inventory is added only when both the part and product lists are empty. When adding the sample inventory appropriate for the store, the inventory is stored in a set so duplicate items cannot be added to your products. When duplicate items are added, make a “multi-pack” part.

→ 

> ## F.  Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters: 
> - ### The “Buy Now” button must be next to the buttons that update and delete products. 
> - ### The button should decrement the inventory of that product by one. It should not affect the inventory of any of the associated parts. 
> - ### Display a message that indicates the success or failure of a purchase.

→ 

> ## G.  Modify the parts to track maximum and minimum inventory by doing the following: 
> - ### Add additional fields to the part entity for maximum and minimum inventory. 
> - ### Modify the sample inventory to include the maximum and minimum fields. 
> - ### Add to the InhousePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the maximum and minimum values. 
> - ### Rename the file the persistent storage is saved to. 
> - ### Modify the code to enforce that the inventory is between or at the minimum and maximum value.

→ 

> ## H.  Add validation for between or at the maximum and minimum fields. The validation must include the following: 
> - ### Display error messages for low inventory when adding and updating parts if the inventory is less than the minimum number of parts. 
> - ### Display error messages for low inventory when adding and updating products lowers the part inventory below the minimum. 
> - ### Display error messages when adding and updating parts if the inventory is greater than the maximum.

→

> ## I.  Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package.

→ 

> ## J.  Remove the class files for any unused validators in order to clean your code.

→ 