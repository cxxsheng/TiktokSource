package com.ss.android.ad.splash.core.ui.compliance.button.normal;

import X.C0X6T;
import X.C0X77;
import X.C0X7D;
import X.C0XNL;
import X.C21346118Yu;
import X.C21351818aP;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton;
import com.ss.android.ad.splash.core.ui.compliance.button.BlingDrawable;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AFLambdaS433S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public abstract class AbsBlingAdButton extends NormalAdButton implements C0X77 {
    public final BlingDrawable k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C0X6T f8331m;

    public abstract Animator LJII();

    public final BlingDrawable getBlingDrawable() {
        return this.k;
    }

    @Override // X.C0X77
    public final void LJLJJI() {
        this.k.stop();
        this.f8331m.LIZ();
    }

    @Override // android.view.View
    public final void onDrawForeground(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDrawForeground(canvas);
        this.k.draw(canvas);
    }

    @Override // com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton
    public void LIZIZ(C21351818aP clickArea) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        super.LIZIZ(clickArea);
        if (!clickArea.LIZIZ()) {
            C21346118Yu.LIZJ(R.drawable.__res_0x7f085c76, this, AFLambdaS433S0000000_20.get$arr$(8));
        }
    }

    @Override // com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton
    public final void LJI(C21351818aP clickArea) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        super.LJI(clickArea);
        if (clickArea.LJIIL >= 20) {
            getTitleTv().setTypeface(null);
            getTitleTv().setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable who) {
        Intrinsics.checkNotNullParameter(who, "who");
        if (!super.verifyDrawable(who) && !Intrinsics.areEqual(who, this.k)) {
            return false;
        }
        return true;
    }

    public AbsBlingAdButton(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        BlingDrawable blingDrawable = new BlingDrawable();
        blingDrawable.setCallback(this);
        this.k = blingDrawable;
        this.f8331m = new C0X6T(new ALambdaS851S0100000_20(this, ReportExperiment.MASK_REPORT));
    }

    @Override // com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton
    public final void LIZLLL(C21351818aP clickArea) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        super.LIZLLL(clickArea);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(C0X7D.LIZIZ((float) clickArea.LJ, this)) * 2;
        setMinimumWidth(C0X7D.LIZLLL(clickArea.LJIIJJI, this) + iRoundToInt);
        setMinimumHeight(C0X7D.LIZLLL(clickArea.LJIIJ, this) + iRoundToInt);
    }

    @Override // com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ui.com6.but.nor.AbsBlingAdButton", "com_ss_android_ad_splash_core_ui_compliance_button_normal_AbsBlingAdButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0X77
    public final void LIZ(long j) {
        C0X6T c0x6t = this.f8331m;
        if ((c0x6t.LIZIZ.isInitialized() && c0x6t.LIZIZ.getValue().isRunning()) || this.l) {
            return;
        }
        if (this.f8331m.LIZIZ()) {
            C0X6T c0x6t2 = this.f8331m;
            if (j == 0 && c0x6t2 != null) {
                c0x6t2.LIZLLL = 0L;
                c0x6t2.LIZ();
                c0x6t2.LIZJ(0);
                return;
            }
            return;
        }
        C0X6T c0x6t3 = this.f8331m;
        c0x6t3.LIZLLL = j;
        c0x6t3.LIZJ(0);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.k.setBounds(0, 0, getWidth(), getHeight());
    }
}
