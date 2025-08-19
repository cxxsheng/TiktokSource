package org.bouncycastle.tsp;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.util.Arrays;

/* loaded from: classes41.dex */
public class DataGroup {
    public List<byte[]> dataObjects;
    public byte[] groupHash;
    public TreeSet<byte[]> hashes;

    public class ByteArrayComparator implements Comparator {
        public ByteArrayComparator() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            byte[] bArr = (byte[]) obj;
            byte[] bArr2 = (byte[]) obj2;
            int length = bArr.length < bArr2.length ? bArr.length : bArr2.length;
            for (int i = 0; i != length; i++) {
                int i2 = bArr[i] & 255;
                int i3 = bArr2[i] & 255;
                if (i2 != i3) {
                    return i2 - i3;
                }
            }
            return bArr.length - bArr2.length;
        }
    }

    public DataGroup(List<byte[]> list) {
        this.dataObjects = list;
    }

    public DataGroup(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        this.dataObjects = arrayList;
        arrayList.add(bArr);
    }

    public static byte[] calcDigest(DigestCalculator digestCalculator, byte[] bArr) throws IOException {
        try {
            OutputStream outputStream = digestCalculator.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
            return digestCalculator.getDigest();
        } catch (IOException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("digest calculator failure: ");
            sb.append(e.getMessage());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
    }

    private TreeSet<byte[]> getHashes(DigestCalculator digestCalculator, byte[] bArr) throws IOException {
        if (this.hashes == null) {
            this.hashes = new TreeSet<>(new ByteArrayComparator());
            for (int i = 0; i != this.dataObjects.size(); i++) {
                byte[] bArr2 = this.dataObjects.get(i);
                TreeSet<byte[]> treeSet = this.hashes;
                byte[] bArrCalcDigest = calcDigest(digestCalculator, bArr2);
                if (bArr != null) {
                    treeSet.add(calcDigest(digestCalculator, Arrays.concatenate(bArrCalcDigest, bArr)));
                } else {
                    treeSet.add(bArrCalcDigest);
                }
            }
        }
        return this.hashes;
    }

    public byte[] getHash(DigestCalculator digestCalculator) {
        if (this.groupHash == null) {
            TreeSet<byte[]> hashes = getHashes(digestCalculator);
            if (hashes.size() > 1) {
                byte[] bArrConcatenate = new byte[0];
                Iterator<byte[]> it = hashes.iterator();
                while (it.hasNext()) {
                    bArrConcatenate = Arrays.concatenate(bArrConcatenate, it.next());
                }
                this.groupHash = calcDigest(digestCalculator, bArrConcatenate);
            } else {
                this.groupHash = hashes.first();
            }
        }
        return this.groupHash;
    }

    public TreeSet<byte[]> getHashes(DigestCalculator digestCalculator) {
        return getHashes(digestCalculator, null);
    }
}
