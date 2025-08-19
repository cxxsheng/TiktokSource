package com.bytedance.ies.fluent_snap_helper;

import X.C2183121APj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class FluentLinearLayoutManager extends LinearLayoutManager {
    public OrientationHelper a;
    public OrientationHelper b;

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void calculateExtraLayoutSpace(RecyclerView.State state, int[] extraLayoutSpace) {
        OrientationHelper orientationHelperCreateHorizontalHelper;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(extraLayoutSpace, "extraLayoutSpace");
        View viewLIZ = C2183121APj.LIZ(this, getChildCount());
        if (canScrollVertically()) {
            orientationHelperCreateHorizontalHelper = this.a;
            if (orientationHelperCreateHorizontalHelper == null) {
                orientationHelperCreateHorizontalHelper = OrientationHelper.createVerticalHelper(this);
                Intrinsics.checkNotNull(orientationHelperCreateHorizontalHelper);
                this.a = orientationHelperCreateHorizontalHelper;
            }
        } else if (canScrollHorizontally()) {
            orientationHelperCreateHorizontalHelper = this.b;
            if (orientationHelperCreateHorizontalHelper == null) {
                orientationHelperCreateHorizontalHelper = OrientationHelper.createHorizontalHelper(this);
                Intrinsics.checkNotNull(orientationHelperCreateHorizontalHelper);
                this.b = orientationHelperCreateHorizontalHelper;
            }
        } else {
            throw new IllegalStateException("layoutManager can't scroll");
        }
        int endAfterPadding = orientationHelperCreateHorizontalHelper.getEndAfterPadding() - orientationHelperCreateHorizontalHelper.getStartAfterPadding();
        if (viewLIZ != null) {
            int decoratedStart = orientationHelperCreateHorizontalHelper.getDecoratedStart(viewLIZ);
            int decoratedEnd = orientationHelperCreateHorizontalHelper.getDecoratedEnd(viewLIZ);
            extraLayoutSpace[0] = Math.max(endAfterPadding, (orientationHelperCreateHorizontalHelper.getStartAfterPadding() - decoratedStart) + 1);
            extraLayoutSpace[1] = Math.max(endAfterPadding, (decoratedEnd - orientationHelperCreateHorizontalHelper.getEndAfterPadding()) + endAfterPadding);
            return;
        }
        extraLayoutSpace[0] = endAfterPadding;
        extraLayoutSpace[1] = endAfterPadding;
    }

    public FluentLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
