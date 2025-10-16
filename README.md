# Lab-test-2
![alt text](image.png)




1) ดาวน์โหลด dependencies ให้ครบ

เปิดเทอร์มินัลที่โฟลเดอร์โปรเจ็กต์ซึ่งมีไฟล์ mvnw

chmod +x mvnw              # ให้สิทธิ์รันครั้งเดียวพอ
./mvnw -q -DskipTests package
# ถ้าโดน Permission denied อีก ใช้นี่
bash mvnw -q -DskipTests package


เสร็จแล้ว VS Code บางทีไม่รีเฟรชเอง:

กด Command Palette → “Java: Clean Java Language Server Workspace”

หรือ “Maven: Reload project”