package com.ss.android.image;

import O.O;
import X.C0HJG;
import X.C1894180zHZ;
import X.C1899200zPf;
import X.C1899210zPg;
import X.C2355351H1u;
import Y.AComparatorS88S0000000_37;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.image.BaseImageManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes32.dex */
public class BaseImageManager {
    public static String downloadDirName = "joke_essay";
    public static String mCacheDir;
    public static boolean mCheckedDirs;
    public static String mDownloadDir;
    public static String mImageDir;
    public static String mInternalCacheDir;
    public static String mInternalImageDir;
    public static String mPackageName;
    public static volatile boolean mStarted;
    public static String mTmpDir;
    public final Context mContext;
    public final int mExpireDays;
    public final int mInternalExpireDays;

    public Set<String> getReserves() {
        return null;
    }

    public String getCacheDir() {
        return mCacheDir;
    }

    public String getDownloadDir() {
        return mDownloadDir;
    }

    public String getTmpDir() {
        return mTmpDir;
    }

    public long getCacheSize() {
        long jLIZLLL = 0;
        try {
            jLIZLLL = 0 + C0HJG.LIZLLL(new File(mCacheDir));
            return jLIZLLL;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ima.bas17", "gcasi", "java/lang/Throwable", ProfileManager.VERSION);
            return jLIZLLL;
        }
    }

    public boolean isSdcardAvailable() {
        String strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState();
        if (!"mounted".equals(strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState) && !"mounted_ro".equals(strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState)) {
            return false;
        }
        return true;
    }

    public static boolean isSdcardWritable() {
        try {
            return "mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ima.bas17", "issdcwri", "java/lang/Exception", ProfileManager.VERSION);
            if (Logger.debug()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
            return false;
        }
    }

