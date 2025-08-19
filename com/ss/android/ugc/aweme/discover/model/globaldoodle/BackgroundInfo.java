package com.ss.android.ugc.aweme.discover.model.globaldoodle;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class BackgroundInfo {
    public final boolean enableAddResultMask;
    public final FloatingBgColor floatingBgColor;
    public final BackgroundImage fullScreenBgImage;

    public BackgroundInfo() {
        this(false, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackgroundInfo)) {
            return false;
        }
        BackgroundInfo backgroundInfo = (BackgroundInfo) obj;
        return Intrinsics.areEqual(this.floatingBgColor, backgroundInfo.floatingBgColor) && Intrinsics.areEqual(this.fullScreenBgImage, backgroundInfo.fullScreenBgImage) && this.enableAddResultMask == backgroundInfo.enableAddResultMask;
    }

    public final int hashCode() {
        FloatingBgColor floatingBgColor = this.floatingBgColor;
        int iHashCode = (floatingBgColor == null ? 0 : floatingBgColor.hashCode()) * 31;
        BackgroundImage backgroundImage = this.fullScreenBgImage;
        return ((iHashCode + (backgroundImage != null ? backgroundImage.hashCode() : 0)) * 31) + (this.enableAddResultMask ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackgroundInfo(floatingBgColor=");
        sb.append(this.floatingBgColor);
        sb.append(", fullScreenBgImage=");
        sb.append(this.fullScreenBgImage);
        sb.append(", enableAddResultMask=");
        sb.append(this.enableAddResultMask);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.enableAddResultMask;
    }

    public final FloatingBgColor LIZIZ() {
        return this.floatingBgColor;
    }

    public final BackgroundImage LIZJ() {
        return this.fullScreenBgImage;
    }

    public BackgroundInfo(boolean z, int i) {
        z = (i & 4) != 0 ? false : z;
        this.floatingBgColor = null;
        this.fullScreenBgImage = null;
        this.enableAddResultMask = z;
    }
}
