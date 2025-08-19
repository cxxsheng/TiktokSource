package com.ss.android.ugc.aweme.school.campus2023.verify;

import X.C0XNL;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.drawable.RotatingDrawable;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class VerifySchoolButton extends DuxButton {
    public boolean A;
    public CharSequence y;
    public Drawable z;

    public VerifySchoolButton() {
        throw null;
    }

    public final boolean getLoading() {
        return this.A;
    }

    public final void LJFF() {
        if (LIZJ()) {
            Drawable icon = getIcon();
            if (icon instanceof RotatingDrawable) {
                ((RotatingDrawable) icon).stop();
            }
            setText(this.y);
            this.y = null;
            setIcon(this.z);
            this.z = null;
        }
        this.A = false;
    }

    public final void setLoading(boolean z) {
        this.A = z;
    }

    @Override // com.bytedance.dux.button.DuxButton, com.google.android.material.button.MaterialButton, androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.cam21.ver.VerifySchoolButton", "com_ss_android_ugc_aweme_school_campus2023_verify_VerifySchoolButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerifySchoolButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
