package com.xiaomi.push;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class ap implements ah {
    public static String a = "content://com.vivo.vms.IdProvider/IdentifierId/";
    public static String b;
    public static String c;
    public static String d;
    public static String e;
    public static String f;

    /* renamed from: a, reason: collision with other field name */
    public Context f227a;

    public static int com_xiaomi_push_ap_2007307552_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(2007307552);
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

    @Override // com.xiaomi.push.ah
    /* renamed from: a */
    public String mo1210a() {
        return a(b);
    }

    @Override // com.xiaomi.push.ah
    /* renamed from: a */
    public boolean mo1211a() {
        return ProfileManager.VERSION.equals(p.a(f, "0"));
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(a);
        sb.append("OAID");
        b = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(a);
        sb2.append("VAID_");
        c = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(a);
        sb3.append("AAID_");
        d = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(a);
        sb4.append("OAIDSTATUS");
        e = StringBuilderCache.release(sb4);
        f = "persist.sys.identifierid.supported";
    }

    public ap(Context context) {
        this.f227a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0036 A[PHI: r1 r2
      0x0036: PHI (r1v4 android.database.Cursor) = (r1v3 android.database.Cursor), (r1v6 android.database.Cursor) binds: [B:18:0x0034, B:10:0x0028] A[DONT_GENERATE, DONT_INLINE]
      0x0036: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v6 java.lang.String) binds: [B:18:0x0034, B:10:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String a(java.lang.String r7) throws java.lang.Throwable {
        /*
            r6 = this;
            r2 = 0
            android.content.Context r0 = r6.f227a     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L33
            android.content.ContentResolver r0 = r0.getContentResolver()     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L33
            android.net.Uri r1 = android.net.Uri.parse(r7)     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L33
            r3 = r2
            r4 = r2
            r5 = r2
            android.database.Cursor r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r0, r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L33
            if (r1 == 0) goto L28
            boolean r0 = r1.moveToNext()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L34
            if (r0 == 0) goto L28
            java.lang.String r0 = "value"
            int r0 = com_xiaomi_push_ap_2007307552_android_database_Cursor_getColumnIndex(r1, r0)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L34
            java.lang.String r2 = r1.getString(r0)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L34
            goto L28
        L26:
            r0 = move-exception
            goto L2d
        L28:
            if (r1 == 0) goto L39
            goto L36
        L2b:
            r0 = move-exception
            r1 = r2
        L2d:
            if (r1 == 0) goto L32
            r1.close()
        L32:
            throw r0
        L33:
            r1 = r2
        L34:
            if (r1 == 0) goto L39
        L36:
            r1.close()
        L39:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.ap.a(java.lang.String):java.lang.String");
    }

    public static boolean a(Context context) {
        try {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(Uri.parse(a).getAuthority(), 128);
            if (providerInfoResolveContentProvider != null) {
                if ((providerInfoResolveContentProvider.applicationInfo.flags & 1) != 0) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
