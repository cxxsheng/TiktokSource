package com.tt.miniapp.component.nativeview.bgplay.video;

import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class VideoViewStateRecord {
    public final boolean isFullScreen;
    public final boolean viewControlsShow;
    public final ViewGroup.LayoutParams viewLayoutPrams;
    public final ViewGroup viewParent;
    public final int viewPosition;

    public final VideoViewStateRecord copy(int i, ViewGroup.LayoutParams layoutParams, ViewGroup viewGroup, boolean z, boolean z2) {
        return new VideoViewStateRecord(i, layoutParams, viewGroup, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoViewStateRecord)) {
            return false;
        }
        VideoViewStateRecord videoViewStateRecord = (VideoViewStateRecord) obj;
        return this.viewPosition == videoViewStateRecord.viewPosition && Intrinsics.areEqual(this.viewLayoutPrams, videoViewStateRecord.viewLayoutPrams) && Intrinsics.areEqual(this.viewParent, videoViewStateRecord.viewParent) && this.isFullScreen == videoViewStateRecord.isFullScreen && this.viewControlsShow == videoViewStateRecord.viewControlsShow;
    }

    public int hashCode() {
        int i = this.viewPosition * 31;
        ViewGroup.LayoutParams layoutParams = this.viewLayoutPrams;
        int iHashCode = (i + (layoutParams == null ? 0 : layoutParams.hashCode())) * 31;
        ViewGroup viewGroup = this.viewParent;
        return ((((iHashCode + (viewGroup != null ? viewGroup.hashCode() : 0)) * 31) + (this.isFullScreen ? 1231 : 1237)) * 31) + (this.viewControlsShow ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoViewStateRecord(viewPosition=");
        sb.append(this.viewPosition);
        sb.append(", viewLayoutPrams=");
        sb.append(this.viewLayoutPrams);
        sb.append(", viewParent=");
        sb.append(this.viewParent);
        sb.append(", isFullScreen=");
        sb.append(this.isFullScreen);
        sb.append(", viewControlsShow=");
        sb.append(this.viewControlsShow);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getViewControlsShow() {
        return this.viewControlsShow;
    }

    public final ViewGroup.LayoutParams getViewLayoutPrams() {
        return this.viewLayoutPrams;
    }

    public final ViewGroup getViewParent() {
        return this.viewParent;
    }

    public final int getViewPosition() {
        return this.viewPosition;
    }

    public final boolean isFullScreen() {
        return this.isFullScreen;
    }

    public VideoViewStateRecord(int i, ViewGroup.LayoutParams layoutParams, ViewGroup viewGroup, boolean z, boolean z2) {
        this.viewPosition = i;
        this.viewLayoutPrams = layoutParams;
        this.viewParent = viewGroup;
        this.isFullScreen = z;
        this.viewControlsShow = z2;
    }
}
