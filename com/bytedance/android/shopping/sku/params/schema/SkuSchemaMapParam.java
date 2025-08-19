package com.bytedance.android.shopping.sku.params.schema;

import X.C337620D5h;
import X.C5647021y;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public abstract class SkuSchemaMapParam implements Serializable {
    public final Map<String, Object> map;

    @SerializedName("mutable_map")
    public final Map<String, Object> mutableMap;
    public final String paramKey;

    public final Map<String, Object> getMap() {
        return this.map;
    }

    public final String getParamKey() {
        return this.paramKey;
    }

    public SkuSchemaMapParam(String paramKey) {
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
        this.paramKey = paramKey;
        Map<String, Object> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        this.mutableMap = mapSynchronizedMap;
        this.map = mapSynchronizedMap;
    }

    public final void initData(Uri uri) {
        JSONObject jSONObject;
        String queryParameter;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Map<String, Object> map = this.mutableMap;
        try {
            queryParameter = uri.getQueryParameter(this.paramKey);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sk.par2.sc.sku4", "safgqpar1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (queryParameter == null || !(!Intrinsics.areEqual(queryParameter, "null"))) {
            jSONObject = new JSONObject();
        } else {
            jSONObject = C337620D5h.LJIIZILJ(queryParameter);
        }
        map.putAll(MapsKt__MapsKt.toMutableMap(C5647021y.LIZIZ(jSONObject)));
    }

    public final Float getFloat(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Object obj = this.map.get(key);
            if (obj instanceof Number) {
                this.mutableMap.put(key, Float.valueOf(((Number) obj).floatValue()));
            } else if (obj instanceof String) {
                this.mutableMap.put(key, Float.valueOf(Float.parseFloat((String) obj)));
            }
            Object obj2 = this.map.get(key);
            if (!(obj2 instanceof Float)) {
                return null;
            }
            return (Float) obj2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sk.par2.sc.SkuSchemaMapParam", "gfl", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public final Integer getInt(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Object obj = this.map.get(key);
            if (obj instanceof Number) {
                this.mutableMap.put(key, Integer.valueOf(((Number) obj).intValue()));
            } else if (obj instanceof String) {
                this.mutableMap.put(key, Integer.valueOf(Integer.parseInt((String) obj)));
            }
            Object obj2 = this.map.get(key);
            if (!(obj2 instanceof Integer)) {
                return null;
            }
            return (Integer) obj2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sk.par2.sc.SkuSchemaMapParam", "gint3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public final Long getLong(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Object obj = this.map.get(key);
            if (obj instanceof Number) {
                this.mutableMap.put(key, Long.valueOf(((Number) obj).longValue()));
            } else if (obj instanceof String) {
                this.mutableMap.put(key, Long.valueOf(Long.parseLong((String) obj)));
            }
            Object obj2 = this.map.get(key);
            if (!(obj2 instanceof Long)) {
                return null;
            }
            return (Long) obj2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sk.par2.sc.SkuSchemaMapParam", "glon", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public final void appendOrReplaceParams(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.mutableMap.put(key, obj);
    }
}
