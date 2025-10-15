# WESTERN GOVERNORS UNIVERSITY 
## D287 – JAVA FRAMEWORKS

    My name is Aliyah Crowe. My student ID is 011883239. My instructor is Mel Tomeo. I have completed this Project on October 15th, 2025. **
![What is this](owl2.svg)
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

→ I edited mainScreen.html. You can locate this file by clicking d287-java-frameworks→ src→ main→ resources→ templates→ mainScreen.html.

→ Regarding the shop name, I edited lines 14 and 19 on mainScreen.html. On line 14, I changed the title from "My Bicycle Shop" to "String Theory Guitars". I made the same change on line 19. In addition to changing the shop name on line 19, I also added an inline styling to change the font to Brush Script MT, which is a cursive font. I take pride in my projects and as a student that will be seeking a job after graduation, I would love to showcase this project in my personal portfolio for future employers as that was allowed in the instructions on the task page.  I ran the application and ensured the change went into effect. 

→ Regarding the shops part names, I edited line 43 followed by lines 50-90 on mainScreen.html. On line 43, I changed the name of the 1st part, that was already provided, to "Guitar Body". Regarding lines 50-90, I proceeded to copy and paste the snippet of code, in which it was already provided, located on lines 42-29. I pasted this specific code five times (code snippets pasted were pasted to lines 50-90) to reflect the five additional parts I wished to add. Between lines 50-90, I specifically edited lines 43, 51, 60, 68, 76, and 84. I updated these lines to reflect name changes for the following part names: Guitar Neck, Guitar Strings (6-pack), Guitar Pickups, Guitar Tuners, and Guitar Picks. In total, I have six part names listed. I am aware the instructions called for five parts, however, it would be ludicrous to sell guitars and parts for them without including a Guitar pick to the list. 

→ Regarding the shops product names, I edited line 119 followed by lines 126-162 on mainScreen.html. On line 119, I changed the name of the 1st product name to "Acoustic Guitar". Regarding lines 126-162, I proceeded to copy and paste the code snippet located on lines 118-125. The code was already provided. I pasted this snippet four more times (spans over lines 126-162) to reflect the four additional products I wished to add. Between lines 126-162, I specifically edited lines 119, 128, 137, 146, and 155. These lines were updated to reflect the four remaining product names which are as follows: Electric Guitar, Classical Guitar, Travel Guitar, and Bass Guitar. In total, there are five products listed. 

→ I have added in additional styling to certain lines within mainScreen.html. On lines 21 and 93, I added styling in the form of a different font to the headers 'Parts' and 'Products'. I changed the font to Times New Roman which is a Serif. This font compliments the styling I did with the shop name. Additionally, on line 16, I have added a few other inline styles. I added in a background color of beige and centered all the text on the page so it appears more uniform. From here, I thought a background image would look nice. I went into my personal Canva account and created a musical note background. I transformed the file to a .svg file so the background is transparent, and it would allow the background color to still show. Properly recalling the svg took me a few tries to get right, specifically the issue being where to place the image in the directory. In the end, and after a few displacements of the file, I placed it in the 'templates file' located directly under mainscreen.html. The file path for this is d287-java-frameworks→ src→ main→ resources→ templates. I added in styling for the background image as well to include no repeat, fixed and cover. These were necessary so when the program is run, the background image (music.svg) would not repeat the image itself or move when the user scrolls, and so it would cover the entire webpage. 

> ## D.  Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.

→ Created an about page (about.html). I placed this file under templates. The file path is as follows: d287-java-frameworks→ src→ main→ resources→ templates. 

→ Since about.html was not created from a template, I created a basic html doc (doctype/head/body/footer/) and essentially edited all lines on the document from start to finish. The exception is I copied the link for bootstrap from mainScreen and placed it into about.html within the head element. Outside the basic html code, on lines 8 and 24, I input the title and header/name of the page (about us). Next, I stepped away from the project and opened Google Docs to type up a description of my chosen customer’s company to show web viewers. On lines 29-33, I added in the about me section, using the 'p' element for the text. Next, I decided to add a footer element with text using lines 37-39.  

