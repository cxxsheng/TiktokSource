package org.bouncycastle.pqc.crypto.gmss;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.PrintStream;
import java.lang.reflect.Array;
import java.util.Vector;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.pqc.crypto.gmss.util.GMSSRandom;
import org.bouncycastle.pqc.crypto.gmss.util.WinternitzOTSignature;
import org.bouncycastle.util.Arrays;

/* loaded from: classes41.dex */
public class GMSSPrivateKeyParameters extends GMSSKeyParameters {
    public int[] K;
    public byte[][][] currentAuthPaths;
    public Vector[][] currentRetain;
    public byte[][] currentRootSig;
    public byte[][] currentSeeds;
    public Vector[] currentStack;
    public Treehash[][] currentTreehash;
    public GMSSDigestProvider digestProvider;
    public GMSSParameters gmssPS;
    public GMSSRandom gmssRandom;
    public int[] heightOfTrees;
    public int[] index;
    public byte[][][] keep;
    public int mdLength;
    public Digest messDigestTrees;
    public int[] minTreehash;
    public byte[][][] nextAuthPaths;
    public GMSSLeaf[] nextNextLeaf;
    public GMSSRootCalc[] nextNextRoot;
    public byte[][] nextNextSeeds;
    public Vector[][] nextRetain;
    public byte[][] nextRoot;
    public GMSSRootSig[] nextRootSig;
    public Vector[] nextStack;
    public Treehash[][] nextTreehash;
    public int numLayer;
    public int[] numLeafs;
    public int[] otsIndex;
    public GMSSLeaf[] upperLeaf;
    public GMSSLeaf[] upperTreehashLeaf;
    public boolean used;

