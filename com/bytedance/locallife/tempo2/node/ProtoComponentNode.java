package com.bytedance.locallife.tempo2.node;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ProtoComponentNode extends ProtoNode {
    public final String componentName;
    public final Map<String, String> dynamicPropsMaps;
    public final Map<String, String> propsMap;

    public final String getComponentName() {
        return this.componentName;
    }

    public final Map<String, String> getDynamicPropsMaps() {
        return this.dynamicPropsMaps;
    }

    public final Map<String, String> getPropsMap() {
        return this.propsMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProtoComponentNode(String id, String str, String componentName, Map<String, String> propsMap, Map<String, String> dynamicPropsMaps) {
        super(id, "customComponent", str, 0);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(propsMap, "propsMap");
        Intrinsics.checkNotNullParameter(dynamicPropsMaps, "dynamicPropsMaps");
        this.componentName = componentName;
        this.propsMap = propsMap;
        this.dynamicPropsMaps = dynamicPropsMaps;
    }
}