From here, I took it upon myself to style the page (about.html). On line 21, the body element, I copied the same styling I did on mainScreen.html to about.html. I ensured the background was beige and the background image appeared (music.svg). Additionally (still on line 21 using inline CSS), I centered all text on the screen and ensure the background image covered the whole page and stayed in place. On line 24 (about.html), I ensured that the 'about us' header used the same font as on mainScreen, which was Brush Script MT. At this point, I was not fond with how the text looked on screen so on line 28, I changed the font to Times New Roman and altered the main element so all the text in the body of the 'about us' page appeared uniform and centered. Next, I placed a style element within the head on lines 10-19. This style element was solely for the footer, so I could center it and fix the position of it to stay at the bottom. I then recalled this style element on line 37 in the footer as class='footer'. Lastly, I created a thin line underneath the header, about us, and just above the footer. I did so on lines 25 and 34, placing this inside of a div.

→ As an additional styling, on mainScreen.html, I added in the same footer element that I used on about.html. This footer element was added in on lines 167-169 of mainScreen.html. Additionally, I added in the same div element I used in the about us page to add a thin black line just above the footer. I placed this div element on line 166 of mainScreen.html. I added in these elements just because I liked the way they looked on my 'about us' page.

→ I created a controller page titled AboutController.java. The file path is d287-java-frameworks→ src→ main→ java→ com.example.demo→ controllers. I changed all lines in the document. I copied the same package the other controllers were using into this file. From here, I imported the controllers needed to correctly map the URL.

→ Finally, I created buttons on mainScreen.html and about.html. On mainScreen.html, I added the button on line 20 that correctly maps to about.html. On about.html, I added the button on line 29 and ensured it correctly maps back to home.

→ Before commiting and pushing to GitLab, I tested my app. At this moment, I realized I was using the wrong host. I was on localhost:63342, where everything worked perfectly, and I needed to be on localhost:8080. I tried to run on localhost:8080 manually, however, was quickly met with a 404 error. I followed this path within the project files: d287-java-frameworks→ src→ main→ java→ com.example.demo→ DemoApplication. I opened DemoApplication and was met with an error stating there was no JDK and following that, it suggested I install an oracle JDK. After successful installation, I ran the app again, and it appeared on localhost:8080, no problem! Success, right? Wrong. I actually encountered three problems: My svg background image no longer showed, my about page was no longer there and presented an error, and all the parts and products I listed in Part C were no longer there. 
I started troubleshooting the issue regarding the about page first. I realized the URL's referenced within the buttons on mainScreen.html and about.html were incorrect. On mainScreen.html, line 20, I changed the href to map to '/about'. On about.html, line 29, I changed the href to map to '/'. I reloaded localhost:8080 and it was successful! Next, I tackled the background-image(music.svg). I moved music.svg under the static directory and looked at where the image was mapping to under both mainScreen and about html files. The issue was mapping the whole path however after playing around, I finally changed line 16(mainScreen.html) and line 25 (about.html) to simply reflect '/music.svg' when referencing the background-image. Lastly, regarding the parts and products not being listed anymore, I reread over the instructions. Part C is actually really confusing compared to part E and looking back over, this was probably something I should be doing in Part E. For now, I am tabling this issue and bringing it over to Part E. Either way, by the end of the project, it will be correctly done (hopefully). 

> ## E.  Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database. 
> - ### Note: Make sure the sample inventory is added only when both the part and product lists are empty. When adding the sample inventory appropriate for the store, the inventory is stored in a set so duplicate items cannot be added to your products. When duplicate items are added, make a “multi-pack” part.

→ Continuing from Part D, I edited mainScreen.html. I realized I was not supposed to alter the parts/products on that page. I deleted lines 51-91, and lines 88-123, which were additional parts I added in from Part C. 

→ Next, I added in six(6) parts and five(5) products. Regarding the parts, I created two(2) in house parts and four(4) outsourced parts. To accomplish this, I started on BootStrapData.java. I began at line 42 and edited the rest of the page with code based from the example code that was provided in a comment. Additionally, I included an if statement to ensure the parts/products count is zero before adding in sample inventory. 

