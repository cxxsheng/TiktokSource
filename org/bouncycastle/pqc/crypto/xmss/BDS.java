package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.pqc.crypto.xmss.HashTreeAddress;
import org.bouncycastle.pqc.crypto.xmss.LTreeAddress;
import org.bouncycastle.pqc.crypto.xmss.OTSHashAddress;

/* loaded from: classes41.dex */
public final class BDS implements Serializable {
    public static final long serialVersionUID = 1;
    public List<XMSSNode> authenticationPath;
    public int index;
    public int k;
    public Map<Integer, XMSSNode> keep;
    public transient int maxIndex;
    public Map<Integer, LinkedList<XMSSNode>> retain;
    public XMSSNode root;
    public Stack<XMSSNode> stack;
    public final List<BDSTreeHash> treeHashInstances;
    public final int treeHeight;
    public boolean used;
    public transient WOTSPlus wotsPlus;

    /* JADX WARN: Multi-variable type inference failed */
    public BDS(BDS bds) {
        this.wotsPlus = new WOTSPlus(bds.wotsPlus.getParams());
        this.treeHeight = bds.treeHeight;
        this.k = bds.k;
        this.root = bds.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(bds.authenticationPath);
        this.retain = new TreeMap();
        for (Integer num : bds.retain.keySet()) {
            this.retain.put(num, bds.retain.get(num).clone());
        }
        Stack<XMSSNode> stack = new Stack<>();
        this.stack = stack;
        stack.addAll(bds.stack);
        this.treeHashInstances = new ArrayList();
        Iterator<BDSTreeHash> it = bds.treeHashInstances.iterator();
        while (it.hasNext()) {
            this.treeHashInstances.add(it.next().clone());
        }
        this.keep = new TreeMap(bds.keep);
        this.index = bds.index;
        this.maxIndex = bds.maxIndex;
        this.used = bds.used;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BDS(BDS bds, int i, ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        this.wotsPlus = new WOTSPlus(new WOTSPlusParameters(aSN1ObjectIdentifier));
        this.treeHeight = bds.treeHeight;
        this.k = bds.k;
        this.root = bds.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(bds.authenticationPath);
        this.retain = new TreeMap();
        for (Integer num : bds.retain.keySet()) {
            this.retain.put(num, bds.retain.get(num).clone());
        }
        Stack<XMSSNode> stack = new Stack<>();
        this.stack = stack;
        stack.addAll(bds.stack);
        this.treeHashInstances = new ArrayList();
        Iterator<BDSTreeHash> it = bds.treeHashInstances.iterator();
        while (it.hasNext()) {
            this.treeHashInstances.add(it.next().clone());
        }
        this.keep = new TreeMap(bds.keep);
        this.index = bds.index;
        this.maxIndex = i;
        this.used = bds.used;
        validate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BDS(BDS bds, ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        this.wotsPlus = new WOTSPlus(new WOTSPlusParameters(aSN1ObjectIdentifier));
        this.treeHeight = bds.treeHeight;
        this.k = bds.k;
        this.root = bds.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(bds.authenticationPath);
        this.retain = new TreeMap();
        for (Integer num : bds.retain.keySet()) {
            this.retain.put(num, bds.retain.get(num).clone());
        }
        Stack<XMSSNode> stack = new Stack<>();
        this.stack = stack;
        stack.addAll(bds.stack);
        this.treeHashInstances = new ArrayList();
        Iterator<BDSTreeHash> it = bds.treeHashInstances.iterator();
        while (it.hasNext()) {
            this.treeHashInstances.add(it.next().clone());
        }
        this.keep = new TreeMap(bds.keep);
        this.index = bds.index;
        this.maxIndex = bds.maxIndex;
        this.used = bds.used;
        validate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BDS(BDS bds, byte[] bArr, byte[] bArr2, OTSHashAddress oTSHashAddress) {
        this.wotsPlus = new WOTSPlus(bds.wotsPlus.getParams());
        this.treeHeight = bds.treeHeight;
        this.k = bds.k;
        this.root = bds.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(bds.authenticationPath);
        this.retain = new TreeMap();
        for (Integer num : bds.retain.keySet()) {
            this.retain.put(num, bds.retain.get(num).clone());
        }
        Stack<XMSSNode> stack = new Stack<>();
        this.stack = stack;
        stack.addAll(bds.stack);
        this.treeHashInstances = new ArrayList();
        Iterator<BDSTreeHash> it = bds.treeHashInstances.iterator();
        while (it.hasNext()) {
            this.treeHashInstances.add(it.next().clone());
        }
        this.keep = new TreeMap(bds.keep);
        this.index = bds.index;
        this.maxIndex = bds.maxIndex;
        this.used = false;
        nextAuthenticationPath(bArr, bArr2, oTSHashAddress);
    }

    public BDS(WOTSPlus wOTSPlus, int i, int i2, int i3) {
        this.wotsPlus = wOTSPlus;
        this.treeHeight = i;
        this.maxIndex = i3;
        this.k = i2;
        if (i2 <= i && i2 >= 2) {
            int i4 = i - i2;
            if (i4 % 2 == 0) {
                this.authenticationPath = new ArrayList();
                this.retain = new TreeMap();
                this.stack = new Stack<>();
                this.treeHashInstances = new ArrayList();
                for (int i5 = 0; i5 < i4; i5++) {
                    this.treeHashInstances.add(new BDSTreeHash(i5));
                }
                this.keep = new TreeMap();
                this.index = 0;
                this.used = false;
                return;
            }
        }
        throw new IllegalArgumentException("illegal value for BDS parameter k");
    }

    public BDS(XMSSParameters xMSSParameters, int i, int i2) {
        this(xMSSParameters.getWOTSPlus(), xMSSParameters.getHeight(), xMSSParameters.getK(), i2);
        this.maxIndex = i;
        this.index = i2;
        this.used = true;
    }

    public BDS(XMSSParameters xMSSParameters, byte[] bArr, byte[] bArr2, OTSHashAddress oTSHashAddress) {
        this(xMSSParameters.getWOTSPlus(), xMSSParameters.getHeight(), xMSSParameters.getK(), (1 << xMSSParameters.getHeight()) - 1);
        initialize(bArr, bArr2, oTSHashAddress);
    }

    public BDS(XMSSParameters xMSSParameters, byte[] bArr, byte[] bArr2, OTSHashAddress oTSHashAddress, int i) {
        this(xMSSParameters.getWOTSPlus(), xMSSParameters.getHeight(), xMSSParameters.getK(), (1 << xMSSParameters.getHeight()) - 1);
        initialize(bArr, bArr2, oTSHashAddress);
        while (this.index < i) {
            nextAuthenticationPath(bArr, bArr2, oTSHashAddress);
            this.used = false;
        }
    }

    private BDSTreeHash getBDSTreeHashInstanceForUpdate() {
        BDSTreeHash bDSTreeHash = null;
        for (BDSTreeHash bDSTreeHash2 : this.treeHashInstances) {
            if (!bDSTreeHash2.isFinished() && bDSTreeHash2.isInitialized() && (bDSTreeHash == null || bDSTreeHash2.getHeight() < bDSTreeHash.getHeight() || (bDSTreeHash2.getHeight() == bDSTreeHash.getHeight() && bDSTreeHash2.getIndexLeaf() < bDSTreeHash.getIndexLeaf()))) {
                bDSTreeHash = bDSTreeHash2;
            }
        }
        return bDSTreeHash;
    }

    private void initialize(byte[] bArr, byte[] bArr2, OTSHashAddress oTSHashAddress) {
        HashTreeAddress hashTreeAddress;
        if (oTSHashAddress == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        LTreeAddress.Builder builder = new LTreeAddress.Builder();
        builder.withLayerAddress(oTSHashAddress.getLayerAddress());
        builder.withTreeAddress(oTSHashAddress.getTreeAddress());
        LTreeAddress lTreeAddress = (LTreeAddress) builder.build();
        HashTreeAddress.Builder builder2 = new HashTreeAddress.Builder();
        builder2.withLayerAddress(oTSHashAddress.getLayerAddress());
        builder2.withTreeAddress(oTSHashAddress.getTreeAddress());
        int i = 0;
        XMSSAddress xMSSAddressBuild = builder2.build();
        while (i < (1 << this.treeHeight)) {
            OTSHashAddress.Builder builder3 = new OTSHashAddress.Builder();
            builder3.withLayerAddress(oTSHashAddress.getLayerAddress());
            builder3.withTreeAddress(oTSHashAddress.getTreeAddress());
            OTSHashAddress.Builder builder4 = builder3;
            builder4.withOTSAddress(i);
            builder4.withChainAddress(oTSHashAddress.getChainAddress());
            builder4.withHashAddress(oTSHashAddress.getHashAddress());
            builder4.withKeyAndMask(oTSHashAddress.getKeyAndMask());
            oTSHashAddress = (OTSHashAddress) builder4.build();
            WOTSPlus wOTSPlus = this.wotsPlus;
            wOTSPlus.importKeys(wOTSPlus.getWOTSPlusSecretKey(bArr2, oTSHashAddress), bArr);
            WOTSPlusPublicKeyParameters publicKey = this.wotsPlus.getPublicKey(oTSHashAddress);
            LTreeAddress.Builder builder5 = new LTreeAddress.Builder();
            builder5.withLayerAddress(lTreeAddress.getLayerAddress());
            builder5.withTreeAddress(lTreeAddress.getTreeAddress());
            LTreeAddress.Builder builder6 = builder5;
            builder6.withLTreeAddress(i);
            builder6.withTreeHeight(lTreeAddress.getTreeHeight());
            builder6.withTreeIndex(lTreeAddress.getTreeIndex());
            builder6.withKeyAndMask(lTreeAddress.getKeyAndMask());
            lTreeAddress = (LTreeAddress) builder6.build();
            XMSSNode xMSSNodeLTree = XMSSNodeUtil.lTree(this.wotsPlus, publicKey, lTreeAddress);
            HashTreeAddress.Builder builder7 = new HashTreeAddress.Builder();
            builder7.withLayerAddress(xMSSAddressBuild.getLayerAddress());
            builder7.withTreeAddress(xMSSAddressBuild.getTreeAddress());
            HashTreeAddress.Builder builder8 = builder7;
            builder8.withTreeIndex(i);
            builder8.withKeyAndMask(xMSSAddressBuild.getKeyAndMask());
            XMSSAddress xMSSAddressBuild2 = builder8.build();
            while (true) {
                hashTreeAddress = (HashTreeAddress) xMSSAddressBuild2;
                if (this.stack.isEmpty() || this.stack.peek().getHeight() != xMSSNodeLTree.getHeight()) {
                    break;
                }
                int height = i / (1 << xMSSNodeLTree.getHeight());
                if (height == 1) {
                    this.authenticationPath.add(xMSSNodeLTree);
                } else {
                    if (height == 3) {
                        if (xMSSNodeLTree.getHeight() < this.treeHeight - this.k) {
                            this.treeHashInstances.get(xMSSNodeLTree.getHeight()).setNode(xMSSNodeLTree);
                        }
                    } else if (height < 3 || (height & 1) != 1) {
                    }
                    if (xMSSNodeLTree.getHeight() >= this.treeHeight - this.k && xMSSNodeLTree.getHeight() <= this.treeHeight - 2) {
                        if (this.retain.get(Integer.valueOf(xMSSNodeLTree.getHeight())) == null) {
                            LinkedList<XMSSNode> linkedList = new LinkedList<>();
                            linkedList.add(xMSSNodeLTree);
                            this.retain.put(Integer.valueOf(xMSSNodeLTree.getHeight()), linkedList);
                        } else {
                            this.retain.get(Integer.valueOf(xMSSNodeLTree.getHeight())).add(xMSSNodeLTree);
                        }
                    }
                }
                HashTreeAddress.Builder builder9 = new HashTreeAddress.Builder();
                builder9.withLayerAddress(hashTreeAddress.getLayerAddress());
                builder9.withTreeAddress(hashTreeAddress.getTreeAddress());
                HashTreeAddress.Builder builder10 = builder9;
                builder10.withTreeHeight(hashTreeAddress.getTreeHeight());
                builder10.withTreeIndex((hashTreeAddress.getTreeIndex() - 1) / 2);
                builder10.withKeyAndMask(hashTreeAddress.getKeyAndMask());
                HashTreeAddress hashTreeAddress2 = (HashTreeAddress) builder10.build();
                XMSSNode xMSSNodeRandomizeHash = XMSSNodeUtil.randomizeHash(this.wotsPlus, this.stack.pop(), xMSSNodeLTree, hashTreeAddress2);
                xMSSNodeLTree = new XMSSNode(xMSSNodeRandomizeHash.getHeight() + 1, xMSSNodeRandomizeHash.getValue());
                HashTreeAddress.Builder builder11 = new HashTreeAddress.Builder();
                builder11.withLayerAddress(hashTreeAddress2.getLayerAddress());
                builder11.withTreeAddress(hashTreeAddress2.getTreeAddress());
                HashTreeAddress.Builder builder12 = builder11;
                builder12.withTreeHeight(hashTreeAddress2.getTreeHeight() + 1);
                builder12.withTreeIndex(hashTreeAddress2.getTreeIndex());
                builder12.withKeyAndMask(hashTreeAddress2.getKeyAndMask());
                xMSSAddressBuild2 = builder12.build();
            }
            this.stack.push(xMSSNodeLTree);
            i++;
            xMSSAddressBuild = hashTreeAddress;
        }
        this.root = this.stack.pop();
    }

    private void nextAuthenticationPath(byte[] bArr, byte[] bArr2, OTSHashAddress oTSHashAddress) {
        List<XMSSNode> list;
        XMSSNode xMSSNodeRemoveFirst;
        OTSHashAddress oTSHashAddress2 = oTSHashAddress;
        if (oTSHashAddress2 == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (this.used) {
            throw new IllegalStateException("index already used");
        }
        int i = this.index;
        if (i > this.maxIndex - 1) {
            throw new IllegalStateException("index out of bounds");
        }
        int iCalculateTau = XMSSUtil.calculateTau(i, this.treeHeight);
        if (((this.index >> (iCalculateTau + 1)) & 1) == 0 && iCalculateTau < this.treeHeight - 1) {
            this.keep.put(Integer.valueOf(iCalculateTau), this.authenticationPath.get(iCalculateTau));
        }
        LTreeAddress.Builder builder = new LTreeAddress.Builder();
        builder.withLayerAddress(oTSHashAddress2.getLayerAddress());
        builder.withTreeAddress(oTSHashAddress2.getTreeAddress());
        LTreeAddress lTreeAddress = (LTreeAddress) builder.build();
        HashTreeAddress.Builder builder2 = new HashTreeAddress.Builder();
        builder2.withLayerAddress(oTSHashAddress2.getLayerAddress());
        builder2.withTreeAddress(oTSHashAddress2.getTreeAddress());
        XMSSAddress xMSSAddressBuild = builder2.build();
        if (iCalculateTau == 0) {
            OTSHashAddress.Builder builder3 = new OTSHashAddress.Builder();
            builder3.withLayerAddress(oTSHashAddress2.getLayerAddress());
            builder3.withTreeAddress(oTSHashAddress2.getTreeAddress());
            OTSHashAddress.Builder builder4 = builder3;
            builder4.withOTSAddress(this.index);
            builder4.withChainAddress(oTSHashAddress2.getChainAddress());
            builder4.withHashAddress(oTSHashAddress2.getHashAddress());
            builder4.withKeyAndMask(oTSHashAddress2.getKeyAndMask());
            oTSHashAddress2 = (OTSHashAddress) builder4.build();
            WOTSPlus wOTSPlus = this.wotsPlus;
            wOTSPlus.importKeys(wOTSPlus.getWOTSPlusSecretKey(bArr2, oTSHashAddress2), bArr);
            WOTSPlusPublicKeyParameters publicKey = this.wotsPlus.getPublicKey(oTSHashAddress2);
            LTreeAddress.Builder builder5 = new LTreeAddress.Builder();
            builder5.withLayerAddress(lTreeAddress.getLayerAddress());
            builder5.withTreeAddress(lTreeAddress.getTreeAddress());
            LTreeAddress.Builder builder6 = builder5;
            builder6.withLTreeAddress(this.index);
            builder6.withTreeHeight(lTreeAddress.getTreeHeight());
            builder6.withTreeIndex(lTreeAddress.getTreeIndex());
            builder6.withKeyAndMask(lTreeAddress.getKeyAndMask());
            this.authenticationPath.set(0, XMSSNodeUtil.lTree(this.wotsPlus, publicKey, (LTreeAddress) builder6.build()));
        } else {
            HashTreeAddress.Builder builder7 = new HashTreeAddress.Builder();
            builder7.withLayerAddress(xMSSAddressBuild.getLayerAddress());
            builder7.withTreeAddress(xMSSAddressBuild.getTreeAddress());
            HashTreeAddress.Builder builder8 = builder7;
            int i2 = iCalculateTau - 1;
            builder8.withTreeHeight(i2);
            builder8.withTreeIndex(this.index >> iCalculateTau);
            builder8.withKeyAndMask(xMSSAddressBuild.getKeyAndMask());
            XMSSAddress xMSSAddressBuild2 = builder8.build();
            WOTSPlus wOTSPlus2 = this.wotsPlus;
            wOTSPlus2.importKeys(wOTSPlus2.getWOTSPlusSecretKey(bArr2, oTSHashAddress2), bArr);
            XMSSNode xMSSNodeRandomizeHash = XMSSNodeUtil.randomizeHash(this.wotsPlus, this.authenticationPath.get(i2), this.keep.get(Integer.valueOf(i2)), xMSSAddressBuild2);
            this.authenticationPath.set(iCalculateTau, new XMSSNode(xMSSNodeRandomizeHash.getHeight() + 1, xMSSNodeRandomizeHash.getValue()));
            this.keep.remove(Integer.valueOf(i2));
            for (int i3 = 0; i3 < iCalculateTau; i3++) {
                if (i3 < this.treeHeight - this.k) {
                    list = this.authenticationPath;
                    xMSSNodeRemoveFirst = this.treeHashInstances.get(i3).getTailNode();
                } else {
                    list = this.authenticationPath;
                    xMSSNodeRemoveFirst = this.retain.get(Integer.valueOf(i3)).removeFirst();
                }
                list.set(i3, xMSSNodeRemoveFirst);
            }
            int iMin = Math.min(iCalculateTau, this.treeHeight - this.k);
            for (int i4 = 0; i4 < iMin; i4++) {
                int i5 = this.index + 1 + ((1 << i4) * 3);
                if (i5 < (1 << this.treeHeight)) {
                    this.treeHashInstances.get(i4).initialize(i5);
                }
            }
        }
        for (int i6 = 0; i6 < ((this.treeHeight - this.k) >> 1); i6++) {
            BDSTreeHash bDSTreeHashInstanceForUpdate = getBDSTreeHashInstanceForUpdate();
            if (bDSTreeHashInstanceForUpdate != null) {
                bDSTreeHashInstanceForUpdate.update(this.stack, this.wotsPlus, bArr, bArr2, oTSHashAddress2);
            }
        }
        this.index++;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.maxIndex = objectInputStream.available() != 0 ? objectInputStream.readInt() : (1 << this.treeHeight) - 1;
        int i = this.maxIndex;
        if (i > (1 << this.treeHeight) - 1 || this.index > i + 1 || objectInputStream.available() != 0) {
            throw new IOException("inconsistent BDS data detected");
        }
    }

    private void validate() {
        if (this.authenticationPath == null) {
            throw new IllegalStateException("authenticationPath == null");
        }
        if (this.retain == null) {
            throw new IllegalStateException("retain == null");
        }
        if (this.stack == null) {
            throw new IllegalStateException("stack == null");
        }
        if (this.treeHashInstances == null) {
            throw new IllegalStateException("treeHashInstances == null");
        }
        if (this.keep == null) {
            throw new IllegalStateException("keep == null");
        }
        if (!XMSSUtil.isIndexValid(this.treeHeight, this.index)) {
            throw new IllegalStateException("index in BDS state out of bounds");
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(this.maxIndex);
    }

    public List<XMSSNode> getAuthenticationPath() {
        ArrayList arrayList = new ArrayList();
        Iterator<XMSSNode> it = this.authenticationPath.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public int getIndex() {
        return this.index;
    }

    public int getMaxIndex() {
        return this.maxIndex;
    }

    public BDS getNextState(byte[] bArr, byte[] bArr2, OTSHashAddress oTSHashAddress) {
        return new BDS(this, bArr, bArr2, oTSHashAddress);
    }

    public XMSSNode getRoot() {
        return this.root;
    }

    public int getTreeHeight() {
        return this.treeHeight;
    }

    public boolean isUsed() {
        return this.used;
    }

    public void markUsed() {
        this.used = true;
    }

    public BDS withMaxIndex(int i, ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        return new BDS(this, i, aSN1ObjectIdentifier);
    }

    public BDS withWOTSDigest(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        return new BDS(this, aSN1ObjectIdentifier);
    }
}
