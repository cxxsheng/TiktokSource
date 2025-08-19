package com.ss.android.ugc.aweme.comment.param;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ImagePageConfig implements Serializable {
    public final Integer containerId;
    public final boolean hideBottomInputBar;
    public final boolean hideComment;
    public final boolean hideDigg;
    public final boolean hidePublishImageTag;
    public final List<String> longPressFunctions;

    public final ImagePageConfig copy(boolean z, boolean z2, boolean z3, boolean z4, List<String> longPressFunctions, Integer num) {
        Intrinsics.checkNotNullParameter(longPressFunctions, "longPressFunctions");
        return new ImagePageConfig(z, z2, z3, z4, longPressFunctions, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImagePageConfig)) {
            return false;
        }
        ImagePageConfig imagePageConfig = (ImagePageConfig) obj;
        return this.hidePublishImageTag == imagePageConfig.hidePublishImageTag && this.hideComment == imagePageConfig.hideComment && this.hideDigg == imagePageConfig.hideDigg && this.hideBottomInputBar == imagePageConfig.hideBottomInputBar && Intrinsics.areEqual(this.longPressFunctions, imagePageConfig.longPressFunctions) && Intrinsics.areEqual(this.containerId, imagePageConfig.containerId);
    }

    public int hashCode() {
        int iHashCode = (((((((((this.hidePublishImageTag ? 1231 : 1237) * 31) + (this.hideComment ? 1231 : 1237)) * 31) + (this.hideDigg ? 1231 : 1237)) * 31) + (this.hideBottomInputBar ? 1231 : 1237)) * 31) + this.longPressFunctions.hashCode()) * 31;
        Integer num = this.containerId;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImagePageConfig(hidePublishImageTag=");
        sb.append(this.hidePublishImageTag);
        sb.append(", hideComment=");
        sb.append(this.hideComment);
        sb.append(", hideDigg=");
        sb.append(this.hideDigg);
        sb.append(", hideBottomInputBar=");
        sb.append(this.hideBottomInputBar);
        sb.append(", longPressFunctions=");
        sb.append(this.longPressFunctions);
        sb.append(", containerId=");
        sb.append(this.containerId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getContainerId() {
        return this.containerId;
    }

    public final boolean getHideBottomInputBar() {
        return this.hideBottomInputBar;
    }

    public final boolean getHideComment() {
        return this.hideComment;
    }

    public final boolean getHideDigg() {
        return this.hideDigg;
    }

    public final boolean getHidePublishImageTag() {
        return this.hidePublishImageTag;
    }

    public final List<String> getLongPressFunctions() {
        return this.longPressFunctions;
    }

    public ImagePageConfig() {
        this(false, false, false, false, new ArrayList(), null);
    }

    public ImagePageConfig(boolean z, boolean z2, boolean z3, boolean z4, List<String> longPressFunctions, Integer num) {
        Intrinsics.checkNotNullParameter(longPressFunctions, "longPressFunctions");
        this.hidePublishImageTag = z;
        this.hideComment = z2;
        this.hideDigg = z3;
        this.hideBottomInputBar = z4;
        this.longPressFunctions = longPressFunctions;
        this.containerId = num;
    }
}
