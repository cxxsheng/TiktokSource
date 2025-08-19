package com.ss.android.ugc.aweme.commerce.sdk.mall.view;

import X.C501750JfG;
import X.InterfaceC594820NEn;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS127S0110000_14;
import kotlin.jvm.internal.ALambdaS159S0101000_14;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallSloganLoadingComponent {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 150));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MallSloganLoadingComponent$isPopupPageDispatchLoadingOptEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.view.MallSloganLoadingComponent$isPopupPageDispatchLoadingOptEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            boolean zBooleanValue = false;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ec_mall_popup_page_dispatch_loading_enable", 31744, false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ab.ECMallPopupPageDispatchLoadingOpt", "isop", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Boolean bool = (Boolean) objCreateFailure;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });

    public final InterfaceC594820NEn LIZIZ() {
        return (InterfaceC594820NEn) this.LIZ.getValue();
    }

    public final boolean LIZLLL() {
        return ((Boolean) this.LIZIZ.getValue()).booleanValue();
    }

    public final void LJ() {
        C501750JfG.LIZ(new ALambdaS845S0100000_14(this, 906));
    }

    public final void LJFF() {
        C501750JfG.LIZ(new ALambdaS127S0110000_14(this, true, 3));
    }

    public final void LJI() {
        C501750JfG.LIZ(new ALambdaS845S0100000_14(this, 907));
    }

    public final void LJII() {
        C501750JfG.LIZ(new ALambdaS845S0100000_14(this, 908));
    }

    public final void LIZ(int i) {
        C501750JfG.LIZ(new ALambdaS159S0101000_14(this, i, 6));
    }

    public final void LIZJ(View.OnClickListener buttonClickListener, View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(buttonClickListener, "buttonClickListener");
        C501750JfG.LIZ(new ALambdaS288S0300000_14(this, rootView, buttonClickListener, 42));
    }
}
