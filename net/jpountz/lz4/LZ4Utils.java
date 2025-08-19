package net.jpountz.lz4;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes48.dex */
public enum LZ4Utils {
    ;

    public static int hash(int i) {
        return (i * (-1640531535)) >>> 20;
    }

    public static int hash64k(int i) {
        return (i * (-1640531535)) >>> 19;
    }

    public static int hashHC(int i) {
        return (i * (-1640531535)) >>> 17;
    }

    public static class Match {
        public int len;
        public int ref;
        public int start;

        public int end() {
            return this.start + this.len;
        }

        public void fix(int i) {
            this.start += i;
            this.ref += i;
            this.len -= i;
        }
    }

    public static int maxCompressedLength(int i) {
        if (i >= 0) {
            if (i < 2113929216) {
                return i + (i / 255) + 16;
            }
            throw new IllegalArgumentException("length must be < 2113929216");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("length must be >= 0, got ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static void copyTo(Match match, Match match2) {
        match2.len = match.len;
        match2.start = match.start;
        match2.ref = match.ref;
    }
}