    public GMSSPrivateKeyParameters(GMSSPrivateKeyParameters gMSSPrivateKeyParameters) {
        super(true, gMSSPrivateKeyParameters.getParameters());
        this.used = false;
        this.index = Arrays.clone(gMSSPrivateKeyParameters.index);
        this.currentSeeds = Arrays.clone(gMSSPrivateKeyParameters.currentSeeds);
        this.nextNextSeeds = Arrays.clone(gMSSPrivateKeyParameters.nextNextSeeds);
        this.currentAuthPaths = Arrays.clone(gMSSPrivateKeyParameters.currentAuthPaths);
        this.nextAuthPaths = Arrays.clone(gMSSPrivateKeyParameters.nextAuthPaths);
        this.currentTreehash = gMSSPrivateKeyParameters.currentTreehash;
        this.nextTreehash = gMSSPrivateKeyParameters.nextTreehash;
        this.currentStack = gMSSPrivateKeyParameters.currentStack;
        this.nextStack = gMSSPrivateKeyParameters.nextStack;
        this.currentRetain = gMSSPrivateKeyParameters.currentRetain;
        this.nextRetain = gMSSPrivateKeyParameters.nextRetain;
        this.keep = Arrays.clone(gMSSPrivateKeyParameters.keep);
        this.nextNextLeaf = gMSSPrivateKeyParameters.nextNextLeaf;
        this.upperLeaf = gMSSPrivateKeyParameters.upperLeaf;
        this.upperTreehashLeaf = gMSSPrivateKeyParameters.upperTreehashLeaf;
        this.minTreehash = gMSSPrivateKeyParameters.minTreehash;
        this.gmssPS = gMSSPrivateKeyParameters.gmssPS;
        this.nextRoot = Arrays.clone(gMSSPrivateKeyParameters.nextRoot);
        this.nextNextRoot = gMSSPrivateKeyParameters.nextNextRoot;
        this.currentRootSig = gMSSPrivateKeyParameters.currentRootSig;
        this.nextRootSig = gMSSPrivateKeyParameters.nextRootSig;
        this.digestProvider = gMSSPrivateKeyParameters.digestProvider;
        this.heightOfTrees = gMSSPrivateKeyParameters.heightOfTrees;
        this.otsIndex = gMSSPrivateKeyParameters.otsIndex;
        this.K = gMSSPrivateKeyParameters.K;
        this.numLayer = gMSSPrivateKeyParameters.numLayer;
        this.messDigestTrees = gMSSPrivateKeyParameters.messDigestTrees;
        this.mdLength = gMSSPrivateKeyParameters.mdLength;
        this.gmssRandom = gMSSPrivateKeyParameters.gmssRandom;
        this.numLeafs = gMSSPrivateKeyParameters.numLeafs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GMSSPrivateKeyParameters(int[] iArr, byte[][] bArr, byte[][] bArr2, byte[][][] bArr3, byte[][][] bArr4, byte[][][] bArr5, Treehash[][] treehashArr, Treehash[][] treehashArr2, Vector[] vectorArr, Vector[] vectorArr2, Vector[][] vectorArr3, Vector[][] vectorArr4, GMSSLeaf[] gMSSLeafArr, GMSSLeaf[] gMSSLeafArr2, GMSSLeaf[] gMSSLeafArr3, int[] iArr2, byte[][] bArr6, GMSSRootCalc[] gMSSRootCalcArr, byte[][] bArr7, GMSSRootSig[] gMSSRootSigArr, GMSSParameters gMSSParameters, GMSSDigestProvider gMSSDigestProvider) {
        super(true, gMSSParameters);
        Digest digest = gMSSDigestProvider.get();
        this.messDigestTrees = digest;
        this.mdLength = digest.getDigestSize();
        this.gmssPS = gMSSParameters;
        this.otsIndex = gMSSParameters.getWinternitzParameter();
        this.K = gMSSParameters.getK();
        this.heightOfTrees = gMSSParameters.getHeightOfTrees();
        int numOfLayers = this.gmssPS.getNumOfLayers();
        this.numLayer = numOfLayers;
        if (iArr == null) {
            this.index = new int[numOfLayers];
            for (int i = 0; i < this.numLayer; i++) {
                this.index[i] = 0;
            }
        } else {
            this.index = iArr;
        }
        this.currentSeeds = bArr;
        this.nextNextSeeds = bArr2;
        this.currentAuthPaths = Arrays.clone(bArr3);
        this.nextAuthPaths = bArr4;
        if (bArr5 == null) {
            this.keep = new byte[this.numLayer][][];
            for (int i2 = 0; i2 < this.numLayer; i2++) {
                this.keep[i2] = Array.newInstance((Class<?>) Byte.TYPE, (int) Math.floor(this.heightOfTrees[i2] / 2), this.mdLength);
            }
        } else {
            this.keep = bArr5;
        }
        if (vectorArr == null) {
            this.currentStack = new Vector[this.numLayer];
            for (int i3 = 0; i3 < this.numLayer; i3++) {
                this.currentStack[i3] = new Vector();
            }
        } else {
            this.currentStack = vectorArr;
        }
        if (vectorArr2 == null) {
            this.nextStack = new Vector[this.numLayer - 1];
            int i4 = 0;
            for (int i5 = 1; i4 < this.numLayer - i5; i5 = 1) {
                this.nextStack[i4] = new Vector();
                i4++;
            }
        } else {
            this.nextStack = vectorArr2;
        }
        this.currentTreehash = treehashArr;
        this.nextTreehash = treehashArr2;
        this.currentRetain = vectorArr3;
        this.nextRetain = vectorArr4;
        this.nextRoot = bArr6;
        this.digestProvider = gMSSDigestProvider;
        if (gMSSRootCalcArr == null) {
            this.nextNextRoot = new GMSSRootCalc[this.numLayer - 1];
            int i6 = 0;
            for (int i7 = 1; i6 < this.numLayer - i7; i7 = 1) {
                int i8 = i6 + 1;
                this.nextNextRoot[i6] = new GMSSRootCalc(this.heightOfTrees[i8], this.K[i8], this.digestProvider);
                i6 = i8;
            }
        } else {
            this.nextNextRoot = gMSSRootCalcArr;
        }
        this.currentRootSig = bArr7;
        this.numLeafs = new int[this.numLayer];
        for (int i9 = 0; i9 < this.numLayer; i9++) {
            this.numLeafs[i9] = 1 << this.heightOfTrees[i9];
        }
        this.gmssRandom = new GMSSRandom(this.messDigestTrees);
        int i10 = this.numLayer;
        if (i10 <= 1) {
            this.nextNextLeaf = new GMSSLeaf[0];
        } else if (gMSSLeafArr == null) {
            this.nextNextLeaf = new GMSSLeaf[i10 - 2];
            int i11 = 0;
            while (i11 < this.numLayer - 2) {
                int i12 = i11 + 1;
                this.nextNextLeaf[i11] = new GMSSLeaf(gMSSDigestProvider.get(), this.otsIndex[i12], this.numLeafs[i11 + 2], this.nextNextSeeds[i11]);
                i11 = i12;
            }
        } else {
            this.nextNextLeaf = gMSSLeafArr;
        }
        if (gMSSLeafArr2 == null) {
            this.upperLeaf = new GMSSLeaf[this.numLayer - 1];
            int i13 = 0;
            for (int i14 = 1; i13 < this.numLayer - i14; i14 = 1) {
                int i15 = i13 + 1;
                this.upperLeaf[i13] = new GMSSLeaf(gMSSDigestProvider.get(), this.otsIndex[i13], this.numLeafs[i15], this.currentSeeds[i13]);
                i13 = i15;
            }
        } else {
            this.upperLeaf = gMSSLeafArr2;
        }
        if (gMSSLeafArr3 == null) {
            this.upperTreehashLeaf = new GMSSLeaf[this.numLayer - 1];
            int i16 = 0;
            for (int i17 = 1; i16 < this.numLayer - i17; i17 = 1) {
                int i18 = i16 + 1;
                this.upperTreehashLeaf[i16] = new GMSSLeaf(gMSSDigestProvider.get(), this.otsIndex[i16], this.numLeafs[i18]);
                i16 = i18;
            }
        } else {
            this.upperTreehashLeaf = gMSSLeafArr3;
        }
        if (iArr2 == null) {
            this.minTreehash = new int[this.numLayer - 1];
            int i19 = 0;
            for (int i20 = 1; i19 < this.numLayer - i20; i20 = 1) {
                this.minTreehash[i19] = -1;
                i19++;
            }
        } else {
            this.minTreehash = iArr2;
        }
        byte[] bArr8 = new byte[this.mdLength];
        if (gMSSRootSigArr != null) {
            this.nextRootSig = gMSSRootSigArr;
            return;
        }
        this.nextRootSig = new GMSSRootSig[this.numLayer - 1];
        int i21 = 0;
        while (i21 < this.numLayer - 1) {
            System.arraycopy(bArr[i21], 0, bArr8, 0, this.mdLength);
            this.gmssRandom.nextSeed(bArr8);
            byte[] bArrNextSeed = this.gmssRandom.nextSeed(bArr8);
            int i22 = i21 + 1;
            this.nextRootSig[i21] = new GMSSRootSig(gMSSDigestProvider.get(), this.otsIndex[i21], this.heightOfTrees[i22]);
            this.nextRootSig[i21].initSign(bArrNextSeed, bArr6[i21]);
            i21 = i22;
        }
    }

    public GMSSPrivateKeyParameters(byte[][] bArr, byte[][] bArr2, byte[][][] bArr3, byte[][][] bArr4, Treehash[][] treehashArr, Treehash[][] treehashArr2, Vector[] vectorArr, Vector[] vectorArr2, Vector[][] vectorArr3, Vector[][] vectorArr4, byte[][] bArr5, byte[][] bArr6, GMSSParameters gMSSParameters, GMSSDigestProvider gMSSDigestProvider) {
        this(null, bArr, bArr2, bArr3, bArr4, null, treehashArr, treehashArr2, vectorArr, vectorArr2, vectorArr3, vectorArr4, null, null, null, null, bArr5, null, bArr6, null, gMSSParameters, gMSSDigestProvider);
    }

    private void computeAuthPaths(int i) {
        int i2;
        byte[] leaf;
        int i3 = this.index[i];
        int i4 = this.heightOfTrees[i];
        int i5 = this.K[i];
        int i6 = 0;
        while (true) {
            i2 = i4 - i5;
            if (i6 >= i2) {
                break;
            }
            this.currentTreehash[i][i6].updateNextSeed(this.gmssRandom);
            i6++;
        }
        int iHeightOfPhi = heightOfPhi(i3);
        byte[] bArrNextSeed = this.gmssRandom.nextSeed(this.currentSeeds[i]);
        int i7 = (i3 >>> (iHeightOfPhi + 1)) & 1;
        int i8 = this.mdLength;
        byte[] bArr = new byte[i8];
        int i9 = i4 - 1;
        if (iHeightOfPhi < i9 && i7 == 0) {
            System.arraycopy(this.currentAuthPaths[i][iHeightOfPhi], 0, bArr, 0, i8);
        }
        int i10 = this.mdLength;
        if (iHeightOfPhi == 0) {
            if (i == this.numLayer - 1) {
                leaf = new WinternitzOTSignature(bArrNextSeed, this.digestProvider.get(), this.otsIndex[i]).getPublicKey();
            } else {
                byte[] bArr2 = new byte[i10];
                System.arraycopy(this.currentSeeds[i], 0, bArr2, 0, i10);
                this.gmssRandom.nextSeed(bArr2);
                leaf = this.upperLeaf[i].getLeaf();
                this.upperLeaf[i].initLeafCalc(bArr2);
            }
            System.arraycopy(leaf, 0, this.currentAuthPaths[i][0], 0, this.mdLength);
        } else {
            int i11 = i10 << 1;
            byte[] bArr3 = new byte[i11];
            System.arraycopy(this.currentAuthPaths[i][iHeightOfPhi - 1], 0, bArr3, 0, i10);
            byte[] bArr4 = this.keep[i][(int) Math.floor(r1 / 2)];
            int i12 = this.mdLength;
            System.arraycopy(bArr4, 0, bArr3, i12, i12);
            this.messDigestTrees.update(bArr3, 0, i11);
            this.currentAuthPaths[i][iHeightOfPhi] = new byte[this.messDigestTrees.getDigestSize()];
            this.messDigestTrees.doFinal(this.currentAuthPaths[i][iHeightOfPhi], 0);
            for (int i13 = 0; i13 < iHeightOfPhi; i13++) {
                if (i13 < i2) {
                    if (this.currentTreehash[i][i13].wasFinished()) {
                        System.arraycopy(this.currentTreehash[i][i13].getFirstNode(), 0, this.currentAuthPaths[i][i13], 0, this.mdLength);
                        this.currentTreehash[i][i13].destroy();
                    } else {
                        PrintStream printStream = System.err;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Treehash (");
                        sb.append(i);
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(i13);
                        sb.append(") not finished when needed in AuthPathComputation");
                        printStream.println(StringBuilderCache.release(sb));
                    }
                }
                if (i13 < i9 && i13 >= i2) {
                    int i14 = i13 - i2;
                    if (this.currentRetain[i][i14].size() > 0) {
                        System.arraycopy(this.currentRetain[i][i14].lastElement(), 0, this.currentAuthPaths[i][i13], 0, this.mdLength);
                        Vector vector = this.currentRetain[i][i14];
                        vector.removeElementAt(vector.size() - 1);
                    }
                }
                if (i13 < i2 && ((1 << i13) * 3) + i3 < this.numLeafs[i]) {
                    this.currentTreehash[i][i13].initialize();
                }
            }
        }
        if (iHeightOfPhi < i9 && i7 == 0) {
            System.arraycopy(bArr, 0, this.keep[i][(int) Math.floor(iHeightOfPhi / 2)], 0, this.mdLength);
        }
        if (i != this.numLayer - 1) {
            this.minTreehash[i] = getMinTreehashIndex(i);
            return;
        }
        for (int i15 = 1; i15 <= i2 / 2; i15++) {
            int minTreehashIndex = getMinTreehashIndex(i);
            if (minTreehashIndex >= 0) {
                try {
                    byte[] bArr5 = new byte[this.mdLength];
                    System.arraycopy(this.currentTreehash[i][minTreehashIndex].getSeedActive(), 0, bArr5, 0, this.mdLength);
                    this.currentTreehash[i][minTreehashIndex].update(this.gmssRandom, new WinternitzOTSignature(this.gmssRandom.nextSeed(bArr5), this.digestProvider.get(), this.otsIndex[i]).getPublicKey());
                } catch (Exception e) {
                    System.out.println(e);
                }
            }
        }
    }

    private int getMinTreehashIndex(int i) {
        int i2 = -1;
        for (int i3 = 0; i3 < this.heightOfTrees[i] - this.K[i]; i3++) {
            if (this.currentTreehash[i][i3].wasInitialized() && !this.currentTreehash[i][i3].wasFinished() && (i2 == -1 || this.currentTreehash[i][i3].getLowestNodeHeight() < this.currentTreehash[i][i2].getLowestNodeHeight())) {
                i2 = i3;
            }
        }
        return i2;
    }

    private int heightOfPhi(int i) {
        if (i == 0) {
            return -1;
        }
        int i2 = 0;
        int i3 = 1;
        while (i % i3 == 0) {
            i3 *= 2;
            i2++;
        }
        return i2 - 1;
    }

    private void nextKey(int i) {
        int i2 = this.numLayer;
        if (i == i2 - 1) {
            int[] iArr = this.index;
            iArr[i] = iArr[i] + 1;
        }
        if (this.index[i] != this.numLeafs[i]) {
            updateKey(i);
        } else if (i2 != 1) {
            nextTree(i);
            this.index[i] = 0;
        }
    }

    private void nextTree(int i) {
        if (i > 0) {
            int[] iArr = this.index;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
            int i3 = i;
            do {
                i3--;
                if (this.index[i3] < this.numLeafs[i3]) {
                    this.gmssRandom.nextSeed(this.currentSeeds[i]);
                    this.nextRootSig[i2].updateSign();
                    if (i > 1) {
                        GMSSLeaf[] gMSSLeafArr = this.nextNextLeaf;
                        int i4 = i2 - 1;
                        gMSSLeafArr[i4] = gMSSLeafArr[i4].nextLeaf();
                    }
                    GMSSLeaf[] gMSSLeafArr2 = this.upperLeaf;
                    gMSSLeafArr2[i2] = gMSSLeafArr2[i2].nextLeaf();
                    if (this.minTreehash[i2] >= 0) {
                        GMSSLeaf[] gMSSLeafArr3 = this.upperTreehashLeaf;
                        gMSSLeafArr3[i2] = gMSSLeafArr3[i2].nextLeaf();
                        try {
                            this.currentTreehash[i2][this.minTreehash[i2]].update(this.gmssRandom, this.upperTreehashLeaf[i2].getLeaf());
                            this.currentTreehash[i2][this.minTreehash[i2]].wasFinished();
                        } catch (Exception e) {
                            System.out.println(e);
                        }
                    }
                    updateNextNextAuthRoot(i);
                    this.currentRootSig[i2] = this.nextRootSig[i2].getSig();
                    for (int i5 = 0; i5 < this.heightOfTrees[i] - this.K[i]; i5++) {
                        Treehash[] treehashArr = this.currentTreehash[i];
                        Treehash[][] treehashArr2 = this.nextTreehash;
                        treehashArr[i5] = treehashArr2[i2][i5];
                        treehashArr2[i2][i5] = this.nextNextRoot[i2].getTreehash()[i5];
                    }
                    for (int i6 = 0; i6 < this.heightOfTrees[i]; i6++) {
                        System.arraycopy(this.nextAuthPaths[i2][i6], 0, this.currentAuthPaths[i][i6], 0, this.mdLength);
                        System.arraycopy(this.nextNextRoot[i2].getAuthPath()[i6], 0, this.nextAuthPaths[i2][i6], 0, this.mdLength);
                    }
                    for (int i7 = 0; i7 < this.K[i] - 1; i7++) {
                        Vector[] vectorArr = this.currentRetain[i];
                        Vector[][] vectorArr2 = this.nextRetain;
                        vectorArr[i7] = vectorArr2[i2][i7];
                        vectorArr2[i2][i7] = this.nextNextRoot[i2].getRetain()[i7];
                    }
                    Vector[] vectorArr3 = this.currentStack;
                    Vector[] vectorArr4 = this.nextStack;
                    vectorArr3[i] = vectorArr4[i2];
                    vectorArr4[i2] = this.nextNextRoot[i2].getStack();
                    this.nextRoot[i2] = this.nextNextRoot[i2].getRoot();
                    int i8 = this.mdLength;
                    byte[] bArr = new byte[i8];
                    System.arraycopy(this.currentSeeds[i2], 0, bArr, 0, i8);
                    this.gmssRandom.nextSeed(bArr);
                    this.gmssRandom.nextSeed(bArr);
                    this.nextRootSig[i2].initSign(this.gmssRandom.nextSeed(bArr), this.nextRoot[i2]);
                    nextKey(i2);
                    return;
                }
            } while (i3 > 0);
        }
    }

    private void updateKey(int i) {
        computeAuthPaths(i);
        if (i > 0) {
            if (i > 1) {
                GMSSLeaf[] gMSSLeafArr = this.nextNextLeaf;
                int i2 = (i - 1) - 1;
                gMSSLeafArr[i2] = gMSSLeafArr[i2].nextLeaf();
            }
            GMSSLeaf[] gMSSLeafArr2 = this.upperLeaf;
            int i3 = i - 1;
            gMSSLeafArr2[i3] = gMSSLeafArr2[i3].nextLeaf();
            int iFloor = (int) Math.floor((getNumLeafs(i) * 2) / (this.heightOfTrees[i3] - this.K[i3]));
            int i4 = this.index[i];
            if (i4 % iFloor == 1) {
                if (i4 > 1 && this.minTreehash[i3] >= 0) {
                    try {
                        this.currentTreehash[i3][this.minTreehash[i3]].update(this.gmssRandom, this.upperTreehashLeaf[i3].getLeaf());
                        this.currentTreehash[i3][this.minTreehash[i3]].wasFinished();
                    } catch (Exception e) {
                        System.out.println(e);
                    }
                }
                this.minTreehash[i3] = getMinTreehashIndex(i3);
                int i5 = this.minTreehash[i3];
                if (i5 >= 0) {
                    this.upperTreehashLeaf[i3] = new GMSSLeaf(this.digestProvider.get(), this.otsIndex[i3], iFloor, this.currentTreehash[i3][i5].getSeedActive());
                    GMSSLeaf[] gMSSLeafArr3 = this.upperTreehashLeaf;
                    gMSSLeafArr3[i3] = gMSSLeafArr3[i3].nextLeaf();
                }
            } else if (this.minTreehash[i3] >= 0) {
                GMSSLeaf[] gMSSLeafArr4 = this.upperTreehashLeaf;
                gMSSLeafArr4[i3] = gMSSLeafArr4[i3].nextLeaf();
            }
            this.nextRootSig[i3].updateSign();
            if (this.index[i] == 1) {
                this.nextNextRoot[i3].initialize(new Vector());
            }
            updateNextNextAuthRoot(i);
        }
    }

    private void updateNextNextAuthRoot(int i) {
        int i2 = i - 1;
        byte[] bArrNextSeed = this.gmssRandom.nextSeed(this.nextNextSeeds[i2]);
        if (i == this.numLayer - 1) {
            this.nextNextRoot[i2].update(this.nextNextSeeds[i2], new WinternitzOTSignature(bArrNextSeed, this.digestProvider.get(), this.otsIndex[i]).getPublicKey());
        } else {
            this.nextNextRoot[i2].update(this.nextNextSeeds[i2], this.nextNextLeaf[i2].getLeaf());
            this.nextNextLeaf[i2].initLeafCalc(this.nextNextSeeds[i2]);
        }
    }

    public byte[][][] getCurrentAuthPaths() {
        return Arrays.clone(this.currentAuthPaths);
    }

    public byte[][] getCurrentSeeds() {
        return Arrays.clone(this.currentSeeds);
    }

    public int getIndex(int i) {
        return this.index[i];
    }

    public int[] getIndex() {
        return this.index;
    }

    public GMSSDigestProvider getName() {
        return this.digestProvider;
    }

    public int getNumLeafs(int i) {
        return this.numLeafs[i];
    }

    public byte[] getSubtreeRootSig(int i) {
        return this.currentRootSig[i];
    }

    public boolean isUsed() {
        return this.used;
    }

    public void markUsed() {
        this.used = true;
    }

    public GMSSPrivateKeyParameters nextKey() {
        GMSSPrivateKeyParameters gMSSPrivateKeyParameters = new GMSSPrivateKeyParameters(this);
        gMSSPrivateKeyParameters.nextKey(this.gmssPS.getNumOfLayers() - 1);
        return gMSSPrivateKeyParameters;
    }
}
