package com.ss.android.ugc.aweme.setting.ui;

import X.C0XNL;
import X.C2251741Cy1;
import X.C2251751Cy2;
import X.InterfaceC2251771Cy4;
import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.widget.NestedScrollView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import defpackage.v2;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SettingNestedScrollView extends NestedScrollView {
    public InterfaceC2251771Cy4 a;
    public int b;
    public boolean c;
    public boolean d;
    public final Set<Integer> e;
    public final Lazy f;
    public C2251741Cy1 g;

    public final CountDownTimer getScrollCountTimer() {
        return (CountDownTimer) this.f.getValue();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g = new C2251741Cy1(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g = null;
        this.a = null;
        this.e.clear();
        getScrollCountTimer().cancel();
    }

    public final void setScrollStateChangedListener(InterfaceC2251771Cy4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    public final void setScrollSate(int i) {
        this.b = i;
        InterfaceC2251771Cy4 interfaceC2251771Cy4 = this.a;
        if (interfaceC2251771Cy4 != null) {
            C2251751Cy2 c2251751Cy2 = (C2251751Cy2) interfaceC2251771Cy4;
            if (i == 2) {
                c2251751Cy2.LIZ.U4();
            }
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        C2251741Cy1 c2251741Cy1;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action != 0 && action != 2) {
            if ((action == 1 || action == 3) && (c2251741Cy1 = this.g) != null) {
                c2251741Cy1.LIZ(false);
            }
        } else {
            C2251741Cy1 c2251741Cy12 = this.g;
            if (c2251741Cy12 != null) {
                c2251741Cy12.LIZ(true);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(ev));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.SettingNestedScrollView", "com_ss_android_ugc_aweme_setting_ui_SettingNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SettingNestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingNestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 2;
        this.e = new LinkedHashSet();
        this.f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS879S0100000_48(this, 509));
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        C2251741Cy1 c2251741Cy1 = this.g;
        if (c2251741Cy1 != null) {
            SettingNestedScrollView settingNestedScrollView = c2251741Cy1.LIZ;
            if (!settingNestedScrollView.d) {
                settingNestedScrollView.getScrollCountTimer().cancel();
                SettingNestedScrollView settingNestedScrollView2 = c2251741Cy1.LIZ;
                if (settingNestedScrollView2.b != 1) {
                    settingNestedScrollView2.setScrollSate(1);
                }
                CountDownTimer scrollCountTimer = c2251741Cy1.LIZ.getScrollCountTimer();
                if (scrollCountTimer != null) {
                    CallbackContextCarrier.captureAndSet(scrollCountTimer);
                }
                scrollCountTimer.start();
            }
        }
    }
}
