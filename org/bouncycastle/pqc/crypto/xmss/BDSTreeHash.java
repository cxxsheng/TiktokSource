package org.bouncycastle.pqc.crypto.xmss;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.Serializable;
import java.util.Stack;
import org.bouncycastle.pqc.crypto.xmss.HashTreeAddress;
import org.bouncycastle.pqc.crypto.xmss.LTreeAddress;
import org.bouncycastle.pqc.crypto.xmss.OTSHashAddress;

/* loaded from: classes41.dex */
public class BDSTreeHash implements Serializable, Cloneable {
    public static final long serialVersionUID = 1;
    public boolean finished;
    public int height;
    public final int initialHeight;
    public boolean initialized;
    public int nextIndex;
    public XMSSNode tailNode;

    public BDSTreeHash(int i) {
        this.initialHeight = i;
    }

    public BDSTreeHash clone() {
        BDSTreeHash bDSTreeHash = new BDSTreeHash(this.initialHeight);
        bDSTreeHash.tailNode = this.tailNode;
        bDSTreeHash.height = this.height;
        bDSTreeHash.nextIndex = this.nextIndex;
        bDSTreeHash.initialized = this.initialized;
        bDSTreeHash.finished = this.finished;
        return bDSTreeHash;
    }

    public int getHeight() {
        return (!this.initialized || this.finished) ? UserPublishActiveness.INVALID_VALUE : this.height;
    }

    public int getIndexLeaf() {
        return this.nextIndex;
    }

    public XMSSNode getTailNode() {
        return this.tailNode;
    }

    public void initialize(int i) {
        this.tailNode = null;
        this.height = this.initialHeight;
        this.nextIndex = i;
        this.initialized = true;
        this.finished = false;
    }

    public boolean isFinished() {
        return this.finished;
    }

    public boolean isInitialized() {
        return this.initialized;
    }

    public void setNode(XMSSNode xMSSNode) {
        this.tailNode = xMSSNode;
        int height = xMSSNode.getHeight();
        this.height = height;
        if (height == this.initialHeight) {
            this.finished = true;
        }
    }

