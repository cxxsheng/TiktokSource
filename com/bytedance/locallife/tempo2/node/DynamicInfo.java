package com.bytedance.locallife.tempo2.node;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DynamicInfo {
    public final Map<String, String> attributeMap;
    public final String dynamicStyleExpr;
    public final Map<String, String> interactionMap;
    public final Map<String, String> styleMap;

    public final Map<String, String> getAttributeMap() {
        return this.attributeMap;
    }

    public final String getDynamicStyleExpr() {
        return this.dynamicStyleExpr;
    }

    public final Map<String, String> getInteractionMap() {
        return this.interactionMap;
    }

    public final Map<String, String> getStyleMap() {
        return this.styleMap;
    }

    public DynamicInfo(Map<String, String> styleMap, Map<String, String> attributeMap, Map<String, String> interactionMap, String str) {
        Intrinsics.checkNotNullParameter(styleMap, "styleMap");
        Intrinsics.checkNotNullParameter(attributeMap, "attributeMap");
        Intrinsics.checkNotNullParameter(interactionMap, "interactionMap");
        this.styleMap = styleMap;
        this.attributeMap = attributeMap;
        this.interactionMap = interactionMap;
        this.dynamicStyleExpr = str;
    }
}
