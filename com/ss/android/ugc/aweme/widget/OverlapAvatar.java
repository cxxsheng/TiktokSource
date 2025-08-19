package com.ss.android.ugc.aweme.widget;

import X.C0XNL;
import X.InterfaceC2141708Km;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class OverlapAvatar extends FrameLayout {
    public InterfaceC2141708Km a;
    public int b;

    public final InterfaceC2141708Km getImageViewCreator() {
        return this.a;
    }

    public final int getWidthOfOverlapView() {
        return this.b;
    }

    public final void setWidthOfOverlapView(int i) {
        this.b = i;
    }

    public final void setImageViewCreator(InterfaceC2141708Km interfaceC2141708Km) {
        Intrinsics.checkNotNullParameter(interfaceC2141708Km, "<set-?>");
        this.a = interfaceC2141708Km;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.OverlapAvatar", "com_ss_android_ugc_aweme_widget_OverlapAvatar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlapAvatar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new InterfaceC2141708Km() { // from class: X.08Kk
            @Override // X.InterfaceC2141708Km
            public final InterfaceC2141808Kn LIZ(final Context context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                return new InterfaceC2141808Kn(context2) { // from class: X.08Kl
                    public final SmartCircleImageView LIZ;

                    @Override // X.InterfaceC2141808Kn
                    public final View LIZ() {
                        return this.LIZ;
                    }

                    {
                        this.LIZ = new SmartCircleImageView(context2);
                        float f = 18;
                        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                };
            }
        };
        this.b = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
