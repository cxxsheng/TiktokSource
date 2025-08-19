package com.bytedance.android.shopping.anchorv4.voavhs.baseinfo;

import X.C0D27;
import X.InterfaceC328310CnC;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.core.arch.viewmodel.ActivityViewModelLazyKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes53.dex */
public final class AnchorV4ActivityGroupPresenter extends QPresenter implements InterfaceC328310CnC {
    public final Lazy a;
    public ActivityVO b;

    @Override // X.InterfaceC328310CnC
    public final void LJIIJ(boolean z) {
    }

    @Override // X.InterfaceC328310CnC
    public final void LJJIJL(int i) {
    }

    @Override // X.InterfaceC328310CnC
    public final void LLLLILI(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
    }

    @Override // X.InterfaceC328310CnC
    public final void onOffset(float f) {
    }

    @Override // X.InterfaceC328310CnC
    public final void g1(boolean z) {
        ((C0D27) this.a.getValue()).d.setValue(Boolean.valueOf(z));
    }

    public AnchorV4ActivityGroupPresenter(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = ActivityViewModelLazyKt.createViewModelLazy(context, Reflection.getOrCreateKotlinClass(C0D27.class), new ALambdaS838S0100000_7((Function0) new ALambdaS838S0100000_7(context, 421), 422), AFLambdaS303S0000000_7.get$arr$(326));
    }
}
