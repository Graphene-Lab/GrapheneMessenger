@echo off
git config core.longpaths true
git fetch origin && git merge -X ours origin/main
git add . || goto :addfailed
git commit -m "Regular Update %DATE%"
git push -f origin main
echo Done.
exit /b 0
:addfailed
echo ERROR: git add failed (see the errors above), nothing was pushed.
exit /b 1