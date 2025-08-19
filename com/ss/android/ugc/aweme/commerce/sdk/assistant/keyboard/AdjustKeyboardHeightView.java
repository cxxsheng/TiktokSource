package com.ss.android.ugc.aweme.commerce.sdk.assistant.keyboard;

import X.C047S;
import X.C0M61;
import X.C0XNL;
import X.InterfaceC556020Lkb;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.keyboard.AdjustKeyboardHeightView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class AdjustKeyboardHeightView extends View implements InterfaceC556020Lkb {
    public final C0M61 a;
    public InterfaceC556020Lkb b;
    public final int c;
    public volatile int d;

    public final void setKeyboardListener(InterfaceC556020Lkb interfaceC556020Lkb) {
        this.b = interfaceC556020Lkb;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.ke.AdjustKeyboardHeightView", "com_ss_android_ugc_aweme_commerce_sdk_assistant_keyboard_AdjustKeyboardHeightView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.d, 1073741824));
    }

    @Override // X.InterfaceC556020Lkb
    public final void LIZ(int i, boolean z) {
        this.d = RangesKt___RangesKt.coerceAtLeast(i, this.c);
        requestLayout();
        invalidate();
        InterfaceC556020Lkb interfaceC556020Lkb = this.b;
        if (interfaceC556020Lkb != null) {
            interfaceC556020Lkb.LIZ(i, z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdjustKeyboardHeightView(Context context, AttributeSet attributeSet) {
        Activity activity;
        FragmentActivity fragmentActivity;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        while (true) {
            if (context instanceof ContextWrapper) {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            } else {
                activity = null;
                break;
            }
        }
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            C0M61 c0m61 = new C0M61(fragmentActivity);
            this.a = c0m61;
            c0m61.g = this;
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Lka
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AdjustKeyboardHeightView adjustKeyboardHeightView = this.a;
                    C0M61 c0m612 = adjustKeyboardHeightView.a;
                    if (c0m612 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c0m612, adjustKeyboardHeightView, 0, 0, 0);
                    }
                }
            });
        }
        int iLIZ = C047S.LIZ(20);
        this.c = iLIZ;
        this.d = iLIZ;
    }
}
