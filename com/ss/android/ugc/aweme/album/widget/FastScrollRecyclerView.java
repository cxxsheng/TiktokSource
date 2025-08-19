package com.ss.android.ugc.aweme.album.widget;

import X.C0QYL;
import X.C0QYY;
import X.C0QZ0;
import X.C0XNL;
import X.InterfaceC675470QUs;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.widget.FastScrollRecyclerView;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes9.dex */
public final class FastScrollRecyclerView extends RecyclerView {
    public C0QYY a;
    public int b;
    public final C0QZ0 c;
    public final Lazy d;
    public Boolean e;
    public InterfaceC675470QUs f;

    public final int getVelocityY() {
        return this.b;
    }

    private final int getScreenHeight() {
        return ((Number) this.d.getValue()).intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0QYY c0qyy = this.a;
        if (c0qyy != null) {
            c0qyy.LIZ(this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        RecyclerView recyclerView;
        C0QYY c0qyy = this.a;
        if (c0qyy != null && (recyclerView = c0qyy.f) != null) {
            recyclerView.removeOnScrollListener(c0qyy.f2031t);
            c0qyy.f = null;
        }
        super.onDetachedFromWindow();
    }

    public final void LJJ() {
        C0QYY c0qyy = this.a;
        if (c0qyy != null && C0QYY.LIZLLL(c0qyy.h) && c0qyy.h != null && c0qyy.getHandler() != null) {
            QmiHandler.removeCallbacks2(c0qyy.getHandler(), c0qyy.r);
            ViewPropertyAnimator viewPropertyAnimator = c0qyy.i;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            c0qyy.h.setVisibility(8);
        }
    }

    public final void setVelocityY(int i) {
        this.b = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FastScrollRecyclerView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setFastScrollEnabled(boolean z) {
        C0QYY c0qyy = this.a;
        if (c0qyy != null) {
            c0qyy.setEnabled(z);
        }
        this.e = Boolean.valueOf(z);
    }

    public final void setFastScrollListener(InterfaceC675470QUs interfaceC675470QUs) {
        C0QYY c0qyy = this.a;
        if (c0qyy != null) {
            c0qyy.setFastScrollListener(interfaceC675470QUs);
        }
        this.f = interfaceC675470QUs;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        C0QYY c0qyy = this.a;
        if (c0qyy != null) {
            c0qyy.setVisibility(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter<?> adapter) {
        C0QYY c0qyy;
        super.setAdapter(adapter);
        if ((adapter instanceof C0QYL) && (c0qyy = this.a) != null) {
            c0qyy.setSectionIndexer((C0QYL) adapter);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.w.FastScrollRecyclerView", "com_ss_android_ugc_aweme_album_widget_FastScrollRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FastScrollRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final boolean fling(int i, int i2) {
        this.b = i2;
        if (Math.abs(i2) > getScreenHeight() * 5) {
            AVPerformanceMonitor.LJIILIIL("tool_album_scroll_high_speed", "fling", null, null, 12);
        }
        if (Random.Default.nextFloat() < 0.1d) {
            AVPerformanceMonitor.LJIILIIL("tool_album_scroll", "fling", null, null, 12);
        }
        return super.fling(i, i2);
    }

    public static final void LJIJJLI(FastScrollRecyclerView fastScrollRecyclerView, Context context) {
        C0QYY c0qyy;
        C0QYY c0qyy2;
        fastScrollRecyclerView.getClass();
        C0QYY c0qyy3 = new C0QYY(context);
        fastScrollRecyclerView.a = c0qyy3;
        c0qyy3.setId(R.id.iba);
        SceneContextHookUtil.setViewInvokePoint(c0qyy3, "com.ss.android.ugc.aweme.album.widget.FastScrollRecyclerView.initFastScroller()");
        C0QYY c0qyy4 = fastScrollRecyclerView.a;
        if (c0qyy4 != null) {
            c0qyy4.setEnabled(false);
        }
        C0QYY c0qyy5 = fastScrollRecyclerView.a;
        if (c0qyy5 != null) {
            c0qyy5.LIZ(fastScrollRecyclerView);
        }
        if ((fastScrollRecyclerView.getAdapter() instanceof C0QYL) && (c0qyy2 = fastScrollRecyclerView.a) != null) {
            c0qyy2.setSectionIndexer((C0QYL) fastScrollRecyclerView.getAdapter());
        }
        Boolean bool = fastScrollRecyclerView.e;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            C0QYY c0qyy6 = fastScrollRecyclerView.a;
            if (c0qyy6 != null) {
                c0qyy6.setEnabled(zBooleanValue);
            }
        }
        InterfaceC675470QUs interfaceC675470QUs = fastScrollRecyclerView.f;
        if (interfaceC675470QUs != null && (c0qyy = fastScrollRecyclerView.a) != null) {
            c0qyy.setFastScrollListener(interfaceC675470QUs);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0QZ0, androidx.recyclerview.widget.RecyclerView$OnScrollListener] */
    public FastScrollRecyclerView(final Context context, final AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ?? r2 = new RecyclerView.OnScrollListener() { // from class: X.0QZ0
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, i2);
                if (i2 != 2) {
                    AVPerformanceMonitor.LJIIZILJ("tool_album_scroll", "scroll-changed", "monitor-fps", AFLambdaS371S0000000_16.get$arr$(215));
                    AVPerformanceMonitor.LJIIZILJ("tool_album_scroll_high_speed", "scroll-changed", "monitor-fps", AFLambdaS371S0000000_16.get$arr$(215));
                }
            }
        };
        this.c = r2;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 243));
        addOnScrollListener(r2);
        if (ABManager.getInstance().getBooleanValue(true, "album_scroller_indicator_enable", 31744, false)) {
            addOnScrollListener(new RecyclerView.OnScrollListener(context, attributeSet) { // from class: X.0QVf
                public final /* synthetic */ Context b;

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrollStateChanged(recyclerView, i2);
                    this.a.removeOnScrollListener(this);
                    FastScrollRecyclerView.LJIJJLI(this.a, this.b);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrolled(recyclerView, i2, i3);
                    if (i2 != 0 || i3 != 0) {
                        this.a.removeOnScrollListener(this);
                        FastScrollRecyclerView.LJIJJLI(this.a, this.b);
                    }
                }
            });
        }
    }
}
