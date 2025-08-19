package com.ss.android.ugc.aweme.teen.commonfeed.flashmob;

import X.C0XNL;
import X.C0XUE;
import X.C1295300jhd;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FlashMobDetailRecyclerView extends RecyclerView {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    private final ScrollSwitchViewModel getScrollSwitchViewModel() {
        return (ScrollSwitchViewModel) this.a.getValue();
    }

    public final int getDivideSize() {
        return ((Number) this.b.getValue()).intValue();
    }

    public final int getEdgeSize() {
        return ((Number) this.d.getValue()).intValue();
    }

    public final int getHalfDivideSize() {
        return ((Number) this.c.getValue()).intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.fla1.FlashMobDetailRecyclerView", "com_ss_android_ugc_aweme_teen_commonfeed_flashmob_FlashMobDetailRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashMobDetailRecyclerView(Context context, AttributeSet attributeSet, int i) {
        int i2;
        LiveData<Integer> screenOrientation;
        Integer value;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = C0XUE.LIZJ(ScrollSwitchViewModel.class, new ALambdaS859S0100000_28(context, 729));
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1390));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 728));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1391));
        if (C1295300jhd.LIZ()) {
            ScrollSwitchViewModel scrollSwitchViewModel = getScrollSwitchViewModel();
            if (scrollSwitchViewModel != null && (screenOrientation = scrollSwitchViewModel.getScreenOrientation()) != null && (value = screenOrientation.getValue()) != null && value.intValue() == 1) {
                i2 = 4;
            } else {
                i2 = 5;
            }
        } else {
            i2 = 3;
        }
        WrapGridLayoutManager wrapGridLayoutManager = new WrapGridLayoutManager(context, i2);
        wrapGridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0k8r
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i3) {
                GridLayoutManager gridLayoutManager;
                RecyclerView.LayoutManager layoutManager = this.LIZ.getLayoutManager();
                if (layoutManager instanceof GridLayoutManager) {
                    gridLayoutManager = (GridLayoutManager) layoutManager;
                } else {
                    gridLayoutManager = null;
                }
                if (gridLayoutManager == null) {
                    return 1;
                }
                RecyclerView.Adapter adapter = this.LIZ.getAdapter();
                if (adapter != null && adapter.getItemViewType(i3) == 0) {
                    return 1;
                }
                return gridLayoutManager.getSpanCount();
            }
        });
        addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0k8s
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                GridLayoutManager gridLayoutManager;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getAdapter() == null) {
                    super.getItemOffsets(outRect, view, parent, state);
                    return;
                }
                RecyclerView.LayoutManager layoutManager = this.a.getLayoutManager();
                if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    Intrinsics.checkNotNull(adapter);
                    int itemViewType = adapter.getItemViewType(childAdapterPosition);
                    if (itemViewType != 0) {
                        if (itemViewType != 1) {
                            super.getItemOffsets(outRect, view, parent, state);
                            return;
                        } else {
                            outRect.set(0, UnitUtils.dp2px(12.0d), 0, UnitUtils.dp2px(100.0d));
                            return;
                        }
                    }
                    int spanCount = childAdapterPosition % gridLayoutManager.getSpanCount();
                    if (spanCount == 0) {
                        outRect.set(this.a.getEdgeSize(), 0, this.a.getHalfDivideSize(), this.a.getDivideSize());
                        return;
                    }
                    if (1 <= spanCount && spanCount < gridLayoutManager.getSpanCount() - 1) {
                        outRect.set(this.a.getHalfDivideSize(), 0, this.a.getHalfDivideSize(), this.a.getDivideSize());
                        return;
                    } else {
                        if (spanCount != gridLayoutManager.getSpanCount() - 1) {
                            return;
                        }
                        outRect.set(this.a.getHalfDivideSize(), 0, this.a.getEdgeSize(), this.a.getDivideSize());
                        return;
                    }
                }
                super.getItemOffsets(outRect, view, parent, state);
            }
        });
        setLayoutManager(wrapGridLayoutManager);
    }
}
