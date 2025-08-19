package com.huawei.hms.utils;

import O.O;
import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.support.log.HMSLog;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes3.dex */
public class ReadApkFileUtil {
    public static String b;
    public static String c;
    public static String d;
    public static String e;
    public static String f;

    public static boolean a() {
        try {
            if (a(b("30820122300d06092a864886f70d01010105000382010f003082010a0282010100a3d269348ac59923f65e8111c337605e29a1d1bc54fa96c1445050dd14d8d63b10f9f0230bb87ef348183660bedcabfdec045e235ed96935799fcdb4af5c97717ff3b0954eaf1b723225b3a00f81cbd67ce6dc5a4c07f7741ad3bf1913a480c6e267ab1740f409edd2dc33c8b718a8e30e56d9a93f321723c1d0c9ea62115f996812ceef186954595e39a19b74245542c407f7dddb1d12e6eedcfc0bd7cd945ef7255ad0fc9e796258e0fb5e52a23013d15033a32b4071b65f3f924ae5c5761e22327b4d2ae60f4158a5eb15565ba079de29b81540f5fbb3be101a95357f367fc661d797074ff3826950029c52223e4594673a24a334cae62d63b838ba3df9770203010001"), a(f, "SHA-256"), b(b), "SHA256withRSA")) {
                HMSLog.i("ReadApkFileUtil", "verifyMDMSignatureV1 verify successful!");
                return true;
            }
            HMSLog.i("ReadApkFileUtil", "verifyMDMSignatureV1 verify failure!");
            return false;
        } catch (Exception e2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("verifyMDMSignatureV1 MDM verify Exception!:");
            sb.append(e2.getMessage());
            HMSLog.i("ReadApkFileUtil", StringBuilderCache.release(sb));
            return false;
        }
    }

