package com.ss.android.ugc.aweme.tools.beauty.views;

import X.C0QZ3;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.style.StyleFrameLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BeautyStyleFrameLayout extends StyleFrameLayout {
    public int a;

    public final void LIZ(float f) {
        if (f <= 0.0f) {
            return;
        }
        C0QZ3 c0qz3 = new C0QZ3();
        c0qz3.LIZIZ(this.a);
        c0qz3.LJ(this.a, 0);
        c0qz3.LIZLLL(0);
        c0qz3.LJIIIIZZ = new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f};
        setBackground(c0qz3.LIZ());
    }

    @Override // com.ss.android.ugc.tools.view.style.StyleFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.bea.vie3.BeautyStyleFrameLayout", "com_ss_android_ugc_aweme_tools_beauty_views_BeautyStyleFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BeautyStyleFrameLayout(Context context, AttributeSet attributeSet) {
        boolean z;
        boolean z2;
        float dimension;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061c24);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040e24, R.attr.__res_0x7f040e25, R.attr.__res_0x7f040e26, R.attr.__res_0x7f040e27, R.attr.__res_0x7f040e28, R.attr.__res_0x7f040e29, R.attr.__res_0x7f040e2a, R.attr.__res_0x7f040e2b, R.attr.__res_0x7f040e2c, R.attr.__res_0x7f040e2d, R.attr.__res_0x7f040e2e, R.attr.__res_0x7f040e2f, R.attr.__res_0x7f040e30, R.attr.__res_0x7f040e31, R.attr.__res_0x7f040e32, R.attr.__res_0x7f040e33, R.attr.__res_0x7f040e34, R.attr.__res_0x7f040e35, R.attr.__res_0x7f040e36, R.attr.__res_0x7f040e37, R.attr.__res_0x7f040e38, R.attr.__res_0x7f040e39, R.attr.__res_0x7f040e3a, R.attr.__res_0x7f040e3b, R.attr.__res_0x7f040e3c, R.attr.__res_0x7f040e3d, R.attr.__res_0x7f040e3e, R.attr.__res_0x7f040e3f});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            z = typedArrayObtainStyledAttributes.getBoolean(1, false);
            dimension = typedArrayObtainStyledAttributes.getDimension(17, 0.0f);
            z2 = typedArrayObtainStyledAttributes.getBoolean(27, false);
            this.a = typedArrayObtainStyledAttributes.getColor(0, this.a);
            boolean z3 = typedArrayObtainStyledAttributes.getBoolean(2, true);
            typedArrayObtainStyledAttributes.recycle();
            if (!z3) {
                return;
            }
        } else {
            z = false;
            z2 = false;
            dimension = 0.0f;
        }
        C0QZ3 c0qz3 = new C0QZ3();
        c0qz3.LIZIZ(this.a);
        c0qz3.LJ(this.a, 0);
        if (z) {
            c0qz3.LIZLLL(1);
        } else {
            c0qz3.LIZLLL(0);
            if (z2) {
                c0qz3.LJIIIIZZ = new float[]{dimension, dimension, dimension, dimension, 0.0f, 0.0f, 0.0f, 0.0f};
            } else {
                c0qz3.LIZJ(dimension);
            }
        }
        setBackground(c0qz3.LIZ());
    }
}
