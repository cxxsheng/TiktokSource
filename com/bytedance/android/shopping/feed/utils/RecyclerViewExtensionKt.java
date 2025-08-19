package com.bytedance.android.shopping.feed.utils;

import android.view.View;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class RecyclerViewExtensionKt {
    public static final View findCenterView(RecyclerView recyclerView, OrientationHelper helper, Integer num) {
        int childCount;
        int end;
        int position;
        int iAbs;
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(helper, "helper");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        View view = null;
        if (layoutManager != null && (childCount = layoutManager.getChildCount()) != 0) {
            if (layoutManager.getClipToPadding()) {
                end = helper.getStartAfterPadding() + (helper.getTotalSpace() / 2);
            } else {
                end = helper.getEnd() / 2;
            }
            int i = UserPublishActiveness.INVALID_VALUE;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = layoutManager.getChildAt(i2);
                if (childAt != null) {
                    position = layoutManager.getPosition(childAt);
                } else {
                    position = -1;
                }
                if ((num == null || position != num.intValue()) && (iAbs = Math.abs((helper.getDecoratedStart(childAt) + (helper.getDecoratedMeasurement(childAt) / 2)) - end)) < i) {
                    view = childAt;
                    i = iAbs;
                }
            }
        }
        return view;
    }
}
