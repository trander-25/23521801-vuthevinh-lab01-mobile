# My Portfolio App - Jetpack Compose

Ứng dụng Android cá nhân được xây dựng bằng **Jetpack Compose** để giới thiệu bản thân, kỹ năng và các dự án đã thực hiện.

## 🌟 Tính năng

Ứng dụng bao gồm 5 màn hình chính:
- **Profile (Hồ sơ):** Thông tin cá nhân, mục tiêu nghề nghiệp và sở thích.
- **Experience (Kinh nghiệm):** Quá trình học tập và làm việc.
- **Skills (Kỹ năng):** Các công nghệ và ngôn ngữ lập trình đã sử dụng.
- **Projects (Dự án):** Danh sách các dự án tiêu biểu kèm mô tả và công nghệ sử dụng.
- **Contact (Liên hệ):** Các kênh liên lạc trực tiếp.

## 🛠 Công nghệ sử dụng

- **Ngôn ngữ:** Kotlin
- **UI Framework:** Jetpack Compose
- **Design System:** Material Design 3 (M3)
- **Thư viện:**
    - `Coil`: Để load hình ảnh mượt mà.
    - `Navigation Compose`: Điều hướng giữa các màn hình.
    - `Jetpack Compose Foundation`: Sử dụng các layout tùy biến như `FlowRow`, `Box`, `Scaffold`.

## 📱 Ảnh chụp màn hình

| Giao diện chính | Giao diện dự án |
|---|---|
| ![Screenshot 1](screenshots/Screenshot-1.png) | ![Screenshot 2](screenshots/Screenshot-2.png) |

## 🚀 Cài đặt

1. Clone repository:
   ```bash
   git clone https://github.com/trander-25/23521801-vuthevinh-lab01-mobile.git
   ```
2. Mở dự án trong **Android Studio**.
3. Chờ Gradle đồng bộ hóa (Sync).
4. Chạy trên trình giả lập (Emulator) hoặc thiết bị thực.

