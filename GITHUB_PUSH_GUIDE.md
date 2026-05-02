# GitHub Push Instructions

Follow these steps to push your Shipment Management System project to GitHub:

## Prerequisites
- GitHub account (create one at https://github.com if you don't have it)
- Git installed on your system
- Already have your local git repository initialized ✓ (Done)

---

## Step 1: Create a New Repository on GitHub

1. Go to https://github.com/new
2. Enter Repository name: `shipment-management-system` (or your preferred name)
3. Add Description: `Spring Boot Application for Shipment Management with JPA and MySQL`
4. Choose visibility: **Public** (for sharing) or **Private** (personal use)
5. **Do NOT** initialize with README (we already have one)
6. Click **"Create Repository"**

---

## Step 2: Copy the Repository URL

After creating the repository, GitHub will show you commands. You'll see something like:

```
https://github.com/YOUR_USERNAME/shipment-management-system.git
```

or 

```
git@github.com:YOUR_USERNAME/shipment-management-system.git
```

Copy this URL (the HTTPS one is easier if you haven't set up SSH keys)

---

## Step 3: Add Remote Origin and Push

Open Terminal/PowerShell in your project directory and run:

### Option A: HTTPS (Recommended for beginners)

```bash
# Add the remote repository
git remote add origin https://github.com/YOUR_USERNAME/shipment-management-system.git

# Verify remote is added
git remote -v

# Push the code to GitHub
git branch -M main
git push -u origin main
```

**Replace `YOUR_USERNAME` with your actual GitHub username**

### Option B: SSH (if you have SSH keys configured)

```bash
# Add the remote repository
git remote add origin git@github.com:YOUR_USERNAME/shipment-management-system.git

# Push the code to GitHub
git branch -M main
git push -u origin main
```

---

## Step 4: If You Already Added Remote or Made a Mistake

If you need to change the remote URL:

```bash
# View current remote
git remote -v

# Remove existing remote
git remote remove origin

# Add new remote
git remote add origin https://github.com/YOUR_USERNAME/shipment-management-system.git

# Push to GitHub
git push -u origin main
```

---

## Step 5: Verify on GitHub

1. Go to your GitHub repository URL: `https://github.com/YOUR_USERNAME/shipment-management-system`
2. You should see all your files:
   - README.md
   - pom.xml
   - .gitignore
   - src/ directory with all Java files

---

## Making Future Updates

After you make changes to your local project:

```bash
# Check what changed
git status

# Add changes
git add .

# Commit with message
git commit -m "Your commit message"

# Push to GitHub
git push origin main
```

---

## Useful Git Commands

```bash
# Check git status
git status

# View commit history
git log

# View all branches
git branch -a

# Create new branch
git checkout -b branch-name

# Switch branch
git checkout branch-name

# View changes before committing
git diff
```

---

## Troubleshooting

### Error: "fatal: remote origin already exists"
```bash
git remote remove origin
git remote add origin https://github.com/YOUR_USERNAME/shipment-management-system.git
```

### Error: "Permission denied (publickey)"
- Use HTTPS URL instead of SSH
- Or generate SSH keys: https://docs.github.com/en/authentication/connecting-to-github-with-ssh

### Error: "Authentication failed"
- Use GitHub Personal Access Token (PAT) as password
- Generate at: https://github.com/settings/tokens

---

## Current Git Status

Your local repository has:
- ✓ Initialized
- ✓ Initial commit made with all files
- ⏳ Waiting to connect to GitHub remote

**Current Branch:** master
**Current Commit:** 9281998 - "Initial commit: Shipment Management System with Spring Boot, JPA, and MySQL"

---

## Quick Reference Commands

For your specific project:

```bash
# 1. Navigate to project directory
cd c:\Users\ASUS\Desktop\31003fsadsemendexam

# 2. Add GitHub remote (replace with your URL)
git remote add origin https://github.com/YOUR_USERNAME/shipment-management-system.git

# 3. Push to GitHub
git branch -M main
git push -u origin main

# Done! Check your GitHub repository
```

