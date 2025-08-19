package com.bytedance.locallife.tempo2.tree;

import com.bytedance.locallife.tempo2.node.ProtoNode;
import com.bytedance.locallife.tempo2.view.css.Css;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TreeStruct {
    public final Css css;
    public final Map<String, Object> defaultData;
    public final Map<String, Object> defaultProps;
    public final Map<String, ProtoNode> nodeMap;
    public final List<String> postOrderArray;
    public final String rootNodeId;

    public final Css getCss() {
        return this.css;
    }

    public final Map<String, Object> getDefaultData() {
        return this.defaultData;
    }

    public final Map<String, Object> getDefaultProps() {
        return this.defaultProps;
    }

    public final Map<String, ProtoNode> getNodeMap() {
        return this.nodeMap;
    }

    public final List<String> getPostOrderArray() {
        return this.postOrderArray;
    }

    public final String getRootNodeId() {
        return this.rootNodeId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TreeStruct(Map<String, ? extends ProtoNode> nodeMap, Css css, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, String rootNodeId, List<String> postOrderArray) {
        Intrinsics.checkNotNullParameter(nodeMap, "nodeMap");
        Intrinsics.checkNotNullParameter(rootNodeId, "rootNodeId");
        Intrinsics.checkNotNullParameter(postOrderArray, "postOrderArray");
        this.nodeMap = nodeMap;
        this.css = css;
        this.defaultProps = map;
        this.defaultData = map2;
        this.rootNodeId = rootNodeId;
        this.postOrderArray = postOrderArray;
    }
}