## 🤖 Prompt
```text

Role: You are a Senior Mobile Developer and UI/UX Designer. Your task is to transform a web-based CV into a high-quality, modern, and performant mobile application.
Context: I have an existing web portfolio with the HTML/JS structure provided below. I need to migrate this into a mobile app format that feels native, smooth, and professional.
Input Data:
•	HTML Content: 
•	<!DOCTYPE html>
•	<html lang="en">
•	<head>
•	  <meta charset="UTF-8">
•	  <meta name="viewport" content="width=device-width, initial-scale=1.0">
•	  <title>My CV</title>
•	  <link rel="stylesheet" href="style.css">
•	</head>
•	<body>
•	
•	  <!-- Sidebar menu -->
•	  <nav class="sidebar">
•	    <ul>
•	      <li class="active" onclick="showSection('profile')">Profile</li>
•	      <li onclick="showSection('experiences')">Experiences</li>
•	      <li onclick="showSection('abilities')">Abilities</li>
•	      <li onclick="showSection('projects')">Projects</li>
•	      <li onclick="showSection('contact')">Contact</li>
•	    </ul>
•	  </nav>
•	
•	  <!-- Main content -->
•	  <main class="content">
•	
•	    <!-- Profile Section -->
•	    <section id="profile" class="section">
•	      <div class="profile-header">
•	        <h1>Vu The Vinh</h1>
•	        <p class="subtitle">Aspiring Data Engineer & Full-Stack Developer</p>
•	        <p class="motto">"Passionate about transforming data into insights and building innovative solutions"</p>
•	      </div>
•	      <hr>
•	      <div class="profile-container">
•	        <div class="about">
•	          <h3>About me</h3>
•	          <p>I am a dedicated Information Systems student with a strong passion for technology and data science. My journey in IT began with curiosity about how data can drive decision-making and create meaningful impact.</p>
•	          <p>Currently pursuing my Bachelor's degree while gaining practical experience as a Software Engineer. I enjoy solving complex problems and learning new technologies that can help build better digital solutions.</p>
•	          
•	          <div class="interests">
•	            <h4>Interests & Hobbies</h4>
•	            <div class="interest-tags">
•	              <span class="tag">Data Science</span>
•	              <span class="tag">Web Development</span>
•	              <span class="tag">Machine Learning</span>
•	              <span class="tag">Photography</span>
•	              <span class="tag">Reading</span>
•	              <span class="tag">Gaming</span>
•	            </div>
•	          </div>
•	        </div>
•	        
•	        <div class="photo">
•	          <img src="./images/wall02.jpg" alt="Profile Photo" onerror="this.src='https://via.placeholder.com/200x250/00BFA6/ffffff?text=Profile+Photo'">
•	          <div class="photo-overlay">
•	            <p>Software Engineer</p>
•	            <p>& Student</p>
•	          </div>
•	        </div>
•	        
•	        <div class="details">
•	          <h3>Personal Details</h3>
•	          <div class="detail-item">
•	            <strong>Full Name:</strong>
•	            <span>Vu The Vinh</span>
•	          </div>
•	          <div class="detail-item">
•	            <strong>Age:</strong>
•	            <span>20 years old</span>
•	          </div>
•	          <div class="detail-item">
•	            <strong>Location:</strong>
•	            <span>Ho Chi Minh City, Vietnam</span>
•	          </div>
•	          <div class="detail-item">
•	            <strong>University:</strong>
•	            <span>UIT, VNU-HCM</span>
•	          </div>
•	          <div class="detail-item">
•	            <strong>Major:</strong>
•	            <span>Information Systems</span>
•	          </div>
•	          <div class="detail-item">
•	            <strong>Languages:</strong>
•	            <span>Vietnamese (Native), English (Fluent)</span>
•	          </div>
•	          
•	          <div class="quick-stats">
•	            <div class="stat">
•	              <div class="stat-number">3+</div>
•	              <div class="stat-label">Projects</div>
•	            </div>
•	            <div class="stat">
•	              <div class="stat-number">1+</div>
•	              <div class="stat-label">Years Experience</div>
•	            </div>
•	            <div class="stat">
•	              <div class="stat-number">5+</div>
•	              <div class="stat-label">Technologies</div>
•	            </div>
•	          </div>
•	        </div>
•	      </div>
•	    </section>
•	
•	    <!-- Experiences Section -->
•	    <section id="experiences" class="section hidden">
•	      <h2>Experiences</h2>
•	      
•	      <div class="timeline">
•	        <div class="timeline-item">
•	          <div class="timeline-marker"></div>
•	          <div class="timeline-content">
•	            <h3>Education</h3>
•	            <div class="timeline-period">Apr 2023 - Jun 2027</div>
•	            <h4>University of Information Technology, VNU-HCM</h4>
•	            <p class="timeline-subtitle">Bachelor of Information Systems</p>
•	            <p>Comprehensive education focusing on system design, web development, and data analysis. Specialized coursework in Object-Oriented Programming, database management, and data science methodologies.</p>
•	            <ul class="timeline-highlights">
•	              <li>GPA: 3.7/4.0</li>
•	              <li>Relevant Coursework: Data Structures, Web Development, Database Systems</li>
•	              <li>Member of IT Student Association</li>
•	            </ul>
•	          </div>
•	        </div>
•	
•	        <div class="timeline-item">
•	          <div class="timeline-marker"></div>
•	          <div class="timeline-content">
•	            <h3>Work Experience</h3>
•	            <div class="timeline-period">Sep 2023 - Present</div>
•	            <h4>Facebook (Meta) - Fresher Software Engineer</h4>
•	            <p class="timeline-subtitle">Full-time Position</p>
•	            <p>Working as a junior software engineer in the web development team, contributing to user interface improvements and backend optimization projects.</p>
•	            <ul class="timeline-highlights">
•	              <li>Developed responsive web components using React and TypeScript</li>
•	              <li>Collaborated with cross-functional teams on product features</li>
•	              <li>Implemented automated testing procedures improving code quality by 25%</li>
•	              <li>Participated in code reviews and agile development processes</li>
•	            </ul>
•	          </div>
•	        </div>
•	
•	        <div class="timeline-item">
•	          <div class="timeline-marker"></div>
•	          <div class="timeline-content">
•	            <h3>Internship</h3>
•	            <div class="timeline-period">Jun 2023 - Aug 2023</div>
•	            <h4>TechCorp Solutions - Web Development Intern</h4>
•	            <p class="timeline-subtitle">Summer Internship</p>
•	            <p>Gained hands-on experience in full-stack web development, working on client projects and learning industry best practices.</p>
•	            <ul class="timeline-highlights">
•	              <li>Built 3 client websites using HTML, CSS, and JavaScript</li>
•	              <li>Learned version control with Git and project management tools</li>
•	              <li>Received excellent performance review</li>
•	            </ul>
•	          </div>
•	        </div>
•	
•	        <div class="timeline-item">
•	          <div class="timeline-marker"></div>
•	          <div class="timeline-content">
•	            <h3>Certification</h3>
•	            <div class="timeline-period">Jan 2023</div>
•	            <h4>Google Data Analytics Professional Certificate</h4>
•	            <p class="timeline-subtitle">Online Certification</p>
•	            <p>Comprehensive program covering data analysis techniques, visualization tools, and statistical methods for business decision-making.</p>
•	          </div>
•	        </div>
•	      </div>
•	    </section>
•	
•	    <!-- Abilities Section -->
•	    <section id="abilities" class="section hidden">
•	      <h2>Abilities</h2>
•	
•	      <section class="skills-section">
•	  <h2>Skills</h2>
•	  <div class="skills-grid">
•	    <div class="skill">
•	      <span>HTML/CSS</span>
•	      <div class="level">
•	        <span class="dot filled"></span>
•	        <span class="dot filled"></span>
•	        <span class="dot filled"></span>
•	        <span class="dot"></span>
•	        <span class="dot"></span>
•	      </div>
•	    </div>
•	    <div class="skill">
•	      <span>SQL</span>
•	      <div class="level">
•	        <span class="dot filled"></span>
•	        <span class="dot filled"></span>
•	        <span class="dot filled"></span>
•	        <span class="dot filled"></span>
•	        <span class="dot"></span>
•	      </div>
•	    </div>
•	    <div class="skill">
•	      <span>JQuery</span>
•	      <div class="level">
•	        <span class="dot filled"></span>
•	        <span class="dot filled"></span>
•	        <span class="dot"></span>
•	        <span class="dot"></span>
•	        <span class="dot"></span>
•	      </div>
•	    </div>
•	    <div class="skill">
•	      <span>Javascript</span>
•	      <div class="level">
•	        <span class="dot filled"></span>
•	        <span class="dot filled"></span>
•	        <span class="dot filled"></span>
•	        <span class="dot"></span>
•	        <span class="dot"></span>
•	      </div>
•	    </div>
•	    <div class="skill">
•	      <span>Object Oriented Programming</span>
•	      <div class="level">
•	        <span class="dot filled"></span>
•	        <span class="dot filled"></span>
•	        <span class="dot filled"></span>
•	        <span class="dot filled"></span>
•	        <span class="dot"></span>
•	      </div>
•	    </div>
•	    <div class="skill">
•	      <span>React</span>
•	      <div class="level">
•	        <span class="dot filled"></span>
•	        <span class="dot filled"></span>
•	        <span class="dot"></span>
•	        <span class="dot"></span>
•	        <span class="dot"></span>
•	      </div>
•	    </div>
•	  </div>
•	</section>
•	
•	    </section>
•	
•	    <!-- Projects Section -->
•	    <section id="projects" class="section hidden">
•	      <h2>Projects</h2>
•	      <div class="projects-container">
•	        <div class="project-card">
•	          <div class="project-image">
•	          </div>
•	          <div class="project-info">
•	            <h3>E-commerce Website</h3>
•	            <p class="project-tech">HTML, CSS, JavaScript, React</p>
•	            <p>A full-stack e-commerce website with user authentication, product catalog, shopping cart, and payment integration.</p>
•	            <div class="project-links">
•	              <a href="#" class="btn-secondary">GitHub</a>
•	            </div>
•	          </div>
•	        </div>
•	    </section>
•	
•	    <!-- Contact Section -->
•	    <section id="contact" class="section hidden">
•	      <h2>Contact</h2>
•	      <div class="contact-container">
•	        <div class="contact-info">
•	          <div class="contact-item">
•	            <div class="contact-icon">📧</div>
•	            <div>
•	              <h4>Email</h4>
•	              <p>23521801@gm.uit.edu.vn</p>
•	            </div>
•	          </div>
•	          
•	          <div class="contact-item">
•	            <div class="contact-icon">📱</div>
•	            <div>
•	              <h4>Phone</h4>
•	              <p>+84 123 456 789</p>
•	            </div>
•	          </div>
•	          
•	          <div class="contact-item">
•	            <div class="contact-icon">📍</div>
•	            <div>
•	              <h4>Location</h4>
•	              <p>Ho Chi Minh City, Vietnam</p>
•	            </div>
•	          </div>
•	          
•	          <div class="contact-item">
•	            <div class="contact-icon">💼</div>
•	            <div>
•	              <h4>GitHub</h4>
•	              <p><a href="https://github.com/trander" target="_blank">github.com/trander</a></p>
•	            </div>
•	          </div>
•	          
•	          <div class="contact-item">
•	            <div class="contact-icon">💼</div>
•	            <div>
•	              <h4>LinkedIn</h4>
•	              <p><a href="#" target="_blank">linkedin.com/in/vuthev</a></p>
•	            </div>
•	          </div>
•	        </div>
•	    </section>
•	
•	  </main>
•	
•	  <script src="script.js"></script>
•	</body>
•	</html>
•	

•	JS Logic:
•	function showSection(sectionId) {
•	  // Ẩn tất cả phần với hiệu ứng fade
•	  document.querySelectorAll(".section").forEach(sec => {
•	    sec.classList.add("hidden");
•	  });
•	
•	  // Hiện phần được chọn
•	  const targetSection = document.getElementById(sectionId);
•	  if (targetSection) {
•	    targetSection.classList.remove("hidden");
•	  }
•	
•	  // Đổi màu menu đang chọn
•	  document.querySelectorAll(".sidebar li").forEach(li => li.classList.remove("active"));
•	  event.target.classList.add("active");
•	  
•	  // Scroll to top of content area
•	  document.querySelector('.content').scrollTop = 0;
•	}
•	
•	// Thêm hiệu ứng smooth khi load trang
•	document.addEventListener('DOMContentLoaded', function() {
•	  // Tự động hiển thị Profile section khi load
•	  const profileSection = document.getElementById('profile');
•	  if (profileSection) {
•	    profileSection.classList.remove('hidden');
•	  }
•	  
•	  // Thêm hiệu ứng cho form contact
•	  const contactForm = document.querySelector('.contact-form form');
•	  if (contactForm) {
•	    contactForm.addEventListener('submit', function(e) {
•	      e.preventDefault();
•	      alert('Thank you for your message! I will get back to you soon.');
•	      this.reset();
•	    });
•	  }
•	});
•	
•	// Thêm hiệu ứng hover cho project cards
•	document.addEventListener('DOMContentLoaded', function() {
•	  const projectCards = document.querySelectorAll('.project-card');
•	  projectCards.forEach(card => {
•	    card.addEventListener('mouseenter', function() {
•	      this.style.transform = 'translateY(-10px)';
•	    });
•	    
•	    card.addEventListener('mouseleave', function() {
•	      this.style.transform = 'translateY(0)';
•	    });
•	  });
•	});
•	

Technical Requirements:
1.	Tech Stack: Use Klotlin to build the app.
2.	Navigation: Instead of a sidebar menu, implement a Bottom Tab Navigation (Icons: Profile, Experience, Skills, Projects, Contact).
3.	UI/UX Design:
o	Theme: Modern, Minimalist, and Professional.
o	Color Palette: Use a "Professional Deep Blue" or "Dark Mode" aesthetic (Primary: #00BFA6, Secondary: #1A1A1B).
o	Components: Use Card layouts for Projects and Timeline components for Experiences.
o	Interactivity: Add smooth transitions between screens and "Pressable" feedback for buttons.
4.	Special Features:
o	Implement a "Contact via Email/Phone" action using Linking API.
o	Ensure the profile image has a fallback placeholder if the URL fails.
o	The "Skills" section should use Progress Bars or Tag Clouds.
Output:
1.	Provide the complete source code for the main navigation and the 5 screens.
2.	Include instructions for necessary dependencies.
3.	Briefly explain the design choices made to optimize for mobile UX.

```

## 👨‍💻 Thông tin tác giả

- **Họ tên:** Vũ Thế Vinh
- **Chuyên ngành:** Hệ thống thông tin (Information Systems) - UIT (VNU-HCM)
- **Định hướng:** Data Engineer & Full-Stack Developer

