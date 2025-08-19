package com.bytedance.locallife.tempo2.node;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ProtoRepeatNode extends ProtoNode {
    public List<String> bodyPostOrderArray;
    public final String bodyRootNodeId;
    public final String forStr;
    public final String indexName;
    public final boolean isScript;
    public final String itemName;

    public final List<String> getBodyPostOrderArray() {
        return this.bodyPostOrderArray;
    }

    public final String getBodyRootNodeId() {
        return this.bodyRootNodeId;
    }

    public final String getForStr() {
        return this.forStr;
    }

    public final String getIndexName() {
        return this.indexName;
    }

    public final String getItemName() {
        return this.itemName;
    }

    public final boolean isScript() {
        return this.isScript;
    }

    public final void setBodyPostOrderArray(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bodyPostOrderArray = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProtoRepeatNode(String id, String str, String forStr, boolean z, String itemName, String indexName, String bodyRootNodeId, List<String> bodyPostOrderArray) {
        super(id, "repeat", str, 0);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(forStr, "forStr");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(indexName, "indexName");
        Intrinsics.checkNotNullParameter(bodyRootNodeId, "bodyRootNodeId");
        Intrinsics.checkNotNullParameter(bodyPostOrderArray, "bodyPostOrderArray");
        this.forStr = forStr;
        this.isScript = z;
        this.itemName = itemName;
        this.indexName = indexName;
        this.bodyRootNodeId = bodyRootNodeId;
        this.bodyPostOrderArray = bodyPostOrderArray;
    }
}
