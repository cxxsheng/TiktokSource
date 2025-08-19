package com.ss.android.ugc.aweme.teen.profile.editprofile.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.LinearInterpolator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.teen.profile.editprofile.view.StatedButton;
import com.ss.android.ugc.aweme.views.AutoRTLImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;

/* loaded from: classes14.dex */
public class StatedButton extends AutoRTLImageView {
    public int a;
    public int b;
    public boolean c;

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void LIZJ() {
        this.c = true;
        animate().rotationBy(360.0f).setDuration(800L).setInterpolator(new LinearInterpolator()).withEndAction(new Runnable() { // from class: X.0WhY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StatedButton statedButton = this.a;
                if (statedButton.c) {
                    statedButton.LIZJ();
                    return;
                }
                statedButton.animate().cancel();
                this.a.animate().rotation(0.0f).rotationXBy(0.0f).rotationYBy(0.0f).setDuration(1L).start();
                StatedButton statedButton2 = this.a;
                statedButton2.setImageResource(statedButton2.a);
            }
        }).start();
    }

    public void setLoadingBackground(int i) {
        this.b = i;
    }

    public void setLoginBackgroundRes(int i) {
        this.a = i;
        setImageResource(i);
    }

    @Override // com.ss.android.ugc.aweme.views.AutoRTLImageView, androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.edi2.v.StatedButton", "com_ss_android_ugc_aweme_teen_profile_editprofile_view_StatedButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public StatedButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StatedButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.a = R.drawable.__res_0x7f084245;
        this.b = R.drawable.__res_0x7f084246;
        setImageResource(R.drawable.__res_0x7f084245);
    }
}
