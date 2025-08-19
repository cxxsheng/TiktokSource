package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.pqc.crypto.xmss.HashTreeAddress;
import org.bouncycastle.pqc.crypto.xmss.LTreeAddress;

/* loaded from: classes41.dex */
public class XMSSVerifierUtil {
    public static XMSSNode getRootNodeFromSignature(WOTSPlus wOTSPlus, int i, byte[] bArr, XMSSReducedSignature xMSSReducedSignature, OTSHashAddress oTSHashAddress, int i2) {
        if (bArr.length != wOTSPlus.getParams().getTreeDigestSize()) {
            throw new IllegalArgumentException("size of messageDigest needs to be equal to size of digest");
        }
        if (xMSSReducedSignature == null) {
            throw new NullPointerException("signature == null");
        }
        if (oTSHashAddress == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        LTreeAddress.Builder builder = new LTreeAddress.Builder();
        builder.withLayerAddress(oTSHashAddress.getLayerAddress());
        builder.withTreeAddress(oTSHashAddress.getTreeAddress());
        LTreeAddress.Builder builder2 = builder;
        builder2.withLTreeAddress(oTSHashAddress.getOTSAddress());
        LTreeAddress lTreeAddress = (LTreeAddress) builder2.build();
        HashTreeAddress.Builder builder3 = new HashTreeAddress.Builder();
        builder3.withLayerAddress(oTSHashAddress.getLayerAddress());
        builder3.withTreeAddress(oTSHashAddress.getTreeAddress());
        HashTreeAddress.Builder builder4 = builder3;
        builder4.withTreeIndex(oTSHashAddress.getOTSAddress());
        HashTreeAddress hashTreeAddress = (HashTreeAddress) builder4.build();
        XMSSNode[] xMSSNodeArr = new XMSSNode[2];
        xMSSNodeArr[0] = XMSSNodeUtil.lTree(wOTSPlus, wOTSPlus.getPublicKeyFromSignature(bArr, xMSSReducedSignature.getWOTSPlusSignature(), oTSHashAddress), lTreeAddress);
        for (int i3 = 0; i3 < i; i3++) {
            HashTreeAddress.Builder builder5 = new HashTreeAddress.Builder();
            builder5.withLayerAddress(hashTreeAddress.getLayerAddress());
            builder5.withTreeAddress(hashTreeAddress.getTreeAddress());
            HashTreeAddress.Builder builder6 = builder5;
            builder6.withTreeHeight(i3);
            builder6.withTreeIndex(hashTreeAddress.getTreeIndex());
            builder6.withKeyAndMask(hashTreeAddress.getKeyAndMask());
            HashTreeAddress hashTreeAddress2 = (HashTreeAddress) builder6.build();
            if (Math.floor(i2 / (1 << i3)) % 2.0d == 0.0d) {
                HashTreeAddress.Builder builder7 = new HashTreeAddress.Builder();
                builder7.withLayerAddress(hashTreeAddress2.getLayerAddress());
                builder7.withTreeAddress(hashTreeAddress2.getTreeAddress());
                HashTreeAddress.Builder builder8 = builder7;
                builder8.withTreeHeight(hashTreeAddress2.getTreeHeight());
                builder8.withTreeIndex(hashTreeAddress2.getTreeIndex() / 2);
                builder8.withKeyAndMask(hashTreeAddress2.getKeyAndMask());
                hashTreeAddress = (HashTreeAddress) builder8.build();
                XMSSNode xMSSNodeRandomizeHash = XMSSNodeUtil.randomizeHash(wOTSPlus, xMSSNodeArr[0], xMSSReducedSignature.getAuthPath().get(i3), hashTreeAddress);
                xMSSNodeArr[1] = xMSSNodeRandomizeHash;
                xMSSNodeArr[1] = new XMSSNode(xMSSNodeRandomizeHash.getHeight() + 1, xMSSNodeArr[1].getValue());
            } else {
                HashTreeAddress.Builder builder9 = new HashTreeAddress.Builder();
                builder9.withLayerAddress(hashTreeAddress2.getLayerAddress());
                builder9.withTreeAddress(hashTreeAddress2.getTreeAddress());
                HashTreeAddress.Builder builder10 = builder9;
                builder10.withTreeHeight(hashTreeAddress2.getTreeHeight());
                builder10.withTreeIndex((hashTreeAddress2.getTreeIndex() - 1) / 2);
                builder10.withKeyAndMask(hashTreeAddress2.getKeyAndMask());
                hashTreeAddress = (HashTreeAddress) builder10.build();
                XMSSNode xMSSNodeRandomizeHash2 = XMSSNodeUtil.randomizeHash(wOTSPlus, xMSSReducedSignature.getAuthPath().get(i3), xMSSNodeArr[0], hashTreeAddress);
                xMSSNodeArr[1] = xMSSNodeRandomizeHash2;
                xMSSNodeArr[1] = new XMSSNode(xMSSNodeRandomizeHash2.getHeight() + 1, xMSSNodeArr[1].getValue());
            }
            xMSSNodeArr[0] = xMSSNodeArr[1];
        }
        return xMSSNodeArr[0];
    }
}
