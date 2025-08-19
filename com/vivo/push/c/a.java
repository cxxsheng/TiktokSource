package com.vivo.push.c;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.vivo.push.util.t;
import java.util.HashMap;

/* loaded from: classes43.dex */
public final class a {
    public Context a;
    public HashMap<String, String> b = new HashMap<>();

    /* renamed from: com_vivo_push_c_a_-1495413543_android_content_ContentResolver_acquireUnstableContentProviderClient, reason: not valid java name */
    public static ContentProviderClient m1110x9d7afa60(ContentResolver contentResolver, Uri uri) {
        if (HeliosOptimize.shouldSkip(240008, contentResolver)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        Object[] objArr = {uri};
        if (HeliosOptimize.shouldSkip(240008, contentResolver, objArr)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;)Landroid/content/ContentProviderClient;");
        extraInfo.setHashTokenValue(-1495413543);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240008, "android/content/ContentResolver", "acquireUnstableContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
        return resultPreInvoke.isIntercept() ? (ContentProviderClient) resultPreInvoke.getReturnValue() : contentResolver.acquireUnstableContentProviderClient(uri);
    }

    /* renamed from: com_vivo_push_c_a_-1495413543_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m1111xea5729da(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1495413543);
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

    public static ContentProviderClient com_vivo_push_c_a_32766724_android_content_ContentResolver_acquireUnstableContentProviderClient(ContentResolver contentResolver, Uri uri) {
        if (HeliosOptimize.shouldSkip(240008, contentResolver)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        Object[] objArr = {uri};
        if (HeliosOptimize.shouldSkip(240008, contentResolver, objArr)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;)Landroid/content/ContentProviderClient;");
        extraInfo.setHashTokenValue(32766724);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240008, "android/content/ContentResolver", "acquireUnstableContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
        return resultPreInvoke.isIntercept() ? (ContentProviderClient) resultPreInvoke.getReturnValue() : contentResolver.acquireUnstableContentProviderClient(uri);
    }

    public static int com_vivo_push_c_a_32766724_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(32766724);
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

    public final int a() {
        int iB = b(1);
        t.d("CoreConfigManager", "isSupportNewControlStrategies : ".concat(String.valueOf(iB)));
        return iB;
    }

    public final int b() {
        int iB = b(4);
        t.d("CoreConfigManager", "isSupportSyncProfileInfo : ".concat(String.valueOf(iB)));
        return iB;
    }

    public final boolean c() {
        int iB = b(8);
        t.d("CoreConfigManager", "isSupportdeleteRegid : ".concat(String.valueOf(iB)));
        if (iB == 0) {
            return true;
        }
        return false;
    }

    public final boolean d() {
        int iB = b(16);
        t.d("CoreConfigManager", "isSupportQueryCurrentAppState : ".concat(String.valueOf(iB)));
        if (iB == 0) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        int iB = b(32);
        t.d("CoreConfigManager", "isSupportCreateNotifyChannel : ".concat(String.valueOf(iB)));
        if (iB == 0) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        int iB = b(128);
        t.d("CoreConfigManager", "isSupportAliasSubscribeCheck : ".concat(String.valueOf(iB)));
        if (iB == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:72|10|(8:12|(4:14|75|16|(0))|85|(4:30|(3:81|32|84)(1:83)|82|28)|78|33|(2:37|38)|41)(1:15)|18|(2:20|(1:89)(3:73|23|90))|85|(1:28)|78|33|(3:35|37|38)|41) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0092, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0093, code lost:
    
        com.vivo.push.util.t.a("CoreConfigManager", "close err ", r0);
     */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00bc: IF  (r8 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:86:? (LINE:393404), block:B:60:0x00bc */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065 A[Catch: Exception -> 0x0097, all -> 0x00b6, TryCatch #1 {all -> 0x00b6, blocks: (B:16:0x002f, B:28:0x005f, B:30:0x0065, B:32:0x007f, B:46:0x009b, B:18:0x0038, B:20:0x004b), top: B:72:0x001a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int g() {
        /*
            r17 = this;
            java.lang.String r3 = "close err "
            java.lang.String r2 = "CoreConfigManager"
            r6 = r17
            android.content.Context r0 = r6.a
            if (r0 != 0) goto Ld
            r0 = 8002(0x1f42, float:1.1213E-41)
            return r0
        Ld:
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r6.b
            int r0 = r0.size()
            r7 = 0
            if (r0 <= 0) goto L17
            return r7
        L17:
            r10 = 0
            r4 = 24
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            if (r1 < r4) goto L2d
            android.content.Context r0 = r6.a     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            android.content.ContentResolver r0 = r0.getContentResolver()     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            android.net.Uri r9 = com.vivo.push.x.a     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            android.content.ContentProviderClient r8 = com_vivo_push_c_a_32766724_android_content_ContentResolver_acquireUnstableContentProviderClient(r0, r9)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            if (r8 == 0) goto L38
            goto L2f
        L2d:
            r8 = r10
            goto L38
        L2f:
            r11 = r10
            r12 = r10
            r13 = r10
            android.database.Cursor r10 = r8.query(r9, r10, r11, r12, r13)     // Catch: java.lang.Exception -> L97 java.lang.Throwable -> Lb6
            if (r10 != 0) goto L5f
        L38:
            android.content.Context r0 = r6.a     // Catch: java.lang.Exception -> L97 java.lang.Throwable -> Lb6
            android.content.ContentResolver r11 = r0.getContentResolver()     // Catch: java.lang.Exception -> L97 java.lang.Throwable -> Lb6
            android.net.Uri r12 = com.vivo.push.x.a     // Catch: java.lang.Exception -> L97 java.lang.Throwable -> Lb6
            r13 = 0
            r14 = r13
            r15 = r13
            r16 = r13
            android.database.Cursor r10 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Exception -> L97 java.lang.Throwable -> Lb6
            if (r10 != 0) goto L5f
            java.lang.String r0 = "cursor is null"
            com.vivo.push.util.t.a(r2, r0)     // Catch: java.lang.Exception -> L97 java.lang.Throwable -> Lb6
            if (r8 == 0) goto L5c
            if (r1 < r4) goto L5c
            r8.close()     // Catch: java.lang.Exception -> L58
            goto L5c
        L58:
            r0 = move-exception
            com.vivo.push.util.t.a(r2, r3, r0)
        L5c:
            r0 = 8008(0x1f48, float:1.1222E-41)
            return r0
        L5f:
            boolean r0 = r10.moveToNext()     // Catch: java.lang.Exception -> L97 java.lang.Throwable -> Lb6
            if (r0 == 0) goto L85
            java.lang.String r0 = "name"
            int r0 = com_vivo_push_c_a_32766724_android_database_Cursor_getColumnIndex(r10, r0)     // Catch: java.lang.Exception -> L97 java.lang.Throwable -> Lb6
            java.lang.String r5 = r10.getString(r0)     // Catch: java.lang.Exception -> L97 java.lang.Throwable -> Lb6
            java.lang.String r0 = "value"
            int r0 = com_vivo_push_c_a_32766724_android_database_Cursor_getColumnIndex(r10, r0)     // Catch: java.lang.Exception -> L97 java.lang.Throwable -> Lb6
            java.lang.String r1 = r10.getString(r0)     // Catch: java.lang.Exception -> L97 java.lang.Throwable -> Lb6
            boolean r0 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Exception -> L97 java.lang.Throwable -> Lb6
            if (r0 != 0) goto L5f
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r6.b     // Catch: java.lang.Exception -> L97 java.lang.Throwable -> Lb6
            r0.put(r5, r1)     // Catch: java.lang.Exception -> L97 java.lang.Throwable -> Lb6
            goto L5f
        L85:
            r10.close()     // Catch: java.lang.Exception -> L92
            if (r8 == 0) goto L96
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L92
            if (r0 < r4) goto L96
            r8.close()     // Catch: java.lang.Exception -> L92
            return r7
        L92:
            r0 = move-exception
            com.vivo.push.util.t.a(r2, r3, r0)
        L96:
            return r7
        L97:
            r1 = move-exception
            goto L9b
        L99:
            r1 = move-exception
            r8 = r10
        L9b:
            java.lang.String r0 = "provider exception"
            com.vivo.push.util.t.a(r2, r0, r1)     // Catch: java.lang.Throwable -> Lb6
            if (r10 == 0) goto La5
            r10.close()     // Catch: java.lang.Exception -> Laf
        La5:
            if (r8 == 0) goto Lb3
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> Laf
            if (r0 < r4) goto Lb3
            r8.close()     // Catch: java.lang.Exception -> Laf
            goto Lb3
        Laf:
            r0 = move-exception
            com.vivo.push.util.t.a(r2, r3, r0)
        Lb3:
            r0 = 8005(0x1f45, float:1.1217E-41)
            return r0
        Lb6:
            r1 = move-exception
            if (r10 == 0) goto Lbc
            r10.close()     // Catch: java.lang.Exception -> Lc6
        Lbc:
            if (r8 == 0) goto Lcc
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> Lc6
            if (r0 < r4) goto Lcc
            r8.close()     // Catch: java.lang.Exception -> Lc6
            throw r1
        Lc6:
            r0 = move-exception
            com.vivo.push.util.t.a(r2, r3, r0)
            throw r1
        Lcb:
            r1 = move-exception
        Lcc:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.c.a.g():int");
    }

    public a(Context context) {
        this.a = context;
    }

    private int b(int i) {
        int iG = g();
        if (iG != 0) {
            return iG;
        }
        HashMap<String, String> map = this.b;
        if (map != null && map.size() != 0) {
            String str = this.b.get("pushSupport");
            if (!TextUtils.isEmpty(str)) {
                try {
                    if ((i & Integer.parseInt(str)) > 0) {
                        return 0;
                    }
                    return 1;
                } catch (Exception unused) {
                    return 8007;
                }
            }
            return 2;
        }
        return 8006;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        if (r12 != 4096) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(int r12) {
        /*
            r11 = this;
            int r0 = r11.b(r12)
            r10 = 1
            if (r0 != 0) goto L8
            return r10
        L8:
            r9 = 2048(0x800, float:2.87E-42)
            r8 = 1024(0x400, float:1.435E-42)
            r7 = 4096(0x1000, float:5.74E-42)
            r6 = 512(0x200, float:7.175E-43)
            r2 = 256(0x100, float:3.59E-43)
            r5 = 0
            if (r12 == r2) goto L1d
            if (r12 == r6) goto L1d
            if (r12 == r7) goto L1d
            if (r12 == r8) goto L1d
            if (r12 != r9) goto L3b
        L1d:
            android.content.Context r0 = r11.a
            java.lang.String r1 = com.vivo.push.util.z.a(r0)
            java.lang.String r0 = "com.vivo.pushservice"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L3b
            android.content.Context r0 = r11.a
            long r3 = com.vivo.push.util.ag.a(r0)
            if (r12 == r2) goto L3c
            if (r12 == r6) goto L53
            if (r12 == r8) goto L4b
            if (r12 == r9) goto L43
            if (r12 == r7) goto L53
        L3b:
            return r5
        L3c:
            r1 = 3700(0xe74, double:1.828E-320)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L3b
            return r10
        L43:
            r1 = 4400(0x1130, double:2.174E-320)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L4a
            return r10
        L4a:
            return r5
        L4b:
            r1 = 4200(0x1068, double:2.075E-320)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L52
            return r10
        L52:
            return r5
        L53:
            r1 = 4100(0x1004, double:2.0257E-320)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L5a
            return r10
        L5a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.c.a.a(int):boolean");
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x009d: MOVE (r9 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:33947805), block:B:52:0x009d */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008a A[Catch: Exception -> 0x0097, TRY_ENTER, TryCatch #5 {Exception -> 0x0097, blocks: (B:31:0x0073, B:34:0x007a, B:42:0x008a, B:44:0x008f, B:46:0x0093), top: B:70:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r14, java.lang.String r15) throws java.lang.Throwable {
        /*
            java.lang.String r3 = "queryFromCoreSdk close error"
            r4 = 24
            java.lang.String r2 = "CoreConfigManager"
            r9 = 0
            if (r14 != 0) goto Lf
            java.lang.String r0 = "queryFromCoreSdk context is null"
            com.vivo.push.util.t.a(r2, r0)     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L9f
            return r9
        Lf:
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L9f
            r6 = 0
            r0 = 1
            if (r1 < r4) goto L39
            android.content.ContentResolver r5 = r14.getContentResolver()     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L9f
            android.net.Uri r8 = com.vivo.push.x.f     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L9f
            android.content.ContentProviderClient r7 = m1110x9d7afa60(r5, r8)     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L9f
            if (r7 == 0) goto L37
            java.lang.String r5 = "queryFromCoreSdk client is null"
            com.vivo.push.util.t.a(r2, r5)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            java.lang.String r10 = "queryParameter = ?  "
            java.lang.String[] r11 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            r11[r6] = r15     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            r12 = r9
            android.database.Cursor r5 = r7.query(r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            goto L3b
        L32:
            r1 = move-exception
            goto La1
        L34:
            r1 = move-exception
            r5 = r9
            goto L83
        L37:
            r5 = r9
            goto L3b
        L39:
            r7 = r9
            r5 = r9
        L3b:
            if (r5 != 0) goto L4f
            android.content.ContentResolver r10 = r14.getContentResolver()     // Catch: java.lang.Exception -> L7e java.lang.Throwable -> L9c
            android.net.Uri r11 = com.vivo.push.x.f     // Catch: java.lang.Exception -> L7e java.lang.Throwable -> L9c
            java.lang.String r13 = "queryParameter = ?  "
            java.lang.String[] r14 = new java.lang.String[r0]     // Catch: java.lang.Exception -> L7e java.lang.Throwable -> L9c
            r14[r6] = r15     // Catch: java.lang.Exception -> L7e java.lang.Throwable -> L9c
            r12 = r9
            r15 = r9
            android.database.Cursor r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r10, r11, r12, r13, r14, r15)     // Catch: java.lang.Exception -> L7e java.lang.Throwable -> L9c
        L4f:
            if (r5 != 0) goto L63
            java.lang.String r0 = "queryFromCoreSdk cursor is null"
            com.vivo.push.util.t.a(r2, r0)     // Catch: java.lang.Exception -> L7e java.lang.Throwable -> L9c
            if (r7 == 0) goto L62
            if (r1 < r4) goto L62
            r7.close()     // Catch: java.lang.Exception -> L5e
            return r9
        L5e:
            r0 = move-exception
            com.vivo.push.util.t.a(r2, r3, r0)
        L62:
            return r9
        L63:
            boolean r0 = r5.moveToFirst()     // Catch: java.lang.Exception -> L7e java.lang.Throwable -> L9c
            if (r0 == 0) goto L73
            java.lang.String r0 = "queryAppState"
            int r0 = m1111xea5729da(r5, r0)     // Catch: java.lang.Exception -> L7e java.lang.Throwable -> L9c
            java.lang.String r9 = r5.getString(r0)     // Catch: java.lang.Exception -> L7e java.lang.Throwable -> L9c
        L73:
            r5.close()     // Catch: java.lang.Exception -> L97
            if (r7 == 0) goto L9b
            if (r1 < r4) goto L9b
            r7.close()     // Catch: java.lang.Exception -> L97
            return r9
        L7e:
            r1 = move-exception
            goto L83
        L80:
            r1 = move-exception
            r7 = r9
            r5 = r9
        L83:
            java.lang.String r0 = "queryFromCoreSdk error "
            com.vivo.push.util.t.a(r2, r0, r1)     // Catch: java.lang.Throwable -> L9c
            if (r5 == 0) goto L8d
            r5.close()     // Catch: java.lang.Exception -> L97
        L8d:
            if (r7 == 0) goto L9b
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L97
            if (r0 < r4) goto L9b
            r7.close()     // Catch: java.lang.Exception -> L97
            return r9
        L97:
            r0 = move-exception
            com.vivo.push.util.t.a(r2, r3, r0)
        L9b:
            return r9
        L9c:
            r1 = move-exception
            r9 = r5
            goto La1
        L9f:
            r1 = move-exception
            r7 = r9
        La1:
            if (r9 == 0) goto La6
            r9.close()     // Catch: java.lang.Exception -> Lb0
        La6:
            if (r7 == 0) goto Lb4
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> Lb0
            if (r0 < r4) goto Lb4
            r7.close()     // Catch: java.lang.Exception -> Lb0
            throw r1
        Lb0:
            r0 = move-exception
            com.vivo.push.util.t.a(r2, r3, r0)
        Lb4:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.c.a.a(android.content.Context, java.lang.String):java.lang.String");
    }
}
