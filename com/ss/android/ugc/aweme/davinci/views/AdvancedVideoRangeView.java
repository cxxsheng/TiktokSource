package com.ss.android.ugc.aweme.davinci.views;

import X.C0XNL;
import X.C1F84;
import X.C1HDN;
import X.C1HDO;
import X.C683020Qjx;
import X.C694510R5y;
import X.C793190UxG;
import Y.ASListenerS37S0100000_51;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.ALambdaS987S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class AdvancedVideoRangeView extends ConstraintLayout {
    public final RecyclerView a;
    public final MoveCursorImageView b;
    public final View c;
    public float d;
    public final C1F84 e;
    public ImmutableFrameAdapter f;
    public C1HDO g;
    public int h;
    public boolean i;
    public boolean j;
    public C1HDN k;
    public C694510R5y<Long> l;

    /* renamed from: m, reason: collision with root package name */
    public C694510R5y<Long> f9302m;
    public C694510R5y<Long> n;

    public final C694510R5y<Long> getCurStartTimeEvent() {
        return this.l;
    }

    public final C1HDN getCursorTouchListener() {
        return this.k;
    }

    public final C694510R5y<Long> getOnScrollTouchUp() {
        return this.n;
    }

    public final C694510R5y<Long> getRangeSeekEvent() {
        return this.f9302m;
    }

    public final float getCursorOffsetX() {
        return this.b.getTranslationX();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e.LIZ();
    }

    public final void setCursorTouchListener(C1HDN c1hdn) {
        this.k = c1hdn;
    }

    public final void setCurStartTimeEvent(C694510R5y<Long> c694510R5y) {
        Intrinsics.checkNotNullParameter(c694510R5y, "<set-?>");
        this.l = c694510R5y;
    }

    public final void setCursorOffsetX(float f) {
        this.b.setTranslationX(f);
    }

    public final void setOnScrollTouchUp(C694510R5y<Long> c694510R5y) {
        Intrinsics.checkNotNullParameter(c694510R5y, "<set-?>");
        this.n = c694510R5y;
    }

    public final void setRangeSeekEvent(C694510R5y<Long> c694510R5y) {
        Intrinsics.checkNotNullParameter(c694510R5y, "<set-?>");
        this.f9302m = c694510R5y;
    }

    public final void D1(long j) {
        if (!this.j) {
            return;
        }
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        float f = (this.d * j) - this.h;
        floatRef.element = f;
        float fMax = Math.max(f, 0.0f);
        floatRef.element = fMax;
        floatRef.element = Math.min(fMax, this.c.getWidth());
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1HDM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setCursorOffsetX(floatRef.element);
            }
        });
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dav.vie3.AdvancedVideoRangeView", "com_ss_android_ugc_aweme_davinci_views_AdvancedVideoRangeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdvancedVideoRangeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E1(X.C1HDO r26, final long r27) {
        /*
            Method dump skipped, instructions count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.davinci.views.AdvancedVideoRangeView.E1(X.1HDO, long):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvancedVideoRangeView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new C1F84(new C683020Qjx());
        this.j = true;
        this.l = new C694510R5y<>();
        this.f9302m = new C694510R5y<>();
        this.n = new C694510R5y<>();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d01e2, this, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jj7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4p__res_0x7f0ac736);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        int i2 = (C793190UxG.LIZLLL - C793190UxG.LIZ) / 2;
        recyclerView.setPadding(i2, getPaddingTop(), i2, getPaddingBottom());
        recyclerView.setClipToPadding(false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hfq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        MoveCursorImageView moveCursorImageView = (MoveCursorImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.b = moveCursorImageView;
        moveCursorImageView.setOnMoveListener(new ALambdaS987S0100000_51(this, 38));
        moveCursorImageView.setOnMoveDownListener(new ALambdaS935S0100000_51(this, 177));
        moveCursorImageView.setOnMoveUpListener(new ALambdaS935S0100000_51(this, 178));
        recyclerView.addOnScrollListener(new ASListenerS37S0100000_51(this, 4));
    }
}