→ After adding in this code, I received an error regarding 'inHousePart'. On lines 33, 35, and 39, I added in inHousePartRepository to the public class BootStrapData. Lastly, on line 7 of BootStrapData.java, I imported a class for inHousePart. After these items were completed, all of my errors surrounding 'inHousePart' were corrected. 

→ I then ran the application and was met with no issues on localhost:8080. Commited and pushed to GitLab.

> ## F.  Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters: 
> - ### The “Buy Now” button must be next to the buttons that update and delete products. 
> - ### The button should decrement the inventory of that product by one. It should not affect the inventory of any of the associated parts. 
> - ### Display a message that indicates the success or failure of a purchase.

→ On mainScreen.html, I edited line 86 to add in a 'Buy Now' button next to the existing update/delete buttons. Additionally, I ensured it mapped correctly to /buyProduct controller that I created. 

→ Next, I created BuyProductController.java and edited all lines on the document. The file path is d287-java-frameworks→ src→ main→ java→ com.example.demo→ controllers. This controller ensures that when the 'Buy Now!' button is successful, is decrements that products inventory by 1. I also ensured it shows success or failure of purchase. 

→ Lastly, I knew I needed to set up html templates with the success or either error messages stemming from the 'Buy now' button. I created confirmBuySuccess.html and confirmBuyFailure.html. Both of these are super simple HTML templates with simple text confirming successful purchase or purchase failure. 

→ On mainScreen.html, on line 20, I added in a 'h4' element to add in a slogan under my page title. 

→ On mainScreen.html, I edited lines 16, 21, 32, 33, 34, 48, 50, 69, 70, 84, 86, and 87. I edited these lines to Reflect different colors that I thought would look more pleasing against the beige. 

→ On mainScreen.html, I edited lines 34 and 70 to changes the font to Times New Roman on the tables. I then edited lines 32, 33, and 69 to change the font on the buttons just below the search bar under parts and products. 

→ On about.html, I edited lines 29 to change the font and color of about button. 

→ Ran the application and was met with no issues on localhost:8080. Commited and pushed to GitLab.

> ## G.  Modify the parts to track maximum and minimum inventory by doing the following: 
> - ### Add additional fields to the part entity for maximum and minimum inventory. 
> - ### Modify the sample inventory to include the maximum and minimum fields. 
> - ### Add to the InhousePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the maximum and minimum values. 
> - ### Rename the file the persistent storage is saved to. 
> - ### Modify the code to enforce that the inventory is between or at the minimum and maximum value.

→ I started with Part.java. The file path is d287-java-frameworks→ src→ main→ java→ com.example.demo→ domain. I edited lines 22, 23, 35-39, 53-54, 62-63, and 110-124. I edited these lines to add fields for minimum and maximum inventory. I added new constructors for those new fields as well to include get and set functions. 

→ Next, I went to BootStrapData.Java. I edited lines 54-55, 63-64, 74-75, 84-85, 94-95, and 105-105. On these lines, I added in minimum and maximum inventory values for my sample inventory parts. 

→ On mainScreen.html, I edited lines 40, 41, 50, and 51. On these lines specifically, I added inputs for both minimum and maximum inventories for the sample inventory. 

→ I have renamed the database file for the project to String-Theory-Storage. Additionally, I ensured the name was changed in the application.properties file (edited line 6) and both names matched. The file path for this file is d287-java-frameworks→ src→ main→ resources→ application.properties. 

→ I went back to part.java and created a method on lines 136-143. I did this to ensure the program checks is the inventory is valid and return true or return false in anything otherwise.  

→ After all parts were done, I realized I needed to create validators for Maximum and Minimum to ensure all my values are handled correctly with logic. The file path for these files is as follows: d287-java-frameworks→ src→ main→ java→ com.example.demo→ validators. 

