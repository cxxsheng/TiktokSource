package com.mp4parser.iso23001.part7;

import O.O;
import com.coremedia.iso.Hex;
import java.math.BigInteger;
import java.util.Arrays;

/* loaded from: classes41.dex */
public class CencSampleAuxiliaryDataFormat {
    public byte[] iv = new byte[0];
    public Pair[] pairs;

    public class ByteBytePair extends AbstractPair {
        public byte clear;
        public byte encrypted;

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public long encrypted() {
            return this.encrypted;
        }

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public int clear() {
            return this.clear;
        }

        public ByteBytePair(int i, long j) {
            super(CencSampleAuxiliaryDataFormat.this, null);
            this.clear = (byte) i;
            this.encrypted = (byte) j;
        }
    }

    public class ByteIntPair extends AbstractPair {
        public byte clear;
        public int encrypted;

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public long encrypted() {
            return this.encrypted;
        }

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public int clear() {
            return this.clear;
        }

        public ByteIntPair(int i, long j) {
            super(CencSampleAuxiliaryDataFormat.this, null);
            this.clear = (byte) i;
            this.encrypted = (int) j;
        }
    }

    public class ByteShortPair extends AbstractPair {
        public byte clear;
        public short encrypted;

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public long encrypted() {
            return this.encrypted;
        }

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public int clear() {
            return this.clear;
        }

        public ByteShortPair(int i, long j) {
            super(CencSampleAuxiliaryDataFormat.this, null);
            this.clear = (byte) i;
            this.encrypted = (short) j;
        }
    }

    public class IntBytePair extends AbstractPair {
        public int clear;
        public byte encrypted;

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public long encrypted() {
            return this.encrypted;
        }

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public int clear() {
            return this.clear;
        }

        public IntBytePair(int i, long j) {
            super(CencSampleAuxiliaryDataFormat.this, null);
            this.clear = i;
            this.encrypted = (byte) j;
        }
    }

    public class IntIntPair extends AbstractPair {
        public int clear;
        public int encrypted;

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public long encrypted() {
            return this.encrypted;
        }

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public int clear() {
            return this.clear;
        }

        public IntIntPair(int i, long j) {
            super(CencSampleAuxiliaryDataFormat.this, null);
            this.clear = i;
            this.encrypted = (int) j;
        }
    }

    public class IntShortPair extends AbstractPair {
        public int clear;
        public short encrypted;

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public long encrypted() {
            return this.encrypted;
        }

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public int clear() {
            return this.clear;
        }

        public IntShortPair(int i, long j) {
            super(CencSampleAuxiliaryDataFormat.this, null);
            this.clear = i;
            this.encrypted = (short) j;
        }
    }

    public interface Pair {
        int clear();

        long encrypted();
    }

    public class ShortBytePair extends AbstractPair {
        public short clear;
        public byte encrypted;

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public long encrypted() {
            return this.encrypted;
        }

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public int clear() {
            return this.clear;
        }

        public ShortBytePair(int i, long j) {
            super(CencSampleAuxiliaryDataFormat.this, null);
            this.clear = (short) i;
            this.encrypted = (byte) j;
        }
    }

    public class ShortIntPair extends AbstractPair {
        public short clear;
        public int encrypted;

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public long encrypted() {
            return this.encrypted;
        }

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public int clear() {
            return this.clear;
        }

        public ShortIntPair(int i, long j) {
            super(CencSampleAuxiliaryDataFormat.this, null);
            this.clear = (short) i;
            this.encrypted = (int) j;
        }
    }

    public class ShortShortPair extends AbstractPair {
        public short clear;
        public short encrypted;

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public long encrypted() {
            return this.encrypted;
        }

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public int clear() {
            return this.clear;
        }

        public ShortShortPair(int i, long j) {
            super(CencSampleAuxiliaryDataFormat.this, null);
            this.clear = (short) i;
            this.encrypted = (short) j;
        }
    }

