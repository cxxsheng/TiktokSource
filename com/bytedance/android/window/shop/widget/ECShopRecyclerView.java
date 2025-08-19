package com.bytedance.android.window.shop.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopRecyclerView extends RecyclerView {
    public static final /* synthetic */ int d = 0;
    public final int[] a;
    public final int[] b;
    public final int[] c;

    @Override // androidx.recyclerview.widget.RecyclerView
    public WindowTypeSeparatedAdapter getAdapter() {
        RecyclerView.Adapter adapter = super.getAdapter();
        if (adapter instanceof WindowTypeSeparatedAdapter) {
            return (WindowTypeSeparatedAdapter) adapter;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public StaggeredGridLayoutManager getLayoutManager() {
        RecyclerView.LayoutManager layoutManager = super.getLayoutManager();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            return (StaggeredGridLayoutManager) layoutManager;
        }
        return null;
    }

    public final int LJIJJLI() {
        int[] iArrFindFirstCompletelyVisibleItemPositions;
        StaggeredGridLayoutManager layoutManager = getLayoutManager();
        if (layoutManager == null || (iArrFindFirstCompletelyVisibleItemPositions = layoutManager.findFirstCompletelyVisibleItemPositions(this.a)) == null) {
            return 0;
        }
        return iArrFindFirstCompletelyVisibleItemPositions[0];
    }

    public final int LJJ() {
        int[] iArrFindLastVisibleItemPositions;
        StaggeredGridLayoutManager layoutManager = getLayoutManager();
        if (layoutManager == null || (iArrFindLastVisibleItemPositions = layoutManager.findLastVisibleItemPositions(this.c)) == null) {
            return 0;
        }
        return iArrFindLastVisibleItemPositions[0];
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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.ECShopRecyclerView", "com_bytedance_android_window_shop_widget_ECShopRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter<?> adapter) {
        if (adapter == null) {
            return;
        }
        if (adapter instanceof WindowTypeSeparatedAdapter) {
            super.setAdapter(adapter);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adapter is ");
        sb.append(adapter.getClass());
        sb.append(", but ");
        sb.append(WindowTypeSeparatedAdapter.class);
        sb.append(" is required");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            super.setLayoutManager(layoutManager);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ls ");
        sb.append(layoutManager);
        sb.append(" is not allowed, you must use a ");
        sb.append(StaggeredGridLayoutManager.class);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new int[2];
        this.b = new int[2];
        this.c = new int[2];
    }
}
