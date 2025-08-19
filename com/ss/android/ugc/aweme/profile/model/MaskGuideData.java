package com.ss.android.ugc.aweme.profile.model;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MaskGuideData {
    public final boolean showMask = false;
    public final List<Rect> highlights = null;
    public final int topMargin = 0;
    public final View clickableView = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaskGuideData)) {
            return false;
        }
        MaskGuideData maskGuideData = (MaskGuideData) obj;
        return this.showMask == maskGuideData.showMask && Intrinsics.areEqual(this.highlights, maskGuideData.highlights) && this.topMargin == maskGuideData.topMargin && Intrinsics.areEqual(this.clickableView, maskGuideData.clickableView);
    }

    public final int hashCode() {
        int i = (this.showMask ? 1231 : 1237) * 31;
        List<Rect> list = this.highlights;
        int iHashCode = (((i + (list == null ? 0 : list.hashCode())) * 31) + this.topMargin) * 31;
        View view = this.clickableView;
        return iHashCode + (view != null ? view.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaskGuideData(showMask=");
        sb.append(this.showMask);
        sb.append(", highlights=");
        sb.append(this.highlights);
        sb.append(", topMargin=");
        sb.append(this.topMargin);
        sb.append(", clickableView=");
        sb.append(this.clickableView);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
