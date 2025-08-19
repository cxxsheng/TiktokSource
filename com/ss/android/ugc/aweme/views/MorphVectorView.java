package com.ss.android.ugc.aweme.views;

import X.C0XNL;
import X.C1CI9;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MorphVectorView extends AppCompatImageView {
    public boolean a;
    public int b;
    public int c;
    public C1CI9 d;
    public C1CI9 e;

    public MorphVectorView() {
        throw null;
    }

    public final C1CI9 getAnimationDrawable() {
        return this.d;
    }

    public final int getAnimatorId() {
        return this.b;
    }

    public final boolean getCurrentState() {
        return this.a;
    }

    public final C1CI9 getReverseAnimationDrawable() {
        return this.e;
    }

    public final int getReverseAnimatorId() {
        return this.c;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void setAnimationDrawable(C1CI9 c1ci9) {
        this.d = c1ci9;
    }

    public final void setCurrentState(boolean z) {
        this.a = z;
    }

    public final void setReverseAnimationDrawable(C1CI9 c1ci9) {
        this.e = c1ci9;
    }

    public final void setAnimatorId(int i) {
        this.b = i;
        C1CI9 c1ci9LIZ = C1CI9.LIZ(i, getContext());
        this.d = c1ci9LIZ;
        setImageDrawable(c1ci9LIZ);
    }

    public final void setReverseAnimatorId(int i) {
        this.c = i;
        this.e = C1CI9.LIZ(i, getContext());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.MorphVectorView", "com_ss_android_ugc_aweme_views_MorphVectorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MorphVectorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
