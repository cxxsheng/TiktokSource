package com.bytedance.locallife.tempo2.tree;

import com.bytedance.locallife.tempo2.node.BaseProtoNode;
import com.bytedance.locallife.tempo2.node.ProtoComponentNode;
import com.bytedance.locallife.tempo2.node.ProtoIfNode;
import com.bytedance.locallife.tempo2.node.ProtoNode;
import com.bytedance.locallife.tempo2.node.ProtoRepeatNode;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ProtoTree {
    public int index;
    public final TreeStruct mainTree;
    public final String scriptRawStr;
    public final Map<String, TreeStruct> subTrees;
    public String uniqueID;
    public final String uuid;

    public final TreeStruct getMainTree() {
        return this.mainTree;
    }

    public final String getScriptRawStr() {
        return this.scriptRawStr;
    }

    public final Map<String, TreeStruct> getSubTrees() {
        return this.subTrees;
    }

    public final String getUniqueID() {
        return this.uniqueID;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final void setUniqueID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uniqueID = str;
    }

    private final void nodeIndex(List<String> list, Map<String, ? extends ProtoNode> map) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ProtoNode protoNode = map.get(it.next());
            if (protoNode instanceof BaseProtoNode) {
                int i = this.index;
                this.index = i + 1;
                protoNode.setIndexOfPostOrder(i);
            } else if (protoNode instanceof ProtoComponentNode) {
                int i2 = this.index;
                this.index = i2 + 1;
                protoNode.setIndexOfPostOrder(i2);
            } else if (protoNode instanceof ProtoIfNode) {
                ProtoIfNode protoIfNode = (ProtoIfNode) protoNode;
                nodeIndex(protoIfNode.getConsequentPostOrderArray(), map);
                nodeIndex(protoIfNode.getAlternatePostOrderArray(), map);
                int i3 = this.index;
                this.index = i3 + 1;
                protoNode.setIndexOfPostOrder(i3);
            } else if (protoNode instanceof ProtoRepeatNode) {
                nodeIndex(((ProtoRepeatNode) protoNode).getBodyPostOrderArray(), map);
                int i4 = this.index;
                this.index = i4 + 1;
                protoNode.setIndexOfPostOrder(i4);
            }
        }
    }

    public ProtoTree(String uuid, TreeStruct mainTree, String scriptRawStr, Map<String, TreeStruct> subTrees) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(mainTree, "mainTree");
        Intrinsics.checkNotNullParameter(scriptRawStr, "scriptRawStr");
        Intrinsics.checkNotNullParameter(subTrees, "subTrees");
        this.uuid = uuid;
        this.mainTree = mainTree;
        this.scriptRawStr = scriptRawStr;
        this.subTrees = subTrees;
        nodeIndex(mainTree.getPostOrderArray(), mainTree.getNodeMap());
        for (Map.Entry<String, TreeStruct> entry : subTrees.entrySet()) {
            nodeIndex(entry.getValue().getPostOrderArray(), entry.getValue().getNodeMap());
        }
        this.uniqueID = this.uuid;
    }
}
