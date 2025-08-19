package ms.bd.c;

import O.O;
import android.content.Context;
import com.GlobalProxyLancet;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* loaded from: classes3.dex */
public final class v {
    public static final String a;

    static {
        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "6e28b5", new byte[]{28, 59, 0, 18, 96});
        a = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "06e990", new byte[]{44, 49, 24, 73});
    }

    public static synchronized String a(Context context) {
        int i;
        int i2;
        long j;
        String strA;
        String str;
        String strC;
        String strA2;
        try {
            new StringBuilder();
            String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath();
            String str2 = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "bf3846", new byte[]{60});
            str = a;
            strC = O.C(absolutePath, str2, str);
        } catch (Throwable unused) {
            i = 16777217;
            i2 = 0;
            j = 0;
            strA = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f6e922", new byte[]{39, 15, 74, 12, 83, 24, 64, 47, 23, 76, 71, 0, 63, 98, 35, 30, 57, 86, 106, 84});
        }
        if (new File(strC).exists() && (strA2 = a(strC)) != null && strA2.length() > 0) {
            return strA2;
        }
        InputStream inputStreamOpen = context.getResources().getAssets().open(str);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i3 = inputStreamOpen.read(bArr, 0, 4096);
            if (i3 == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i3);
        }
        FileOutputStream fileOutputStream = new FileOutputStream(strC);
        fileOutputStream.write(byteArrayOutputStream.toByteArray());
        fileOutputStream.close();
        new StringBuilder();
        i = 16777217;
        i2 = 0;
        j = 0;
        a(O.C((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "26e591", new byte[]{32, 60, 27, 78, 2, 102, 102, 64, 99, 37}), strC));
        strA = a(strC);
        if (strA != null && strA.length() != 0) {
            if (strA != null) {
            }
            strA = (String) com.bytedance.mobsec.matrix.a.a(i, i2, j, "46bf10", new byte[]{117, 15, 77, 83, 80, 26, 18, 37, 1, 25, 23, 15, 77, 83, 80, 26});
            return strA;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(strC, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "40629c", new byte[]{55, 37}));
        randomAccessFile.seek(16L);
        randomAccessFile.write(new byte[]{2});
        randomAccessFile.close();
        strA = a(strC);
        if (strA != null || strA.length() == 0) {
            strA = (String) com.bytedance.mobsec.matrix.a.a(i, i2, j, "46bf10", new byte[]{117, 15, 77, 83, 80, 26, 18, 37, 1, 25, 23, 15, 77, 83, 80, 26});
        }
        return strA;
    }

    public static String a(BufferedInputStream bufferedInputStream) throws IOException {
        int i;
        byte[] bArr = new byte[4096];
        StringBuilder sb = new StringBuilder();
        do {
            try {
                i = bufferedInputStream.read(bArr);
                if (i > 0) {
                    sb.append(new String(bArr, 0, i));
                }
            } catch (Exception unused) {
                com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "29b6f2", new byte[]{38, 50, 18});
            }
        } while (i >= 4096);
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c7 A[PHI: r5 r6
      0x00c7: PHI (r5v7 java.lang.String) = (r5v12 java.lang.String), (r5v9 java.lang.String), (r5v9 java.lang.String) binds: [B:26:0x00c5, B:10:0x0066, B:9:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x00c7: PHI (r6v7 java.lang.Process) = (r6v6 java.lang.Process), (r6v8 java.lang.Process), (r6v8 java.lang.Process) binds: [B:26:0x00c5, B:10:0x0066, B:9:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(java.lang.String r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bd.c.v.a(java.lang.String):java.lang.String");
    }
}
