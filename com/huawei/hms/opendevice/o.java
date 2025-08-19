package com.huawei.hms.opendevice;

import O.O;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.IOUtils;
import com.huawei.secure.android.common.encrypt.utils.BaseKeyUtil;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.RootKeyUtil;
import com.huawei.secure.android.common.encrypt.utils.WorkKeyCryptUtil;
import com.huawei.secure.android.common.util.IOUtil;
import com.ss.android.ugc.aweme.R;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class o {
    public static Map<String, String> b = new HashMap();
    public static final Object c = new Object();

    public static String a() {
        return "2A57086C86EF54970C1E6EB37BFC72B1";
    }

    public static String a(String str) {
        String str2 = b.get(str);
        return TextUtils.isEmpty(str2) ? "" : str2;
    }

    public static String c() {
        return a("d");
    }

    public static String d() {
        return a("m");
    }

    public static String e() {
        return a("p");
    }

    public static String f() {
        return a("s");
    }

    public static String g() {
        return a("t");
    }

    public static boolean i() {
        return !TextUtils.isEmpty(f());
    }

    public static byte[] b() {
        return a(d(), e(), c(), g());
    }

    public static RootKeyUtil h() {
        return RootKeyUtil.newInstance(d(), e(), c(), g());
    }

    public static byte[] a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return new byte[0];
        }
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = (byte) (bArr[i] >> 2);
        }
        return bArr;
    }

    public static String b(Context context) {
        if (!i()) {
            HMSLog.i("o", "work key is empty, execute init.");
            c(context);
        }
        String strDecryptWorkKey = WorkKeyCryptUtil.decryptWorkKey(f(), b());
        if (q.a(strDecryptWorkKey)) {
            return strDecryptWorkKey;
        }
        return e(context);
    }

    public static void c(Context context) {
        synchronized (c) {
            d(context.getApplicationContext());
            if (i()) {
                HMSLog.i("o", "The local secret is already in separate file mode.");
                return;
            }
            new StringBuilder();
            File file = new File(O.C(d.c(context.getApplicationContext()), "/shared_prefs/LocalAvengers.xml"));
            if (file.exists()) {
                IOUtil.deleteSecure(file);
                HMSLog.i("o", "destroy C, delete file LocalAvengers.xml.");
            }
            byte[] bArrGenerateSecureRandom = EncryptUtil.generateSecureRandom(32);
            byte[] bArrGenerateSecureRandom2 = EncryptUtil.generateSecureRandom(32);
            byte[] bArrGenerateSecureRandom3 = EncryptUtil.generateSecureRandom(32);
            byte[] bArrGenerateSecureRandom4 = EncryptUtil.generateSecureRandom(32);
            String strA = c.a(bArrGenerateSecureRandom);
            String strA2 = c.a(bArrGenerateSecureRandom2);
            String strA3 = c.a(bArrGenerateSecureRandom3);
            String strA4 = c.a(bArrGenerateSecureRandom4);
            a(strA, strA2, strA3, strA4, WorkKeyCryptUtil.encryptWorkKey(c.a(EncryptUtil.generateSecureRandom(32)), a(strA, strA2, strA3, strA4)), context);
            HMSLog.i("o", "generate D.");
        }
    }

    public static void d(Context context) throws Throwable {
        if (i()) {
            HMSLog.i("o", "secretKeyCache not empty.");
            return;
        }
        b.clear();
        String strC = d.c(context);
        if (!TextUtils.isEmpty(strC)) {
            new StringBuilder();
            String strA = p.a(O.C(strC, "/files/math/m"));
            new StringBuilder();
            String strA2 = p.a(O.C(strC, "/files/panda/p"));
            new StringBuilder();
            String strA3 = p.a(O.C(strC, "/files/panda/d"));
            new StringBuilder();
            String strA4 = p.a(O.C(strC, "/files/math/t"));
            new StringBuilder();
            String strA5 = p.a(O.C(strC, "/files/s"));
            if (q.a(strA, strA2, strA3, strA4, strA5)) {
                b.put("m", strA);
                b.put("p", strA2);
                b.put("d", strA3);
                b.put("t", strA4);
                b.put("s", strA5);
            }
        }
    }

    public static synchronized String e(Context context) {
        String strDecryptWorkKey = WorkKeyCryptUtil.decryptWorkKey(f(), b());
        if (q.a(strDecryptWorkKey)) {
            HMSLog.i("o", "keyS has been upgraded, no require operate again.");
            return strDecryptWorkKey;
        }
        String strDecryptWorkKey2 = WorkKeyCryptUtil.decryptWorkKey(f(), h());
        if (q.a(strDecryptWorkKey2)) {
            HMSLog.i("o", "keyS is encrypt by RootKeyUtil, upgrade encrypt mode.");
            a(WorkKeyCryptUtil.encryptWorkKey(strDecryptWorkKey2, b()), context);
            return strDecryptWorkKey2;
        }
        String strDecryptWorkKey3 = WorkKeyCryptUtil.decryptWorkKey(f(), BaseKeyUtil.exportRootKey(d(), e(), c(), g(), 32, false));
        if (q.a(strDecryptWorkKey3)) {
            HMSLog.i("o", "keyS is encrypt by ExportRootKey with sha1, upgrade encrypt mode to sha256.");
            a(WorkKeyCryptUtil.encryptWorkKey(strDecryptWorkKey3, b()), context);
            return strDecryptWorkKey3;
        }
        HMSLog.e("o", "all mode unable to decrypt root key.");
        return "";
    }

    public static byte[] a(Context context) {
        byte[] bArrA = c.a(context.getString(R.string.__res_0x7f117264));
        byte[] bArrA2 = c.a(context.getString(R.string.__res_0x7f117263));
        return a(a(a(bArrA, bArrA2), c.a(a())));
    }

    public static void a(String str, Context context) throws Throwable {
        String strC = d.c(context.getApplicationContext());
        if (!TextUtils.isEmpty(strC)) {
            try {
                new StringBuilder();
                a("s", str, O.C(strC, "/files/s"));
            } catch (IOException unused) {
                HMSLog.e("o", "save keyS IOException.");
            }
        }
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr2 != null && bArr.length != 0 && bArr2.length != 0) {
            int length = bArr.length;
            if (length != bArr2.length) {
                return new byte[0];
            }
            byte[] bArr3 = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr3[i] = (byte) (bArr[i] ^ bArr2[i]);
            }
            return bArr3;
        }
        return new byte[0];
    }

    public static void a(String str, String str2, String str3) throws Throwable {
        OutputStreamWriter outputStreamWriter;
        BufferedWriter bufferedWriter;
        HMSLog.i("o", "save local secret key.");
        BufferedWriter bufferedWriter2 = null;
        try {
            File file = new File(str3);
            p.a(file);
            outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), "UTF-8");
            try {
                bufferedWriter = new BufferedWriter(outputStreamWriter);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            outputStreamWriter = null;
        }
        try {
            bufferedWriter.write(str2);
            bufferedWriter.flush();
            b.put(str, str2);
            IOUtils.closeQuietly((Writer) outputStreamWriter);
            IOUtils.closeQuietly((Writer) bufferedWriter);
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter2 = bufferedWriter;
            IOUtils.closeQuietly((Writer) outputStreamWriter);
            IOUtils.closeQuietly((Writer) bufferedWriter2);
            throw th;
        }
    }

    public static byte[] a(String str, String str2, String str3, String str4) {
        if (Build.VERSION.SDK_INT >= 26) {
            return BaseKeyUtil.exportRootKey(str, str2, str3, str4, 32, true);
        }
        return BaseKeyUtil.exportRootKey(str, str2, str3, str4, 32, false);
    }

    public static void a(String str, String str2, String str3, String str4, String str5, Context context) throws Throwable {
        String strC = d.c(context.getApplicationContext());
        if (!TextUtils.isEmpty(strC)) {
            try {
                new StringBuilder();
                a("m", str, O.C(strC, "/files/math/m"));
                new StringBuilder();
                a("p", str2, O.C(strC, "/files/panda/p"));
                new StringBuilder();
                a("d", str3, O.C(strC, "/files/panda/d"));
                new StringBuilder();
                a("t", str4, O.C(strC, "/files/math/t"));
                new StringBuilder();
                a("s", str5, O.C(strC, "/files/s"));
            } catch (IOException unused) {
                HMSLog.e("o", "save key IOException.");
            }
        }
    }
}
