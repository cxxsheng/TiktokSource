package com.ss.android.ugc.aweme.tools.infini.moment.bottom;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniMomentEditBottomBarComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function1<Function0<? extends Unit>, Unit> {
    public InfiniMomentEditBottomBarComponent$sceneActions$1$4(Object obj) {
        super(1, obj, InfiniMomentEditBottomBarComponent.class, "onPermission", "onPermission(Lkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
        invoke2((Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Function0<Unit> p0) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniMomentEditBottomBarComponent infiniMomentEditBottomBarComponent = (InfiniMomentEditBottomBarComponent) this.receiver;
        Activity activity = infiniMomentEditBottomBarComponent.getActivity();
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            IFamiliarToolsServiceProxy iFamiliarToolsServiceProxy = (IFamiliarToolsServiceProxy) infiniMomentEditBottomBarComponent.e.getValue();
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            IFamiliarToolsServiceProxy.DefaultImpls.showInviteDialogForPermission$default(iFamiliarToolsServiceProxy, supportFragmentManager, "direct_shoot_now_tab", null, false, null, new ALambdaS849S0100000_18(p0, (Function0<Unit>) 729), 28, null);
        }
    }
}