→ Lastly, I updated a few files under the templates folders. While it wasn't required, I edited these files for customization. I edited the following files, specifically, lines 9 and 12 to reflect background color, image, font, and centered: confirmationAddPart.html, confirmationAddProduct.html, confirmationAssocPart.html, confirmationDeletePart.html, and confirmationDeleteProduct.html. I edited lines 7 and 9 on saveProductScreen.html to reflect background color, image, font, and centered. I edited inHousePartForm.html, lines 9 and 30, to reflect background color, image, font, and center. I edited negativeError.html, lines 7 and 9, to reflect background color, image, font, and center. I edited outsourcedPartForm.html, lines 9 and 29, to reflect background color, image, font, and center. Lastly, I edited productForm.html, on lines 11 and 74, to reflect background color, image, font, center, and the footer.

> ## H.  Add validation for between or at the maximum and minimum fields. The validation must include the following: 
> - ### Display error messages for low inventory when adding and updating parts if the inventory is less than the minimum number of parts. 
> - ### Display error messages for low inventory when adding and updating products lowers the part inventory below the minimum. 
> - ### Display error messages when adding and updating parts if the inventory is greater than the maximum.

→ Looking over all the instructions, it looks as if I did some og Part H in Part G. From here, I updated EnufParts validator to include extra logic for updating/adding a product/parts. I edited lines 37 and 38. 

> ## I.  Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package.

→ Created four unit tests within partTest.java. I edited lines 160-194. The file path is d287-java-frameworks→ src→ test→ java→ com.example.demo→ domain→ partTest.java. 

→ I was having issues submitting the form for inHouseParts. I looked back over my code and made some changes to InHousePartForm.html. I fixed typos on line 32 and 34. On lines 36-40 and lines 16-18, I added in extra code that I should've added in earlier to account for error. Next, I edited lines 27 and 33 on AddInHouseController.java. Here, All I get was fix the controllers. No further issues with inHouse. 

→ I was having the same issue with outsourced parts. I started with the controller and on line 33, I added an extra controller. Next, I opened OutsourcedPartForm.html and edited lines 12-15 and lines 36-40, I added extra code to account for errors. Still on the same file, I edited lines 28-32 to correctly added in max/min inventory fields as I noticed I did not have those in there correctly. 

→ Retested everything and it is behaving as expected. Commit and pushed. 

> ## J.  Remove the class files for any unused validators in order to clean your code.

→ Deleted validDeletePart.java and deletePartValidator.java. Deleted '@validDeletePart' from part.java. I deleted three unused imports from priceProductValidator.java. Deleted an unused class from maximumValidator.java. Lastly, I deleted one unused import from validMaximum.java. 

>## Final Changes

→ I was going through the program ensuring everything worked and looked as expected before going to submit and saw one error. That error was whenever I went to submit a new product, the products inventory would not save and would only save a value in the inventory field when I decided to update the item. I opened three files and looked at them closely. Those files are as follows: addProductController.java, product.java, and productForm.html. I edited Product.java and productForm.html by only adding in spaces to format the document, essentially making the code easier on the eyes. On addProductController.java, I edited lines 93-96, by commenting out code. Ran the program again and the error was fixed. Now all the inventory values are successfully saving the first time. 

→ Lastly, I added in a few cosmetic changes to productForm.html, inHousePartForm.html, and outsourcedPartForm.html. 

- On ProductForm.html, I edited line 19 for styling. On lines 10-12, I added in bootstrap css. On line 15 I updated the body to include Times New Roman font. On lines 49 and 69, I updated styling for width and color. On lines 42, 66, and 91, I added in breaks for spacing. On lines 17, 47, and 72, I added an underline. Lastly, On line 94, I edited the button element. 
- On inHousePartForm.html, I edited line 10 to add in bootstrap css. On line 15, I edited the body to include Times New Roman font. On line 18, I added in an underline. On line 20, edited styling of form. On line 54 added in a break. On line 57, edited button to include styling. 
- On outsourcedPartForm.html, I edited line 10 to add in bootstrap css. On line 15, updated the body to include Times New Roman font. On line 17, I included an underline. On line 19, I edited the style of the form. On line 52, added in a break. 

→ Performed Final check, everything seems to be in working order. Commit and pushed.
![What is this](owl.svg)
