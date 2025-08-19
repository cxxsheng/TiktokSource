package com.bytedance.ies.ugc.aweme.evil.node;

import X.C1870710yfi;
import com.bytedance.ies.ugc.aweme.evil.yoga.ext.TempoUnit;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class EvilStretchNode {
    public Map<String, Object> attributeMap;
    public int childIndex;
    public List<String> childrenIdList;
    public String id;
    public boolean lazyBuildView;
    public Map<Object, Object> nodeData;
    public EvilProtoNode protoNode;
    public final Map<String, TempoUnit> styleCacheUnitMap;
    public Map<String, Object> styleMap;
    public String superNodeId;

    public final EvilStretchNode copy(EvilProtoNode evilProtoNode, String id, String str, Map<Object, Object> nodeData) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(nodeData, "nodeData");
        return new EvilStretchNode(evilProtoNode, id, str, nodeData);
    }

    public int hashCode() {
        EvilProtoNode evilProtoNode = this.protoNode;
        int iHashCode = (evilProtoNode != null ? evilProtoNode.hashCode() : 0) * 31;
        String str = this.id;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.superNodeId;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Map<Object, Object> map = this.nodeData;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EvilStretchNode(protoNode=");
        sb.append(this.protoNode);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", superNodeId=");
        sb.append(this.superNodeId);
        sb.append(", nodeData=");
        sb.append(this.nodeData);
        sb.append(")");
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

    public final String getId() {
        return this.id;
    }

    public final boolean getLazyBuildView() {
        return this.lazyBuildView;
    }

    public final Map<Object, Object> getNodeData() {
        return this.nodeData;
    }

    public final EvilProtoNode getProtoNode() {
        return this.protoNode;
    }

    public final Map<String, Object> getStyleMap() {
        return this.styleMap;
    }

    public final String getSuperNodeId() {
        return this.superNodeId;
    }

    public final void onDestroy() {
        this.nodeData.clear();
    }

    public EvilStretchNode() {
        this(null, "", "", new LinkedHashMap());
    }

    public final Map<String, Object> getEventMap() {
        Map<String, Object> eventMap;
        EvilProtoNode evilProtoNode = this.protoNode;
        if (evilProtoNode != null && (eventMap = evilProtoNode.getEventMap()) != null) {
            return eventMap;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public final String getTagName() {
        String tagName;
        EvilProtoNode evilProtoNode = this.protoNode;
        if (evilProtoNode != null && (tagName = evilProtoNode.getTagName()) != null) {
            return tagName;
        }
        return "";
    }

    public final void setChildIndex(int i) {
        this.childIndex = i;
    }

    public final void setLazyBuildView(boolean z) {
        this.lazyBuildView = z;
    }

    public final void setProtoNode(EvilProtoNode evilProtoNode) {
        this.protoNode = evilProtoNode;
    }

    public final void setSuperNodeId(String str) {
        this.superNodeId = str;
    }

    public final void setAttributeMap(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.attributeMap = map;
    }

    public final void setChildrenIdList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.childrenIdList = list;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setNodeData(Map<Object, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.nodeData = map;
    }

    public final void setStyleMap(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.styleMap = map;
    }

    public final TempoUnit getStyleWithUnit(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        TempoUnit tempoUnit = this.styleCacheUnitMap.get(key);
        if (tempoUnit != null) {
            return tempoUnit;
        }
        TempoUnit tempoUnitLIZLLL = C1870710yfi.LIZLLL(this.styleMap.get(key));
        this.styleCacheUnitMap.put(key, tempoUnitLIZLLL);
        return tempoUnitLIZLLL;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof EvilStretchNode)) {
            return false;
        }
        EvilStretchNode evilStretchNode = (EvilStretchNode) obj;
        if (!Intrinsics.areEqual(this.attributeMap, evilStretchNode.attributeMap)) {
            this.attributeMap.remove("clipsToBounds");
            evilStretchNode.attributeMap.remove("clipsToBounds");
            if (Intrinsics.areEqual(getTagName(), "custom-text")) {
                Map[] mapArr = {this.attributeMap, evilStretchNode.attributeMap};
                int i = 0;
                do {
                    Map map = mapArr[i];
                    map.remove("tssext");
                    map.remove("text");
                    i++;
                } while (i < 2);
            }
            if (!Intrinsics.areEqual(this.attributeMap, evilStretchNode.attributeMap)) {
                return false;
            }
        }
        if (!Intrinsics.areEqual(this.styleMap, evilStretchNode.styleMap)) {
            if (Intrinsics.areEqual(getTagName(), "custom-text")) {
                Map[] mapArr2 = {this.styleMap, evilStretchNode.styleMap};
                int i2 = 0;
                do {
                    mapArr2[i2].remove("color");
                    i2++;
                } while (i2 < 2);
            }
            if (Intrinsics.areEqual(getTagName(), "inline-text")) {
                Map[] mapArr3 = {this.styleMap, evilStretchNode.styleMap};
                int i3 = 0;
                do {
                    Map map2 = mapArr3[i3];
                    map2.remove("text-overflow");
                    map2.remove("margin-top");
                    map2.remove("margin-bottom");
                    map2.remove("margin-bottom");
                    map2.remove("align-self");
                    map2.remove("padding-left");
                    map2.remove("padding-top");
                    map2.remove("padding-right");
                    map2.remove("padding-bottom");
                    map2.remove("border-color");
                    map2.remove("border-radius");
                    map2.remove("border-width");
                    map2.remove("border-style");
                    map2.remove("text-align");
                    i3++;
                } while (i3 < 2);
            }
            if (!Intrinsics.areEqual(this.styleMap, evilStretchNode.styleMap)) {
                return false;
            }
        }
        if (!Intrinsics.areEqual(this.protoNode, evilStretchNode.protoNode) || !Intrinsics.areEqual(this.id, evilStretchNode.id) || !Intrinsics.areEqual(this.superNodeId, evilStretchNode.superNodeId) || !Intrinsics.areEqual(this.nodeData, evilStretchNode.nodeData) || !Intrinsics.areEqual(getTagName(), evilStretchNode.getTagName()) || !Intrinsics.areEqual(getEventMap(), evilStretchNode.getEventMap()) || this.childIndex != evilStretchNode.childIndex || !Intrinsics.areEqual(this.styleMap, evilStretchNode.styleMap) || !Intrinsics.areEqual(this.attributeMap, evilStretchNode.attributeMap) || !Intrinsics.areEqual(this.childrenIdList, evilStretchNode.childrenIdList)) {
            return false;
        }
        return true;
    }

    public EvilStretchNode(EvilProtoNode evilProtoNode, String id, String str, Map<Object, Object> nodeData) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(nodeData, "nodeData");
        this.protoNode = evilProtoNode;
        this.id = id;
        this.superNodeId = str;
        this.nodeData = nodeData;
        this.childIndex = UserPublishActiveness.INVALID_VALUE;
        this.styleMap = new LinkedHashMap();
        this.styleCacheUnitMap = new LinkedHashMap();
        this.attributeMap = new LinkedHashMap();
        this.childrenIdList = new ArrayList();
    }
}
