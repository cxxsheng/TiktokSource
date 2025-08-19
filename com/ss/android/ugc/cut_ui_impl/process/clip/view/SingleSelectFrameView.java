package com.ss.android.ugc.cut_ui_impl.process.clip.view;

import X.C0WQY;
import X.C0XNL;
import X.C1112450ewi;
import X.C974170bLg;
import X.InterfaceC1761090vou;
import Y.ATListenerS255S0000000_35;
import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui_impl.process.clip.view.ScrollListenerView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SingleSelectFrameView extends FrameLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f13795m = 0;
    public boolean a;
    public final C974170bLg b;
    public boolean c;
    public final RelativeLayout.LayoutParams d;
    public long e;
    public final View f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    private final View getIvLeft() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-ivLeft>(...)");
        return (View) value;
    }

    private final ImageView getIvProgressLine() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-ivProgressLine>(...)");
        return (ImageView) value;
    }

    private final View getIvRight() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-ivRight>(...)");
        return (View) value;
    }

    private final ScrollListenerView getScrollView() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-scrollView>(...)");
        return (ScrollListenerView) value;
    }

    private final View getVFrameCover() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-vFrameCover>(...)");
        return (View) value;
    }

    public final ItemFrameView getItemFrameView() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-itemFrameView>(...)");
        return (ItemFrameView) value;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(getViewTreeObserver(), this);
        this.a = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.LIZJ = false;
        C974170bLg c974170bLg = this.b;
        c974170bLg.LIZ.evictAll();
        ((ArrayList) c974170bLg.LIZIZ).clear();
    }

    public final void LIZ(float f) {
        if (!this.c && this.a && f <= 1.0f && f >= 0.0f) {
            RelativeLayout.LayoutParams layoutParams = this.d;
            if (layoutParams != null) {
                layoutParams.leftMargin = (int) ((getVFrameCover().getWidth() * f) + getIvLeft().getWidth());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getIvProgressLine(), this.d);
            requestLayout();
        }
    }

    public final void LIZJ(float f) {
        getScrollView().scrollTo((int) (getItemFrameView().getWidth() * f), 0);
        getItemFrameView().LIZLLL((int) (getItemFrameView().getWidth() * f));
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.cut_ui_impl.pro3.cli22.v.SingleSelectFrameView", "com_ss_android_ugc_cut_ui_impl_process_clip_view_SingleSelectFrameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleSelectFrameView(Context context, AttributeSet attributeSet) {
        RelativeLayout.LayoutParams layoutParams;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new C974170bLg();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d20f3, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(context).inflate(R.…ayout_single_frame, this)");
        this.f = viewInflate;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 390));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 392));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 394));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 391));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 389));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 393));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(getIvLeft(), new ATListenerS255S0000000_35(2));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(getIvRight(), new ATListenerS255S0000000_35(2));
        ViewGroup.LayoutParams layoutParams2 = getIvProgressLine().getLayoutParams();
        if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
            layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        this.d = layoutParams;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), this);
        new LinkedHashMap();
    }

    public final void LIZIZ(MediaItem data, Point videoSize, final long j, final C1112450ewi scrollListener) {
        long j2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        Intrinsics.checkNotNullParameter(scrollListener, "scrollListener");
        if (Intrinsics.areEqual(data.p, UGCMonitor.TYPE_PHOTO)) {
            j2 = data.k;
        } else {
            j2 = j;
        }
        this.e = j2;
        this.b.LIZJ = true;
        getItemFrameView().setFrameCache(this.b);
        ItemFrameView itemFrameView = getItemFrameView();
        String mediaPath = data.l;
        String mediaType = data.p;
        int i = (int) data.f13791m;
        int i2 = (int) this.e;
        int i3 = (int) data.k;
        itemFrameView.getClass();
        Intrinsics.checkNotNullParameter(mediaPath, "mediaPath");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        itemFrameView.a = mediaPath;
        itemFrameView.b = mediaType;
        itemFrameView.d = videoSize;
        itemFrameView.e = i2;
        itemFrameView.c = i;
        Context context = itemFrameView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        float fLIZIZ = i3 / (C0WQY.LIZIZ(context) - C0WQY.LIZ(80.0f));
        float f = itemFrameView.g;
        int i4 = (int) (fLIZIZ * f);
        itemFrameView.i = i4;
        itemFrameView.j = f / i4;
        itemFrameView.getLayoutParams().width = (int) (i2 * itemFrameView.j);
        itemFrameView.LIZJ();
        itemFrameView.requestLayout();
        itemFrameView.LIZIZ();
        getScrollView().setOnScrollListener(new InterfaceC1761090vou() { // from class: X.0wHH
            @Override // X.InterfaceC1761090vou
            public final void LIZIZ(boolean z) {
                Intrinsics.checkNotNullParameter(this, "this");
                C1113830eyw.LIZ("ScrollListenerView", Intrinsics.stringPlus("onTouched:", Boolean.valueOf(z)));
            }

            @Override // X.InterfaceC1761090vou
            public final void LIZJ(ScrollListenerView view, int i5) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(this, "this");
                C1113830eyw.LIZ("ScrollListenerView", Intrinsics.stringPlus("onScrollStateChanged:", Integer.valueOf(i5)));
                if (i5 == 0) {
                    scrollListener.LIZ((int) (j * (view.getScrollX() / this.getItemFrameView().getWidth())));
                    this.c = false;
                } else {
                    if (i5 != 1) {
                        return;
                    }
                    this.c = true;
                    scrollListener.LIZIZ();
                }
            }

            @Override // X.InterfaceC1761090vou
            public final void LIZ(ScrollListenerView view, boolean z, int i5) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(this, "this");
                C1113830eyw.LIZ("ScrollListenerView", Intrinsics.stringPlus("onScroll:", Boolean.valueOf(z)));
                this.getItemFrameView().LIZLLL(i5);
                if (z) {
                    scrollListener.onScroll((int) (j * (i5 / this.getItemFrameView().getWidth())));
                }
            }
        });
    }
}
