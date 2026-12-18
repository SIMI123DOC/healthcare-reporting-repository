# Healthcare Reporting Repository – Set 2

## 1. Assignment Overview

This project demonstrates Git version control practices for a healthcare analytics reporting repository.

**Business Scenario:** A healthcare analytics team maintains monthly discharge reports where release stability, accuracy, and traceability are more important than development speed.

## 2. Repository Link

**GitHub Repository:** [Paste your GitHub repository URL here]

## 3. Branches Created

| Branch | Purpose |
|---|---|
| main | Stable production branch |
| develop | Integration branch |
| feature/monthly-discharge-summary | Monthly discharge report development |
| feature/report-metadata | Fast-forward merge demonstration |
| feature/conflict-simulation | Conflict simulation |

## 4. Git Commit History

Command used:

`git log --oneline --graph --decorate --all`

Paste the actual terminal output here.

## 5. Pull Request Screenshots

Add screenshots from your actual GitHub repository.

- Monthly discharge summary pull request
- Conflict resolution pull request
- Merge confirmation screenshot

Store the screenshots inside a folder named `screenshots`.

## 6. Commands Used and Their Purpose

| Git command | Description |
|---|---|
| `git clone` | Clones a remote repository. |
| `git branch` | Displays local branches. |
| `git branch -a` | Displays local and remote branches. |
| `git switch -c` | Creates and switches to a new branch. |
| `git add` | Stages modified files. |
| `git commit -m` | Creates a commit with a message. |
| `git commit --amend` | Modifies the latest commit message. |
| `git pull` | Fetches and integrates remote changes. |
| `git rebase develop` | Reapplies feature commits on the latest develop branch. |
| `git merge --no-ff` | Creates a merge commit. |
| `git merge --ff-only` | Performs a fast-forward merge. |
| `git log --oneline` | Displays compact commit history. |
| `git log --graph` | Displays commit history graphically. |
| `git reflog --all` | Displays recent reference movements and Git operations. |
| `git revert` | Reverses a commit while preserving history. |
| `git tag -a` | Creates an annotated release tag. |
| `git tag -n` | Lists tags with descriptions. |
| `git push` | Uploads commits to the remote repository. |
| `git remote -v` | Displays configured remote URLs. |
| `git status` | Displays working-tree status. |

## 7. Conflict Resolution

Three files were used to simulate merge conflicts.

| File | Resolution |
|---|---|
| discharge-summary.java | Retained the monthly discharge summary format. |
| monthly-statistics.java | Retained validated calculation logic. |
| README.md | Combined useful documentation changes from both branches. |

After resolving conflicts, the files were staged and committed.

## 8. Release Tag

Release version: **v1.0.0**

Commands:

```bash
git tag -a v1.0.0 -m "Release version 1.0.0"
git tag -n
git show v1.0.0
```

## 9. Reverting a Faulty Commit

Command:

```bash
git revert <commit-id>
```

Revert creates a new commit that reverses the faulty changes while preserving the existing history.

It is preferred over reset for shared branches because reset can rewrite history and affect other developers.

## 10. Branching Strategy Recommendation

**Recommended strategy: GitFlow**

Reasons:

1. **Release stability:** Separates production code from ongoing development.
2. **Controlled development:** Feature branches allow independent implementation and testing.
3. **Traceability:** Merge commits and release tags make changes easier to track and audit.

GitFlow is suitable for healthcare reporting because reliable releases and controlled integration are more important than rapid deployment.

## 11. Final Verification

```bash
git status
git branch -a
git tag -n
git log --oneline --graph --decorate --all
```

The repository should contain the required branches, release tag, conflict-resolution history, and revert commit.
