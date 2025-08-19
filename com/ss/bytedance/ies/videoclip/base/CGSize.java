package com.ss.bytedance.ies.videoclip.base;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes8.dex */
public class CGSize implements Cloneable {
    public static final CGSize CGSizeZero = new CGSize(0.0f, 0.0f);
    public float height;
    public float width;

    public CGSize() {
        this(1.0f, 1.0f);
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public CGSize m1013clone() {
        return new CGSize(this.width, this.height);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(this.width);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.height);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CGSize)) {
            return false;
        }
        CGSize cGSize = (CGSize) obj;
        if (cGSize.width != this.width || cGSize.height != this.height) {
            return false;
        }
        return true;
    }

    public CGSize(float f, float f2) {
        this.width = f;
        this.height = f2;
    }
}
