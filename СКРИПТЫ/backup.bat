set DB_NAME=BD
set USER=sa
set OUTPUT_FILE=backup_bd.sql

pg_dump -U %USER% -d %DB_NAME% -F c -b -v -f %OUTPUT_FILE%

echo Backup created

pause