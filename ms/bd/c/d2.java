package ms.bd.c;

import android.content.Context;
import android.database.Cursor;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* loaded from: classes3.dex */
public final class d2 {
    public final Context a;

    public d2(Context context) {
        this.a = context;
    }

    public static int ms_bd_c_d2_297054698_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(297054698);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0086 A[EXC_TOP_SPLITTER, PHI: r5
      0x0086: PHI (r5v3 java.lang.String) = (r5v1 java.lang.String), (r5v4 java.lang.String) binds: [B:15:0x0084, B:11:0x0066] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String a() {
        /*
            r12 = this;
            boolean r0 = r12.b()
            r5 = 0
            if (r0 != 0) goto L8
            return r5
        L8:
            r0 = 51
            byte[] r11 = new byte[r0]
            r11 = {x008a: FILL_ARRAY_DATA , data: [39, 60, 30, 80, 15, 125, 34, 74, 125, 47, 39, 60, 29, 10, 28, 122, 32, 31, 124, 118, 41, 32, 94, 109, 14, 67, 36, 31, 36, 105, 32, 54, 2, 11, 35, 119, 51, 30, 38, 105, 34, 58, 21, 86, 35, 119, 121, 63, 19, 73, 0} // fill-array
            r6 = 16777217(0x1000001, float:2.350989E-38)
            r7 = 0
            r8 = 0
            java.lang.String r10 = "51c05d"
            java.lang.Object r0 = com.bytedance.mobsec.matrix.a.a(r6, r7, r8, r10, r11)
            java.lang.String r0 = (java.lang.String) r0
            android.net.Uri r4 = android.net.Uri.parse(r0)
            android.content.Context r0 = r12.a
            android.content.ContentResolver r3 = r0.getContentResolver()
            r6 = r5
            r7 = r5
            r8 = r5
            android.database.Cursor r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r3, r4, r5, r6, r7, r8)
            if (r1 == 0) goto L84
            r4 = 1
            r3 = 2
            r7 = 0
            boolean r0 = r1.moveToNext()     // Catch: java.lang.Throwable -> L66
            if (r0 == 0) goto L84
            r6 = 16777217(0x1000001, float:2.350989E-38)
            r8 = 0
            java.lang.String r10 = "a8da16"
            r0 = 5
            byte[] r11 = new byte[r0]     // Catch: java.lang.Throwable -> L66
            r0 = 102(0x66, float:1.43E-43)
            r11[r7] = r0     // Catch: java.lang.Throwable -> L66
            r0 = 59
            r11[r4] = r0     // Catch: java.lang.Throwable -> L66
            r0 = 27
            r11[r3] = r0     // Catch: java.lang.Throwable -> L66
            r0 = 3
            r11[r0] = r7     // Catch: java.lang.Throwable -> L66
            r2 = 4
            r0 = 11
            r11[r2] = r0     // Catch: java.lang.Throwable -> L66
            java.lang.Object r0 = com.bytedance.mobsec.matrix.a.a(r6, r7, r8, r10, r11)     // Catch: java.lang.Throwable -> L66
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L66
            int r0 = ms_bd_c_d2_297054698_android_database_Cursor_getColumnIndex(r1, r0)     // Catch: java.lang.Throwable -> L66
            java.lang.String r5 = r1.getString(r0)     // Catch: java.lang.Throwable -> L66
            goto L84
        L66:
            java.lang.String r10 = "58543f"
            byte[] r11 = new byte[r3]     // Catch: java.lang.Throwable -> L7f
            r0 = 50
            r11[r7] = r0     // Catch: java.lang.Throwable -> L7f
            r0 = 53
            r11[r4] = r0     // Catch: java.lang.Throwable -> L7f
            r6 = 16777217(0x1000001, float:2.350989E-38)
            r7 = 0
            r8 = 0
            java.lang.Object r0 = com.bytedance.mobsec.matrix.a.a(r6, r7, r8, r10, r11)     // Catch: java.lang.Throwable -> L7f
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L7f
            goto L86
        L7f:
            r0 = move-exception
            r1.close()     // Catch: java.lang.Throwable -> L83
        L83:
            throw r0
        L84:
            if (r1 == 0) goto L89
        L86:
            r1.close()     // Catch: java.lang.Throwable -> L89
        L89:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bd.c.d2.a():java.lang.String");
    }

    private boolean b() {
        Object objA = com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "1319d0", new byte[]{48, 52, 80, 94, 82, 52, 38, 92, 115, 112, 51, Byte.MAX_VALUE, 75, 73, 94, 41, 38, 27, 102, 96, 37, 35, 75, 73, 21, 52, 39, 2, 112, 102, 50, 37, 71, 73});
        String str = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "021455", new byte[]{113});
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "620c25", new byte[]{38, 62, 71, 5, 2, 43, 49, 93, 110, 32, 105, 3, 90, 4, 25, 39, 56, 35, 115, 60, 55, 53, 81, 3, 4, 39, 38}));
            str = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "bdfef2", new byte[]{116, 99, 1}), String.class, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{objA, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "e6782e", new byte[]{97, 58, 79, 66, 2, 101, 104})});
        } catch (Exception unused) {
        }
        return str.equals(com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "84c2cd", new byte[]{120}));
    }
}
