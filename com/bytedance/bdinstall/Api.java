package com.bytedance.bdinstall;

import X.C0HNE;
import X.C0HNG;
import X.C0I9Q;
import X.InterfaceC444250HNk;
import X.InterfaceC444260HNl;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class Api {
    public static final String[] LIZ = {"aid", Constants.EXTRA_KEY_APP_VERSION, "tt_data", "device_id", "bd_did"};

    /* JADX WARN: Multi-variable type inference failed */
    public static HashMap<String, String> LIZJ(final boolean z) {
        HashMap<String, String> map = new HashMap<>();
        try {
            Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.bdinstall.Api.1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }

                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public boolean markAsNewUser() {
                    return !z;
                }
            });
            if (pairBuildBDNetworkTag != null) {
                map.put(pairBuildBDNetworkTag.first, pairBuildBDNetworkTag.second);
                return map;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdinstall.Api", "buhea", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return map;
    }

    public static void LIZIZ(StringBuilder sb, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (sb.toString().indexOf(63) < 0) {
                sb.append("?");
            } else {
                sb.append("&");
            }
            sb.append(str);
            sb.append("=");
            sb.append(Uri.encode(str2));
        }
    }

    public static String LIZLLL(String str, boolean z, InterfaceC444250HNk interfaceC444250HNk) {
        if (!TextUtils.isEmpty(str)) {
            Uri uri = Uri.parse(str);
            String query = uri.getQuery();
            ArrayList arrayList = new ArrayList();
            for (String str2 : LIZ) {
                String queryParameter = uri.getQueryParameter(str2);
                if (!TextUtils.isEmpty(queryParameter)) {
                    arrayList.add(new Pair(str2, queryParameter));
                }
            }
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.clearQuery();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                builderBuildUpon.appendQueryParameter((String) pair.first, (String) pair.second);
            }
            builderBuildUpon.appendQueryParameter("tt_info", new String(Base64.encode(LJFF(query, z, interfaceC444250HNk), 8)));
            return builderBuildUpon.build().toString();
        }
        return str;
    }

    public static byte[] LJFF(String str, boolean z, InterfaceC444250HNk interfaceC444250HNk) throws IOException {
        byte[] byteArray;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream = null;
        try {
            try {
                if (z) {
                    GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        gZIPOutputStream2.write(str.getBytes("UTF-8"));
                        gZIPOutputStream = gZIPOutputStream2;
                    } catch (Throwable th) {
                        th = th;
                        gZIPOutputStream = gZIPOutputStream2;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.bdinstall.Api", "transformStrToByte", "java/lang/Throwable", ProfileManager.VERSION);
                            C0I9Q.LJ(th);
                            if (gZIPOutputStream != null) {
                                gZIPOutputStream.close();
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                            return !z ? byteArray : byteArray;
                        } catch (Throwable th2) {
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                    throw th2;
                                } catch (IOException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.bdinstall.Api", "transformStrToByte", "java/io/IOException", ProfileManager.VERSION);
                                    C0I9Q.LJ(e);
                                    throw th2;
                                }
                            }
                            throw th2;
                        }
                    }
                } else {
                    byteArrayOutputStream.write(str.getBytes("UTF-8"));
                }
            } catch (Throwable th3) {
                th = th3;
            }
            if (gZIPOutputStream != null) {
                gZIPOutputStream.close();
            }
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bdinstall.Api", "transformStrToByte", "java/io/IOException", ProfileManager.VERSION);
            C0I9Q.LJ(e2);
        }
        byteArray = byteArrayOutputStream.toByteArray();
        if (!z && interfaceC444250HNk != null) {
            return interfaceC444250HNk.encrypt(byteArray, byteArray.length);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|2|31|(10:4|37|5|(1:26)|35|15|33|16|22|(1:24)(1:40))(9:8|28|9|35|15|33|16|22|(0)(0))|30|13|(0)|35|15|33|16|22|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x008b, code lost:
    
        r2 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008c, code lost:
    
        r4 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x008e, code lost:
    
        r2 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008f, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.b.bdinstall.Api", "active", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("active parse json error ");
        r1.append(r8);
        r1.append(", ");
        X.C0I9Q.LIZJ(com.bytedance.memoryx.StringBuilderCache.release(r1), r2);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b0, code lost:
    
        if (r4 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
    
        return false;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c5 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(X.InterfaceC444260HNl r8, X.C0HNG r9, java.lang.String r10, boolean r11, X.InterfaceC444250HNk r12, boolean r13) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r10)
            java.util.HashMap r1 = LIZJ(r13)
            java.lang.String r7 = "1"
            java.lang.String r6 = "active"
            java.lang.String r5 = "c.b.bdinstall.Api"
            r4 = 0
            if (r9 == 0) goto L35
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L5c
            java.lang.String r0 = LIZLLL(r0, r11, r12)     // Catch: java.lang.Exception -> L5c
            X.0HNE r8 = r9.get(r0, r1)     // Catch: java.lang.Exception -> L5c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L33
            java.lang.String r0 = "ticket network client is ready. response is "
            r1.append(r0)     // Catch: java.lang.Exception -> L33
            r1.append(r8)     // Catch: java.lang.Exception -> L33
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L33
            X.C0I9Q.LIZ(r0)     // Catch: java.lang.Exception -> L33
            goto L6d
        L33:
            r1 = move-exception
            goto L60
        L35:
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L5c
            java.lang.String r0 = LIZLLL(r0, r11, r12)     // Catch: java.lang.Exception -> L5c
            java.lang.String r1 = r8.get(r0, r1)     // Catch: java.lang.Exception -> L5c
            X.0HNE r8 = new X.0HNE     // Catch: java.lang.Exception -> L5c
            r0 = 200(0xc8, float:2.8E-43)
            r8.<init>(r0, r10, r1, r4)     // Catch: java.lang.Exception -> L5c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L5f
            java.lang.String r0 = "network client is ready. response is "
            r1.append(r0)     // Catch: java.lang.Exception -> L5f
            r1.append(r8)     // Catch: java.lang.Exception -> L5f
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L5f
            X.C0I9Q.LIZ(r0)     // Catch: java.lang.Exception -> L5f
            goto L6f
        L5c:
            r1 = move-exception
            r8 = r4
            goto L60
        L5f:
            r1 = move-exception
        L60:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r7)
            java.lang.String r0 = "active http error = "
            X.C0I9Q.LIZJ(r0, r1)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L6d:
            if (r8 == 0) goto Lc5
        L6f:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: org.json.JSONException -> L8e
            java.lang.String r0 = r8.LIZLLL     // Catch: org.json.JSONException -> L8e
            r3.<init>(r0)     // Catch: org.json.JSONException -> L8e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: org.json.JSONException -> L8b
            java.lang.String r0 = "active response body "
            r1.append(r0)     // Catch: org.json.JSONException -> L8b
            r1.append(r3)     // Catch: org.json.JSONException -> L8b
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: org.json.JSONException -> L8b
            X.C0I9Q.LIZ(r0)     // Catch: org.json.JSONException -> L8b
            r4 = r3
            goto Lb2
        L8b:
            r2 = move-exception
            r4 = r3
            goto L8f
        L8e:
            r2 = move-exception
        L8f:
            java.lang.String r0 = "org/json/JSONException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r6, r0, r7)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "active parse json error "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", "
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0I9Q.LIZJ(r0, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)
            if (r4 == 0) goto Lc5
        Lb2:
            java.lang.String r1 = "message"
            java.lang.String r0 = ""
            java.lang.String r1 = r4.optString(r1, r0)
            java.lang.String r0 = "success"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lc5
            r0 = 1
            return r0
        Lc5:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdinstall.Api.LIZ(X.0HNl, X.0HNG, java.lang.String, boolean, X.0HNk, boolean):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C0HNE LJ(InterfaceC444260HNl interfaceC444260HNl, C0HNG c0hng, String str, JSONObject jSONObject, boolean z, InterfaceC444250HNk interfaceC444250HNk, boolean z2, List<Pair<String, String>> list) {
        HashMap<String, String> mapLIZJ = LIZJ(z2);
        if (z) {
            mapLIZJ.put("Content-Type", "application/octet-stream;tt-data=a");
        } else {
            mapLIZJ.put("Content-Type", "application/json; charset=utf-8");
        }
        if (list != null && list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                Pair<String, String> pair = list.get(i);
                mapLIZJ.put(pair.first, pair.second);
            }
        }
        C0HNE c0hne = null;
        try {
            byte[] bArrLJFF = LJFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), z, interfaceC444250HNk);
            if (bArrLJFF != null && z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("&tt_data=a");
                str = StringBuilderCache.release(sb);
            }
            if (c0hng != null) {
                C0HNE c0hnePost = c0hng.post(str, mapLIZJ, bArrLJFF);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ticket network client is ready. response is ");
                sb2.append(c0hnePost);
                C0I9Q.LIZ(StringBuilderCache.release(sb2));
                return c0hnePost;
            }
            C0HNE c0hne2 = new C0HNE(CameraPositionSearchWaitTime.DEFAULT, str, interfaceC444260HNl.post(str, mapLIZJ, bArrLJFF), null);
            try {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("network client is ready. response is ");
                sb3.append(c0hne2);
                C0I9Q.LIZ(StringBuilderCache.release(sb3));
                return c0hne2;
            } catch (Exception e) {
                e = e;
                c0hne = c0hne2;
                CatcherTrace.reportThrowable(e, "c.b.bdinstall.Api", "reg", "java/lang/Exception", ProfileManager.VERSION);
                C0I9Q.LIZJ("Register#doRegister http error = ", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return c0hne;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJI(InterfaceC444260HNl interfaceC444260HNl, C0HNG c0hng, String str, JSONObject jSONObject, boolean z, InterfaceC444250HNk interfaceC444250HNk, boolean z2, List<Pair<String, String>> list) {
        C0HNE c0hne;
        HashMap<String, String> mapLIZJ = LIZJ(z2);
        if (z) {
            mapLIZJ.put("Content-Type", "application/octet-stream;tt-data=a");
        } else {
            mapLIZJ.put("Content-Type", "application/json; charset=utf-8");
        }
        if (list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                mapLIZJ.put(list.get(i).first, list.get(i).second);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TicketGuard# [before verify] add headers ");
        sb.append(mapLIZJ);
        C0I9Q.LIZ(StringBuilderCache.release(sb));
        try {
            byte[] bArrLJFF = LJFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), z, interfaceC444250HNk);
            if (bArrLJFF != null && z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append("&tt_data=a");
                str = StringBuilderCache.release(sb2);
            }
            if (c0hng != null) {
                c0hne = c0hng.post(str, mapLIZJ, bArrLJFF);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ticket network client is ready. response is ");
                sb3.append(c0hne);
                C0I9Q.LIZ(StringBuilderCache.release(sb3));
                if (c0hne == null) {
                    return false;
                }
            } else {
                c0hne = new C0HNE(CameraPositionSearchWaitTime.DEFAULT, str, interfaceC444260HNl.post(str, mapLIZJ, bArrLJFF), null);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" network client is ready. response is ");
                sb4.append(c0hne);
                C0I9Q.LIZ(StringBuilderCache.release(sb4));
            }
            if (!"success".equals(new JSONObject(c0hne.LIZLLL).optString("message", ""))) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.Api", MicroConstants.Key.VERSION, "java/lang/Exception", ProfileManager.VERSION);
            C0I9Q.LIZJ("TicketGuard# doVerify http error = ", e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }
}
