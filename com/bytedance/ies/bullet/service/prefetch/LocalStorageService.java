package com.bytedance.ies.bullet.service.prefetch;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public interface LocalStorageService {

    public static class Base implements LocalStorageService {
        public final Lazy localData$delegate = LazyKt__LazyJVMKt.lazy((LocalStorageService$Base$localData$2) new Function0<Map<String, JSONObject>>() { // from class: com.bytedance.ies.bullet.service.prefetch.LocalStorageService$Base$localData$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, JSONObject> invoke() {
                return new LinkedHashMap();
            }
        });

        public final Map<String, JSONObject> getLocalData() {
            return (Map) this.localData$delegate.getValue();
        }

        public JSONObject getCacheForUrl(String url, boolean z) {
            Intrinsics.checkNotNullParameter(url, "url");
            JSONObject jSONObject = getLocalData().get(url);
            if (jSONObject != null) {
                if (z) {
                    getLocalData().remove(url);
                }
                return jSONObject;
            }
            return null;
        }

        public void setCacheForUrl(String url, JSONObject data, boolean z) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(data, "data");
            getLocalData().put(url, data);
        }
    }
}
