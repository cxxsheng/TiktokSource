package com.bytedance.android.shopping.anchorv4.leftpan;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LeftPanGuideMeta implements Serializable {

    @SerializedName("jump_url")
    public final String jumpUrl;

    public final LeftPanGuideMeta copy(String str) {
        return new LeftPanGuideMeta(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LeftPanGuideMeta) && Intrinsics.areEqual(this.jumpUrl, ((LeftPanGuideMeta) obj).jumpUrl);
    }

    public int hashCode() {
        String str = this.jumpUrl;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LeftPanGuideMeta(jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public LeftPanGuideMeta() {
        this(null);
    }

    public LeftPanGuideMeta(String str) {
        this.jumpUrl = str;
    }
}
