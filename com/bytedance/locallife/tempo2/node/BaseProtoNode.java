package com.bytedance.locallife.tempo2.node;

import X.C2122108Cy;
import X.C409650Fv6;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class BaseProtoNode extends ProtoNode {
    public final Map<String, String> attributeMap;
    public final String componentName;
    public final C2122108Cy disExposureItem;
    public final DynamicInfo dynamicInfo;
    public final List<C409650Fv6> exposureItems;
    public final Map<String, String> interactionMap;
    public final Map<String, String> styleMap;
    public final String tagName;

    public final Map<String, String> getAttributeMap() {
        return this.attributeMap;
    }

    public final String getComponentName() {
        return this.componentName;
    }

    public final C2122108Cy getDisExposureItem() {
        return this.disExposureItem;
    }

    public final DynamicInfo getDynamicInfo() {
        return this.dynamicInfo;
    }

    public final List<C409650Fv6> getExposureItems() {
        return this.exposureItems;
    }

    public final Map<String, String> getInteractionMap() {
        return this.interactionMap;
    }

    public final Map<String, String> getStyleMap() {
        return this.styleMap;
    }

    public final String getTagName() {
        return this.tagName;
    }

    public final BaseProtoNode clone() {
        return new BaseProtoNode(getId(), getSuperNodeId(), this.componentName, this.tagName, this.styleMap, this.attributeMap, this.interactionMap, this.exposureItems, this.disExposureItem, this.dynamicInfo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseProtoNode(String id, String str, String componentName, String tagName, Map<String, String> styleMap, Map<String, String> attributeMap, Map<String, String> interactionMap, List<C409650Fv6> list, C2122108Cy c2122108Cy, DynamicInfo dynamicInfo) {
        super(id, "node", str, 0);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        Intrinsics.checkNotNullParameter(styleMap, "styleMap");
        Intrinsics.checkNotNullParameter(attributeMap, "attributeMap");
        Intrinsics.checkNotNullParameter(interactionMap, "interactionMap");
        Intrinsics.checkNotNullParameter(dynamicInfo, "dynamicInfo");
        this.componentName = componentName;
        this.tagName = tagName;
        this.styleMap = styleMap;
        this.attributeMap = attributeMap;
        this.interactionMap = interactionMap;
        this.exposureItems = list;
        this.disExposureItem = c2122108Cy;
        this.dynamicInfo = dynamicInfo;
    }
}
