package com.lynx.tasm.behavior;

import android.util.SparseArray;
import com.lynx.tasm.behavior.shadow.ShadowNode;

/* loaded from: classes46.dex */
public class ShadowNodeRegistry {
    public final SparseArray<ShadowNode> mShadowNodeList = new SparseArray<>();

    public SparseArray<ShadowNode> getAllNodes() {
        return this.mShadowNodeList;
    }

    public void addNode(ShadowNode shadowNode) {
        this.mShadowNodeList.put(shadowNode.getSignature(), shadowNode);
    }

    public ShadowNode getNode(int i) {
        return this.mShadowNodeList.get(i);
    }

    public ShadowNode removeNode(int i) {
        ShadowNode shadowNode = this.mShadowNodeList.get(i);
        this.mShadowNodeList.remove(i);
        return shadowNode;
    }
}
