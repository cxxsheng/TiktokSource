package com.bytedance.frameworks.baselib.network.http.storeregion;

import X.C1A4V;
import X.C1A4W;
import X.C1A5E;
import X.C20343214c7;
import X.C2177831A5a;
import X.C935030aKY;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class StoreRegionManager {
    public static volatile StoreRegionManager LJIILIIL;
    public static boolean LJIILJJIL;
    public boolean LJII;
    public Context LJIIJ;
    public boolean LJIIJJI;
    public C1A4W LJIIL;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public final List<String> LJIIIIZZ = new ArrayList();
    public final List<String> LJIIIZ = new ArrayList();

    public String getStoreRegion() {
        return this.LIZ;
    }

    public static StoreRegionManager inst() {
        if (LJIILIIL == null) {
            synchronized (StoreRegionManager.class) {
                if (LJIILIIL == null) {
                    LJIILIIL = new StoreRegionManager();
                }
            }
        }
        return LJIILIIL;
    }

    public final void LJII() {
        if (!this.LJII) {
            this.LJII = true;
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(this.LJIIJ, "ttnet_store_region", 0).edit();
            editorEdit.putBoolean("received_region_config", true);
            editorEdit.apply();
        }
    }

    public final JSONObject LJFF() throws JSONException {
        if (!this.LJIIJJI) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("region", this.LIZ);
            jSONObject.put("source", this.LIZIZ);
            jSONObject.put("local_region", this.LJ);
            jSONObject.put("update_region", this.LJFF);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.storeregion.StoreRegionManager", "getStoreIdcInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public final void LJI() {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(this.LJIIJ, "ttnet_store_region", 0);
        this.LIZ = sharedPreferences.getString("store_region", "");
        this.LIZIZ = sharedPreferences.getString("store_region_src", "");
        this.LIZJ = sharedPreferences.getString("region_legacy_user", "");
        this.LIZLLL = sharedPreferences.getString("store_sec_uid", "");
        this.LJFF = sharedPreferences.getString("update_region_info", "");
        this.LJII = sharedPreferences.getBoolean("received_region_config", false);
        if (TextUtils.isEmpty(this.LIZ) && !TextUtils.isEmpty(this.LJ)) {
            this.LIZ = this.LJ;
            this.LIZIZ = "local";
        }
        C1A4W c1a4w = this.LJIIL;
        String str = this.LIZ;
        String str2 = this.LIZIZ;
        String str3 = this.LIZJ;
        String str4 = this.LIZLLL;
        c1a4w.getClass();
        if (C20343214c7.LIZ == null) {
            synchronized (C20343214c7.class) {
                if (C20343214c7.LIZ == null) {
                    C20343214c7.LIZ = new C20343214c7();
                }
            }
        }
        C20343214c7.LIZ.LIZ("", str, str2, str3, str4, "");
        Logger.debug();
    }

    public static String LIZLLL(String str) {
        String[] strArrSplit;
        String[] strArrSplit2;
        if (TextUtils.isEmpty(str) || (strArrSplit = str.split(";")) == null || strArrSplit.length <= 0 || (strArrSplit2 = strArrSplit[0].trim().split("=")) == null || strArrSplit2.length != 2) {
            return "";
        }
        return strArrSplit2[1];
    }

    public final boolean LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator it = ((ArrayList) this.LJIIIIZZ).iterator();
        while (it.hasNext()) {
            if (UrlUtils.matchPattern(str, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static C2177831A5a LIZJ(List list) {
        String str;
        String str2;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (LJIILJJIL) {
            str = "store-region=";
            str2 = "store-region-src=";
        } else {
            str = "store-country-code=";
            str2 = "store-country-code-src=";
        }
        Iterator it = list.iterator();
        String str3 = "";
        String str4 = "";
        String str5 = "";
        while (it.hasNext()) {
            String str6 = (String) it.next();
            if (str6.toLowerCase().startsWith(str)) {
                str3 = str6;
            } else if (str6.toLowerCase().startsWith(str2)) {
                str4 = str6;
            } else if (str6.toLowerCase().startsWith("region_legacy_user=")) {
                str5 = str6;
            }
        }
        if (TextUtils.isEmpty(str3)) {
            return null;
        }
        String strLIZLLL = LIZLLL(str3);
        if (strLIZLLL.isEmpty()) {
            return null;
        }
        return new C2177831A5a(strLIZLLL, LIZLLL(str4), LIZLLL(str5));
    }

    public final Request LIZ(Request request) {
        boolean z;
        String str;
        if (!this.LJIIJJI || TextUtils.isEmpty(request.getHost()) || request.isPureRequest()) {
            return null;
        }
        Iterator it = ((ArrayList) this.LJIIIZ).iterator();
        while (true) {
            if (it.hasNext()) {
                if (UrlUtils.matchPattern(request.getHost(), (String) it.next())) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        ArrayList arrayList = new ArrayList();
        if (!this.LJII && !TextUtils.isEmpty(this.LJI)) {
            arrayList.add(new Header("x-tt-app-init-region", this.LJI));
        } else if (!z) {
            return null;
        }
        if (request.getHeaders() != null) {
            arrayList.addAll(request.getHeaders());
        }
        Request.Builder builderNewBuilder = request.newBuilder();
        if (!TextUtils.isEmpty(request.getPath())) {
            if (!"/get_domains/v5/".equals(request.getPath())) {
                Iterator it2 = ((ArrayList) this.LJIIIIZZ).iterator();
                while (it2.hasNext()) {
                    if (UrlUtils.matchPattern(request.getPath(), (String) it2.next())) {
                        UrlBuilder urlBuilder = new UrlBuilder(request.getUrl());
                        urlBuilder.addParam("okhttp_version", "4.2.243.8-douyin");
                        urlBuilder.addParam("use_store_region_cookie", ProfileManager.VERSION);
                        builderNewBuilder.url(urlBuilder.build());
                    }
                }
            }
            builderNewBuilder.headers(arrayList);
            return builderNewBuilder.build();
        }
        if (!this.LIZ.isEmpty()) {
            str = this.LIZ;
        } else if (!this.LJ.isEmpty()) {
            str = this.LJ;
        } else {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList.add(new Header("x-tt-store-region", str));
        }
        if (!TextUtils.isEmpty(this.LIZIZ)) {
            arrayList.add(new Header("x-tt-store-region-src", this.LIZIZ));
        }
        builderNewBuilder.headers(arrayList);
        return builderNewBuilder.build();
    }

    public static String LJ(String str, Map map) {
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : map.keySet()) {
                if (str.equalsIgnoreCase(str2)) {
                    List list = (List) map.get(str2);
                    if (list != null && list.size() > 0) {
                        return (String) list.get(list.size() - 1);
                    }
                    return "";
                }
            }
            return "";
        }
        return "";
    }

    public final void LJIIIIZZ(HttpURLConnection httpURLConnection, byte[] bArr, C935030aKY c935030aKY) throws JSONException {
        String strRelease;
        if (httpURLConnection == null || !this.LJIIJJI || !LIZIZ(httpURLConnection.getURL().getPath())) {
            return;
        }
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        List<String> list = headerFields.get("Set-Cookie");
        if (list == null || list.isEmpty()) {
            list = headerFields.get("Set-Cookie".toLowerCase());
        }
        C2177831A5a c2177831A5aLIZJ = LIZJ(list);
        String strLJ = LJ("x-tt-with-tnc", headerFields);
        String path = "";
        if (TextUtils.isEmpty(strLJ) || !strLJ.equals(ProfileManager.VERSION)) {
            strRelease = "";
        } else {
            try {
                String string = JSONObjectProtectorUtils.getString(new JSONObject(new String(bArr)), "tnc_data");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("{\"data\": ");
                sb.append(string);
                sb.append("}");
                strRelease = StringBuilderCache.release(sb);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.storeregion.StoreRegionManager", "updateStoreRegionForCronet", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (c2177831A5aLIZJ == null) {
            if (TextUtils.isEmpty(strRelease)) {
                return;
            } else {
                c2177831A5aLIZJ = new C2177831A5a("", "", "");
            }
        }
        String strLJ2 = LJ("x-tt-store-sec-uid", headerFields);
        String strLJ3 = LJ("x-tt-logid", headerFields);
        String strLJ4 = LJ("x-tt-tnc-attr", headerFields);
        String strLJ5 = LJ("x-ss-etag", headerFields);
        String strLJ6 = LJ("x-tt-tnc-config", headerFields);
        JSONObject jSONObject = new JSONObject();
        try {
            path = httpURLConnection.getURL().getPath();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(httpURLConnection.getURL().getHost());
            sb2.append(path);
            jSONObject.put("url", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(c2177831A5aLIZJ.LIZ);
            sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb3.append(c2177831A5aLIZJ.LIZIZ);
            jSONObject.put("store_region", StringBuilderCache.release(sb3));
            jSONObject.put("region_legacy_user", c2177831A5aLIZJ.LIZJ);
            jSONObject.put("logId", strLJ3);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.ht.storeregion.StoreRegionManager", "updateStoreRegionForCronet", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        String str = c2177831A5aLIZJ.LIZ;
        String str2 = c2177831A5aLIZJ.LIZIZ;
        String str3 = c2177831A5aLIZJ.LIZJ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        try {
            C1A5E.LIZ();
            C1A5E.LIZJ.notifyStoreRegionUpdated(path, str, str2, str3, strLJ4, strLJ5, strLJ6, strRelease, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strLJ2, strLJ3);
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.fr.bas.n.ht.cro.im.BaseCronetSsCall", "lambda$onResponseBodyProcessed$0", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
    }

    public final void LJIIIZ(Response response, String str, byte[] bArr) throws JSONException {
        JSONObject jSONObject;
        boolean z;
        if (!this.LJIIJJI) {
            return;
        }
        try {
            URI uriSafeCreateUri = UrlUtils.safeCreateUri(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(uriSafeCreateUri.getHost());
            sb.append(uriSafeCreateUri.getPath());
            String strRelease = StringBuilderCache.release(sb);
            if (TextUtils.isEmpty(uriSafeCreateUri.getPath()) || !LIZIZ(uriSafeCreateUri.getPath())) {
                return;
            }
            C2177831A5a c2177831A5aLIZJ = LIZJ(response.headers("Set-Cookie"));
            String strHeader = response.header("x-ss-etag");
            String strHeader2 = response.header("x-tt-tnc-attr");
            String strHeader3 = response.header("x-tt-with-tnc");
            if (!TextUtils.isEmpty(strHeader3) && strHeader3.equals(ProfileManager.VERSION)) {
                try {
                    jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(new String(bArr)), "tnc_data");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.storeregion.StoreRegionManager", "updateStoreRegionForOkHttp", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                jSONObject = null;
            }
            if (c2177831A5aLIZJ == null) {
                if (jSONObject != null) {
                    ((C1A4V) this.LJIIL).LIZ(strHeader, strHeader2, false, jSONObject);
                    return;
                }
                return;
            }
            Logger.debug();
            boolean z2 = !this.LIZ.equals(c2177831A5aLIZJ.LIZ);
            String strHeader4 = response.header("x-tt-store-sec-uid");
            if (strHeader4 == null) {
                strHeader4 = "";
            }
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(this.LJIIJ, "ttnet_store_region", 0).edit();
            if (this.LIZ.equals(c2177831A5aLIZJ.LIZ) && this.LIZIZ.equals(c2177831A5aLIZJ.LIZIZ) && strHeader4.equals(this.LIZLLL)) {
                z = false;
            } else {
                String str2 = c2177831A5aLIZJ.LIZ;
                this.LIZ = str2;
                this.LIZIZ = c2177831A5aLIZJ.LIZIZ;
                this.LIZLLL = strHeader4;
                editorEdit.putString("store_region", str2);
                editorEdit.putString("store_region_src", this.LIZIZ);
                editorEdit.putString("store_sec_uid", this.LIZLLL);
                z = true;
            }
            if (!this.LIZJ.equals(c2177831A5aLIZJ.LIZJ)) {
                String str3 = c2177831A5aLIZJ.LIZJ;
                this.LIZJ = str3;
                editorEdit.putString("region_legacy_user", str3);
                z = true;
            }
            Logger.debug();
            boolean zLIZ = ((C1A4V) this.LJIIL).LIZ(strHeader, strHeader2, z2, jSONObject);
            if (z) {
                String strHeader5 = response.header("x-tt-logid");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(uriSafeCreateUri.getPath());
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb2.append(strHeader5);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb2.append(c2177831A5aLIZJ.LIZ);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb2.append(c2177831A5aLIZJ.LIZIZ);
                String strRelease2 = StringBuilderCache.release(sb2);
                this.LJFF = strRelease2;
                editorEdit.putString("update_region_info", strRelease2);
                editorEdit.apply();
                C1A4W c1a4w = this.LJIIL;
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("url", strRelease);
                    jSONObject3.put("logId", strHeader5);
                    jSONObject2.put("tnc", zLIZ);
                    jSONObject2.put("base", jSONObject3);
                    jSONObject2.put("report_time", System.currentTimeMillis());
                    jSONObject2.put("store_region", this.LIZ);
                    jSONObject2.put("source", this.LIZIZ);
                    jSONObject2.put("region_legacy_user", this.LIZJ);
                    jSONObject2.put("local", this.LJ);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.ht.storeregion.StoreRegionManager", "getStoreRegionChangeLog", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                ((C1A4V) c1a4w).LIZ.sendAppMonitorEvent(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), "store_idc");
                C1A4W c1a4w2 = this.LJIIL;
                String str4 = this.LIZ;
                String str5 = this.LIZIZ;
                String str6 = this.LIZJ;
                String str7 = this.LIZLLL;
                c1a4w2.getClass();
                if (C20343214c7.LIZ == null) {
                    synchronized (C20343214c7.class) {
                        if (C20343214c7.LIZ == null) {
                            C20343214c7.LIZ = new C20343214c7();
                        }
                    }
                }
                C20343214c7.LIZ.LIZ("", str4, str5, str6, str7, strHeader5);
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.fr.bas.n.ht.storeregion.StoreRegionManager", "updateStoreRegionForOkHttp", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
