set DB_NAME=BD
set USER=sa
set BACKUP_FILE=backup_bd.sql
pg_restore -U %USER% -d %DB_NAME% -v %BACKUP_FILE%
echo Base restored
pause


