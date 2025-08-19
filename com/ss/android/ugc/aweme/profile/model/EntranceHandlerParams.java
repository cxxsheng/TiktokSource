package com.ss.android.ugc.aweme.profile.model;

import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class EntranceHandlerParams {
    public final float bgHeight;
    public final float bgWidth;
    public final boolean hasRoundBg;
    public final int imageResource;
    public final FrameLayout.LayoutParams imageViewLayoutParams;
    public final View.OnClickListener listener;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntranceHandlerParams)) {
            return false;
        }
        EntranceHandlerParams entranceHandlerParams = (EntranceHandlerParams) obj;
        return this.imageResource == entranceHandlerParams.imageResource && Intrinsics.areEqual(this.imageViewLayoutParams, entranceHandlerParams.imageViewLayoutParams) && this.hasRoundBg == entranceHandlerParams.hasRoundBg && Float.compare(this.bgWidth, entranceHandlerParams.bgWidth) == 0 && Float.compare(this.bgHeight, entranceHandlerParams.bgHeight) == 0 && Intrinsics.areEqual(this.listener, entranceHandlerParams.listener);
    }

    public final int hashCode() {
        int i = this.imageResource * 31;
        FrameLayout.LayoutParams layoutParams = this.imageViewLayoutParams;
        int iHashCode = (((((((i + (layoutParams == null ? 0 : layoutParams.hashCode())) * 31) + (this.hasRoundBg ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.bgWidth)) * 31) + Float.floatToIntBits(this.bgHeight)) * 31;
        View.OnClickListener onClickListener = this.listener;
        return iHashCode + (onClickListener != null ? onClickListener.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EntranceHandlerParams(imageResource=");
        sb.append(this.imageResource);
        sb.append(", imageViewLayoutParams=");
        sb.append(this.imageViewLayoutParams);
        sb.append(", hasRoundBg=");
        sb.append(this.hasRoundBg);
        sb.append(", bgWidth=");
        sb.append(this.bgWidth);
        sb.append(", bgHeight=");
        sb.append(this.bgHeight);
        sb.append(", listener=");
        sb.append(this.listener);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final float LIZ() {
        return this.bgHeight;
    }

    public final float LIZIZ() {
        return this.bgWidth;
    }

    public final boolean LIZJ() {
        return this.hasRoundBg;
    }

    public final int LIZLLL() {
        return this.imageResource;
    }

    public final FrameLayout.LayoutParams LJ() {
        return this.imageViewLayoutParams;
    }

    public final View.OnClickListener LJFF() {
        return this.listener;
    }
}
