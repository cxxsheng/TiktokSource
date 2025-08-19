package com.huawei.secure.android.common.ssl.util;

import O.O;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.PackageConstants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes3.dex */
public class BksUtil {
    public static final Uri f = Uri.parse("content://com.huawei.hwid");
    public static final String[] p = {HuaweiApiAvailability.SERVICES_SIGNATURE, "E49D5C2C0E11B3B1B96CA56C6DE2A14EC7DAB5CCC3B5F300D03E5B4DBA44F539"};

    public static boolean a(int i) {
        return i >= 40002300;
    }

    public static String b(Context context) {
        new StringBuilder();
        return O.C(a(context), File.separator, "hmsrootcas.bks");
    }

    public static InputStream getFilesBksIS(Context context) {
        if (c(context)) {
            g.c("BksUtil", "getFilesBksIS ");
            try {
                return new FileInputStream(b(context));
            } catch (FileNotFoundException unused) {
                g.b("BksUtil", "FileNotFoundExceptio: ");
                return null;
            }
        }
        return null;
    }

    public static String a(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            StringBuilder sb = new StringBuilder();
            for (byte b : bArr) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        }
        return "";
    }

    public static String b(byte[] bArr) throws NoSuchAlgorithmException {
        if (bArr == null) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bArr);
            return a(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            g.b("BksUtil", "inputstraem exception");
            return "";
        }
    }

    public static boolean c(Context context) {
        new StringBuilder();
        return new File(O.C(a(context), File.separator, "hmsrootcas.bks")).exists();
    }

    public static boolean b(String str) throws NumberFormatException {
        int i;
        int i2;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        g.c("BksUtil", O.C("hms version code is : ", str));
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = "4.0.2.300".split("\\.");
        int length = strArrSplit.length;
        int length2 = strArrSplit2.length;
        int iMax = Math.max(length, length2);
        for (int i3 = 0; i3 < iMax; i3++) {
            if (i3 < length) {
                try {
                    i = Integer.parseInt(strArrSplit[i3]);
                } catch (Exception e) {
                    g.b("BksUtil", O.C(" exception : ", e.getMessage()));
                    if (i3 < length2) {
                        return false;
                    }
                    return true;
                }
            } else {
                i = 0;
            }
            if (i3 < length2) {
                i2 = Integer.parseInt(strArrSplit2[i3]);
            } else {
                i2 = 0;
            }
            if (i < i2) {
                return false;
            }
            if (i > i2) {
                return true;
            }
        }
        return true;
    }

    public static String c(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        try {
            return a(MessageDigest.getInstance("SHA-256").digest(bArr));
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    public static String a(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context.createDeviceProtectedStorageContext()) + File.separator + "aegis";
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context.getApplicationContext()) + File.separator + "aegis";
    }

    public static int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        File file = new File(str);
        if (file.exists()) {
            g.e("BksUtil", "The directory  has already exists");
            return 1;
        }
        if (file.mkdirs()) {
            g.a("BksUtil", "create directory  success");
            return 0;
        }
        g.b("BksUtil", "create directory  failed");
        return -1;
    }

    public static synchronized InputStream getBksFromTss(Context context) {
        InputStream inputStreamOpenInputStream;
        ByteArrayInputStream byteArrayInputStream;
        g.c("BksUtil", "get bks from tss begin");
        if (context != null) {
            c.a(context);
        }
        Context contextA = c.a();
        ByteArrayInputStream byteArrayInputStream2 = null;
        if (contextA == null) {
            g.b("BksUtil", "context is null");
            return null;
        }
        if (!b(h.a(HuaweiApiAvailability.SERVICES_PACKAGE)) && !b(h.a(PackageConstants.SERVICES_PACKAGE_ALL_SCENE))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hms version code is too low : ");
            sb.append(h.a(HuaweiApiAvailability.SERVICES_PACKAGE));
            g.b("BksUtil", StringBuilderCache.release(sb));
            return null;
        }
        if (!c(contextA, HuaweiApiAvailability.SERVICES_PACKAGE) && !b(contextA, PackageConstants.SERVICES_PACKAGE_ALL_SCENE)) {
            g.b("BksUtil", "hms sign error");
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                inputStreamOpenInputStream = contextA.getContentResolver().openInputStream(Uri.withAppendedPath(f, "files/hmsrootcas.bks"));
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStreamOpenInputStream.read(bArr);
                        if (i <= -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                    byteArrayOutputStream.flush();
                    byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                } catch (Exception unused) {
                }
                try {
                    String strA = i.a("bks_hash", "", contextA);
                    String strB = b(byteArrayOutputStream.toByteArray());
                    if (c(contextA) && strA.equals(strB)) {
                        g.c("BksUtil", "bks not update");
                    } else {
                        g.c("BksUtil", "update bks and sp");
                        a(byteArrayInputStream, contextA);
                        i.b("bks_hash", strB, contextA);
                    }
                    f.a(inputStreamOpenInputStream);
                    f.a((OutputStream) byteArrayOutputStream);
                    f.a((InputStream) byteArrayInputStream);
                } catch (Exception unused2) {
                    byteArrayInputStream2 = byteArrayInputStream;
                    g.b("BksUtil", "Get bks from HMS_VERSION_CODE exception : No content provider");
                    f.a(inputStreamOpenInputStream);
                    f.a((OutputStream) byteArrayOutputStream);
                    f.a((InputStream) byteArrayInputStream2);
                    return getFilesBksIS(contextA);
                } catch (Throwable th) {
                    th = th;
                    byteArrayInputStream2 = byteArrayInputStream;
                    f.a(inputStreamOpenInputStream);
                    f.a((OutputStream) byteArrayOutputStream);
                    f.a((InputStream) byteArrayInputStream2);
                    throw th;
                }
            } catch (Exception unused3) {
                inputStreamOpenInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                inputStreamOpenInputStream = null;
            }
            return getFilesBksIS(contextA);
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static boolean b(Context context, String str) {
        return "E49D5C2C0E11B3B1B96CA56C6DE2A14EC7DAB5CCC3B5F300D03E5B4DBA44F539".equalsIgnoreCase(c(a(context, str)));
    }

    public static boolean c(Context context, String str) {
        byte[] bArrA = a(context, str);
        for (String str2 : p) {
            if (str2.equalsIgnoreCase(c(bArrA))) {
                return true;
            }
        }
        return false;
    }

    public static void a(InputStream inputStream, Context context) throws Throwable {
        FileOutputStream fileOutputStream;
        if (inputStream != null && context != null) {
            String strA = a(context);
            if (!new File(strA).exists()) {
                a(strA);
            }
            File file = new File(strA, "hmsrootcas.bks");
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    g.c("BksUtil", "write output stream ");
                    fileOutputStream = new FileOutputStream(file);
                } catch (IOException unused) {
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int i = inputStream.read(bArr, 0, 2048);
                    if (i != -1) {
                        fileOutputStream.write(bArr, 0, i);
                    } else {
                        f.a((OutputStream) fileOutputStream);
                        return;
                    }
                }
            } catch (IOException unused2) {
                fileOutputStream2 = fileOutputStream;
                g.b("BksUtil", " IOException");
                f.a((OutputStream) fileOutputStream2);
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                f.a((OutputStream) fileOutputStream2);
                throw th;
            }
        }
    }

    public static byte[] a(Context context, String str) {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, str, 64)) != null) {
                    return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signatures[0].toByteArray();
                }
            } catch (PackageManager.NameNotFoundException | Exception unused) {
            }
            return new byte[0];
        }
        return new byte[0];
    }
}
