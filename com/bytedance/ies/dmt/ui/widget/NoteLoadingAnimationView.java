package com.bytedance.ies.dmt.ui.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;

/* loaded from: classes12.dex */
public class NoteLoadingAnimationView extends LottieAnimationView {
    public boolean a;

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cancelAnimation();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a && getVisibility() == 0) {
            playAnimation();
        }
    }

    public void setStartAnimationAfterAttach(boolean z) {
        this.a = z;
    }

    public NoteLoadingAnimationView(Context context) {
        super(context);
        this.a = true;
        setAnimation("uikit_loading_logo_anim.json");
        setRepeatCount(-1);
        setRepeatMode(1);
    }

    @Override // com.airbnb.lottie.LottieAnimationView, androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.NoteLoadingAnimationView", "com_bytedance_ies_dmt_ui_widget_NoteLoadingAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public NoteLoadingAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = true;
        setAnimation("uikit_loading_logo_anim.json");
        setRepeatCount(-1);
        setRepeatMode(1);
    }
}