    public void clearAllCache() {
        try {
            Set<String> reserves = getReserves();
            if (!StringUtils.isEmpty(mInternalImageDir)) {
                C0HJG.LIZIZ(mInternalImageDir, reserves);
            }
            if (!isSdcardWritable()) {
                return;
            }
            C0HJG.LIZIZ(mImageDir, reserves);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ima.bas17", "clearAllCache", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void tryClearCache() {
        tryEvictAboveSize(62914560L);
        if (mStarted) {
            return;
        }
        C2355351H1u c2355351H1u = C2355351H1u.j;
        long j = c2355351H1u.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - j < 86400000) {
            try {
                c2355351H1u.LIZ(this);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ima.bas17", "tryClearCache", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        c2355351H1u.a = jCurrentTimeMillis;
        mStarted = true;
        new ThreadPlus() { // from class: X.0zPd
            public CallbackRunnable _d_p;

            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
            public final void run() throws InterruptedException, SecurityException, IllegalArgumentException {
                Process.setThreadPriority(10);
                System.currentTimeMillis();
                try {
                    Thread.sleep(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                    System.currentTimeMillis();
                    BaseImageManager baseImageManager = this.a;
                    baseImageManager.clearCache(baseImageManager.mExpireDays, baseImageManager.mInternalExpireDays);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.ima.BaseImageManager$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
                System.currentTimeMillis();
                BaseImageManager.mStarted = false;
                try {
                    C2355351H1u.j.LIZ(this.a);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.ima.BaseImageManager$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                super("ClearCache");
            }
        }.start();
    }

    public BaseImageManager(Context context) {
        this(context, 5);
    }

    public byte[] getByteArray(String str) {
        return FileUtils.getByteArray(getImagePath(str));
    }

    public String getImagePath(String str) {
        return O.C(mImageDir, getHashedDir(str), "/", str, ".dat");
    }

    public InputStream getInputStream(String str) {
        return FileUtils.getInputStream(getImagePath(str));
    }

    public boolean isImageDownloaded(String str) {
        return new File(getImagePath(str)).exists();
    }

    public String getImageDir(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(mImageDir);
        sb.append(getHashedDir(str));
        return StringBuilderCache.release(sb);
    }

    public String getImageName(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".dat");
        return StringBuilderCache.release(sb);
    }

    public String getInternalImageDir(String str) {
        if (!StringUtils.isEmpty(mInternalImageDir)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(mInternalImageDir);
            sb.append(getHashedDir(str));
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public String getInternalImagePath(String str) {
        if (StringUtils.isEmpty(mInternalImageDir)) {
            return null;
        }
        return O.C(mInternalImageDir, getHashedDir(str), "/", str, ".dat");
    }

    private String getHashedDir(String str) {
        if (str != null && str.length() >= 2) {
            String strSubstring = str.substring(0, 2);
            char cCharAt = str.charAt(0);
            char cCharAt2 = str.charAt(1);
            if (Character.isLetterOrDigit(cCharAt) && Character.isLetterOrDigit(cCharAt2)) {
                return strSubstring;
            }
        }
        return "__";
    }

    private void tryEvictAboveSize(long j) {
        if (mStarted || getCacheSize() < j) {
            return;
        }
        C2355351H1u.j.a = System.currentTimeMillis();
        mStarted = true;
        new ThreadPlus() { // from class: X.0zPe
            public CallbackRunnable _d_p;

            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
            public final void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(10);
                System.currentTimeMillis();
                try {
                    System.currentTimeMillis();
                    this.a.evictAboveSize(20971520L);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ima.BaseImageManager$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
                System.currentTimeMillis();
                BaseImageManager.mStarted = false;
                try {
                    C2355351H1u.j.LIZ(this.a);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.ima.BaseImageManager$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                super("ClearCache");
            }
        }.start();
    }

    public void evictAboveSize(long j) {
        try {
            C0HJG.LIZ(mTmpDir);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ima.bas17", "evictAboveSize", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (getCacheSize() <= j) {
            return;
        }
        Set<String> reserves = getReserves();
        long jEvictCacheDir = evictCacheDir(j, mImageDir, reserves);
        if (jEvictCacheDir < j) {
            evictCacheDir(j - jEvictCacheDir, mInternalImageDir, reserves);
        }
    }

    public static synchronized void checkDirs(Context context) {
        if (mCheckedDirs) {
            return;
        }
        String packageName = context.getPackageName();
        mPackageName = packageName;
        if (StringUtils.isEmpty(packageName)) {
            return;
        }
        mCheckedDirs = true;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null || (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context)) != null || (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context)) != null) {
            new StringBuilder();
            mCacheDir = O.C(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getPath(), "/");
        }
        try {
            mInternalCacheDir = C0HJG.LIZJ(context);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ima.bas17", "checkDirs", "java/lang/Exception", ProfileManager.VERSION);
            mInternalCacheDir = null;
        }
        if (!StringUtils.isEmpty(mInternalCacheDir)) {
            new StringBuilder();
            mInternalImageDir = O.C(mInternalCacheDir, "/hashedimages/");
        } else {
            mInternalImageDir = null;
        }
        new StringBuilder();
        mImageDir = O.C(mCacheDir, "hashedimages/");
        new StringBuilder();
        mTmpDir = O.C(mCacheDir, "tmpimages/");
        if (isSdcardWritable()) {
            File file = new File(mCacheDir);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(mImageDir);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            File file3 = new File(mTmpDir);
            if (!file3.exists()) {
                file3.mkdirs();
            }
        }
        try {
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ima.bas17", "checkDirs", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (StringUtils.isEmpty(mInternalImageDir)) {
            return;
        }
        File file4 = new File(mInternalImageDir);
        if (!file4.exists()) {
            file4.mkdirs();
        }
    }

    public boolean downloadImage(String str, String str2) {
        String imagePath = getImagePath(str);
        return FileUtils.saveInputStream(FileUtils.getInputStream(imagePath), mDownloadDir, str2);
    }

    public boolean saveImage(byte[] bArr, String str) {
        return BitmapUtils.saveImageData(bArr, getImageDir(str), getImageName(str));
    }

    public BaseImageManager(Context context, int i) {
        if (i > 0) {
            this.mExpireDays = i;
        } else {
            this.mExpireDays = 5;
        }
        this.mInternalExpireDays = 1;
        this.mContext = context.getApplicationContext();
        if (!mCheckedDirs) {
            checkDirs(context);
        }
    }

    public void clearCache(int i, int i2) {
        try {
            C0HJG.LIZ(mTmpDir);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ima.bas17", "cleca", "java/lang/Exception", ProfileManager.VERSION);
        }
        Set<String> reserves = getReserves();
        processSubDirs(i, new File(mImageDir), reserves);
        if (!StringUtils.isEmpty(mInternalImageDir)) {
            processSubDirs(i2, new File(mInternalImageDir), reserves);
        }
    }

    public static Bitmap makeCircularBitmap(Bitmap bitmap, int i) {
        int i2 = i * 2;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-1);
        float f = i;
        canvas.drawCircle(f, f, f, paint);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        Rect rect2 = new Rect(0, 0, i2, i2);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect2, paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static Bitmap makeRoundedBitmap(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return null;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        float f = i;
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public String makeCopyWithSuffix(String str, String str2) {
        if (!isSdcardWritable()) {
            return null;
        }
        String imagePath = getImagePath(str);
        try {
            File file = new File(imagePath);
            if (!file.isFile()) {
                return null;
            }
            String suffix = getSuffix(imagePath, str2);
            new StringBuilder();
            String strC = O.C(str, suffix);
            String str3 = mTmpDir;
            new StringBuilder();
            String strC2 = O.C(str3, strC);
            File file2 = new File(strC2);
            if (file2.isFile()) {
                if (file.length() == file2.length()) {
                    return strC2;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
            if (!FileUtils.saveInputStream(FileUtils.getInputStream(imagePath), str3, strC)) {
                return null;
            }
            return strC2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ima.bas17", "makeCopyWithSuffix", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String getSuffix(java.lang.String r9, java.lang.String r10) {
        /*
            r8 = this;
            java.lang.String r5 = ".jpg"
            if (r10 != 0) goto L7
            if (r9 != 0) goto L7
            return r5
        L7:
            com.bytedance.common.utility.io.FileUtils$ImageType r2 = com.bytedance.common.utility.io.FileUtils.getImageType(r9)     // Catch: java.lang.Exception -> L74
            int[] r1 = X.C0HQI.LIZ     // Catch: java.lang.Exception -> L74
            int r0 = r2.ordinal()     // Catch: java.lang.Exception -> L74
            r1 = r1[r0]     // Catch: java.lang.Exception -> L74
            java.lang.String r4 = ".gif"
            java.lang.String r6 = ".png"
            r0 = 1
            if (r1 == r0) goto L24
            r0 = 2
            if (r1 == r0) goto L22
            r0 = 3
            if (r1 != r0) goto L24
            r7 = r4
            goto L25
        L22:
            r7 = r6
            goto L25
        L24:
            r7 = r5
        L25:
            com.bytedance.common.utility.io.FileUtils$ImageType r0 = com.bytedance.common.utility.io.FileUtils.ImageType.UNKNOWN     // Catch: java.lang.Exception -> L71
            boolean r0 = r0.equals(r2)     // Catch: java.lang.Exception -> L71
            if (r0 != 0) goto L2e
            return r7
        L2e:
            android.net.Uri r0 = android.net.Uri.parse(r10)     // Catch: java.lang.Exception -> L71
            java.lang.String r3 = r0.getPath()     // Catch: java.lang.Exception -> L71
            if (r3 != 0) goto L39
            return r7
        L39:
            r0 = 46
            int r2 = r3.lastIndexOf(r0)     // Catch: java.lang.Exception -> L71
            if (r2 <= 0) goto L70
            int r1 = r2 + 1
            int r0 = r3.length()     // Catch: java.lang.Exception -> L71
            if (r1 >= r0) goto L70
            java.lang.String r1 = r3.substring(r2)     // Catch: java.lang.Exception -> L71
            boolean r0 = r1.equalsIgnoreCase(r5)     // Catch: java.lang.Exception -> L71
            if (r0 != 0) goto L6f
            java.lang.String r0 = ".jpeg"
            boolean r0 = r1.equalsIgnoreCase(r0)     // Catch: java.lang.Exception -> L71
            if (r0 != 0) goto L6f
            boolean r0 = r1.equalsIgnoreCase(r6)     // Catch: java.lang.Exception -> L71
            if (r0 != 0) goto L6f
            boolean r0 = r1.equalsIgnoreCase(r4)     // Catch: java.lang.Exception -> L71
            if (r0 != 0) goto L6f
            java.lang.String r0 = ".bmp"
            boolean r0 = r1.equalsIgnoreCase(r0)     // Catch: java.lang.Exception -> L71
            if (r0 == 0) goto L70
        L6f:
            return r1
        L70:
            return r7
        L71:
            r4 = move-exception
            r5 = r7
            goto L75
        L74:
            r4 = move-exception
        L75:
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.ima.bas17"
            java.lang.String r0 = "getSuffix"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.image.BaseImageManager.getSuffix(java.lang.String, java.lang.String):java.lang.String");
    }

    public Bitmap getImage(String str, int i, int i2) {
        return getImage(str, i, i2, null);
    }

    public void saveCacheToSdcard(Context context, String str, String str2) throws Throwable {
        saveCacheToSdcard(context, str, str2, null, null, true);
    }

    private void processSubDirs(int i, File file, Set<String> set) {
        File[] fileArrListFiles;
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    checkDir(i, file2, set);
                }
            }
        }
    }

    private void checkDir(int i, File file, Set<String> set) {
        File[] fileArrListFiles;
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = i * 24 * 3600 * 1000;
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    String name = file2.getName();
                    if (set == null || !set.contains(name)) {
                        try {
                            if (jCurrentTimeMillis - file2.lastModified() > j) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.ima.bas17", "checkDir", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            }
        }
    }

    private long evictCacheDir(long j, String str, Set<String> set) {
        C1899200zPf c1899200zPf = new C1899200zPf();
        C1894180zHZ.LIZJ(new File(str), c1899200zPf);
        ArrayList arrayList = new ArrayList(Collections.unmodifiableList(c1899200zPf.LIZ));
        Collections.sort(arrayList, new AComparatorS88S0000000_37(2));
        Iterator it = arrayList.iterator();
        long j2 = 0;
        while (it.hasNext()) {
            C1899210zPg c1899210zPg = (C1899210zPg) it.next();
            j2 += c1899210zPg.LIZIZ;
            if (j2 > j) {
                File file = new File(c1899210zPg.LIZJ);
                String name = file.getName();
                if (set == null || !set.contains(name)) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ima.bas17", "evictCacheDir", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
        return j2;
    }

    private void displayToast(Context context, int i, int i2, boolean z) {
        if (!z) {
            return;
        }
        UIUtils.displayToastWithIcon(context, i, i2);
    }

    public Bitmap getImage(String str, int i, int i2, Bitmap.Config config) {
        String imagePath = getImagePath(str);
        if (!new File(imagePath).isFile()) {
            imagePath = getInternalImagePath(str);
        }
        return BitmapUtils.getBitmapFromSD(imagePath, i, i2, config);
    }

    public static Bitmap rotateBitmap(Bitmap bitmap, float f, int i, int i2) {
        float f2;
        if (bitmap != null && !bitmap.isRecycled()) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            float f3 = 1.0f;
            if (width > i) {
                f2 = (i * 1.0f) / width;
            } else {
                f2 = 1.0f;
            }
            if (height > i2) {
                f3 = (i2 * 1.0f) / height;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(f);
            if (f2 > f3) {
                f2 = f3;
            }
            matrix.postScale(f2, f2);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height, matrix, true);
        }
        return null;
    }

    public void saveCacheToSdcard(Context context, String str, String str2, boolean z) throws Throwable {
        saveCacheToSdcard(context, str, str2, null, null, z);
    }

    public static Bitmap makeCircularBitmapWithStroke(Bitmap bitmap, int i, float f, int i2) {
        int i3 = i * 2;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i3, i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint(5);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-1);
        float f2 = i;
        canvas.drawCircle(f2, f2, f2, paint);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        Rect rect2 = new Rect(0, 0, i3, i3);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect2, paint);
        float f3 = f / 2.0f;
        if (f3 < f2) {
            paint.setColor(i2);
            paint.setStrokeWidth(f);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(f2, f2, f2 - f3, paint);
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public void shareImage(Context context, String str, String str2, String str3) {
        String strMakeCopyWithSuffix;
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setFlags(268435456);
        intent.putExtra("android.intent.extra.TEXT", str2);
        intent.setType("text/plain");
        try {
            String strMd5Hex = DigestUtils.md5Hex(str3);
            if (new File(getImagePath(strMd5Hex)).isFile() && (strMakeCopyWithSuffix = makeCopyWithSuffix(strMd5Hex, str3)) != null) {
                intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(new File(strMakeCopyWithSuffix)));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ima.bas17", "shareImage", "java/lang/Exception", ProfileManager.VERSION);
        }
        Intent intentCreateChooser = Intent.createChooser(intent, str);
        intentCreateChooser.setFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intentCreateChooser);
    }

    public void saveCacheToSdcard(Context context, String str, String str2, String str3, String str4) throws Throwable {
        saveCacheToSdcard(context, str, str2, str3, str4, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0041 A[Catch: Exception -> 0x00b3, TryCatch #1 {Exception -> 0x00b3, blocks: (B:7:0x001d, B:9:0x0023, B:11:0x0032, B:21:0x006a, B:27:0x009a, B:31:0x00a8, B:30:0x00a5, B:33:0x00ac, B:13:0x0041, B:15:0x0047, B:17:0x0056, B:22:0x007c, B:24:0x008c, B:26:0x0092), top: B:40:0x001d, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006a A[Catch: Exception -> 0x00b3, TRY_LEAVE, TryCatch #1 {Exception -> 0x00b3, blocks: (B:7:0x001d, B:9:0x0023, B:11:0x0032, B:21:0x006a, B:27:0x009a, B:31:0x00a8, B:30:0x00a5, B:33:0x00ac, B:13:0x0041, B:15:0x0047, B:17:0x0056, B:22:0x007c, B:24:0x008c, B:26:0x0092), top: B:40:0x001d, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void saveCacheToSdcard(android.content.Context r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, boolean r17) throws java.lang.Throwable {
        /*
            r11 = this;
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Exception"
            java.lang.String r5 = "saveCacheToSdcard"
            java.lang.String r4 = "c.s.a.ima.bas17"
            boolean r0 = isSdcardWritable()
            r3 = 2131234910(0x7f08105e, float:1.8086E38)
            r8 = r17
            if (r0 != 0) goto L1a
            r0 = 2131856390(0x7f118c06, float:1.934651E38)
            r11.displayToast(r12, r3, r0, r8)
            return
        L1a:
            r2 = 2131856388(0x7f118c04, float:1.9346506E38)
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r13)     // Catch: java.lang.Exception -> Lb3
            if (r0 != 0) goto L41
            java.lang.String r1 = r11.getImagePath(r13)     // Catch: java.lang.Exception -> Lb3
            java.io.File r9 = new java.io.File     // Catch: java.lang.Exception -> Lb3
            r9.<init>(r1)     // Catch: java.lang.Exception -> Lb3
            boolean r0 = r9.isFile()     // Catch: java.lang.Exception -> Lb3
            if (r0 != 0) goto L64
            java.lang.String r1 = r11.getInternalImagePath(r13)     // Catch: java.lang.Exception -> Lb3
            java.io.File r9 = new java.io.File     // Catch: java.lang.Exception -> Lb3
            r9.<init>(r1)     // Catch: java.lang.Exception -> Lb3
            boolean r0 = r9.isFile()     // Catch: java.lang.Exception -> Lb3
            if (r0 != 0) goto L64
        L41:
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r15)     // Catch: java.lang.Exception -> Lb3
            if (r0 != 0) goto Lac
            java.lang.String r1 = r11.getImagePath(r15)     // Catch: java.lang.Exception -> Lb3
            java.io.File r9 = new java.io.File     // Catch: java.lang.Exception -> Lb3
            r9.<init>(r1)     // Catch: java.lang.Exception -> Lb3
            boolean r0 = r9.isFile()     // Catch: java.lang.Exception -> Lb3
            if (r0 != 0) goto L66
            java.lang.String r1 = r11.getInternalImagePath(r15)     // Catch: java.lang.Exception -> Lb3
            java.io.File r9 = new java.io.File     // Catch: java.lang.Exception -> Lb3
            r9.<init>(r1)     // Catch: java.lang.Exception -> Lb3
            boolean r0 = r9.isFile()     // Catch: java.lang.Exception -> Lb3
            goto L66
        L64:
            r15 = r13
            goto L68
        L66:
            r14 = r16
        L68:
            if (r0 == 0) goto Lac
            java.lang.String r1 = r11.getSuffix(r1, r14)     // Catch: java.lang.Exception -> Lb3
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lb3
            r0.append(r15)     // Catch: java.lang.Exception -> Lb3
            r0.append(r1)     // Catch: java.lang.Exception -> Lb3
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)     // Catch: java.lang.Exception -> Lb3
            android.net.Uri r10 = bytedance.io.BdMediaFileSystem.createImageUri(r12, r0)     // Catch: java.lang.Exception -> La4
            android.content.ContentResolver r1 = r12.getContentResolver()     // Catch: java.lang.Exception -> La4
            java.lang.String r0 = "w"
            android.os.ParcelFileDescriptor r0 = r1.openFileDescriptor(r10, r0)     // Catch: java.lang.Exception -> La4
            if (r0 == 0) goto La8
            java.io.FileDescriptor r1 = r0.getFileDescriptor()     // Catch: java.lang.Exception -> La4
            if (r1 == 0) goto La8
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Exception -> La4
            r0.<init>(r1)     // Catch: java.lang.Exception -> La4
            bytedance.io.BdFileSystem.LIZLLL(r9, r0)     // Catch: java.lang.Exception -> La4
            r1 = 2131236787(0x7f0817b3, float:1.8089806E38)
            r0 = 2131856391(0x7f118c07, float:1.9346512E38)
            r11.displayToast(r12, r1, r0, r8)     // Catch: java.lang.Exception -> Lb3
            return
        La4:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Exception -> Lb3
        La8:
            r11.displayToast(r12, r3, r2, r8)     // Catch: java.lang.Exception -> Lb3
            return
        Lac:
            r0 = 2131856389(0x7f118c05, float:1.9346508E38)
            r11.displayToast(r12, r3, r0, r8)     // Catch: java.lang.Exception -> Lb3
            return
        Lb3:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            r11.displayToast(r12, r3, r2, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.image.BaseImageManager.saveCacheToSdcard(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }
}
