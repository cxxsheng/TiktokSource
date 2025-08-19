package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.pqc.crypto.xmss.HashTreeAddress;
import org.bouncycastle.pqc.crypto.xmss.LTreeAddress;

/* loaded from: classes41.dex */
public class XMSSNodeUtil {
    public static XMSSNode lTree(WOTSPlus wOTSPlus, WOTSPlusPublicKeyParameters wOTSPlusPublicKeyParameters, LTreeAddress lTreeAddress) {
        double d;
        if (wOTSPlusPublicKeyParameters == null) {
            throw new NullPointerException("publicKey == null");
        }
        if (lTreeAddress == null) {
            throw new NullPointerException("address == null");
        }
        int len = wOTSPlus.getParams().getLen();
        byte[][] byteArray = wOTSPlusPublicKeyParameters.toByteArray();
        XMSSNode[] xMSSNodeArr = new XMSSNode[byteArray.length];
        for (int i = 0; i < byteArray.length; i++) {
            xMSSNodeArr[i] = new XMSSNode(0, byteArray[i]);
        }
        LTreeAddress.Builder builder = new LTreeAddress.Builder();
        builder.withLayerAddress(lTreeAddress.getLayerAddress());
        builder.withTreeAddress(lTreeAddress.getTreeAddress());
        LTreeAddress.Builder builder2 = builder;
        builder2.withLTreeAddress(lTreeAddress.getLTreeAddress());
        builder2.withTreeHeight(0);
        builder2.withTreeIndex(lTreeAddress.getTreeIndex());
        builder2.withKeyAndMask(lTreeAddress.getKeyAndMask());
        while (true) {
            LTreeAddress lTreeAddress2 = (LTreeAddress) builder2.build();
            if (len <= 1) {
                return xMSSNodeArr[0];
            }
            int i2 = 0;
            while (true) {
                d = len / 2;
                if (i2 >= ((int) Math.floor(d))) {
                    break;
                }
                LTreeAddress.Builder builder3 = new LTreeAddress.Builder();
                builder3.withLayerAddress(lTreeAddress2.getLayerAddress());
                builder3.withTreeAddress(lTreeAddress2.getTreeAddress());
                LTreeAddress.Builder builder4 = builder3;
                builder4.withLTreeAddress(lTreeAddress2.getLTreeAddress());
                builder4.withTreeHeight(lTreeAddress2.getTreeHeight());
                builder4.withTreeIndex(i2);
                builder4.withKeyAndMask(lTreeAddress2.getKeyAndMask());
                lTreeAddress2 = (LTreeAddress) builder4.build();
                int i3 = i2 * 2;
                xMSSNodeArr[i2] = randomizeHash(wOTSPlus, xMSSNodeArr[i3], xMSSNodeArr[i3 + 1], lTreeAddress2);
                i2++;
            }
            if (len % 2 == 1) {
                xMSSNodeArr[(int) Math.floor(d)] = xMSSNodeArr[len - 1];
            }
            len = (int) Math.ceil(len / 2.0d);
            LTreeAddress.Builder builder5 = new LTreeAddress.Builder();
            builder5.withLayerAddress(lTreeAddress2.getLayerAddress());
            builder5.withTreeAddress(lTreeAddress2.getTreeAddress());
            builder2 = builder5;
            builder2.withLTreeAddress(lTreeAddress2.getLTreeAddress());
            builder2.withTreeHeight(lTreeAddress2.getTreeHeight() + 1);
            builder2.withTreeIndex(lTreeAddress2.getTreeIndex());
            builder2.withKeyAndMask(lTreeAddress2.getKeyAndMask());
        }
    }

