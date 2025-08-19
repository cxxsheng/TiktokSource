package com.bytedance.android.shopping.store.lifecycle;

import X.C0NXO;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ResPreloadConfig implements Serializable {
    public static final C0NXO Companion = new Object() { // from class: X.0NXO
    };

    @SerializedName("entrance_map")
    public Map<String, String> entranceMap;

    @SerializedName("resource_map")
    public Map<String, ? extends List<String>> resourceMap;

    public final Map<String, String> getEntranceMap() {
        return this.entranceMap;
    }

    public final Map<String, List<String>> getResourceMap() {
        return this.resourceMap;
    }

    public final void setEntranceMap(Map<String, String> map) {
        this.entranceMap = map;
    }

    public final void setResourceMap(Map<String, ? extends List<String>> map) {
        this.resourceMap = map;
    }

    public final List<String> getMatchValue(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Map<String, ? extends List<String>> map = this.resourceMap;
        if (map != null) {
            return map.get(tabType);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.String> getMatchValue(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r0 = "entranceLocation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt.isNotNullOrEmpty(r5)
            r2 = 0
            if (r0 != 0) goto L1f
            java.util.Map<java.lang.String, java.lang.String> r0 = r3.entranceMap
            if (r0 == 0) goto L2a
            boolean r1 = r0.containsKey(r4)
            r0 = 1
            if (r1 != r0) goto L2a
            java.util.Map<java.lang.String, java.lang.String> r0 = r3.entranceMap
            if (r0 == 0) goto L35
            java.lang.Object r5 = r0.get(r4)
        L1f:
            java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>> r0 = r3.resourceMap
            if (r0 == 0) goto L29
            java.lang.Object r2 = r0.get(r5)
            java.util.List r2 = (java.util.List) r2
        L29:
            return r2
        L2a:
            java.util.Map<java.lang.String, java.lang.String> r1 = r3.entranceMap
            if (r1 == 0) goto L35
            java.lang.String r0 = "default"
            java.lang.Object r5 = r1.get(r0)
            goto L1f
        L35:
            r5 = r2
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.lifecycle.ResPreloadConfig.getMatchValue(java.lang.String, java.lang.String):java.util.List");
    }
}
