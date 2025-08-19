package com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.view;

import X.C0QPO;
import X.C0XNL;
import X.C1778750wHO;
import X.C719500S4b;
import X.C974180bLh;
import X.InterfaceC1761100vov;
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
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.view.ScrollListenerView;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.pixelplastic.MediaItem;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SingleSelectFrameView extends FrameLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    public boolean a;
    public final C974180bLh b;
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

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13380m;

    private final DuxTextView getClipDurationTextView() {
        Object value = this.f13380m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    private final View getIvLeft() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final ImageView getIvProgressLine() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final View getIvRight() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final ScrollListenerView getScrollView() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ScrollListenerView) value;
    }

    private final View getVFrameCover() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final void LIZLLL() {
        getIvLeft().setBackground(null);
        getIvRight().setBackground(null);
    }

    public final ItemFrameView getItemFrameView() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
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
        C974180bLh c974180bLh = this.b;
        c974180bLh.LIZ.evictAll();
        ((ArrayList) c974180bLh.LIZIZ).clear();
    }

    public final void LIZ(float f) {
        if (!this.c && this.a && f <= 1.0f && f >= 0.0f) {
            RelativeLayout.LayoutParams layoutParams = this.d;
            if (layoutParams != null) {
                layoutParams.leftMargin = (int) ((getVFrameCover().getWidth() * f) + C719500S4b.LIZ(38));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.generictemplatecut.pa.v.SingleSelectFrameView", "com_ss_android_ugc_aweme_tools_infini_generictemplatecut_panel_view_SingleSelectFrameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        this.b = new C974180bLh();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1f9b, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.f = viewInflate;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 301));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 303));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 305));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 302));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 300));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 304));
        this.f13380m = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 299));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(getIvLeft(), new View.OnTouchListener() { // from class: X.0wHP
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(getIvRight(), new View.OnTouchListener() { // from class: X.0wHQ
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        ViewGroup.LayoutParams layoutParams2 = getIvProgressLine().getLayoutParams();
        if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
            layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        this.d = layoutParams;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), this);
    }

    public final void LIZIZ(MediaItem data, Point videoSize, final long j, final C0QPO scrollListener) {
        long duration;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        Intrinsics.checkNotNullParameter(scrollListener, "scrollListener");
        if (C1778750wHO.LIZ(data)) {
            duration = data.getDuration();
        } else {
            duration = j;
        }
        this.e = duration;
        DuxTextView clipDurationTextView = getClipDurationTextView();
        StringBuilder sb = StringBuilderCache.get();
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(data.slotDuration() / 1000)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        sb.append('s');
        clipDurationTextView.setText(StringBuilderCache.release(sb));
        this.b.LIZJ = true;
        getItemFrameView().setFrameCache(this.b);
        ItemFrameView itemFrameView = getItemFrameView();
        String mediaPath = data.getMaterialPath();
        String mediaType = data.getType();
        int sourceStartTime = (int) data.getSourceStartTime();
        int i = (int) this.e;
        int iSlotDuration = (int) data.slotDuration();
        String materialId = data.getMaterialId();
        itemFrameView.getClass();
        Intrinsics.checkNotNullParameter(mediaPath, "mediaPath");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(materialId, "materialId");
        itemFrameView.a = mediaPath;
        itemFrameView.b = mediaType;
        itemFrameView.d = videoSize;
        itemFrameView.e = i;
        itemFrameView.c = sourceStartTime;
        itemFrameView.f = materialId;
        float f = itemFrameView.h;
        int screenWidth = (int) ((iSlotDuration / (UIUtils.getScreenWidth(itemFrameView.getContext()) - C719500S4b.LIZ(80))) * f);
        itemFrameView.j = screenWidth;
        itemFrameView.k = f / screenWidth;
        itemFrameView.getLayoutParams().width = (int) (i * itemFrameView.k);
        itemFrameView.LIZJ();
        itemFrameView.requestLayout();
        itemFrameView.LIZIZ();
        getScrollView().setOnScrollListener(new InterfaceC1761100vov() { // from class: X.0wHM
            @Override // X.InterfaceC1761100vov
            public final void LIZIZ(boolean z) {
                C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onTouched:");
                sb2.append(z);
                ToolsLogUtil.d(c1098190eZi, "ScrollListenerView", StringBuilderCache.release(sb2));
            }

            @Override // X.InterfaceC1761100vov
            public final void LIZLLL(ScrollListenerView view, int i2) {
                Intrinsics.checkNotNullParameter(view, "view");
                C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onScrollStateChanged:");
                sb2.append(i2);
                ToolsLogUtil.d(c1098190eZi, "ScrollListenerView", StringBuilderCache.release(sb2));
                if (i2 == 0) {
                    scrollListener.LIZ((int) (j * (view.getScrollX() / this.getItemFrameView().getWidth())));
                    this.c = false;
                } else {
                    if (i2 != 1) {
                        return;
                    }
                    this.c = true;
                    scrollListener.LIZIZ();
                }
            }

            @Override // X.InterfaceC1761100vov
            public final void LIZJ(ScrollListenerView view, boolean z, int i2) {
                Intrinsics.checkNotNullParameter(view, "view");
                C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onScroll:");
                sb2.append(z);
                ToolsLogUtil.d(c1098190eZi, "ScrollListenerView", StringBuilderCache.release(sb2));
                this.getItemFrameView().LIZLLL(i2);
                if (z) {
                    scrollListener.onScroll((int) (j * (i2 / this.getItemFrameView().getWidth())));
                }
            }
        });
    }
}
