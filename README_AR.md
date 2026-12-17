# OnePlus Settings – Custom Edition

تطبيق مستقل مستوحى بصرياً من OxygenOS، وليس تطبيق OnePlus الرسمي ولا يستبدل إعدادات Motorola النظامية.

## الوظائف
- شاشة إعدادات رئيسية بتصميم مستوحى من OnePlus.
- بحث داخل الأقسام.
- اختصارات تفتح صفحات Android/Motorola الحقيقية: Wi-Fi، Bluetooth، الشاشة، الصوت، البطارية، التطبيقات، الإشعارات، الخصوصية، الأمان وغيرها.
- لا يطلب صلاحيات حساسة ولا يحتاج Root أو Shizuku أو ADB.

## بناء APK على Windows
1. ثبّت Android Studio من https://developer.android.com/studio
2. افتح هذا المجلد في Android Studio.
3. انتظر Gradle Sync وتنزيل الاعتماديات.
4. اختر Build > Build Bundle(s) / APK(s) > Build APK(s).
5. ستجد APK في:
   `app/build/outputs/apk/debug/app-debug.apk`

## حدود التطبيق
هذا تطبيق مرافق مستقل. لا يمكن لتطبيق عادي استبدال تطبيق Settings الأصلي بالكامل أو التحكم بكل إعدادات النظام. العناصر تفتح صفحات Motorola/Android الأصلية. التصميم مستوحى من OxygenOS ولا يستخدم شعارات OnePlus الرسمية.
