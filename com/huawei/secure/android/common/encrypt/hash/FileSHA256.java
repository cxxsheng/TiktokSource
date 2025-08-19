package com.huawei.secure.android.common.encrypt.hash;

import O.O;
import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import com.huawei.secure.android.common.encrypt.utils.a;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes3.dex */
public abstract class FileSHA256 {
    public static final String[] e = {"SHA-256", "SHA-384", "SHA-512"};

    public static String fileSHA256Encrypt(File file) {
        return fileSHAEncrypt(file, "SHA-256");
    }

    public static String inputStreamSHA256Encrypt(InputStream inputStream) {
        if (inputStream == null) {
            return "";
        }
        return inputStreamSHAEncrypt(inputStream, "SHA-256");
    }

    public static boolean a(String str) {
        for (String str2 : e) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean a(File file) {
        if (file != null && file.exists() && file.length() > 0) {
            return true;
        }
        return false;
    }

    public static boolean validateFileSHA256(File file, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals(fileSHA256Encrypt(file));
    }

    public static boolean validateInputStreamSHA256(InputStream inputStream, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals(inputStreamSHA256Encrypt(inputStream));
    }

    public static String inputStreamSHAEncrypt(InputStream inputStream, String str) throws IOException {
        if (inputStream == null) {
            return "";
        }
        byte[] bArr = new byte[8192];
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            while (true) {
                int i = inputStream.read(bArr);
                if (i >= 0) {
                    if (i > 0) {
                        messageDigest.update(bArr, 0, i);
                    }
                } else {
                    return HexUtil.byteArray2HexStr(messageDigest.digest());
                }
            }
        } catch (IOException | NoSuchAlgorithmException unused) {
            b.b("FileSHA256", "inputstraem exception");
            return "";
        } finally {
            a.a(inputStream);
        }
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0077: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:33947767), block:B:33:0x0077 */
    public static String fileSHAEncrypt(File file, String str) throws Throwable {
        FileInputStream fileInputStream;
        InputStream inputStream;
        if (!TextUtils.isEmpty(str) && a(str)) {
            if (!a(file)) {
                b.b("FileSHA256", "file is not valid");
                return "";
            }
            InputStream inputStream2 = null;
            String strByteArray2HexStr = null;
            try {
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance(str);
                    fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[8192];
                        boolean z = false;
                        while (true) {
                            int i = fileInputStream.read(bArr);
                            if (i <= 0) {
                                break;
                            }
                            messageDigest.update(bArr, 0, i);
                            z = true;
                        }
                        if (z) {
                            strByteArray2HexStr = HexUtil.byteArray2HexStr(messageDigest.digest());
                        }
                        a.a((InputStream) fileInputStream);
                        return strByteArray2HexStr;
                    } catch (IOException e2) {
                        e = e2;
                        new StringBuilder();
                        b.b("FileSHA256", O.C("IOException", e.getMessage()));
                        a.a((InputStream) fileInputStream);
                        return null;
                    } catch (NoSuchAlgorithmException e3) {
                        e = e3;
                        new StringBuilder();
                        b.b("FileSHA256", O.C("NoSuchAlgorithmException", e.getMessage()));
                        a.a((InputStream) fileInputStream);
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    a.a(inputStream2);
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
                fileInputStream = null;
            } catch (NoSuchAlgorithmException e5) {
                e = e5;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                a.a(inputStream2);
                throw th;
            }
        } else {
            b.b("FileSHA256", "algorithm is empty or not safe");
            return "";
        }
    }

    public static boolean validateFileSHA(File file, String str, String str2) {
        if (!TextUtils.isEmpty(str) && a(str2)) {
            return str.equals(fileSHAEncrypt(file, str2));
        }
        b.b("FileSHA256", "hash value is null || algorithm is illegal");
        return false;
    }

    public static boolean validateInputStreamSHA(InputStream inputStream, String str, String str2) {
        if (!TextUtils.isEmpty(str) && a(str2)) {
            return str.equals(inputStreamSHAEncrypt(inputStream, str2));
        }
        b.b("FileSHA256", "hash value is null || algorithm is illegal");
        return false;
    }
}
