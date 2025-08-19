package com.ss.android.ugc.aweme.share.qrcode.loop.land;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CenterZoomLayoutManager extends LinearLayoutManager {
    public final float a;
    public final float b;

    public final void LJIILLIIL() {
        float width = getWidth() / 2.0f;
        float f = this.b * width;
        float f2 = 1.0f - this.a;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            Intrinsics.checkNotNull(childAt);
            float decoratedRight = (getDecoratedRight(childAt) + getDecoratedLeft(childAt)) / 2.0f;
            float fMin = Math.min(f, Math.abs(width - decoratedRight));
            float f3 = (((f2 - 1.0f) * (fMin - 0.0f)) / (f - 0.0f)) + 1.0f;
            childAt.setScaleX(f3);
            childAt.setScaleY(f3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scrollHorizontallyBy i ");
            sb.append(i);
            sb.append(" d ");
            sb.append(fMin);
            sb.append(" scale ");
            sb.append(f3);
            sb.append(" childMidpoint ");
            sb.append(decoratedRight);
            sb.append(" child ");
            sb.append(childAt);
            CrashlyticsWrapper.log("CenterZoomLayoutManager", StringBuilderCache.release(sb));
        }
    }

    public final void LJIIZILJ() {
        float height = getHeight() / 2.0f;
        float f = this.b * height;
        float f2 = 1.0f - this.a;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            Intrinsics.checkNotNull(childAt);
            float fMin = (((f2 - 1.0f) * (Math.min(f, Math.abs(height - ((getDecoratedBottom(childAt) + getDecoratedTop(childAt)) / 2.0f))) - 0.0f)) / (f - 0.0f)) + 1.0f;
            childAt.setScaleX(fMin);
            childAt.setScaleY(fMin);
        }
    }

    public CenterZoomLayoutManager(Context context, int i) {
        super(context, i, false);
        this.a = 0.11f;
        this.b = 0.9f;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(state, "state");
        final Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0eLB
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                return (i4 + ((i5 - i4) / 2)) - (i2 + ((i3 - i2) / 2));
            }
        };
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            Intrinsics.checkNotNullParameter(recycler, "recycler");
            Intrinsics.checkNotNullParameter(state, "state");
            if (getOrientation() != 0) {
                return 0;
            }
            int iScrollHorizontallyBy = super.scrollHorizontallyBy(i, recycler, state);
            LJIILLIIL();
            return iScrollHorizontallyBy;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.qr.loop.lan20.CenterZoomLayoutManager", "com_ss_android_ugc_aweme_share_qrcode_loop_land_CenterZoomLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            Intrinsics.checkNotNullParameter(recycler, "recycler");
            Intrinsics.checkNotNullParameter(state, "state");
            if (getOrientation() != 1) {
                return 0;
            }
            int iScrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
            LJIIZILJ();
            return iScrollVerticallyBy;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.qr.loop.lan20.CenterZoomLayoutManager", "com_ss_android_ugc_aweme_share_qrcode_loop_land_CenterZoomLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }
}
