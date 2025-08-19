package com.google.android.material.appbar;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.view.ContextThemeWrapper;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class AppCompatAppBarLayout extends AppBarLayout {
    public boolean com_google_android_material_appbar_AppCompatAppBarLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.google.android.material.appbar.AppBarLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_google_android_material_appbar_AppCompatAppBarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatAppBarLayout(Context context) {
        super(new ContextThemeWrapper(context, R.style.__res_0x7f120480));
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatAppBarLayout(Context context, AttributeSet attributeSet) {
        super(new ContextThemeWrapper(context, R.style.__res_0x7f120480), attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_google_android_material_appbar_AppCompatAppBarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AppCompatAppBarLayout appCompatAppBarLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(appCompatAppBarLayout.com_google_android_material_appbar_AppCompatAppBarLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, appCompatAppBarLayout);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
