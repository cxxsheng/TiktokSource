package com.bytedance.locallife.tempo2.node;

import X.C1759050vlc;
import X.C1759060vld;
import X.C1870700yfh;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.locallife.tempo2.yoga.ext.TempoUnit;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class StretchNode {
    public Map<String, Object> attributeMap;
    public int childIndex;
    public final List<String> childrenIdList;
    public final String componentName;
    public C1759060vld disExposureItem;
    public List<C1759050vlc> exposureItems;
    public final String id;
    public final String instanceId;
    public Map<String, Object> interactionMap;
    public final boolean isComponentRoot;
    public boolean lazyBuildView;
    public final Map<String, Object> nodeContext;
    public final String parentId;
    public final BaseProtoNode protoNode;
    public Map<String, TempoUnit> styleCacheUnitMap;
    public Map<String, Object> styleMap;

    public final StretchNode copy(BaseProtoNode baseProtoNode, String id, String str, Map<String, Object> nodeContext, boolean z, String instanceId, String componentName) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(nodeContext, "nodeContext");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        return new StretchNode(baseProtoNode, id, str, nodeContext, z, instanceId, componentName);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StretchNode)) {
            return false;
        }
        StretchNode stretchNode = (StretchNode) obj;
        return Intrinsics.areEqual(this.protoNode, stretchNode.protoNode) && Intrinsics.areEqual(this.id, stretchNode.id) && Intrinsics.areEqual(this.parentId, stretchNode.parentId) && Intrinsics.areEqual(this.nodeContext, stretchNode.nodeContext) && this.isComponentRoot == stretchNode.isComponentRoot && Intrinsics.areEqual(this.instanceId, stretchNode.instanceId) && Intrinsics.areEqual(this.componentName, stretchNode.componentName);
    }

    public int hashCode() {
        BaseProtoNode baseProtoNode = this.protoNode;
        int iHashCode = (((baseProtoNode == null ? 0 : baseProtoNode.hashCode()) * 31) + this.id.hashCode()) * 31;
        String str = this.parentId;
        return ((((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.nodeContext.hashCode()) * 31) + (this.isComponentRoot ? 1231 : 1237)) * 31) + this.instanceId.hashCode()) * 31) + this.componentName.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StretchNode(protoNode=");
        sb.append(this.protoNode);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", parentId=");
        sb.append(this.parentId);
        sb.append(", nodeContext=");
        sb.append(this.nodeContext);
        sb.append(", isComponentRoot=");
        sb.append(this.isComponentRoot);
        sb.append(", instanceId=");
        sb.append(this.instanceId);
        sb.append(", componentName=");
        sb.append(this.componentName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> getAttributeMap() {
        return this.attributeMap;
    }

    public final int getChildIndex() {
        return this.childIndex;
    }

    public final List<String> getChildrenIdList() {
        return this.childrenIdList;
    }

    public final String getComponentName() {
        return this.componentName;
    }

    public final C1759060vld getDisExposureItem() {
        return this.disExposureItem;
    }

    public final List<C1759050vlc> getExposureItems() {
        return this.exposureItems;
    }

    public final String getId() {
        return this.id;
    }

    public final String getInstanceId() {
        return this.instanceId;
    }

    public final Map<String, Object> getInteractionMap() {
        return this.interactionMap;
    }

    public final boolean getLazyBuildView() {
        return this.lazyBuildView;
    }

    public final Map<String, Object> getNodeContext() {
        return this.nodeContext;
    }

    public final String getParentId() {
        return this.parentId;
    }

    public final BaseProtoNode getProtoNode() {
        return this.protoNode;
    }

    public final Map<String, Object> getStyleMap() {
        return this.styleMap;
    }

    public final boolean isComponentRoot() {
        return this.isComponentRoot;
    }

    public final String getTagName() {
        String tagName;
        BaseProtoNode baseProtoNode = this.protoNode;
        if (baseProtoNode == null || (tagName = baseProtoNode.getTagName()) == null) {
            return "";
        }
        return tagName;
    }

    public final void setChildIndex(int i) {
        this.childIndex = i;
    }

    public final void setDisExposureItem(C1759060vld c1759060vld) {
        this.disExposureItem = c1759060vld;
    }

    public final void setLazyBuildView(boolean z) {
        this.lazyBuildView = z;
    }

    public final void setAttributeMap(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.attributeMap = map;
    }

    public final void setExposureItems(List<C1759050vlc> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.exposureItems = list;
    }

    public final void setInteractionMap(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.interactionMap = map;
    }

    public final void setStyleMap(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.styleMap = map;
    }

    public final void addChild(StretchNode childNode) {
        Intrinsics.checkNotNullParameter(childNode, "childNode");
        childNode.childIndex = UserPublishActiveness.INVALID_VALUE - this.childrenIdList.size();
        this.childrenIdList.add(childNode.id);
    }

    public final StretchNode cloneNode(boolean z) {
        StretchNode stretchNode = new StretchNode(this.protoNode, this.id, this.parentId, this.nodeContext, this.isComponentRoot, this.instanceId, this.componentName);
        stretchNode.childIndex = this.childIndex;
        stretchNode.lazyBuildView = this.lazyBuildView;
        if (z) {
            stretchNode.childrenIdList.addAll(this.childrenIdList);
            stretchNode.childIndex = this.childIndex;
            stretchNode.exposureItems = this.exposureItems;
            stretchNode.attributeMap = this.attributeMap;
            stretchNode.interactionMap = this.interactionMap;
            stretchNode.styleMap = this.styleMap;
        }
        return stretchNode;
    }

    public final TempoUnit getStyleWithUnit(String key, NodeHolder nodeHolder, TempoTemplateCard card) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(nodeHolder, "nodeHolder");
        Intrinsics.checkNotNullParameter(card, "card");
        TempoUnit tempoUnit = this.styleCacheUnitMap.get(key);
        if (tempoUnit != null) {
            return tempoUnit;
        }
        TempoUnit tempoUnitLJFF = C1870700yfh.LJFF(this.styleMap.get(key), key, this, nodeHolder, card);
        if (tempoUnitLJFF != null) {
            this.styleCacheUnitMap.put(key, tempoUnitLJFF);
        }
        return tempoUnitLJFF;
    }

    public StretchNode(BaseProtoNode baseProtoNode, String id, String str, Map<String, Object> nodeContext, boolean z, String instanceId, String componentName) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(nodeContext, "nodeContext");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        this.protoNode = baseProtoNode;
        this.id = id;
        this.parentId = str;
        this.nodeContext = nodeContext;
        this.isComponentRoot = z;
        this.instanceId = instanceId;
        this.componentName = componentName;
        this.childIndex = UserPublishActiveness.INVALID_VALUE;
        this.childrenIdList = new ArrayList();
        this.interactionMap = new LinkedHashMap();
        this.styleMap = new LinkedHashMap();
        this.attributeMap = new LinkedHashMap();
        this.exposureItems = new ArrayList();
        this.styleCacheUnitMap = new LinkedHashMap();
    }
}
