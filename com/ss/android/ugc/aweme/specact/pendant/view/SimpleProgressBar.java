package com.ss.android.ugc.aweme.specact.pendant.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ProgressBar;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SimpleProgressBar extends FrameLayout {
    public final View a;
    public final boolean b;
    public ProgressBar c;

    public final ProgressBar getCurrentProgressBar() {
        return this.c;
    }

    public final boolean getHorizontal() {
        return this.b;
    }

    public final void setCurrentProgressBar(ProgressBar progressBar) {
        this.c = progressBar;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.v.SimpleProgressBar", "com_ss_android_ugc_aweme_specact_pendant_view_SimpleProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View view = new View(context);
        this.a = view;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040665});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.b = z;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -1);
        if (!z) {
            layoutParams.gravity = 80;
        }
        addView(view, layoutParams);
        typedArrayObtainStyledAttributes.recycle();
    }
}
