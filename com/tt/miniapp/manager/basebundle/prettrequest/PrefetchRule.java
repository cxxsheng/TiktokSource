package com.tt.miniapp.manager.basebundle.prettrequest;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.tt.miniapp.net.NetBusFlavor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class PrefetchRule {
    public static final Companion Companion = new Companion();
    public int appendHostCookie;
    public boolean canPrefetch;
    public final AtomicInteger consumedCount;
    public String data;
    public double errorRange;
    public HashSet<String> fuzzyMatchingHeaderKeys;
    public HashSet<String> fuzzyMatchingQueryKeys;
    public boolean hasHitPrefetchExtraRules;
    public Map<String, String> headers;
    public final Lazy host$delegate;
    public String hostCookie;
    public PrefetchKey key;
    public String method;
    public final Lazy path$delegate;
    public HashSet<String> requiredDataKeys;
    public HashSet<String> requiredHeaderKeys;
    public HashSet<String> requiredQueryKeys;
    public PrefetchResponse respWarp;
    public String responseType;
    public final Lazy uri$delegate;
    public String url;
    public int useTTNetWithHostParams;

    public final boolean getCanPrefetch() {
        return this.canPrefetch;
    }

    public final AtomicInteger getConsumedCount() {
        return this.consumedCount;
    }

    public final String getData() {
        return this.data;
    }

    public final double getErrorRange() {
        return this.errorRange;
    }

    public final HashSet<String> getFuzzyMatchingHeaderKeys() {
        return this.fuzzyMatchingHeaderKeys;
    }

    public final HashSet<String> getFuzzyMatchingQueryKeys() {
        return this.fuzzyMatchingQueryKeys;
    }

    public final boolean getHasHitPrefetchExtraRules() {
        return this.hasHitPrefetchExtraRules;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final String getHostCookie() {
        return this.hostCookie;
    }

    public final String getMethod() {
        return this.method;
    }

    public final HashSet<String> getRequiredDataKeys() {
        return this.requiredDataKeys;
    }

    public final HashSet<String> getRequiredHeaderKeys() {
        return this.requiredHeaderKeys;
    }

    public final HashSet<String> getRequiredQueryKeys() {
        return this.requiredQueryKeys;
    }

    public final PrefetchResponse getRespWarp() {
        return this.respWarp;
    }

    public final String getResponseType() {
        return this.responseType;
    }

    public final int getUseTTNetWithHostParams() {
        return this.useTTNetWithHostParams;
    }

    public final boolean appendHostCookie() {
        if (this.appendHostCookie == 1) {
            return true;
        }
        return false;
    }

    public final boolean useTTNetWithHostParams() {
        if (this.useTTNetWithHostParams == 1) {
            return true;
        }
        return false;
    }

    public final String getHost() {
        return (String) this.host$delegate.getValue();
    }

    public final PrefetchKey getKey() {
        PrefetchKey prefetchKey = this.key;
        if (prefetchKey != null) {
            return prefetchKey;
        }
        Intrinsics.throwUninitializedPropertyAccessException("key");
        return null;
    }

    public final String getPath() {
        return (String) this.path$delegate.getValue();
    }

    public final Uri getUri() {
        Object value = this.uri$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-uri>(...)");
        return (Uri) value;
    }

    public final String getUrl() {
        String str = this.url;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("url");
        return null;
    }

    public final boolean hasHit() {
        if (this.consumedCount.get() > 0) {
            return true;
        }
        return false;
    }

    public final boolean usable() {
        PrefetchResponse prefetchResponse = this.respWarp;
        if (prefetchResponse != null && prefetchResponse.usable()) {
            return true;
        }
        return false;
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", getKey().toJson());
        jSONObject.put("url", getUrl());
        jSONObject.put("method", this.method);
        jSONObject.put("data", this.data);
        jSONObject.put("responseType", this.responseType);
        Map<String, String> map = this.headers;
        Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        jSONObject.put("header", new JSONObject(map));
        jSONObject.put("canPrefetch", this.canPrefetch);
        jSONObject.put("appendHostCookie", this.appendHostCookie);
        jSONObject.put("useTTNetWithHostParams", this.useTTNetWithHostParams);
        jSONObject.put("hostCookie", this.hostCookie);
        jSONObject.put("fuzzyMatchingQueryKeys", new JSONArray((Collection) this.fuzzyMatchingQueryKeys));
        jSONObject.put("fuzzyMatchingQueryKeys", new JSONArray((Collection) this.fuzzyMatchingHeaderKeys));
        jSONObject.put("errorRange", this.errorRange);
        if (this.hasHitPrefetchExtraRules) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("requiredQueryKeys", new JSONArray((Collection) this.requiredQueryKeys));
            jSONObject2.put("requiredHeaderKeys", new JSONArray((Collection) this.requiredHeaderKeys));
            jSONObject2.put("requiredDataKeys", new JSONArray((Collection) this.requiredDataKeys));
            jSONObject.put("hitPrefetchExtraRules", jSONObject2);
        }
        return jSONObject;
    }

    public final void setCanPrefetch(boolean z) {
        this.canPrefetch = z;
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setErrorRange(double d) {
        this.errorRange = d;
    }

    public final void setHasHitPrefetchExtraRules(boolean z) {
        this.hasHitPrefetchExtraRules = z;
    }

    public final void setMethod(String str) {
        this.method = str;
    }

    public final void setRespWarp(PrefetchResponse prefetchResponse) {
        this.respWarp = prefetchResponse;
    }

    public final void setResponseType(String str) {
        this.responseType = str;
    }

    public final void setUseTTNetWithHostParams(int i) {
        this.useTTNetWithHostParams = i;
    }

    public final void setFuzzyMatchingHeaderKeys(HashSet<String> hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "<set-?>");
        this.fuzzyMatchingHeaderKeys = hashSet;
    }

    public final void setFuzzyMatchingQueryKeys(HashSet<String> hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "<set-?>");
        this.fuzzyMatchingQueryKeys = hashSet;
    }

    public final void setHeaders(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.headers = map;
    }

    public final void setHostCookie(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hostCookie = str;
    }

    public final void setRequiredDataKeys(HashSet<String> hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "<set-?>");
        this.requiredDataKeys = hashSet;
    }

    public final void setRequiredHeaderKeys(HashSet<String> hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "<set-?>");
        this.requiredHeaderKeys = hashSet;
    }

    public final void setRequiredQueryKeys(HashSet<String> hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "<set-?>");
        this.requiredQueryKeys = hashSet;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public final void onNetworkResponse(PrefetchResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        PrefetchResponse prefetchResponse = this.respWarp;
        if (prefetchResponse != null) {
            prefetchResponse.onNetworkResponse(response);
        }
        this.respWarp = response;
    }

    /* loaded from: classes.dex */
    public static final class Companion {
        private final ArrayList<String> getListFromJSONArray(JSONArray jSONArray) {
            ArrayList<String> arrayList = new ArrayList<>();
            if (jSONArray != null) {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArray.optString(i);
                    if (!TextUtils.isEmpty(strOptString)) {
                        arrayList.add(strOptString);
                    }
                }
            }
            return arrayList;
        }

        public final HashSet<String> getSetFromJSONArray(JSONArray jSONArray) {
            HashSet<String> hashSet = new HashSet<>();
            if (jSONArray != null) {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArray.optString(i);
                    if (!TextUtils.isEmpty(strOptString)) {
                        hashSet.add(strOptString);
                    }
                }
            }
            return hashSet;
        }

        public final HashMap<String, String> getMapFromJSONObject(JSONObject jSONObject) {
            Iterator<String> itKeys;
            HashMap<String, String> map = new HashMap<>();
            if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    map.put(key, jSONObject.optString(key));
                }
            }
            return map;
        }
    }

    public PrefetchRule(String url, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.uri$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 309));
        this.path$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 308));
        this.host$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 307));
        this.headers = new HashMap();
        this.requiredQueryKeys = new HashSet<>();
        this.requiredHeaderKeys = new HashSet<>();
        this.requiredDataKeys = new HashSet<>();
        this.appendHostCookie = 1;
        this.hostCookie = "";
        this.fuzzyMatchingQueryKeys = new HashSet<>();
        this.fuzzyMatchingHeaderKeys = new HashSet<>();
        this.errorRange = 5.0E-4d;
        this.consumedCount = new AtomicInteger(0);
        setUrl(url);
        this.method = TextUtils.isEmpty(str) ? "GET" : str;
        this.data = "";
        this.responseType = "text";
        this.headers.put("content-type", "application/json");
        this.appendHostCookie = 1;
    }

    public PrefetchRule(JSONObject prefetchRuleJson, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(prefetchRuleJson, "prefetchRuleJson");
        this.uri$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 309));
        this.path$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 308));
        this.host$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 307));
        this.headers = new HashMap();
        this.requiredQueryKeys = new HashSet<>();
        this.requiredHeaderKeys = new HashSet<>();
        this.requiredDataKeys = new HashSet<>();
        this.appendHostCookie = 1;
        this.hostCookie = "";
        this.fuzzyMatchingQueryKeys = new HashSet<>();
        this.fuzzyMatchingHeaderKeys = new HashSet<>();
        this.errorRange = 5.0E-4d;
        this.consumedCount = new AtomicInteger(0);
        JSONObject jSONObjectOptJSONObject = prefetchRuleJson.optJSONObject("key");
        if (jSONObjectOptJSONObject != null) {
            this.key = PrefetchKey.Companion.fromJson(jSONObjectOptJSONObject);
        }
        if (str == null) {
            str = prefetchRuleJson.optString("url");
            Intrinsics.checkNotNullExpressionValue(str, "prefetchRuleJson.optString(URL)");
        }
        setUrl(str);
        String strOptString = prefetchRuleJson.optString("method");
        this.method = TextUtils.isEmpty(strOptString) ? "GET" : strOptString;
        String strOptString2 = prefetchRuleJson.optString("responseType");
        this.responseType = TextUtils.isEmpty(strOptString2) ? "text" : strOptString2;
        String strOptString3 = prefetchRuleJson.optString("data");
        this.data = strOptString3 != null ? strOptString3 : "";
        this.headers.put("content-type", "application/json");
        Map<String, String> map = this.headers;
        Companion companion = Companion;
        map.putAll(companion.getMapFromJSONObject(prefetchRuleJson.optJSONObject("header")));
        JSONObject jSONObjectOptJSONObject2 = prefetchRuleJson.optJSONObject("hitPrefetchExtraRules");
        if (jSONObjectOptJSONObject2 != null) {
            z = true;
        } else {
            z = false;
        }
        this.hasHitPrefetchExtraRules = z;
        if (jSONObjectOptJSONObject2 != null) {
            this.requiredQueryKeys.addAll(companion.getSetFromJSONArray(jSONObjectOptJSONObject2.optJSONArray("requiredQueryKeys")));
            this.requiredHeaderKeys.addAll(companion.getSetFromJSONArray(jSONObjectOptJSONObject2.optJSONArray("requiredHeaderKeys")));
            this.requiredDataKeys.addAll(companion.getSetFromJSONArray(jSONObjectOptJSONObject2.optJSONArray("requiredDataKeys")));
        }
        this.canPrefetch = prefetchRuleJson.optBoolean("canPrefetch");
        this.appendHostCookie = prefetchRuleJson.optInt("appendHostCookie", 1);
        if (PrefetchSettings.INSTANCE.isEnableHostCommonParam()) {
            this.useTTNetWithHostParams = prefetchRuleJson.optInt("useTTNetWithHostParams", 0);
        }
        String strOptString4 = prefetchRuleJson.optString("hostCookie");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "prefetchRuleJson.optString(HOST_COOKIE)");
        this.hostCookie = strOptString4;
        JSONArray jSONArrayOptJSONArray = prefetchRuleJson.optJSONArray("fuzzyMatchingQueryKeys");
        if (jSONArrayOptJSONArray != null) {
            this.fuzzyMatchingQueryKeys.addAll(companion.getSetFromJSONArray(jSONArrayOptJSONArray));
        }
        JSONArray jSONArrayOptJSONArray2 = prefetchRuleJson.optJSONArray("fuzzyMatchingQueryKeys");
        if (jSONArrayOptJSONArray2 != null) {
            this.fuzzyMatchingHeaderKeys.addAll(companion.getSetFromJSONArray(jSONArrayOptJSONArray2));
        }
        if (prefetchRuleJson.has("errorRange")) {
            this.errorRange = prefetchRuleJson.optDouble("errorRange", 5.0E-4d);
        }
    }

    public final void setKey(String appId, String pagePath, String url) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(pagePath, "pagePath");
        Intrinsics.checkNotNullParameter(url, "url");
        this.key = new PrefetchKey(appId, pagePath, url);
    }

    public final void replaceVariable(Map<String, String> variableMap, Set<String> fuzzyMatchingVariableKeys, boolean z, String loginCookie) {
        String strReplaceVariableIfNecessary;
        Intrinsics.checkNotNullParameter(variableMap, "variableMap");
        Intrinsics.checkNotNullParameter(fuzzyMatchingVariableKeys, "fuzzyMatchingVariableKeys");
        Intrinsics.checkNotNullParameter(loginCookie, "loginCookie");
        setUrl(PrefetchVariableUtils.replaceVariableForUrl(getUrl(), variableMap, fuzzyMatchingVariableKeys, this.fuzzyMatchingQueryKeys));
        boolean z2 = false;
        boolean zCheckDomain = NetUtil.checkDomain(getUrl(), NetBusFlavor.getInnerDomainList(), false);
        if (!z || !zCheckDomain || !appendHostCookie() || TextUtils.isEmpty(loginCookie)) {
            loginCookie = "";
        }
        this.hostCookie = loginCookie;
        PrefetchVariableUtils.replaceVariableForHeader(this.headers, variableMap, fuzzyMatchingVariableKeys, this.fuzzyMatchingHeaderKeys);
        String str = this.data;
        if (str != null) {
            strReplaceVariableIfNecessary = PrefetchVariableUtils.INSTANCE.replaceVariableIfNecessary(str, variableMap, false);
        } else {
            strReplaceVariableIfNecessary = null;
        }
        this.data = strReplaceVariableIfNecessary;
        PrefetchVariableUtils prefetchVariableUtils = PrefetchVariableUtils.INSTANCE;
        if (!prefetchVariableUtils.hasVariable(getUrl()) && !prefetchVariableUtils.hasVariableInHeader(this.headers) && !prefetchVariableUtils.hasVariable(this.data)) {
            z2 = true;
        }
        this.canPrefetch = z2;
    }
}
