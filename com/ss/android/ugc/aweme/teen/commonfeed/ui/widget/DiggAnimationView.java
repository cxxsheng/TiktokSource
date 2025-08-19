package com.ss.android.ugc.aweme.teen.commonfeed.ui.widget;

import X.C0XNL;
import X.C1350450l8a;
import X.C1ERC;
import X.InterfaceC880280YYl;
import X.RunnableC2280391E7m;
import Y.AObjectS121S0000000_28;
import Y.AObjectS143S0000000_53;
import Y.ARunnableS364S0100000_28;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.DiggAnimationView;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import defpackage.v2;

/* loaded from: classes22.dex */
public class DiggAnimationView extends AppCompatImageView {
    public static final /* synthetic */ int c = 0;
    public C1ERC a;
    public final C1350450l8a b;

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void LIZJ() {
        if (!isSelected()) {
            animate().scaleY(0.0f).scaleX(0.0f).setDuration(120L).setInterpolator(new AccelerateDecelerateInterpolator()).withEndAction(new RunnableC2280391E7m(this, (String) AwemePaasTargetUtilsKt.call(new AObjectS143S0000000_53(0)))).start();
        } else {
            animate().scaleX(0.8f).scaleY(0.8f).setDuration(80L).withEndAction(new ARunnableS364S0100000_28(this, 0)).start();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.ui.w.DiggAnimationView", "com_ss_android_ugc_aweme_teen_commonfeed_ui_widget_DiggAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0l8a] */
    public DiggAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new InterfaceC880280YYl() { // from class: X.0l8a
            @Override // X.InterfaceC880280YYl
            public final void onAnimationEnd() {
                DiggAnimationView diggAnimationView = this.LIZ;
                diggAnimationView.setImageAlpha(254);
                diggAnimationView.setImageDrawable(ContextCompat.getDrawable(AppContextManager.INSTANCE.getApplicationContext(), ((Integer) AwemePaasTargetUtilsKt.call(new AObjectS121S0000000_28(0))).intValue()));
            }
        };
    }
}