    public class ByteLongPair extends AbstractPair {
        public byte clear;
        public long encrypted;

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public int clear() {
            return this.clear;
        }

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public long encrypted() {
            return this.encrypted;
        }

        public ByteLongPair(int i, long j) {
            super(CencSampleAuxiliaryDataFormat.this, null);
            this.clear = (byte) i;
            this.encrypted = j;
        }
    }

    public class IntLongPair extends AbstractPair {
        public int clear;
        public long encrypted;

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public int clear() {
            return this.clear;
        }

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public long encrypted() {
            return this.encrypted;
        }

        public IntLongPair(int i, long j) {
            super(CencSampleAuxiliaryDataFormat.this, null);
            this.clear = i;
            this.encrypted = j;
        }
    }

    public class ShortLongPair extends AbstractPair {
        public short clear;
        public long encrypted;

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public int clear() {
            return this.clear;
        }

        @Override // com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
        public long encrypted() {
            return this.encrypted;
        }

        public ShortLongPair(int i, long j) {
            super(CencSampleAuxiliaryDataFormat.this, null);
            this.clear = (short) i;
            this.encrypted = j;
        }
    }

    public int getSize() {
        int length = this.iv.length;
        Pair[] pairArr = this.pairs;
        if (pairArr != null && pairArr.length > 0) {
            return length + 2 + (pairArr.length * 6);
        }
        return length;
    }

    public int hashCode() {
        int iHashCode;
        byte[] bArr = this.iv;
        int iHashCode2 = 0;
        if (bArr != null) {
            iHashCode = Arrays.hashCode(bArr);
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        Pair[] pairArr = this.pairs;
        if (pairArr != null) {
            iHashCode2 = Arrays.hashCode(pairArr);
        }
        return i + iHashCode2;
    }

    public String toString() {
        return O.C("Entry{iv=", Hex.encodeHex(this.iv), ", pairs=", Arrays.toString(this.pairs), '}');
    }

    public abstract class AbstractPair implements Pair {
        public String toString() {
            return "P(" + clear() + "|" + encrypted() + ")";
        }

        public AbstractPair() {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Pair pair = (Pair) obj;
            if (clear() == pair.clear() && encrypted() == pair.encrypted()) {
                return true;
            }
            return false;
        }

        public /* synthetic */ AbstractPair(CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat, AbstractPair abstractPair) {
            this();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat = (CencSampleAuxiliaryDataFormat) obj;
        if (!new BigInteger(this.iv).equals(new BigInteger(cencSampleAuxiliaryDataFormat.iv))) {
            return false;
        }
        Pair[] pairArr = this.pairs;
        Pair[] pairArr2 = cencSampleAuxiliaryDataFormat.pairs;
        if (pairArr != null) {
            if (!Arrays.equals(pairArr, pairArr2)) {
                return false;
            }
        } else if (pairArr2 != null) {
            return false;
        }
        return true;
    }

    public Pair createPair(int i, long j) {
        if (i <= 127) {
            if (j <= 127) {
                return new ByteBytePair(i, j);
            }
            if (j <= 32767) {
                return new ByteShortPair(i, j);
            }
            if (j <= 2147483647L) {
                return new ByteIntPair(i, j);
            }
            return new ByteLongPair(i, j);
        }
        if (i <= 32767) {
            if (j <= 127) {
                return new ShortBytePair(i, j);
            }
            if (j <= 32767) {
                return new ShortShortPair(i, j);
            }
            if (j <= 2147483647L) {
                return new ShortIntPair(i, j);
            }
            return new ShortLongPair(i, j);
        }
        if (j <= 127) {
            return new IntBytePair(i, j);
        }
        if (j <= 32767) {
            return new IntShortPair(i, j);
        }
        if (j <= 2147483647L) {
            return new IntIntPair(i, j);
        }
        return new IntLongPair(i, j);
    }
}
