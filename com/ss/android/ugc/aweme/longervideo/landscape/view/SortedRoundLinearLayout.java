package com.ss.android.ugc.aweme.longervideo.landscape.view;

import X.C0XNL;
import X.InterfaceC2180608Zl;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SortedRoundLinearLayout extends RoundedLinearLayout {
    @Override // com.ss.android.ugc.aweme.views.RoundedLinearLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.v.SortedRoundLinearLayout", "com_ss_android_ugc_aweme_longervideo_landscape_view_SortedRoundLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SortedRoundLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        int i2;
        int iPriority;
        int iPriority2;
        if (view != 0) {
            if (view instanceof InterfaceC2180608Zl) {
                iPriority = ((InterfaceC2180608Zl) view).priority();
            } else {
                iPriority = 0;
            }
            int childCount = getChildCount();
            i2 = 0;
            while (i2 < childCount) {
                KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
                Intrinsics.checkNotNull(callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof InterfaceC2180608Zl) {
                    iPriority2 = ((InterfaceC2180608Zl) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).priority();
                } else {
                    iPriority2 = 0;
                }
                if (iPriority > iPriority2) {
                    break;
                } else {
                    i2++;
                }
            }
            i2 = -1;
        } else {
            i2 = -1;
        }
        super.addView(view, i2, layoutParams);
    }
}