    public static XMSSNode randomizeHash(WOTSPlus wOTSPlus, XMSSNode xMSSNode, XMSSNode xMSSNode2, XMSSAddress xMSSAddress) {
        if (xMSSNode == null) {
            throw new NullPointerException("left == null");
        }
        if (xMSSNode2 == null) {
            throw new NullPointerException("right == null");
        }
        if (xMSSNode.getHeight() != xMSSNode2.getHeight()) {
            throw new IllegalStateException("height of both nodes must be equal");
        }
        if (xMSSAddress == null) {
            throw new NullPointerException("address == null");
        }
        byte[] publicSeed = wOTSPlus.getPublicSeed();
        if (xMSSAddress instanceof LTreeAddress) {
            LTreeAddress lTreeAddress = (LTreeAddress) xMSSAddress;
            LTreeAddress.Builder builder = new LTreeAddress.Builder();
            builder.withLayerAddress(lTreeAddress.getLayerAddress());
            builder.withTreeAddress(lTreeAddress.getTreeAddress());
            LTreeAddress.Builder builder2 = builder;
            builder2.withLTreeAddress(lTreeAddress.getLTreeAddress());
            builder2.withTreeHeight(lTreeAddress.getTreeHeight());
            builder2.withTreeIndex(lTreeAddress.getTreeIndex());
            builder2.withKeyAndMask(0);
            xMSSAddress = (LTreeAddress) builder2.build();
        } else if (xMSSAddress instanceof HashTreeAddress) {
            HashTreeAddress hashTreeAddress = (HashTreeAddress) xMSSAddress;
            HashTreeAddress.Builder builder3 = new HashTreeAddress.Builder();
            builder3.withLayerAddress(hashTreeAddress.getLayerAddress());
            builder3.withTreeAddress(hashTreeAddress.getTreeAddress());
            HashTreeAddress.Builder builder4 = builder3;
            builder4.withTreeHeight(hashTreeAddress.getTreeHeight());
            builder4.withTreeIndex(hashTreeAddress.getTreeIndex());
            builder4.withKeyAndMask(0);
            xMSSAddress = (HashTreeAddress) builder4.build();
        }
        byte[] bArrPRF = wOTSPlus.getKhf().PRF(publicSeed, xMSSAddress.toByteArray());
        if (xMSSAddress instanceof LTreeAddress) {
            LTreeAddress lTreeAddress2 = (LTreeAddress) xMSSAddress;
            LTreeAddress.Builder builder5 = new LTreeAddress.Builder();
            builder5.withLayerAddress(lTreeAddress2.getLayerAddress());
            builder5.withTreeAddress(lTreeAddress2.getTreeAddress());
            LTreeAddress.Builder builder6 = builder5;
            builder6.withLTreeAddress(lTreeAddress2.getLTreeAddress());
            builder6.withTreeHeight(lTreeAddress2.getTreeHeight());
            builder6.withTreeIndex(lTreeAddress2.getTreeIndex());
            builder6.withKeyAndMask(1);
            xMSSAddress = (LTreeAddress) builder6.build();
        } else if (xMSSAddress instanceof HashTreeAddress) {
            HashTreeAddress hashTreeAddress2 = (HashTreeAddress) xMSSAddress;
            HashTreeAddress.Builder builder7 = new HashTreeAddress.Builder();
            builder7.withLayerAddress(hashTreeAddress2.getLayerAddress());
            builder7.withTreeAddress(hashTreeAddress2.getTreeAddress());
            HashTreeAddress.Builder builder8 = builder7;
            builder8.withTreeHeight(hashTreeAddress2.getTreeHeight());
            builder8.withTreeIndex(hashTreeAddress2.getTreeIndex());
            builder8.withKeyAndMask(1);
            xMSSAddress = (HashTreeAddress) builder8.build();
        }
        byte[] bArrPRF2 = wOTSPlus.getKhf().PRF(publicSeed, xMSSAddress.toByteArray());
        if (xMSSAddress instanceof LTreeAddress) {
            LTreeAddress lTreeAddress3 = (LTreeAddress) xMSSAddress;
            LTreeAddress.Builder builder9 = new LTreeAddress.Builder();
            builder9.withLayerAddress(lTreeAddress3.getLayerAddress());
            builder9.withTreeAddress(lTreeAddress3.getTreeAddress());
            LTreeAddress.Builder builder10 = builder9;
            builder10.withLTreeAddress(lTreeAddress3.getLTreeAddress());
            builder10.withTreeHeight(lTreeAddress3.getTreeHeight());
            builder10.withTreeIndex(lTreeAddress3.getTreeIndex());
            builder10.withKeyAndMask(2);
            xMSSAddress = builder10.build();
        } else if (xMSSAddress instanceof HashTreeAddress) {
            HashTreeAddress hashTreeAddress3 = (HashTreeAddress) xMSSAddress;
            HashTreeAddress.Builder builder11 = new HashTreeAddress.Builder();
            builder11.withLayerAddress(hashTreeAddress3.getLayerAddress());
            builder11.withTreeAddress(hashTreeAddress3.getTreeAddress());
            HashTreeAddress.Builder builder12 = builder11;
            builder12.withTreeHeight(hashTreeAddress3.getTreeHeight());
            builder12.withTreeIndex(hashTreeAddress3.getTreeIndex());
            builder12.withKeyAndMask(2);
            xMSSAddress = builder12.build();
        }
        byte[] bArrPRF3 = wOTSPlus.getKhf().PRF(publicSeed, xMSSAddress.toByteArray());
        int treeDigestSize = wOTSPlus.getParams().getTreeDigestSize();
        byte[] bArr = new byte[treeDigestSize * 2];
        for (int i = 0; i < treeDigestSize; i++) {
            bArr[i] = (byte) (xMSSNode.getValue()[i] ^ bArrPRF2[i]);
        }
        for (int i2 = 0; i2 < treeDigestSize; i2++) {
            bArr[i2 + treeDigestSize] = (byte) (xMSSNode2.getValue()[i2] ^ bArrPRF3[i2]);
        }
        return new XMSSNode(xMSSNode.getHeight(), wOTSPlus.getKhf().H(bArrPRF, bArr));
    }
}
