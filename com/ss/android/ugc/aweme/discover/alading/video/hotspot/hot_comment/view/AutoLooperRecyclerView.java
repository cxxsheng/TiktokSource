package com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment.view;

import X.C0XNL;
import X.InterfaceC1073540dvx;
import X.InterfaceC1074200dx1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public class AutoLooperRecyclerView extends RecyclerView implements ByteXGenericLifecycleObserver {

    /* renamed from: m, reason: collision with root package name */
    public static final String f9345m = Reflection.getOrCreateKotlinClass(AutoLooperRecyclerView.class).getSimpleName();
    public int a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public InterfaceC1073540dvx f;
    public final Interpolator g;
    public boolean h;
    public int i;
    public int j;
    public final int k;
    public boolean l;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public static final String getTAG() {
        return f9345m;
    }

    public final int getCurrentPage() {
        return this.c;
    }

    public final boolean getLoading() {
        return this.b;
    }

    public final InterfaceC1073540dvx getLoadmore() {
        return this.f;
    }

    public final int getPreviousTotalItemCount() {
        return this.e;
    }

    public final int getStartingPageIndex() {
        return this.d;
    }

    public final int getVisibleThreshold() {
        return this.a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.h = true;
    }

    public final void LJJ() {
        if (!isAttachedToWindow()) {
            return;
        }
        smoothScrollBy(Math.abs(this.k), Math.abs(this.k), this.g);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        if (!isLayoutRequested()) {
            requestLayout();
        }
        this.l = true;
        super.onAttachedToWindow();
        getHandler().post(new Runnable() { // from class: X.0dwy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJI();
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.l = false;
        super.onDetachedFromWindow();
        getHandler().post(new Runnable() { // from class: X.0dwz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.stopScroll();
            }
        });
    }

    public final void LJJI() {
        if (getScrollState() != 2 && this.l && this.h && getAdapter() != null) {
            getHandler().postDelayed(new Runnable() { // from class: X.0dx0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJ();
                }
            }, 20L);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onScrollStateChanged(int i) {
        super.onScrollStateChanged(i);
    }

    public final void setCurrentPage(int i) {
        this.c = i;
    }

    public final void setLoading(boolean z) {
        this.b = z;
    }

    public final void setLoadmore(InterfaceC1073540dvx interfaceC1073540dvx) {
        this.f = interfaceC1073540dvx;
    }

    public final void setPreviousTotalItemCount(int i) {
        this.e = i;
    }

    public final void setStartingPageIndex(int i) {
        this.d = i;
    }

    public final void setVisibleThreshold(int i) {
        this.a = i;
    }

    public final int LJIJJLI(int[] lastVisibleItemPositions) {
        Intrinsics.checkNotNullParameter(lastVisibleItemPositions, "lastVisibleItemPositions");
        int length = lastVisibleItemPositions.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (i2 == 0) {
                i = lastVisibleItemPositions[i2];
            } else {
                int i3 = lastVisibleItemPositions[i2];
                if (i3 > i) {
                    i = i3;
                }
            }
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(false, motionEvent, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ala.vi.hot.hot_comment.v.AutoLooperRecyclerView", "com_ss_android_ugc_aweme_discover_alading_video_hotspot_hot_comment_view_AutoLooperRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(false, motionEvent, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ala.vi.hot.hot_comment.v.AutoLooperRecyclerView", "com_ss_android_ugc_aweme_discover_alading_video_hotspot_hot_comment_view_AutoLooperRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoLooperRecyclerView(Context context, AttributeSet attr) {
        super(context, attr);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        this.a = 6;
        this.g = new LinearInterpolator();
        this.k = 80;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onScrolled(int i, int i2) {
        int itemCount;
        int iFindLastVisibleItemPosition = 0;
        if (i == 0) {
            this.j += i2;
            if (Math.abs(this.j) >= Math.abs(this.k)) {
                this.j = 0;
                LJJ();
            }
        } else {
            this.i += i;
            if (Math.abs(this.i) >= Math.abs(this.k)) {
                this.i = 0;
                LJJ();
            }
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            RecyclerView.LayoutManager layoutManager2 = getLayoutManager();
            Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
            int[] iArrFindLastVisibleItemPositions = ((StaggeredGridLayoutManager) layoutManager2).findLastVisibleItemPositions(null);
            Intrinsics.checkNotNull(iArrFindLastVisibleItemPositions);
            iFindLastVisibleItemPosition = LJIJJLI(iArrFindLastVisibleItemPositions);
        } else if (layoutManager instanceof GridLayoutManager) {
            RecyclerView.LayoutManager layoutManager3 = getLayoutManager();
            Intrinsics.checkNotNull(layoutManager3, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager3).findLastVisibleItemPosition();
        } else if (layoutManager instanceof LinearLayoutManager) {
            RecyclerView.LayoutManager layoutManager4 = getLayoutManager();
            Intrinsics.checkNotNull(layoutManager4, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager4).findLastVisibleItemPosition();
        }
        if (getAdapter() instanceof InterfaceC1074200dx1) {
            Object adapter = getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment.view.AutoLooperRecyclerView.ILopperDelegate");
            itemCount = ((InterfaceC1074200dx1) adapter).getRealItemCount();
        } else {
            RecyclerView.LayoutManager layoutManager5 = getLayoutManager();
            Intrinsics.checkNotNull(layoutManager5);
            itemCount = layoutManager5.getItemCount();
        }
        Object adapter2 = getAdapter();
        Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment.view.AutoLooperRecyclerView.ILopperDelegate");
        int iLLILL = ((InterfaceC1074200dx1) adapter2).LLILL(iFindLastVisibleItemPosition);
        if (!this.b && iLLILL + this.a > itemCount) {
            this.b = true;
            InterfaceC1073540dvx interfaceC1073540dvx = this.f;
            if (interfaceC1073540dvx != null) {
                interfaceC1073540dvx.onLoadMore();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }
}
