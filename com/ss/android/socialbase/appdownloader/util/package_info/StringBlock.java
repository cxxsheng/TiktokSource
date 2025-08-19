package com.ss.android.socialbase.appdownloader.util.package_info;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;

/* loaded from: classes3.dex */
public class StringBlock {
    public int[] m_stringOffsets;
    public int[] m_strings;

    public int find(String str) {
        if (str == null) {
            return -1;
        }
        int i = 0;
        while (true) {
            int[] iArr = this.m_stringOffsets;
            if (i == iArr.length) {
                return -1;
            }
            int i2 = iArr[i];
            int i3 = getShort(this.m_strings, i2);
            if (i3 == str.length()) {
                int i4 = 0;
                while (i4 != i3) {
                    i2 += 2;
                    if (str.charAt(i4) != getShort(this.m_strings, i2)) {
                        break;
                    }
                    i4++;
                }
                if (i4 == i3) {
                    return i;
                }
            }
            i++;
        }
    }

    public String getString(int i) {
        int[] iArr;
        if (i >= 0 && (iArr = this.m_stringOffsets) != null && i < iArr.length) {
            int i2 = iArr[i];
            int i3 = getShort(this.m_strings, i2);
            StringBuilder sb = new StringBuilder(i3);
            while (i3 != 0) {
                i2 += 2;
                sb.append((char) getShort(this.m_strings, i2));
                i3--;
            }
            return sb.toString();
        }
        return null;
    }

    public static StringBlock read(IntReader intReader) throws IOException {
        int i;
        ChunkUtil.readCheckType(intReader, 1835009);
        int i2 = intReader.readInt();
        int i3 = intReader.readInt();
        int i4 = intReader.readInt();
        intReader.readInt();
        int i5 = intReader.readInt();
        int i6 = intReader.readInt();
        StringBlock stringBlock = new StringBlock();
        stringBlock.m_stringOffsets = intReader.readIntArray(i3);
        if (i4 != 0) {
            intReader.readIntArray(i4);
        }
        if (i6 == 0) {
            i = i2;
        } else {
            i = i6;
        }
        int i7 = i - i5;
        if (i7 % 4 == 0) {
            stringBlock.m_strings = intReader.readIntArray(i7 / 4);
            if (i6 != 0) {
                int i8 = i2 - i6;
                if (i8 % 4 == 0) {
                    intReader.readIntArray(i8 / 4);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Style data size is not multiple of 4 (");
                    sb.append(i8);
                    sb.append(").");
                    throw new IOException(StringBuilderCache.release(sb));
                }
            }
            return stringBlock;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("String data size is not multiple of 4 (");
        sb2.append(i7);
        sb2.append(").");
        throw new IOException(StringBuilderCache.release(sb2));
    }

    public static final int getShort(int[] iArr, int i) {
        int i2 = iArr[i / 4];
        if ((i % 4) / 2 == 0) {
            return i2 & 65535;
        }
        return i2 >>> 16;
    }
}
