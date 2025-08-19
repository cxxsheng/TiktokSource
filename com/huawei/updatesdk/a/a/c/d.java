package com.huawei.updatesdk.a.a.c;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes3.dex */
public abstract class d {
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x007e: MOVE (r11 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:54:0x007e */
    public static String a(String str, String str2) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        FileInputStream fileInputStream3 = null;
        strA = null;
        strA = null;
        strA = null;
        strA = null;
        strA = null;
        strA = null;
        strA = null;
        strA = null;
        strA = null;
        strA = null;
        String strA = null;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(str2);
                fileInputStream2 = new FileInputStream(str);
                try {
                    byte[] bArr = new byte[1024];
                    long j = 0;
                    while (true) {
                        int i = fileInputStream2.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        messageDigest.update(bArr, 0, i);
                        j += i;
                    }
                    if (j > 0) {
                        strA = b.a(messageDigest.digest());
                    }
                } catch (FileNotFoundException e) {
                    e = e;
                    com.huawei.updatesdk.a.a.b.a.a.a.a("FileUtil", "getFileHashData FileNotFoundException", e);
                    if (fileInputStream2 != null) {
                        fileInputStream2.close();
                        return strA;
                    }
                    return strA;
                } catch (IOException e2) {
                    e = e2;
                    com.huawei.updatesdk.a.a.b.a.a.a.a("FileUtil", "getFileHashData IOException", e);
                    if (fileInputStream2 != null) {
                        fileInputStream2.close();
                        return strA;
                    }
                    return strA;
                } catch (IllegalArgumentException e3) {
                    e = e3;
                    com.huawei.updatesdk.a.a.b.a.a.a.a("FileUtil", "getFileHashData IllegalArgumentException", e);
                    if (fileInputStream2 != null) {
                        fileInputStream2.close();
                        return strA;
                    }
                    return strA;
                } catch (IndexOutOfBoundsException e4) {
                    e = e4;
                    com.huawei.updatesdk.a.a.b.a.a.a.a("FileUtil", "getFileHashData IndexOutOfBoundsException", e);
                    if (fileInputStream2 != null) {
                        fileInputStream2.close();
                        return strA;
                    }
                    return strA;
                } catch (NoSuchAlgorithmException e5) {
                    e = e5;
                    com.huawei.updatesdk.a.a.b.a.a.a.a("FileUtil", "getFileHashData NoSuchAlgorithmException", e);
                    if (fileInputStream2 != null) {
                        fileInputStream2.close();
                        return strA;
                    }
                    return strA;
                }
            } catch (FileNotFoundException e6) {
                e = e6;
                fileInputStream2 = null;
            } catch (IOException e7) {
                e = e7;
                fileInputStream2 = null;
            } catch (IllegalArgumentException e8) {
                e = e8;
                fileInputStream2 = null;
            } catch (IndexOutOfBoundsException e9) {
                e = e9;
                fileInputStream2 = null;
            } catch (NoSuchAlgorithmException e10) {
                e = e10;
                fileInputStream2 = null;
            } catch (Throwable th) {
                th = th;
                if (fileInputStream3 != null) {
                    try {
                        fileInputStream3.close();
                        throw th;
                    } catch (IOException unused) {
                        com.huawei.updatesdk.a.a.b.a.a.a.d("FileUtil", "Close FileInputStream failed!");
                        throw th;
                    }
                }
                throw th;
            }
            try {
                fileInputStream2.close();
                return strA;
            } catch (IOException unused2) {
                com.huawei.updatesdk.a.a.b.a.a.a.d("FileUtil", "Close FileInputStream failed!");
                return strA;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream3 = fileInputStream;
        }
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                com.huawei.updatesdk.a.a.b.a.a.a.a("FileUtil", "Closeable exception", e);
            }
        }
    }

    public static boolean a(File file) {
        if (file == null || !file.exists()) {
            return true;
        }
        if (file.isFile()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                a(file2);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }
}
