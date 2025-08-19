package com.bytedance.ies.ugc.aweme.evil.node;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class EvilProtoNode extends EvilNode {
    public final Map<String, Object> attributeMap;
    public final List<String> childrenIdList;
    public final Map<String, Object> eventMap;
    public final boolean isStatic;
    public final Map<String, Object> styleMap;
    public final String tagName;

    public final Map<String, Object> getAttributeMap() {
        return this.attributeMap;
    }

    public final List<String> getChildrenIdList() {
        return this.childrenIdList;
    }

    public final Map<String, Object> getEventMap() {
        return this.eventMap;
    }

    public final Map<String, Object> getStyleMap() {
        return this.styleMap;
    }

    public final String getTagName() {
        return this.tagName;
    }

    public final boolean isStatic() {
        return this.isStatic;
    }

    public EvilProtoNode() {
        this("", "", "", "", MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), CollectionsKt__CollectionsKt.emptyList(), false, null);
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.node.EvilNode
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EvilProtoNode(String id, String type, String str, String tagName, Map<String, ? extends Object> styleMap, Map<String, ? extends Object> attributeMap, Map<String, ? extends Object> eventMap, List<String> childrenIdList, boolean z, List<String> list) {
        super(id, type, str, list, 0);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        Intrinsics.checkNotNullParameter(styleMap, "styleMap");
        Intrinsics.checkNotNullParameter(attributeMap, "attributeMap");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        Intrinsics.checkNotNullParameter(childrenIdList, "childrenIdList");
        this.tagName = tagName;
        this.styleMap = styleMap;
        this.attributeMap = attributeMap;
        this.eventMap = eventMap;
        this.childrenIdList = childrenIdList;
        this.isStatic = z;
    }
}
