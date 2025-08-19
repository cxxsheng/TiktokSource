package com.ss.android.ugc.aweme.miniluna;

import X.C0XNL;
import X.C2194521Anv;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class AbsLunaMinibarView extends ConstraintLayout {
    public Boolean a;

    public abstract void bind(C2194521Anv c2194521Anv);

    public abstract void hide();

    public abstract boolean isShowing();

    public abstract void setBackGroundColor(int i);

    public abstract void setGuideUseClickListener(View.OnClickListener onClickListener);

    public abstract void setPlayButtonClickListener(View.OnClickListener onClickListener);

    public abstract void setPlayListClickListener(View.OnClickListener onClickListener);

    public abstract void show();

    public abstract void showPlayList(boolean z);

    public abstract void updatePlaybackButton(boolean z);

    public abstract void updatePlaybackTime(long j, long j2);

    public final Boolean getMIsVipPlayOnly() {
        return this.a;
    }

    public final void setMIsVipPlayOnly(Boolean bool) {
        this.a = bool;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.AbsLunaMinibarView", "com_ss_android_ugc_aweme_miniluna_AbsLunaMinibarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsLunaMinibarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsLunaMinibarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
