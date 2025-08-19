package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class BoxConfig implements Serializable {

    @SerializedName("widths")
    public int[] widths;

    public final BoxConfig copy(int[] iArr) {
        return new BoxConfig(iArr);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BoxConfig(widths=");
        sb.append(Arrays.toString(this.widths));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int[] getWidths() {
        return this.widths;
    }

    public int hashCode() {
        int[] iArr = this.widths;
        if (iArr != null) {
            return Arrays.hashCode(iArr);
        }
        return 0;
    }

    public BoxConfig() {
        this(new int[]{70, 88});
    }

    public final void setWidths(int[] iArr) {
        this.widths = iArr;
    }

    public BoxConfig(int[] iArr) {
        this.widths = iArr;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(BoxConfig.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.model.BoxConfig");
        BoxConfig boxConfig = (BoxConfig) obj;
        int[] iArr = this.widths;
        if (iArr != null) {
            int[] iArr2 = boxConfig.widths;
            if (iArr2 == null || !Arrays.equals(iArr, iArr2)) {
                return false;
            }
        } else if (boxConfig.widths != null) {
            return false;
        }
        return true;
    }
}
