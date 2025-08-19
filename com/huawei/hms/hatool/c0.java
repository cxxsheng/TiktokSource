package com.huawei.hms.hatool;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.secure.android.common.encrypt.hash.PBKDF2;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* loaded from: classes3.dex */
public class c0 {
    public String a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(b.i()).getPath();

    public static boolean b(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
            return false;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile()) {
                if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("delete file failed : ");
                    sb.append(file2.getName());
                    y.c("hmsSdk", StringBuilderCache.release(sb));
                }
            } else if (file2.isDirectory()) {
                b(file2);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static boolean d() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(b.i()).getPath());
        sb.append("/");
        sb.append("hms");
        return b(new File(StringBuilderCache.release(sb)));
    }

    public String a() {
        String strB;
        String strB2;
        String strB3;
        String strB4;
        String strC = c();
        if (b()) {
            y.c("hmsSdk", "refresh components");
            strB = EncryptUtil.generateSecureRandomStr(128);
            a("aprpap", strB);
            strB2 = EncryptUtil.generateSecureRandomStr(128);
            a("febdoc", strB2);
            strB3 = EncryptUtil.generateSecureRandomStr(128);
            a("marfil", strB3);
            strB4 = EncryptUtil.generateSecureRandomStr(128);
            a("maywnj", strB4);
            g0.b(b.i(), "Privacy_MY", "assemblyFlash", System.currentTimeMillis());
        } else {
            strB = b("aprpap");
            strB2 = b("febdoc");
            strB3 = b("marfil");
            strB4 = b("maywnj");
        }
        return HexUtil.byteArray2HexStr(PBKDF2.pbkdf2(a(strB, strB2, strB3, strC), HexUtil.hexStr2ByteArray(strB4), 10000, 16));
    }

    public final String a(String str) {
        new StringBuilder();
        return O.C(this.a, "/hms/component/".replace("component", str));
    }

    public final void a(String str, String str2) {
        File file = new File(a(str));
        String strA = a(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hianalytics_");
        sb.append(str);
        File file2 = new File(strA, StringBuilderCache.release(sb));
        if (!file.exists() && file.mkdirs()) {
            y.c("hmsSdk", "file directory is mkdirs");
        }
        if (a(file2)) {
            t0.a(file2, str2);
        } else {
            y.f("hmsSdk", "refreshComponent():file is not found,and file is create failed");
        }
    }

    public final boolean a(File file) {
        if (file.exists()) {
            return true;
        }
        try {
            return file.createNewFile();
        } catch (IOException unused) {
            y.f("hmsSdk", "create new file error!");
            return false;
        }
    }

    public final char[] a(String str, String str2, String str3, String str4) throws UnsupportedEncodingException {
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str);
        byte[] bArrHexStr2ByteArray2 = HexUtil.hexStr2ByteArray(str2);
        byte[] bArrHexStr2ByteArray3 = HexUtil.hexStr2ByteArray(str3);
        byte[] bArrHexStr2ByteArray4 = HexUtil.hexStr2ByteArray(str4);
        int length = bArrHexStr2ByteArray.length;
        if (length > bArrHexStr2ByteArray2.length) {
            length = bArrHexStr2ByteArray2.length;
        }
        if (length > bArrHexStr2ByteArray3.length) {
            length = bArrHexStr2ByteArray3.length;
        }
        if (length > bArrHexStr2ByteArray4.length) {
            length = bArrHexStr2ByteArray4.length;
        }
        char[] cArr = new char[length];
        for (int i = 0; i < length; i++) {
            cArr[i] = (char) (((bArrHexStr2ByteArray[i] ^ bArrHexStr2ByteArray2[i]) ^ bArrHexStr2ByteArray3[i]) ^ bArrHexStr2ByteArray4[i]);
        }
        return cArr;
    }

    public final String b(String str) {
        String strA = a(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hianalytics_");
        sb.append(str);
        File file = new File(strA, StringBuilderCache.release(sb));
        if (a(file)) {
            return t0.a(file);
        }
        String strGenerateSecureRandomStr = EncryptUtil.generateSecureRandomStr(128);
        t0.a(file, strGenerateSecureRandomStr);
        return strGenerateSecureRandomStr;
    }

    public final boolean b() {
        long jA = g0.a(b.i(), "Privacy_MY", "assemblyFlash", -1L);
        if (-1 != jA) {
            return System.currentTimeMillis() - jA > 31536000000L;
        }
        y.c("hmsSdk", "First init components");
        return true;
    }

    public final String c() {
        return "f6040d0e807aaec325ecf44823765544e92905158169f694b282bf17388632cf95a83bae7d2d235c1f039b0df1dcca5fda619b6f7f459f2ff8d70ddb7b601592fe29fcae58c028f319b3b12495e67aa5390942a997a8cb572c8030b2df5c2b622608bea02b0c3e5d4dff3f72c9e3204049a45c0760cd3604af8d57f0e0c693cc";
    }
}
