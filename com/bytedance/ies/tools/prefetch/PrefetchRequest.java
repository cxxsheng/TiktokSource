package com.bytedance.ies.tools.prefetch;

import X.C619002Mv;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import java.util.Map;
import java.util.SortedMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class PrefetchRequest {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public final JSONObject dataMap;
    public final Map<String, String> extras;
    public final Lazy hashCode$delegate;
    public final SortedMap<String, String> headerMap;
    public final Boolean ignoreHeaders;
    public final Lazy jsonObject$delegate;
    public final String method;
    public final boolean needCommonParams;
    public final SortedMap<String, Object> paramMap;
    public final Lazy str$delegate;
    public final String url;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PrefetchRequest.class), "str", "getStr()Ljava/lang/String;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PrefetchRequest.class), "jsonObject", "getJsonObject()Lorg/json/JSONObject;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PrefetchRequest.class), "hashCode", "getHashCode()I");
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    private final int getHashCode() {
        Lazy lazy = this.hashCode$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return ((Number) lazy.getValue()).intValue();
    }

    private final JSONObject getJsonObject() {
        Lazy lazy = this.jsonObject$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (JSONObject) lazy.getValue();
    }

    private final String getStr() {
        Lazy lazy = this.str$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (String) lazy.getValue();
    }

    public final JSONObject getDataMap() {
        return this.dataMap;
    }

    public final Map<String, String> getExtras() {
        return this.extras;
    }

    public final SortedMap<String, String> getHeaderMap() {
        return this.headerMap;
    }

    public final Boolean getIgnoreHeaders() {
        return this.ignoreHeaders;
    }

    public final String getMethod() {
        return this.method;
    }

    public final boolean getNeedCommonParams() {
        return this.needCommonParams;
    }

    public final SortedMap<String, Object> getParamMap() {
        return this.paramMap;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return getHashCode();
    }

    public final JSONObject toJSONObject() {
        return getJsonObject();
    }

    public String toString() {
        return getStr();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PrefetchRequest)) {
            return false;
        }
        PrefetchRequest prefetchRequest = (PrefetchRequest) obj;
        if (!Intrinsics.areEqual(this.url, prefetchRequest.url) || !Intrinsics.areEqual(this.method, prefetchRequest.method) || !Intrinsics.areEqual(this.headerMap, prefetchRequest.headerMap) || !Intrinsics.areEqual(this.paramMap, prefetchRequest.paramMap) || !Intrinsics.areEqual(this.dataMap, prefetchRequest.dataMap) || this.needCommonParams != prefetchRequest.needCommonParams || !Intrinsics.areEqual(this.extras, prefetchRequest.extras) || !Intrinsics.areEqual(this.ignoreHeaders, prefetchRequest.ignoreHeaders)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PrefetchRequest(JSONObject jSONObject) throws JSONException {
        SortedMap<String, String> sortedMapLJFF;
        SortedMap<String, Object> sortedMapLIZJ;
        String strOptString = jSONObject.optString("url");
        Intrinsics.checkExpressionValueIsNotNull(strOptString, "jsonObject.optString(\"url\")");
        String strOptString2 = jSONObject.optString("method", FetchV3Method.METHOD_GET);
        Intrinsics.checkExpressionValueIsNotNull(strOptString2, "jsonObject.optString(\"method\", \"get\")");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("headers");
        if (jSONObjectOptJSONObject != null) {
            sortedMapLJFF = C619002Mv.LJFF(jSONObjectOptJSONObject);
        } else {
            sortedMapLJFF = null;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("params");
        if (jSONObjectOptJSONObject2 != null) {
            sortedMapLIZJ = C619002Mv.LIZJ(jSONObjectOptJSONObject2);
        } else {
            sortedMapLIZJ = null;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("data");
        boolean zOptBoolean = jSONObject.optBoolean("needCommonParams", false);
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("extras");
        this(strOptString, strOptString2, sortedMapLJFF, sortedMapLIZJ, jSONObjectOptJSONObject3, zOptBoolean, jSONObjectOptJSONObject4 != null ? C619002Mv.LJFF(jSONObjectOptJSONObject4) : null, Boolean.valueOf(jSONObject.optBoolean("ignore_headers", false)));
    }

    public PrefetchRequest(String str, String str2, SortedMap<String, String> sortedMap, SortedMap<String, Object> sortedMap2, JSONObject jSONObject, boolean z, Map<String, String> map, Boolean bool) {
        this.url = str;
        this.method = str2;
        this.headerMap = sortedMap;
        this.paramMap = sortedMap2;
        this.dataMap = jSONObject;
        this.needCommonParams = z;
        this.extras = map;
        this.ignoreHeaders = bool;
        this.str$delegate = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.bytedance.ies.tools.prefetch.PrefetchRequest$str$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() throws JSONException {
                Object objLIZIZ;
                SortedMap<String, String> headerMap;
                StringBuilder sb = new StringBuilder();
                sb.append(C619002Mv.LIZ(this.this$0.getUrl(), this.this$0.getParamMap()));
                sb.append(',');
                JSONObject dataMap = this.this$0.getDataMap();
                Object obj = "{}";
                if (dataMap == null) {
                    objLIZIZ = "{}";
                } else {
                    objLIZIZ = C619002Mv.LIZIZ(dataMap);
                }
                sb.append(objLIZIZ);
                sb.append(',');
                if (!Intrinsics.areEqual(this.this$0.getIgnoreHeaders(), Boolean.TRUE) && (headerMap = this.this$0.getHeaderMap()) != null) {
                    obj = headerMap;
                }
                sb.append(obj);
                sb.append(',');
                sb.append(this.this$0.getNeedCommonParams());
                return sb.toString();
            }
        });
        this.jsonObject$delegate = LazyKt__LazyJVMKt.lazy(new Function0<JSONObject>() { // from class: com.bytedance.ies.tools.prefetch.PrefetchRequest$jsonObject$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JSONObject invoke() throws JSONException {
                JSONObject jSONObjectLIZLLL;
                JSONObject jSONObjectLIZLLL2;
                JSONObject jSONObjectPut = new JSONObject().put("url", this.this$0.getUrl()).put("method", this.this$0.getMethod());
                SortedMap<String, String> headerMap = this.this$0.getHeaderMap();
                JSONObject jSONObjectLIZLLL3 = null;
                if (headerMap != null) {
                    jSONObjectLIZLLL = C619002Mv.LIZLLL(headerMap);
                } else {
                    jSONObjectLIZLLL = null;
                }
                JSONObject jSONObjectPut2 = jSONObjectPut.put("headers", jSONObjectLIZLLL);
                SortedMap<String, Object> paramMap = this.this$0.getParamMap();
                if (paramMap != null) {
                    jSONObjectLIZLLL2 = C619002Mv.LIZLLL(paramMap);
                } else {
                    jSONObjectLIZLLL2 = null;
                }
                JSONObject jSONObjectPut3 = jSONObjectPut2.put("params", jSONObjectLIZLLL2).put("data", this.this$0.getDataMap()).put("needCommonParams", this.this$0.getNeedCommonParams());
                Map<String, String> extras = this.this$0.getExtras();
                if (extras != null) {
                    jSONObjectLIZLLL3 = C619002Mv.LIZLLL(extras);
                }
                return jSONObjectPut3.put("extras", jSONObjectLIZLLL3);
            }
        });
        this.hashCode$delegate = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.bytedance.ies.tools.prefetch.PrefetchRequest.hashCode.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int iHashCode;
                int iHashCode2;
                int iHashCode3;
                int iHashCode4;
                int iHashCode5 = ((PrefetchRequest.this.getUrl().hashCode() * 31) + PrefetchRequest.this.getMethod().hashCode()) * 31;
                SortedMap<String, String> headerMap = PrefetchRequest.this.getHeaderMap();
                int iHashCode6 = 0;
                if (headerMap != null) {
                    iHashCode = headerMap.hashCode();
                } else {
                    iHashCode = 0;
                }
                int i = (iHashCode5 + iHashCode) * 31;
                SortedMap<String, Object> paramMap = PrefetchRequest.this.getParamMap();
                if (paramMap != null) {
                    iHashCode2 = paramMap.hashCode();
                } else {
                    iHashCode2 = 0;
                }
                int i2 = (i + iHashCode2) * 31;
                JSONObject dataMap = PrefetchRequest.this.getDataMap();
                if (dataMap != null) {
                    iHashCode3 = dataMap.hashCode();
                } else {
                    iHashCode3 = 0;
                }
                int iHashCode7 = (((i2 + iHashCode3) * 31) + Boolean.valueOf(PrefetchRequest.this.getNeedCommonParams()).hashCode()) * 31;
                Map<String, String> extras = PrefetchRequest.this.getExtras();
                if (extras != null) {
                    iHashCode4 = extras.hashCode();
                } else {
                    iHashCode4 = 0;
                }
                int i3 = (iHashCode7 + iHashCode4) * 31;
                Boolean ignoreHeaders = PrefetchRequest.this.getIgnoreHeaders();
                if (ignoreHeaders != null) {
                    iHashCode6 = ignoreHeaders.hashCode();
                }
                return Integer.valueOf(i3 + iHashCode6);
            }
        });
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PrefetchRequest(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, boolean z, Map<String, String> map, Boolean bool) {
        SortedMap<String, String> sortedMapLJFF;
        String str3 = str;
        String str4 = str2;
        str3 = str3 == null ? "" : str3;
        str4 = str4 == null ? FetchV3Method.METHOD_GET : str4;
        if (jSONObject != null) {
            sortedMapLJFF = C619002Mv.LJFF(jSONObject);
        } else {
            sortedMapLJFF = null;
        }
        this(str3, str4, sortedMapLJFF, jSONObject2 != null ? C619002Mv.LIZJ(jSONObject2) : null, jSONObject3, z, map, bool);
    }
}
