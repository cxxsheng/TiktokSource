package com.bytedance.ttnet.clientkey;

import X.C1281140jKn;
import X.C1281150jKo;
import X.C1882050yy0;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.IOException;
import java.net.CookieHandler;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class ClientKeyManager {
    public static volatile ClientKeyManager LJII = null;
    public static Keva LJIIIIZZ = null;
    public static volatile boolean LJIIIZ = false;
    public static boolean LJIIJ = true;
    public static Map<String, String> LJIIJJI;
    public final List<String> LIZ = new CopyOnWriteArrayList();
    public final List<String> LIZIZ = new CopyOnWriteArrayList();
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public boolean LJI = true;

    public static ClientKeyManager LJI() {
        if (LJII == null) {
            synchronized (ClientKeyManager.class) {
                if (LJII == null) {
                    LJII = new ClientKeyManager();
                }
            }
        }
        return LJII;
    }

    public static Map<String, String> getClientKeyHeaders() {
        if (LJIIIIZZ != null && LJIIIZ) {
            if (LJIIJ) {
                return LJIIJJI;
            }
            return LJFF(LJIIIIZZ.getString("client_key", ""), LJIIIIZZ.getString("kms_version", ""));
        }
        return null;
    }

    public final void LIZ(Object obj) {
        JSONObject jSONObjectOptJSONObject;
        if (LJIIIIZZ != null && C1281140jKn.LIZ(obj)) {
            try {
                JSONObject jSONObjectLIZ = null;
                if (obj instanceof String) {
                    jSONObjectLIZ = new JSONObject((String) obj);
                } else if (obj instanceof JSONObject) {
                    jSONObjectLIZ = (JSONObject) obj;
                } else if (obj instanceof C1281150jKo) {
                    jSONObjectLIZ = ((C1281150jKo) obj).LIZ();
                }
                if (jSONObjectLIZ != null && (jSONObjectOptJSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObjectLIZ, "data").optJSONObject("client_key_config")) != null) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                    Logger.debug();
                    LJIIIIZZ.storeString("client_key_config", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    LIZIZ(jSONObjectOptJSONObject);
                    return;
                }
                Logger.debug();
                LJIIIZ = false;
                LJIIIIZZ.clear();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ttn.clientkey.ClientKeyManager", "OnNetConfigChanged", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final void LIZIZ(JSONObject jSONObject) {
        boolean z;
        boolean z2 = true;
        if (jSONObject.optInt("client_key_sign_enabled", 0) > 0) {
            z = true;
        } else {
            z = false;
        }
        LJIIIZ = z;
        if (!LJIIIZ) {
            Logger.debug();
            LJIIIIZZ.clear();
            return;
        }
        if (jSONObject.optInt("rewrite_session_enabled", 1) <= 0) {
            z2 = false;
        }
        this.LJI = z2;
        ((CopyOnWriteArrayList) this.LIZ).clear();
        String strOptString = jSONObject.optString("update_host_list", null);
        if (!TextUtils.isEmpty(strOptString)) {
            JSONArray jSONArray = new JSONArray(strOptString);
            for (int i = 0; i < jSONArray.length(); i++) {
                String string = JSONArrayProtectorUtils.getString(jSONArray, i);
                if (!TextUtils.isEmpty(string)) {
                    ((CopyOnWriteArrayList) this.LIZ).add(string);
                }
            }
        }
        ((CopyOnWriteArrayList) this.LIZIZ).clear();
        String strOptString2 = jSONObject.optString("update_path_list", null);
        if (!TextUtils.isEmpty(strOptString2)) {
            JSONArray jSONArray2 = new JSONArray(strOptString2);
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                String string2 = JSONArrayProtectorUtils.getString(jSONArray2, i2);
                if (!TextUtils.isEmpty(string2)) {
                    ((CopyOnWriteArrayList) this.LIZIZ).add(string2);
                }
            }
        }
    }

    public static Map<String, String> LJFF(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            HashMap map = new HashMap();
            map.put("x-bd-client-key", str);
            map.put("x-bd-kmsv", str2);
            return map;
        }
        return null;
    }

    public static String LJ(Response response, String str) {
        Header firstHeader = response.getFirstHeader(str);
        if (firstHeader == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(firstHeader.toString());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("; ");
        return StringBuilderCache.release(sb2);
    }

    public final void LIZJ(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append("");
            jSONObject.put("report_time", StringBuilderCache.release(sb));
            jSONObject.put("cookie_line", str);
            jSONObject.put("session_id", str2);
            jSONObject.put("url", this.LJ);
            C1882050yy0.LIZ(UserPublishActiveness.INVALID_VALUE, "cookie_mismatch", null, jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.clientkey.ClientKeyManager", "SendCookieMismatchLog", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:38|(2:46|(7:48|67|50|63|51|56|57)(1:49))(2:41|(1:43))|45|67|50|63|51|56|57) */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00dd, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x010d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x010e, code lost:
    
        r3 = r7;
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0111, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0112, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.ttn.clientkey.ClientKeyManager", "UpdateClientKeyAndSessionInfoInner", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.retrofit2.client.Request r24, com.bytedance.retrofit2.client.Response r25) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ttnet.clientkey.ClientKeyManager.LIZLLL(com.bytedance.retrofit2.client.Request, com.bytedance.retrofit2.client.Response):void");
    }

    public final void LJII(String str, CookieHandler cookieHandler, URI uri) throws IOException {
        if (!this.LJI) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        linkedHashMap.put("Set-Cookie", arrayList);
        cookieHandler.put(uri, linkedHashMap);
        Logger.debug();
    }

    public static void LJIIIIZZ(int i, String str, String str2, String str3, String str4, String str5, String str6, Response response, String str7) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("origin_sid", str);
        jSONObject.put("sid", str2);
        jSONObject.put("origin_key", str3);
        jSONObject.put("key", str4);
        jSONObject.put("origin_kms", str5);
        jSONObject.put("kms", str6);
        if (response != null) {
            String strLJ = LJ(response, "x-tt-token");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJ);
            sb.append(LJ(response, "x-tt-logid"));
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(LJ(response, "x-bd-lanusk"));
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease2);
            sb3.append(LJ(response, "x-bd-lanusv"));
            String strRelease3 = StringBuilderCache.release(sb3);
            if (!TextUtils.isEmpty(strRelease3)) {
                jSONObject.put("headers", strRelease3);
            }
        }
        C1882050yy0.LIZ(i, "client_key", str7, jSONObject);
    }
}
