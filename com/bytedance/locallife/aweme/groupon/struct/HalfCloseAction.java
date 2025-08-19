package com.bytedance.locallife.aweme.groupon.struct;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class HalfCloseAction {

    @SerializedName("close_animation")
    public final CloseAnimationConfig closeAnimation;

    public final HalfCloseAction copy(CloseAnimationConfig closeAnimationConfig) {
        return new HalfCloseAction(closeAnimationConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HalfCloseAction) && Intrinsics.areEqual(this.closeAnimation, ((HalfCloseAction) obj).closeAnimation);
    }

    public int hashCode() {
        CloseAnimationConfig closeAnimationConfig = this.closeAnimation;
        if (closeAnimationConfig == null) {
            return 0;
        }
        return closeAnimationConfig.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HalfCloseAction(closeAnimation=");
        sb.append(this.closeAnimation);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CloseAnimationConfig getCloseAnimation() {
        return this.closeAnimation;
    }

    public HalfCloseAction() {
        this(null);
    }

    public HalfCloseAction(CloseAnimationConfig closeAnimationConfig) {
        this.closeAnimation = closeAnimationConfig;
    }
}
