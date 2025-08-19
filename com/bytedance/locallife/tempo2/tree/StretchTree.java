package com.bytedance.locallife.tempo2.tree;

import com.bytedance.locallife.tempo2.node.StretchNode;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class StretchTree {
    public final boolean hasExposureItems;
    public final Map<String, StretchNode> nodeMap;
    public final String rootId;

    public final boolean getHasExposureItems() {
        return this.hasExposureItems;
    }

    public final Map<String, StretchNode> getNodeMap() {
        return this.nodeMap;
    }

    public final String getRootId() {
        return this.rootId;
    }

    public StretchTree(Map<String, StretchNode> nodeMap, String rootId, boolean z) {
        Intrinsics.checkNotNullParameter(nodeMap, "nodeMap");
        Intrinsics.checkNotNullParameter(rootId, "rootId");
        this.nodeMap = nodeMap;
        this.rootId = rootId;
        this.hasExposureItems = z;
    }
}