    public void update(Stack<XMSSNode> stack, WOTSPlus wOTSPlus, byte[] bArr, byte[] bArr2, OTSHashAddress oTSHashAddress) {
        if (oTSHashAddress == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (this.finished || !this.initialized) {
            throw new IllegalStateException("finished or not initialized");
        }
        OTSHashAddress.Builder builder = new OTSHashAddress.Builder();
        builder.withLayerAddress(oTSHashAddress.getLayerAddress());
        builder.withTreeAddress(oTSHashAddress.getTreeAddress());
        OTSHashAddress.Builder builder2 = builder;
        builder2.withOTSAddress(this.nextIndex);
        builder2.withChainAddress(oTSHashAddress.getChainAddress());
        builder2.withHashAddress(oTSHashAddress.getHashAddress());
        builder2.withKeyAndMask(oTSHashAddress.getKeyAndMask());
        OTSHashAddress oTSHashAddress2 = (OTSHashAddress) builder2.build();
        LTreeAddress.Builder builder3 = new LTreeAddress.Builder();
        builder3.withLayerAddress(oTSHashAddress2.getLayerAddress());
        builder3.withTreeAddress(oTSHashAddress2.getTreeAddress());
        LTreeAddress.Builder builder4 = builder3;
        builder4.withLTreeAddress(this.nextIndex);
        LTreeAddress lTreeAddress = (LTreeAddress) builder4.build();
        HashTreeAddress.Builder builder5 = new HashTreeAddress.Builder();
        builder5.withLayerAddress(oTSHashAddress2.getLayerAddress());
        builder5.withTreeAddress(oTSHashAddress2.getTreeAddress());
        HashTreeAddress.Builder builder6 = builder5;
        builder6.withTreeIndex(this.nextIndex);
        HashTreeAddress hashTreeAddress = (HashTreeAddress) builder6.build();
        wOTSPlus.importKeys(wOTSPlus.getWOTSPlusSecretKey(bArr2, oTSHashAddress2), bArr);
        XMSSNode xMSSNodeLTree = XMSSNodeUtil.lTree(wOTSPlus, wOTSPlus.getPublicKey(oTSHashAddress2), lTreeAddress);
        while (!stack.isEmpty() && stack.peek().getHeight() == xMSSNodeLTree.getHeight() && stack.peek().getHeight() != this.initialHeight) {
            HashTreeAddress.Builder builder7 = new HashTreeAddress.Builder();
            builder7.withLayerAddress(hashTreeAddress.getLayerAddress());
            builder7.withTreeAddress(hashTreeAddress.getTreeAddress());
            HashTreeAddress.Builder builder8 = builder7;
            builder8.withTreeHeight(hashTreeAddress.getTreeHeight());
            builder8.withTreeIndex((hashTreeAddress.getTreeIndex() - 1) / 2);
            builder8.withKeyAndMask(hashTreeAddress.getKeyAndMask());
            HashTreeAddress hashTreeAddress2 = (HashTreeAddress) builder8.build();
            XMSSNode xMSSNodeRandomizeHash = XMSSNodeUtil.randomizeHash(wOTSPlus, stack.pop(), xMSSNodeLTree, hashTreeAddress2);
            xMSSNodeLTree = new XMSSNode(xMSSNodeRandomizeHash.getHeight() + 1, xMSSNodeRandomizeHash.getValue());
            HashTreeAddress.Builder builder9 = new HashTreeAddress.Builder();
            builder9.withLayerAddress(hashTreeAddress2.getLayerAddress());
            builder9.withTreeAddress(hashTreeAddress2.getTreeAddress());
            HashTreeAddress.Builder builder10 = builder9;
            builder10.withTreeHeight(hashTreeAddress2.getTreeHeight() + 1);
            builder10.withTreeIndex(hashTreeAddress2.getTreeIndex());
            builder10.withKeyAndMask(hashTreeAddress2.getKeyAndMask());
            hashTreeAddress = (HashTreeAddress) builder10.build();
        }
        XMSSNode xMSSNode = this.tailNode;
        if (xMSSNode == null) {
            this.tailNode = xMSSNodeLTree;
        } else if (xMSSNode.getHeight() == xMSSNodeLTree.getHeight()) {
            HashTreeAddress.Builder builder11 = new HashTreeAddress.Builder();
            builder11.withLayerAddress(hashTreeAddress.getLayerAddress());
            builder11.withTreeAddress(hashTreeAddress.getTreeAddress());
            HashTreeAddress.Builder builder12 = builder11;
            builder12.withTreeHeight(hashTreeAddress.getTreeHeight());
            builder12.withTreeIndex((hashTreeAddress.getTreeIndex() - 1) / 2);
            builder12.withKeyAndMask(hashTreeAddress.getKeyAndMask());
            HashTreeAddress hashTreeAddress3 = (HashTreeAddress) builder12.build();
            xMSSNodeLTree = new XMSSNode(this.tailNode.getHeight() + 1, XMSSNodeUtil.randomizeHash(wOTSPlus, this.tailNode, xMSSNodeLTree, hashTreeAddress3).getValue());
            this.tailNode = xMSSNodeLTree;
            HashTreeAddress.Builder builder13 = new HashTreeAddress.Builder();
            builder13.withLayerAddress(hashTreeAddress3.getLayerAddress());
            builder13.withTreeAddress(hashTreeAddress3.getTreeAddress());
            HashTreeAddress.Builder builder14 = builder13;
            builder14.withTreeHeight(hashTreeAddress3.getTreeHeight() + 1);
            builder14.withTreeIndex(hashTreeAddress3.getTreeIndex());
            builder14.withKeyAndMask(hashTreeAddress3.getKeyAndMask());
            builder14.build();
        } else {
            stack.push(xMSSNodeLTree);
        }
        if (this.tailNode.getHeight() == this.initialHeight) {
            this.finished = true;
        } else {
            this.height = xMSSNodeLTree.getHeight();
            this.nextIndex++;
        }
    }
}
