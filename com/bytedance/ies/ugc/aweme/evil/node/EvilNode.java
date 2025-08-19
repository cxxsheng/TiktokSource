package com.bytedance.ies.ugc.aweme.evil.node;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class EvilNode {
    public final String id;
    public int indexOfPostOrder;
    public final List<String> postOrderArray;
    public final String superNodeId;
    public final String type;

    public final String getId() {
        return this.id;
    }

    public final int getIndexOfPostOrder() {
        return this.indexOfPostOrder;
    }

    public final List<String> getPostOrderArray() {
        return this.postOrderArray;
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
        if (!(obj instanceof EvilNode) || this.indexOfPostOrder != ((EvilNode) obj).indexOfPostOrder) {
            return false;
        }
        return true;
    }

    public EvilNode(String id, String type, String str, List<String> list, int i) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = id;
        this.type = type;
        this.superNodeId = str;
        this.postOrderArray = list;
        this.indexOfPostOrder = i;
    }
}
