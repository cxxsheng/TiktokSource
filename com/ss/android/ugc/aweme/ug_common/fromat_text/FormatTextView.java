package com.ss.android.ugc.aweme.ug_common.fromat_text;

import X.C0XNL;
import X.C1126820fJt;
import X.C1132900fTh;
import X.C537801wT;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ug_common.flip.FlipNumberView;
import com.ss.android.ugc.aweme.ug_common.icon.UgRemoteImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes19.dex */
public final class FormatTextView extends LinearLayout {
    public boolean a;
    public final UgRemoteImageView b;
    public final UgRemoteImageView c;
    public final DuxTextView d;
    public final Lazy e;
    public C1132900fTh f;
    public float g;

    public final float getFontScale() {
        return this.g;
    }

    public final FlipNumberView getFlipView() {
        return (FlipNumberView) this.e.getValue();
    }

    public final void setText(final C1132900fTh c1132900fTh) {
        C537801wT.LIZIZ(new Runnable() { // from class: X.0fTi
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:130:0x0253  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 604
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1132910fTi.run():void");
            }
        });
    }

    public final void setFontScale(float f) {
        if (f != this.g) {
            this.g = f;
            if (this.a) {
                setText(this.f);
            }
        }
    }

    public final C1126820fJt LIZ(C1126820fJt c1126820fJt) {
        Integer numValueOf;
        Integer numValueOf2 = null;
        if (c1126820fJt == null) {
            return null;
        }
        if (c1126820fJt.LJFF == null) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(MathKt__MathJVMKt.roundToInt(r0.intValue() * this.g));
        }
        if (c1126820fJt.LJI != null) {
            numValueOf2 = Integer.valueOf(MathKt__MathJVMKt.roundToInt(r0.intValue() * this.g));
        }
        return new C1126820fJt(c1126820fJt.LIZ, c1126820fJt.LIZIZ, c1126820fJt.LIZJ, c1126820fJt.LIZLLL, c1126820fJt.LJ, numValueOf, numValueOf2);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ug_.fromat_text.FormatTextView", "com_ss_android_ugc_aweme_ug_common_fromat_text_FormatTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new UgRemoteImageView(context, null, 14);
        this.c = new UgRemoteImageView(context, null, 14);
        this.d = new DuxTextView(context, null, 0);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(context, 380));
        this.g = 1.0f;
    }

    public static void LIZIZ(UgRemoteImageView ugRemoteImageView, C1126820fJt c1126820fJt, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (c1126820fJt != null && c1126820fJt.LIZ()) {
            ViewGroup.LayoutParams layoutParams = ugRemoteImageView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ugRemoteImageView, marginLayoutParams);
            }
            ugRemoteImageView.setVisibility(0);
            ugRemoteImageView.setIcon(c1126820fJt);
            return;
        }
        ugRemoteImageView.setVisibility(8);
    }
}
