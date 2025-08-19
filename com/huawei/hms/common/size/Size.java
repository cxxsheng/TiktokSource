package com.huawei.hms.common.size;

import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.common.internal.Objects;

/* loaded from: classes.dex */
public class Size {
    public final int height;
    public final int width;

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(getWidth()), Integer.valueOf(getHeight()));
    }

    public final String toString() {
        int i = this.width;
        int i2 = this.height;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Width is ");
        sb.append(i);
        sb.append(" Height is ");
        sb.append(i2);
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Size)) {
            return false;
        }
        Size size = (Size) obj;
        if (this.width != size.width || this.height != size.height) {
            return false;
        }
        return true;
    }

    public static Size parseSize(String str) {
        try {
            int iIndexOf = str.indexOf("x");
            if (iIndexOf < 0) {
                iIndexOf = str.indexOf("*");
            }
            return new Size(Integer.parseInt(str.substring(0, iIndexOf)), Integer.parseInt(str.substring(iIndexOf + 1)));
        } catch (Exception unused) {
            throw new IllegalArgumentException("Size parses failed");
        }
    }

    public Size(int i, int i2) {
        this.width = i;
        this.height = i2;
    }
}
