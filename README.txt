ماجراجویی در شهر دانش — پروژه اندروید
این پوشه یک پروژه Android Studio است، نه فایل APK کامپایل‌شده.
برای ساخت APK:
1) Android Studio را نصب کنید.
2) این پوشه را با گزینه Open باز کنید.
3) اجازه دهید Gradle Sync انجام شود و Android SDK 35 نصب باشد.
4) از منوی Build > Build Bundle(s) / APK(s) > Build APK(s) را انتخاب کنید.
5) فایل خروجی معمولاً در app/build/outputs/apk/debug/app-debug.apk قرار می‌گیرد.
بازی آفلاین است و محتوای آن داخل assets قرار دارد.

ساخت خودکار APK از طریق GitHub Actions:
1) محتوای این پروژه را در یک مخزن GitHub با نام دلخواه بارگذاری کنید.
2) وارد زبانه Actions شوید.
3) گردش‌کار Build Android APK را انتخاب و Run workflow را اجرا کنید.
4) پس از پایان موفق، از بخش Artifacts فایل shahr-danesh-debug-apk را دریافت کنید.
