package com.ss.android.ugc.aweme.tools.infini.cover.selector.views;

import X.C0MFB;
import X.C0U20;
import X.C0XNL;
import X.C1373670lk2;
import X.C739860StR;
import X.C765610Tts;
import X.C766170Tum;
import X.C766180Tun;
import X.C769480U0h;
import X.InterfaceC766300Tuz;
import Y.ATListenerS447S0200000_18;
import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.setting.RecommendCoverExperiment2;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.views.CoverFrameSelectorView;
import com.ss.android.ugc.aweme.view.RadiusLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class CoverFrameSelectorView extends FrameLayout {
    public static final /* synthetic */ int j = 0;
    public final List<C766180Tun> a;
    public final RecyclerView b;
    public final C0MFB c;
    public final Lazy d;
    public boolean e;
    public long f;
    public final C769480U0h g;
    public final View h;
    public InterfaceC766300Tuz i;

    public final long getVibrateInterval() {
        return this.f;
    }

    public final C769480U0h getVideoCoverStrokeView() {
        return this.g;
    }

    public final RecyclerView.Adapter<RecyclerView.ViewHolder> getAdapter() {
        return this.b.getAdapter();
    }

    public final int getCoverFrameCount() {
        return this.g.getItemCount();
    }

    public final float getOneThumbHeight() {
        return this.g.getMeasuredHeight();
    }

    public final float getOneThumbWidth() {
        return this.g.getMeasuredWidth();
    }

    private final Vibrator getVibrator() {
        return (Vibrator) this.d.getValue();
    }

    public final void LJFF() {
        if (this.e) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            getVibrator().vibrate(VibrationEffect.createOneShot(35L, -1));
        } else {
            getVibrator().vibrate(35L);
        }
        this.e = true;
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0Tv0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.e = false;
            }
        }, this.f);
    }

    public final void setVibrateInterval(long j2) {
        this.f = j2;
    }

    public final void setOnScrollListener(InterfaceC766300Tuz onScrollListener) {
        Intrinsics.checkNotNullParameter(onScrollListener, "onScrollListener");
        this.i = onScrollListener;
    }

    public final void setAdapter(C766170Tum adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.b.setAdapter(adapter);
    }

    public final float LIZ(float f) {
        float oneThumbWidth;
        float f2 = 2;
        if (f <= getOneThumbWidth() / f2) {
            return 0.0f;
        }
        if (f >= getMeasuredWidth() - (getOneThumbWidth() / f2)) {
            f = getMeasuredWidth();
            oneThumbWidth = getOneThumbWidth();
        } else {
            oneThumbWidth = getOneThumbWidth() / f2;
        }
        return f - oneThumbWidth;
    }

    public final void LJ(boolean z) {
        if (z) {
            C1373670lk2.LJI(this.g);
            C1373670lk2.LJI(this.c);
            return;
        }
        C769480U0h c769480U0h = this.g;
        if (c769480U0h != null) {
            c769480U0h.setVisibility(8);
        }
        C0MFB c0mfb = this.c;
        if (c0mfb != null) {
            c0mfb.setVisibility(8);
        }
        InterfaceC766300Tuz interfaceC766300Tuz = this.i;
        if (interfaceC766300Tuz == null) {
            return;
        }
        interfaceC766300Tuz.LLFF(0.0f, false);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.sel.vie3.CoverFrameSelectorView", "com_ss_android_ugc_aweme_tools_infini_cover_selector_views_CoverFrameSelectorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.sel.vie3.CoverFrameSelectorView", "com_ss_android_ugc_aweme_tools_infini_cover_selector_views_CoverFrameSelectorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final float LIZIZ(float f) {
        float measuredWidth = f / (getMeasuredWidth() - getOneThumbWidth());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event.x= ");
        sb.append(f);
        sb.append(" percent=");
        sb.append(measuredWidth);
        C765610Tts.LIZ("CoverFrameSelectorView", StringBuilderCache.release(sb));
        if (!RecommendCoverExperiment2.INSTANCE.isOpen() && measuredWidth > 0.9f) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("event.x= ");
            sb2.append(f);
            sb2.append(" percent>=0.9");
            C765610Tts.LIZ("CoverFrameSelectorView", StringBuilderCache.release(sb2));
            return 0.9f;
        }
        return measuredWidth;
    }

    public static void LIZJ(CoverFrameSelectorView coverFrameSelectorView, float f) {
        coverFrameSelectorView.g.setX(f);
        coverFrameSelectorView.c.setX(f);
        InterfaceC766300Tuz interfaceC766300Tuz = coverFrameSelectorView.i;
        if (interfaceC766300Tuz != null) {
            float oneThumbWidth = f + (coverFrameSelectorView.getOneThumbWidth() / 2);
            Lazy lazy = UtilsKt.LIZ;
            interfaceC766300Tuz.LLFF(oneThumbWidth + UnitUtils.dp2px(10), C0U20.LIZ(coverFrameSelectorView.g));
        }
    }

    public final void LIZLLL(final float f, final int i) {
        if (getMeasuredWidth() <= 0) {
            if (i < 1) {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Tuy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZLLL(f, i + 1);
                    }
                });
                return;
            }
            return;
        }
        float measuredWidth = getMeasuredWidth() - getOneThumbWidth();
        float f2 = measuredWidth * f;
        this.g.setX(f2);
        this.c.setX(f2);
        LJ(true);
        InterfaceC766300Tuz interfaceC766300Tuz = this.i;
        if (interfaceC766300Tuz != null) {
            float oneThumbWidth = (getOneThumbWidth() / 2) + f2;
            Lazy lazy = UtilsKt.LIZ;
            interfaceC766300Tuz.LLFF(oneThumbWidth + UnitUtils.dp2px(10), C0U20.LIZ(this.g));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverFrameSelectorView  setVideoCoverXWithPercent >>> percent = ");
        sb.append(f);
        sb.append(", availableWidth = ");
        sb.append(measuredWidth);
        sb.append(" availableWidth * percent = ");
        sb.append(f2);
        C739860StR.LIZ(StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverFrameSelectorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        RadiusLayout radiusLayout = new RadiusLayout(context, attributeSet, 0);
        radiusLayout.setRoundDp(6.0f);
        RecyclerView recyclerView = new RecyclerView(context, attributeSet);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView.setHasFixedSize(true);
        this.b = recyclerView;
        C0MFB c0mfb = new C0MFB(context);
        c0mfb.setVisibility(4);
        this.c = c0mfb;
        this.d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS849S0100000_18(context, 488));
        this.f = 500L;
        C769480U0h c769480U0h = new C769480U0h(context);
        c769480U0h.setVisibility(4);
        c769480U0h.setStrokeColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
        this.g = c769480U0h;
        View view = new View(context, attributeSet);
        view.setBackgroundResource(R.drawable.__res_0x7f080f22);
        this.h = view;
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        addView(radiusLayout, layoutParams);
        radiusLayout.addView(recyclerView, layoutParams);
        addView(view, new FrameLayout.LayoutParams(-1, -1));
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        addView(c0mfb, layoutParams2);
        addView(c769480U0h, layoutParams2);
        Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = -1.0f;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ATListenerS447S0200000_18(this, floatRef, 1));
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Tux
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CoverFrameSelectorView coverFrameSelectorView = this.a;
                UtilsKt.LJIIIIZZ(coverFrameSelectorView.c, (int) coverFrameSelectorView.getOneThumbWidth());
            }
        });
    }
}