    public static boolean a(byte[] bArr, byte[] bArr2, byte[] bArr3, String str) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        Signature signature = Signature.getInstance(str);
        signature.initVerify(KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArr)));
        signature.update(bArr2);
        return signature.verify(bArr3);
    }

    public static boolean checkSignature() {
        if (d != null) {
            return c();
        }
        if (c != null) {
            return b();
        }
        if (b != null) {
            return a();
        }
        return false;
    }

    public static boolean c() {
        try {
            if (a(Base64.decode("MIIBojANBgkqhkiG9w0BAQEFAAOCAY8AMIIBigKCAYEAqq2eRTMYr2JHLtvuZzfgPrgU8oatD4Rar9fOD7E00es2VhtB3vTyaT2BvYPUPA/nbkHRPak3EZX77CfWj9tzLgSHJE8XLk9C+2ESkdrxCDA6z7I8X+cBDnA05OlCJeZFjnUbjYB8SP8M3BttdrvqtVPxTkEJhchC7UXnMLaJ3kQ3ZPjN7ubjYzO4rv7EtEpqr2bX+qjnSLIZZuUXraxqfdBuhGDIYq62dNsqiyrhX1mfvA3+43N4ZIs3BdfSYII8BNFmFxf+gyf1aoq386R2kAjHcrfOOhjAbZh+R1OAGLWPCqi3E9nB8EsZkeoTW/oIP6pJvgL3bnxq+1viT2dmZyipMgcx/3N6FJqkd67j/sPMtPlHJuq8/s0silzs13jAw1WBV6tWHFkLGpkWGs8jp50wQtndtY8cCPl2XPGmdPN72agH+zsHuKqr/HOB2TuzzaO8rKlGIDQlzZcCSHB28nnvOyBVN9xzLkbYiLnHfd6bTwzNPeqjWrTnPwKyH3BPAgMBAAE=", 0), a(f, "SHA-384"), b(d), "SHA384withRSA")) {
                HMSLog.i("ReadApkFileUtil", "verifyMDMSignatureV3 verify successful!");
                return true;
            }
            HMSLog.i("ReadApkFileUtil", "verifyMDMSignatureV3 verify failure!");
            return false;
        } catch (Exception e2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("verifyMDMSignatureV3 MDM verify Exception!:");
            sb.append(e2.getMessage());
            HMSLog.i("ReadApkFileUtil", StringBuilderCache.release(sb));
            return false;
        }
    }

    public static boolean b() {
        try {
            if (a(Base64.decode("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAx4nUogUyMCmzHhaEb420yvpw9zBs+ETzE9Qm77bGxl1Iml9JEkBkNTsUWOstLgUBajNhV+BAMVBHKMEdzoQbL5kIHkTgUVM65yewd+5+BhrcB9OQ3LHp+0BN6aLKZh71T4WvsvHFhfhQpShuGWkRkSaVGLFTHxX70kpWLzeZ3RtqiEUNIufPR2SFCH6EmecJ+HdkmBOh603IblCpGxwSWse0fDI98wZBEmV88RFaiYEgyiezLlWvXzqIj6I/xuyd5nGAegjH2y3cmoDE6CubecoB1jf4KdgACXgdiQ4Oc63MfLGTor3l6RCqeUk4APAMtyhK83jc72W1sdXMd/sj2wIDAQAB", 0), a(f, "SHA-256"), b(c), "SHA256withRSA")) {
                HMSLog.i("ReadApkFileUtil", "verifyMDMSignatureV2 verify successful!");
                return true;
            }
            HMSLog.i("ReadApkFileUtil", "verifyMDMSignatureV2 verify failure!");
            return false;
        } catch (Exception e2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("verifyMDMSignatureV2 MDM verify Exception!:");
            sb.append(e2.getMessage());
            HMSLog.i("ReadApkFileUtil", StringBuilderCache.release(sb));
            return false;
        }
    }

    public static byte[] a(ZipFile zipFile) {
        return a(zipFile, "META-INF/MANIFEST.MF");
    }

    public static String a(String str) {
        if (str == null) {
            return "";
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\s*|\t|\r|\n").matcher(str).replaceAll("");
    }

    public static String getHmsPath(Context context) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), HuaweiApiAvailability.SERVICES_PACKAGE, 128).sourceDir;
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.e("ReadApkFileUtil", "HMS is not found!");
            return null;
        }
    }

    public static String a(BufferedReader bufferedReader) throws IOException {
        int i;
        if (bufferedReader == null || (i = bufferedReader.read()) == -1) {
            return null;
        }
        StringBuilder sb = new StringBuilder(10);
        while (i != -1) {
            char c2 = (char) i;
            if (c2 == '\n') {
                break;
            }
            if (sb.length() < 4096) {
                sb.append(c2);
                i = bufferedReader.read();
            } else {
                throw new IOException("cert line is too long!");
            }
        }
        String string = sb.toString();
        if (!string.isEmpty() && string.endsWith("\r")) {
            return string.substring(0, string.length() - 1);
        }
        return string;
    }

    public static byte[] b(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        int length = str.length();
        if (length % 2 == 0) {
            i = length / 2;
        } else {
            i = (length / 2) + 1;
        }
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < length; i2 += 2) {
            int i3 = i2 + 1;
            if (i3 < length) {
                bArr[i2 / 2] = (byte) ((Character.digit(str.charAt(i2), 16) << 4) + Character.digit(str.charAt(i3), 16));
            } else {
                bArr[i2 / 2] = (byte) (Character.digit(str.charAt(i2), 16) << 4);
            }
        }
        return bArr;
    }

    public static String bytesToString(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] cArr2 = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            cArr2[i3] = cArr[i2 >>> 4];
            cArr2[i3 + 1] = cArr[i2 & 15];
        }
        return String.valueOf(cArr2);
    }

    public static byte[] a(ArrayList<String> arrayList) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, StandardCharsets.UTF_8));
        try {
            try {
                Collections.sort(arrayList);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    String str = arrayList.get(i);
                    bufferedWriter.write(str, 0, str.length());
                    bufferedWriter.write("\r\n", 0, 2);
                }
                bufferedWriter.flush();
            } catch (Exception e2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getManifestBytesbySorted Exception!");
                sb.append(e2.getMessage());
                HMSLog.i("ReadApkFileUtil", StringBuilderCache.release(sb));
            }
            IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
            IOUtils.closeQuietly((Writer) bufferedWriter);
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
            IOUtils.closeQuietly((Writer) bufferedWriter);
            throw th;
        }
    }

    public static void b(byte[] bArr) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        BufferedReader bufferedReader;
        if (bArr == null) {
            HMSLog.e("ReadApkFileUtil", "manifest is null！");
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        BufferedReader bufferedReader2 = null;
        b = null;
        c = null;
        d = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(byteArrayInputStream, StandardCharsets.UTF_8));
                try {
                    String strA = a(bufferedReader);
                    while (strA != null) {
                        if (strA.length() != 0) {
                            if (strA.startsWith("ApkHash:")) {
                                e = a(strA.substring(strA.indexOf(Constants.COLON_SEPARATOR) + 1));
                            }
                            if (strA.startsWith("Signature:")) {
                                b = a(strA.substring(strA.indexOf(Constants.COLON_SEPARATOR) + 1));
                                strA = a(bufferedReader);
                            } else if (strA.startsWith("Signature2:")) {
                                c = a(strA.substring(strA.indexOf(Constants.COLON_SEPARATOR) + 1));
                                strA = a(bufferedReader);
                            } else if (strA.startsWith("Signature3:")) {
                                d = a(strA.substring(strA.indexOf(Constants.COLON_SEPARATOR) + 1));
                                strA = a(bufferedReader);
                            } else {
                                stringBuffer.append(strA);
                                stringBuffer.append("\r\n");
                            }
                        }
                        strA = a(bufferedReader);
                    }
                    f = stringBuffer.toString();
                } catch (Exception unused) {
                    bufferedReader2 = bufferedReader;
                    try {
                        HMSLog.e("ReadApkFileUtil", "loadApkCert Exception!");
                        bufferedReader = bufferedReader2;
                        IOUtils.closeQuietly((InputStream) byteArrayInputStream);
                        IOUtils.closeQuietly((Reader) bufferedReader);
                    } catch (Throwable th) {
                        th = th;
                        IOUtils.closeQuietly((InputStream) byteArrayInputStream);
                        IOUtils.closeQuietly((Reader) bufferedReader2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader2 = bufferedReader;
                    IOUtils.closeQuietly((InputStream) byteArrayInputStream);
                    IOUtils.closeQuietly((Reader) bufferedReader2);
                    throw th;
                }
            } catch (Exception unused2) {
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception unused3) {
            byteArrayInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            byteArrayInputStream = null;
        }
        IOUtils.closeQuietly((InputStream) byteArrayInputStream);
        IOUtils.closeQuietly((Reader) bufferedReader);
    }

    public static boolean isCertFound(String str) throws Throwable {
        ZipFile zipFile;
        boolean z;
        ZipFile zipFile2 = null;
        try {
            try {
                zipFile = new ZipFile(str);
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
            if (zipFile2 != null) {
            }
            throw th;
        }
        try {
            if (zipFile.getEntry("META-INF/HUAWEI.CER") != null) {
                z = true;
                b(a(zipFile, "META-INF/HUAWEI.CER"));
            } else {
                z = false;
            }
            try {
                zipFile.close();
                return z;
            } catch (IOException e3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("zipFile.close Exception!");
                sb.append(e3.getMessage());
                HMSLog.e("ReadApkFileUtil", StringBuilderCache.release(sb));
                return z;
            }
        } catch (Exception e4) {
            e = e4;
            zipFile2 = zipFile;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isCertFound Exception!");
            sb2.append(e.getMessage());
            HMSLog.e("ReadApkFileUtil", StringBuilderCache.release(sb2));
            if (zipFile2 == null) {
                return false;
            }
            try {
                zipFile2.close();
                return false;
            } catch (IOException e5) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("zipFile.close Exception!");
                sb3.append(e5.getMessage());
                HMSLog.e("ReadApkFileUtil", StringBuilderCache.release(sb3));
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
            zipFile2 = zipFile;
            try {
                zipFile2.close();
                throw th;
            } catch (IOException e6) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("zipFile.close Exception!");
                sb4.append(e6.getMessage());
                HMSLog.e("ReadApkFileUtil", StringBuilderCache.release(sb4));
                throw th;
            }
        }
    }

    public static boolean verifyApkHash(String str) throws Throwable {
        ZipFile zipFile;
        ZipFile zipFile2 = null;
        try {
            try {
                zipFile = new ZipFile(str);
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
            if (zipFile2 != null) {
            }
            throw th;
        }
        try {
            byte[] bArrA = a(zipFile);
            ArrayList<String> arrayListA = a(bArrA);
            if (arrayListA != null) {
                bArrA = a(arrayListA);
            }
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bArrA);
            String strBytesToString = bytesToString(messageDigest.digest());
            String str2 = e;
            if (str2 != null) {
                if (str2.equals(strBytesToString)) {
                    try {
                        zipFile.close();
                        return true;
                    } catch (Exception e3) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("close stream Exception!");
                        sb.append(e3.getMessage());
                        HMSLog.i("ReadApkFileUtil", StringBuilderCache.release(sb));
                        return true;
                    }
                }
            }
            try {
                zipFile.close();
                return false;
            } catch (Exception e4) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("close stream Exception!");
                sb2.append(e4.getMessage());
                HMSLog.i("ReadApkFileUtil", StringBuilderCache.release(sb2));
                return false;
            }
        } catch (Exception e5) {
            e = e5;
            zipFile2 = zipFile;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("verifyApkHash Exception!");
            sb3.append(e.getMessage());
            HMSLog.i("ReadApkFileUtil", StringBuilderCache.release(sb3));
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                    return false;
                } catch (Exception e6) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("close stream Exception!");
                    sb4.append(e6.getMessage());
                    HMSLog.i("ReadApkFileUtil", StringBuilderCache.release(sb4));
                    return false;
                }
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            zipFile2 = zipFile;
            try {
                zipFile2.close();
                throw th;
            } catch (Exception e7) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("close stream Exception!");
                sb5.append(e7.getMessage());
                HMSLog.i("ReadApkFileUtil", StringBuilderCache.release(sb5));
                throw th;
            }
        }
    }

    public static ArrayList<String> a(byte[] bArr) throws IOException {
        if (bArr == null) {
            HMSLog.e("ReadApkFileUtil", "manifest is null！");
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(byteArrayInputStream, StandardCharsets.UTF_8));
                try {
                    if (!a(bufferedReader, arrayList)) {
                        bufferedReader.close();
                        byteArrayInputStream.close();
                        return null;
                    }
                    bufferedReader.close();
                    byteArrayInputStream.close();
                    return arrayList;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            HMSLog.e("ReadApkFileUtil", "getManifestLinesArrary IOException!");
            return null;
        }
    }

    public static boolean a(BufferedReader bufferedReader, ArrayList<String> arrayList) throws IOException {
        String strA = a(bufferedReader);
        boolean z = false;
        while (strA != null) {
            if (strA.equals("Name: META-INF/HUAWEI.CER")) {
                String strA2 = a(bufferedReader);
                while (true) {
                    if (strA2 == null) {
                        break;
                    }
                    if (strA2.startsWith("Name:")) {
                        strA = strA2;
                        break;
                    }
                    strA2 = a(bufferedReader);
                }
                z = true;
            }
            if (strA.length() != 0) {
                arrayList.add(strA);
            }
            strA = a(bufferedReader);
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x008c: MOVE (r8 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:34078860), block:B:39:0x008c */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static byte[] a(ZipFile zipFile, String str) throws Throwable {
        OutputStream outputStream;
        BufferedInputStream bufferedInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        BufferedOutputStream bufferedOutputStream;
        byte[] bArr;
        ZipEntry entry = zipFile.getEntry(str);
        OutputStream outputStream2 = null;
        try {
            if (entry == null) {
                return null;
            }
            try {
                zipFile = zipFile.getInputStream(entry);
                if (zipFile == 0) {
                    IOUtils.closeQuietly((InputStream) zipFile);
                    IOUtils.closeQuietly((InputStream) null);
                    IOUtils.closeQuietly((OutputStream) null);
                    IOUtils.closeQuietly((OutputStream) null);
                    return null;
                }
                try {
                    bufferedInputStream = new BufferedInputStream(zipFile);
                    try {
                        bArr = new byte[4096];
                        byteArrayOutputStream = new ByteArrayOutputStream();
                    } catch (Exception e2) {
                        e = e2;
                        byteArrayOutputStream = null;
                        zipFile = zipFile;
                        bufferedOutputStream = null;
                        new StringBuilder();
                        HMSLog.i("ReadApkFileUtil", O.C("getManifestBytes Exception!", e.getMessage()));
                        IOUtils.closeQuietly((InputStream) zipFile);
                        IOUtils.closeQuietly((InputStream) bufferedInputStream);
                        IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                        IOUtils.closeQuietly((OutputStream) bufferedOutputStream);
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        byteArrayOutputStream = null;
                    }
                } catch (Exception e3) {
                    e = e3;
                    bufferedInputStream = null;
                    byteArrayOutputStream = null;
                    zipFile = zipFile;
                    bufferedOutputStream = null;
                    new StringBuilder();
                    HMSLog.i("ReadApkFileUtil", O.C("getManifestBytes Exception!", e.getMessage()));
                    IOUtils.closeQuietly((InputStream) zipFile);
                    IOUtils.closeQuietly((InputStream) bufferedInputStream);
                    IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                    IOUtils.closeQuietly((OutputStream) bufferedOutputStream);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = null;
                    byteArrayOutputStream = null;
                    IOUtils.closeQuietly((InputStream) zipFile);
                    IOUtils.closeQuietly((InputStream) bufferedInputStream);
                    IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                    IOUtils.closeQuietly(outputStream2);
                    throw th;
                }
                try {
                    bufferedOutputStream = new BufferedOutputStream(byteArrayOutputStream);
                    try {
                        for (int i = bufferedInputStream.read(bArr, 0, 4096); i > 0; i = bufferedInputStream.read(bArr, 0, 4096)) {
                            bufferedOutputStream.write(bArr, 0, i);
                        }
                        bufferedOutputStream.flush();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        IOUtils.closeQuietly((InputStream) zipFile);
                        IOUtils.closeQuietly((InputStream) bufferedInputStream);
                        IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                        IOUtils.closeQuietly((OutputStream) bufferedOutputStream);
                        return byteArray;
                    } catch (Exception e4) {
                        e = e4;
                        new StringBuilder();
                        HMSLog.i("ReadApkFileUtil", O.C("getManifestBytes Exception!", e.getMessage()));
                        IOUtils.closeQuietly((InputStream) zipFile);
                        IOUtils.closeQuietly((InputStream) bufferedInputStream);
                        IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                        IOUtils.closeQuietly((OutputStream) bufferedOutputStream);
                        return null;
                    }
                } catch (Exception e5) {
                    e = e5;
                    bufferedOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    IOUtils.closeQuietly((InputStream) zipFile);
                    IOUtils.closeQuietly((InputStream) bufferedInputStream);
                    IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                    IOUtils.closeQuietly(outputStream2);
                    throw th;
                }
            } catch (Exception e6) {
                e = e6;
                zipFile = 0;
            } catch (Throwable th4) {
                th = th4;
                zipFile = 0;
            }
        } catch (Throwable th5) {
            th = th5;
            outputStream2 = outputStream;
        }
    }

    public static byte[] a(String str, String str2) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str2);
        messageDigest.update(str.getBytes(StandardCharsets.UTF_8.name()));
        return messageDigest.digest();
    }
}
