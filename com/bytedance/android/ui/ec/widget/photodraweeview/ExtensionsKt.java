package com.bytedance.android.ui.ec.widget.photodraweeview;

import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ExtensionsKt {
    public static final void gone(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final void visible(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }

    public static final int getDp(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) TypedValue.applyDimension(1, number.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public static View findCenterView$default(RecyclerView recyclerView, OrientationHelper helper, Integer num, int i, Object obj) {
        int childCount;
        int end;
        int position;
        int iAbs;
        View view = null;
        if ((i & 2) != 0) {
            num = null;
        }
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(helper, "helper");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null && (childCount = layoutManager.getChildCount()) != 0) {
            if (layoutManager.getClipToPadding()) {
                end = helper.getStartAfterPadding() + (helper.getTotalSpace() / 2);
            } else {
                end = helper.getEnd() / 2;
            }
            int i2 = UserPublishActiveness.INVALID_VALUE;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = layoutManager.getChildAt(i3);
                if (childAt != null) {
                    position = layoutManager.getPosition(childAt);
                } else {
                    position = -1;
                }
                if ((num == null || position != num.intValue()) && (iAbs = Math.abs((helper.getDecoratedStart(childAt) + (helper.getDecoratedMeasurement(childAt) / 2)) - end)) < i2) {
                    view = childAt;
                    i2 = iAbs;
                }
            }
        }
        return view;
    }
}
