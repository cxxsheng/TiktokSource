package com.ss.android.ugc.aweme.account.business.ui;

import X.C0V8O;
import X.C0XNL;
import X.C19839812d7;
import X.C1EHZ;
import X.C796880V7r;
import X.C800100VKb;
import X.InterfaceC19840012d9;
import X.InterfaceC799830VJa;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class AccountFloatingWithKeyboardView extends FrameLayout implements InterfaceC799830VJa {
    public final C1EHZ<C796880V7r> a;
    public final Lazy b;
    public final C0V8O c;

    public final C1EHZ<C796880V7r> getUiDiffer() {
        return this.a;
    }

    public final int getInitialTopPositionOnScreen() {
        return ((Number) this.b.getValue()).intValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C19839812d7.LIZLLL(null, this.c);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountFloatingWithKeyboardView", "com_ss_android_ugc_aweme_account_business_ui_AccountFloatingWithKeyboardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0V8O] */
    public AccountFloatingWithKeyboardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C1EHZ<>(new C796880V7r(0.0f));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 362));
        this.c = new InterfaceC19840012d9() { // from class: X.0V8O
            @Override // X.InterfaceC19840012d9
            public final void LIZ(int i) {
                C796880V7r c796880V7r = (C796880V7r) this.LIZ.getUiDiffer().LIZ();
                if (c796880V7r != null) {
                    float f = c796880V7r.LIZ;
                    if ((this.LIZ.getInitialTopPositionOnScreen() - KeyboardUtils.getKeyBoardHeightInPx()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 75, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) <= f) {
                        return;
                    }
                    if (this.LIZ.getInitialTopPositionOnScreen() - i >= f) {
                        this.LIZ.setTranslationY(-i);
                    } else {
                        this.LIZ.setTranslationY(0.0f);
                    }
                }
            }
        };
    }

    public final void LIZ(Fragment fragment, C796880V7r uiState, Function1<?, Unit> intentHandler) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(intentHandler, "intentHandler");
        this.a.LIZLLL(new ALambdaS903S0100000_19(uiState, 329));
        Activity activityLIZ = C800100VKb.LIZ(getContext());
        if (activityLIZ != null) {
            C19839812d7.LIZJ(activityLIZ.getWindow(), this.c, fragment.getView());
        }
    }
}
