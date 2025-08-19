package com.bytedance.locallife.tempo2.node;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class ProtoNode {
    public final String id;
    public int indexOfPostOrder;
    public final String superNodeId;
    public final String type;

    public final String getId() {
        return this.id;
    }

    public final int getIndexOfPostOrder() {
        return this.indexOfPostOrder;
    }

    public final String getSuperNodeId() {
        return this.superNodeId;
    }

    public final String getType() {
        return this.type;
    }

    public final void setIndexOfPostOrder(int i) {
        this.indexOfPostOrder = i;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ProtoNode) || this.indexOfPostOrder != ((ProtoNode) obj).indexOfPostOrder) {
            return false;
        }
        return true;
    }

    public ProtoNode(String id, String type, String str, int i) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = id;
        this.type = type;
        this.superNodeId = str;
        this.indexOfPostOrder = i;
    }
}
