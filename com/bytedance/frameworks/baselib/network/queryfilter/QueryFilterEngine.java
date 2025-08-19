package com.bytedance.frameworks.baselib.network.queryfilter;

import O.O;
import X.AbstractC666002c3;
import X.C1292920jdn;
import X.C1292930jdo;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.frameworks.baselib.network.queryfilter.QueryFilterEngine;
import com.bytedance.frameworks.encryptor.EncryptorUtil;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.mime.AbsTypedOutput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class QueryFilterEngine {
    public static volatile QueryFilterEngine sInstance;
    public volatile String mLocalConfig;
    public volatile boolean mQueryFilterEnabled;
    public List<AbstractC666002c3> mQueryFilterActions = new CopyOnWriteArrayList();
    public List<String> mL0ParamsList = new CopyOnWriteArrayList();
    public boolean mEnableNewSpaceEncodeRule = false;
    public boolean mOptRetrofitLog = true;

    public boolean getEnableNewSpaceEncodeRule() {
        return this.mEnableNewSpaceEncodeRule;
    }

    public List<AbstractC666002c3> getQueryFilterActionsForTesting() {
        return this.mQueryFilterActions;
    }

    public static QueryFilterEngine inst() {
        if (sInstance == null) {
            synchronized (QueryFilterEngine.class) {
                if (sInstance == null) {
                    sInstance = new QueryFilterEngine();
                }
            }
        }
        return sInstance;
    }

    public void enableQueryFilterEngine(boolean z) {
        this.mQueryFilterEnabled = z;
    }

    public void setEnableNewSpaceEncodeRule(boolean z) {
        this.mEnableNewSpaceEncodeRule = z;
    }

    public void setOptRetrofitLog(boolean z) {
        this.mOptRetrofitLog = z;
    }

    public Map<String, String> removeL0CommonParams(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            Iterator<String> it = this.mL0ParamsList.iterator();
            while (it.hasNext()) {
                map.remove(it.next());
            }
        }
        return map;
    }

    public void onNetConfigChanged(String str) {
        Logger.debug();
        if (this.mQueryFilterEnabled && !TextUtils.isEmpty(str)) {
            try {
                parseCommonParamsConfig(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.queryfilter.QueryFilterEngine", "onNetConfigChanged", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public void parseL0ParamsString(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mL0ParamsList.clear();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                this.mL0ParamsList.add(JSONArrayProtectorUtils.getString(jSONArray, i));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.queryfilter.QueryFilterEngine", "parseL0ParamsString", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void setLocalCommonParamsConfig(String str) throws JSONException {
        try {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "data");
            boolean z = false;
            int iOptInt = jSONObject.optInt("query_filter_enabled", 0);
            if (iOptInt > 0) {
                z = true;
            }
            enableQueryFilterEngine(z);
            parseL0ParamsString(jSONObject.optString("L0_params", ""));
            if (iOptInt > 0) {
                parseCommonParamsConfig(JSONObjectProtectorUtils.getString(jSONObject, "query_filter_actions"));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.queryfilter.QueryFilterEngine", "setLocalCommonParamsConfig", "org/json/JSONException", ProfileManager.VERSION);
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.json.JSONArray dispatchQueryActionInfo(java.util.List<X.C1292930jdo> r11) throws org.json.JSONException {
        /*
            r10 = this;
            org.json.JSONArray r5 = new org.json.JSONArray
            r5.<init>()
            java.util.Iterator r9 = r11.iterator()
        L9:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L68
            java.lang.Object r6 = r9.next()
            X.0jdo r6 = (X.C1292930jdo) r6
            long r3 = r6.LIZJ     // Catch: org.json.JSONException -> L58
            r7 = 0
            int r0 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r0 < 0) goto L29
            long r1 = r6.LIZLLL     // Catch: org.json.JSONException -> L58
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 < 0) goto L29
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L29
            long r1 = r1 - r3
            goto L2b
        L29:
            r1 = -1
        L2b:
            boolean r0 = r10.mOptRetrofitLog     // Catch: org.json.JSONException -> L58
            if (r0 == 0) goto L38
            boolean r0 = r6.LIZ     // Catch: org.json.JSONException -> L58
            if (r0 != 0) goto L38
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 > 0) goto L38
            goto L9
        L38:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: org.json.JSONException -> L58
            r4.<init>()     // Catch: org.json.JSONException -> L58
            java.lang.String r3 = "hit"
            boolean r0 = r6.LIZ     // Catch: org.json.JSONException -> L58
            r4.put(r3, r0)     // Catch: org.json.JSONException -> L58
            java.lang.String r3 = "priority"
            int r0 = r6.LIZIZ     // Catch: org.json.JSONException -> L58
            r4.put(r3, r0)     // Catch: org.json.JSONException -> L58
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 <= 0) goto L54
            java.lang.String r0 = "consume"
            r4.put(r0, r1)     // Catch: org.json.JSONException -> L58
        L54:
            r5.put(r4)     // Catch: org.json.JSONException -> L58
            goto L9
        L58:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.fr.bas.n.queryfilter.QueryFilterEngine"
            java.lang.String r0 = "dispatchQueryActionInfo"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            goto L9
        L68:
            com.bytedance.common.utility.Logger.debug()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.frameworks.baselib.network.queryfilter.QueryFilterEngine.dispatchQueryActionInfo(java.util.List):org.json.JSONArray");
    }

    private synchronized void parseCommonParamsConfig(String str) {
        if (!TextUtils.isEmpty(this.mLocalConfig) && this.mLocalConfig.equals(str)) {
            Logger.debug();
            return;
        }
        ArrayList<AbstractC666002c3> arrayList = new ArrayList<>();
        JSONArray jSONArray = new JSONArray(str);
        for (int i = 0; i < jSONArray.length(); i++) {
            parseActionInfo(JSONArrayProtectorUtils.getJSONObject(jSONArray, i), arrayList);
        }
        Collections.sort(arrayList, new Comparator<AbstractC666002c3>() { // from class: X.02c5
            @Override // java.util.Comparator
            public final int compare(AbstractC666002c3 abstractC666002c3, AbstractC666002c3 abstractC666002c32) {
                return abstractC666002c3.LIZ - abstractC666002c32.LIZ;
            }
        });
        this.mQueryFilterActions.clear();
        this.mQueryFilterActions.addAll(arrayList);
        this.mLocalConfig = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String filterUrlWithCommonParams(java.lang.String r15) {
        /*
            r14 = this;
            r6 = r15
            boolean r0 = r14.mQueryFilterEnabled
            if (r0 == 0) goto Ld9
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto Ld9
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> Lc0
            r2.<init>()     // Catch: java.lang.Throwable -> Lc0
            android.util.Pair r3 = com.bytedance.frameworks.baselib.network.http.util.UrlUtils.parseUrlWithValueList(r6, r2)     // Catch: java.lang.Throwable -> Lc0
            if (r3 == 0) goto Lbf
            boolean r0 = r2.isEmpty()     // Catch: java.lang.Throwable -> Lc0
            if (r0 != 0) goto Lbf
            com.bytedance.retrofit2.client.Request r4 = new com.bytedance.retrofit2.client.Request     // Catch: java.lang.Throwable -> Lc0
            java.lang.String r5 = "GET"
            r7 = 0
            r9 = 0
            r11 = -1
            r8 = r7
            r10 = r9
            r12 = r9
            r13 = r7
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> Lc0
            boolean r0 = r14.dispatchQueryMap(r4, r2)     // Catch: java.lang.Throwable -> Lc0
            if (r0 != 0) goto L31
            return r6
        L31:
            com.bytedance.frameworks.baselib.network.http.util.UrlBuilder r5 = new com.bytedance.frameworks.baselib.network.http.util.UrlBuilder     // Catch: java.lang.Throwable -> Lc0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r0 = r3.first     // Catch: java.lang.Throwable -> Lc0
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> Lc0
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r0 = r3.second     // Catch: java.lang.Throwable -> Lc0
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> Lc0
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc0
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lc0
            r5.<init>(r0)     // Catch: java.lang.Throwable -> Lc0
            boolean r0 = r2.isEmpty()     // Catch: java.lang.Throwable -> Lc0
            if (r0 != 0) goto L96
            java.util.Set r0 = r2.entrySet()     // Catch: java.lang.Throwable -> Lc0
            java.util.Iterator r4 = r0.iterator()     // Catch: java.lang.Throwable -> Lc0
        L5a:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Throwable -> Lc0
            if (r0 == 0) goto L96
            java.lang.Object r3 = r4.next()     // Catch: java.lang.Throwable -> Lc0
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch: java.lang.Throwable -> Lc0
            if (r3 == 0) goto L5a
            java.lang.Object r0 = r3.getKey()     // Catch: java.lang.Throwable -> Lc0
            if (r0 == 0) goto L5a
            java.lang.Object r1 = r3.getValue()     // Catch: java.lang.Throwable -> Lc0
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> Lc0
            if (r1 == 0) goto L5a
            boolean r0 = r1.isEmpty()     // Catch: java.lang.Throwable -> Lc0
            if (r0 != 0) goto L5a
            java.util.Iterator r2 = r1.iterator()     // Catch: java.lang.Throwable -> Lc0
        L80:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> Lc0
            if (r0 == 0) goto L5a
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> Lc0
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r0 = r3.getKey()     // Catch: java.lang.Throwable -> Lc0
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> Lc0
            r5.addParam(r0, r1)     // Catch: java.lang.Throwable -> Lc0
            goto L80
        L96:
            java.lang.String r3 = r5.build()     // Catch: java.lang.Throwable -> Lc0
            android.net.Uri r0 = android.net.Uri.parse(r6)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r2 = r0.getEncodedFragment()     // Catch: java.lang.Throwable -> Lbc
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> Lbc
            if (r0 != 0) goto Ld0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lbc
            r1.append(r3)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r0 = "#"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lbc
            r1.append(r2)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lbc
            goto Ld0
        Lbc:
            r4 = move-exception
            r6 = r3
            goto Lc1
        Lbf:
            return r6
        Lc0:
            r4 = move-exception
        Lc1:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.fr.bas.n.queryfilter.QueryFilterEngine"
            java.lang.String r0 = "filterUrlWithCommonParams"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            r3 = r6
        Ld0:
            boolean r0 = r14.mEnableNewSpaceEncodeRule
            if (r0 == 0) goto Ld8
            java.lang.String r3 = com.bytedance.frameworks.baselib.network.http.util.UrlUtils.replacePlusInEncodeUrl(r3)
        Ld8:
            return r3
        Ld9:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.frameworks.baselib.network.queryfilter.QueryFilterEngine.filterUrlWithCommonParams(java.lang.String):java.lang.String");
    }

    public Request filterQuery(Request request) {
        String str;
        List list;
        List list2;
        if (!this.mQueryFilterEnabled) {
            Logger.debug();
            return null;
        }
        if (request.isPureRequest()) {
            return null;
        }
        String url = request.getUrl();
        if (TextUtils.isEmpty(url)) {
            return null;
        }
        if (request.getMetrics() != null) {
            request.getMetrics().queryFilterStart();
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Pair<String, String> urlWithValueList = UrlUtils.parseUrlWithValueList(url, linkedHashMap);
            if (urlWithValueList == null) {
                return null;
            }
            if (!dispatchQueryMap(request, linkedHashMap)) {
                if (request.getMetrics() != null) {
                    request.getMetrics().queryFilterEnd();
                }
                return null;
            }
            if (request.isQueryEncryptEnabled() && linkedHashMap.containsKey("x-tt-encrypt-queries") && (list2 = (List) linkedHashMap.get("x-tt-encrypt-queries")) != null && list2.size() > 0) {
                str = (String) list2.get(0);
                linkedHashMap.remove("x-tt-encrypt-queries");
            } else {
                str = null;
            }
            new StringBuilder();
            UrlBuilder urlBuilder = new UrlBuilder(O.C((String) urlWithValueList.first, (String) urlWithValueList.second));
            if (!linkedHashMap.isEmpty()) {
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (entry != null && entry.getKey() != null && (list = (List) entry.getValue()) != null && !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            urlBuilder.addParam((String) entry.getKey(), (String) it.next());
                        }
                    }
                }
            }
            Request.Builder builderNewBuilder = request.newBuilder();
            tryEncryptRequest(builderNewBuilder, request, str);
            builderNewBuilder.url(urlBuilder.build());
            Request requestBuild = builderNewBuilder.build();
            if (request.getMetrics() != null) {
                request.getMetrics().queryFilterEnd();
            }
            return requestBuild;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.queryfilter.QueryFilterEngine", "filterQuery", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                if (request.getMetrics() != null) {
                    request.getMetrics().queryFilterEnd();
                }
                return null;
            } finally {
                if (request.getMetrics() != null) {
                    request.getMetrics().queryFilterEnd();
                }
            }
        }
    }

    public static void parseArrayListConfig(JSONArray jSONArray, List<String> list) {
        if (jSONArray != null && list != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    String string = JSONArrayProtectorUtils.getString(jSONArray, i);
                    if (!TextUtils.isEmpty(string)) {
                        list.add(string);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.queryfilter.QueryFilterEngine", "parseArrayListConfig", "org/json/JSONException", ProfileManager.VERSION);
                    return;
                }
            }
        }
    }

    public static void addRequestEncryptHeaders(List<Header> list, RetrofitMetrics.EncryptType encryptType) {
        int i = C1292920jdn.LIZ[encryptType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    list.add(new Header("x-tt-cipher-version", "1.0.0"));
                    list.add(new Header("x-tt-encrypt-info", "0"));
                    return;
                }
                return;
            }
            list.add(new Header("x-tt-cipher-version", "1.0.0"));
            list.add(new Header("x-tt-encrypt-info", ProfileManager.VERSION));
            return;
        }
        list.add(new Header("x-tt-cipher-version", "1.0.0"));
        list.add(new Header("x-tt-encrypt-info", "2"));
    }

    private boolean dispatchQueryMap(Request request, Map<String, List<String>> map) {
        boolean zLIZ;
        ArrayList arrayList = new ArrayList();
        request.setQueryFilterPriority(0);
        boolean z = false;
        for (AbstractC666002c3 abstractC666002c3 : this.mQueryFilterActions) {
            abstractC666002c3.getClass();
            C1292930jdo c1292930jdo = new C1292930jdo();
            c1292930jdo.LIZJ = SystemClock.uptimeMillis();
            if (request.getQueryFilterPriority() > abstractC666002c3.LIZ) {
                zLIZ = false;
            } else {
                zLIZ = abstractC666002c3.LIZ(request, map);
                if (zLIZ) {
                    request.setQueryFilterPriority(abstractC666002c3.LIZIZ);
                }
            }
            c1292930jdo.LIZ = zLIZ;
            c1292930jdo.LIZIZ = abstractC666002c3.LIZ;
            c1292930jdo.LIZLLL = SystemClock.uptimeMillis();
            arrayList.add(c1292930jdo);
            if (zLIZ) {
                z = true;
            }
        }
        Logger.debug();
        if (request.getMetrics() != null) {
            request.getMetrics().dispatchQueryActionInfo = dispatchQueryActionInfo(arrayList);
        }
        return z;
    }

    private void parseActionInfo(JSONObject jSONObject, ArrayList<AbstractC666002c3> arrayList) {
        AbstractC666002c3 abstractC666002c3;
        String string = JSONObjectProtectorUtils.getString(jSONObject, "action");
        final int i = JSONObjectProtectorUtils.getInt(jSONObject, "act_priority");
        if (i < 0) {
            return;
        }
        JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "param");
        int iOptInt = jSONObject.optInt("set_req_priority", i);
        if (iOptInt == -1) {
            iOptInt = UserPublishActiveness.INVALID_VALUE;
        }
        if (string.equals("rm")) {
            abstractC666002c3 = new AbstractC666002c3(i) { // from class: X.02br
                public final List<String> LJIIIIZZ = new ArrayList();
                public final List<String> LJIIIZ = new ArrayList();
                public boolean LJIIJ = false;
                public boolean LJIIJJI = false;

                @Override // X.AbstractC666002c3
                public final void LIZLLL(JSONObject jSONObject3) {
                    boolean z;
                    LJ(jSONObject3);
                    QueryFilterEngine.parseArrayListConfig(jSONObject3.optJSONArray("keep_list"), this.LJIIIIZZ);
                    QueryFilterEngine.parseArrayListConfig(jSONObject3.optJSONArray("remove_list"), this.LJIIIZ);
                    boolean z2 = false;
                    if (jSONObject3.optInt("protect_background_request", 0) > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.LIZJ = z;
                    if (jSONObject3.optInt("add_background_rm_mark", 0) > 0) {
                        z2 = true;
                    }
                    this.LJIIJJI = z2;
                    if (!((ArrayList) this.LJIIIIZZ).isEmpty() && !((ArrayList) this.LJIIIZ).isEmpty()) {
                        this.LJIIJ = true;
                    }
                }

                @Override // X.AbstractC666002c3
                public final boolean LIZ(Request request, Map<String, List<String>> map) {
                    String url;
                    if (this.LJIIJ || !LIZJ(request) || map.isEmpty()) {
                        return false;
                    }
                    if (!((ArrayList) this.LJIIIIZZ).isEmpty()) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (map.containsKey("x-tt-encrypt-queries")) {
                            linkedHashMap.put("x-tt-encrypt-queries", map.get("x-tt-encrypt-queries"));
                        }
                        Iterator it = ((ArrayList) this.LJIIIIZZ).iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            if (map.containsKey(next)) {
                                linkedHashMap.put(next, map.get(next));
                            }
                        }
                        map.clear();
                        map.putAll(linkedHashMap);
                        return true;
                    }
                    if (!((ArrayList) this.LJIIIZ).isEmpty()) {
                        Iterator it2 = ((ArrayList) this.LJIIIZ).iterator();
                        while (it2.hasNext()) {
                            map.remove(it2.next());
                        }
                        if (request.getUrl() != null) {
                            url = request.getUrl();
                        } else {
                            url = "";
                        }
                        if (this.LJIIJJI && !url.contains("bgrm")) {
                            Iterator it3 = ((ArrayList) this.LJIIIZ).iterator();
                            while (it3.hasNext()) {
                                if (url.contains((String) it3.next())) {
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(ProfileManager.VERSION);
                                    map.put("bgrm", arrayList2);
                                    return true;
                                }
                            }
                            return true;
                        }
                        return true;
                    }
                    return true;
                }
            };
        } else if (!string.equals("encrypt")) {
            return;
        } else {
            abstractC666002c3 = new AbstractC666002c3(i) { // from class: X.02bq
                public final List<String> LJIIIIZZ = new ArrayList();
                public boolean LJIIIZ = false;
                public boolean LJIIJ = false;

                @Override // X.AbstractC666002c3
                public final void LIZLLL(JSONObject jSONObject3) {
                    LJ(jSONObject3);
                    QueryFilterEngine.parseArrayListConfig(jSONObject3.optJSONArray("encrypt_query_list"), this.LJIIIIZZ);
                    boolean z = false;
                    if (jSONObject3.optInt("encrypt_body_enabled", 0) > 0) {
                        z = true;
                    }
                    this.LJIIJ = z;
                    if (((ArrayList) this.LJIIIIZZ).isEmpty() && !this.LJIIJ) {
                        this.LJIIIZ = true;
                    }
                }

                @Override // X.AbstractC666002c3
                public final boolean LIZ(Request request, Map<String, List<String>> map) throws UnsupportedEncodingException {
                    byte[] bArrLIZ;
                    boolean z = false;
                    if (!this.LJIIIZ && LIZJ(request)) {
                        if (this.LJIIJ) {
                            request.setBodyEncryptEnabled(true);
                            z = true;
                        }
                        if (map.isEmpty()) {
                            return z;
                        }
                        if (!((ArrayList) this.LJIIIIZZ).isEmpty() && !map.containsKey("x-tt-encrypt-queries")) {
                            LinkedList linkedList = new LinkedList();
                            Iterator it = ((ArrayList) this.LJIIIIZZ).iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                if (map.containsKey(next)) {
                                    linkedList.add(new Pair(next, map.get(next)));
                                }
                            }
                            if (linkedList.isEmpty()) {
                                return z;
                            }
                            StringBuilder sb = new StringBuilder();
                            Iterator it2 = linkedList.iterator();
                            while (it2.hasNext()) {
                                Pair pair = (Pair) it2.next();
                                String str = (String) pair.first;
                                List<String> list = (List) pair.second;
                                if (list != null && list.size() > 0) {
                                    for (String str2 : list) {
                                        if (sb.length() > 0) {
                                            sb.append("&");
                                        }
                                        sb.append(str);
                                        sb.append("=");
                                        sb.append(str2);
                                    }
                                }
                            }
                            String string2 = sb.toString();
                            if (TextUtils.isEmpty(string2)) {
                                return z;
                            }
                            try {
                                byte[] bytes = string2.getBytes("UTF-8");
                                if (bytes == null || (bArrLIZ = EncryptorUtil.LIZ(bytes, bytes.length)) == null) {
                                    return z;
                                }
                                String strEncodeToString = Base64.encodeToString(bArrLIZ, 2);
                                Logger.debug();
                                LinkedList linkedList2 = new LinkedList();
                                linkedList2.add(strEncodeToString);
                                request.setQueryEncryptEnabled(true);
                                map.put("x-tt-encrypt-queries", linkedList2);
                                Iterator it3 = ((ArrayList) this.LJIIIIZZ).iterator();
                                while (it3.hasNext()) {
                                    map.remove(it3.next());
                                }
                                return true;
                            } catch (UnsupportedEncodingException e) {
                                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.queryfilter.QueryEncryptAction", "dis2", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    }
                    return z;
                    return z;
                }
            };
        }
        abstractC666002c3.LIZLLL(jSONObject2);
        abstractC666002c3.LIZIZ = iOptInt;
        arrayList.add(abstractC666002c3);
    }

    public static void tryEncryptRequest(Request.Builder builder, Request request, String str) {
        boolean zInterceptRequestBody;
        if (request.getBody() instanceof AbsTypedOutput) {
            zInterceptRequestBody = ((AbsTypedOutput) request.getBody()).isBodyEncrypted();
        } else {
            zInterceptRequestBody = false;
        }
        if (!request.isQueryEncryptEnabled() && !request.isBodyEncryptEnabled() && !zInterceptRequestBody) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            arrayList.add(new Header("x-tt-encrypt-queries", str));
        }
        if (request.getHeaders() != null) {
            arrayList.addAll(request.getHeaders());
        }
        RetrofitMetrics metrics = request.getMetrics();
        if (!zInterceptRequestBody && request.isBodyEncryptEnabled()) {
            TypedOutput body = request.getBody();
            if (body instanceof AbsTypedOutput) {
                AbsTypedOutput absTypedOutput = (AbsTypedOutput) body;
                if (metrics != null) {
                    metrics.bodyEncryptStart();
                }
                zInterceptRequestBody = absTypedOutput.interceptRequestBody();
                if (metrics != null) {
                    metrics.bodyEncryptEnd();
                }
            }
        }
        RetrofitMetrics.EncryptType encryptType = RetrofitMetrics.EncryptType.ENCRYPT_NONE;
        if (zInterceptRequestBody) {
            if (request.isQueryEncryptEnabled()) {
                encryptType = RetrofitMetrics.EncryptType.ENCRYPT_BOTH_QUERY_AND_BODY;
                addRequestEncryptHeaders(arrayList, encryptType);
            } else {
                encryptType = RetrofitMetrics.EncryptType.ENCRYPT_BODY;
                addRequestEncryptHeaders(arrayList, encryptType);
            }
        } else if (request.isQueryEncryptEnabled()) {
            encryptType = RetrofitMetrics.EncryptType.ENCRYPT_QUERY;
            addRequestEncryptHeaders(arrayList, encryptType);
        }
        if (metrics != null) {
            metrics.setEncryptType(encryptType);
        }
        builder.headers(arrayList);
    }
}
