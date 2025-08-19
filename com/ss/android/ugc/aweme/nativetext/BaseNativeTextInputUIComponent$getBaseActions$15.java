package com.ss.android.ugc.aweme.nativetext;

import X.C2268221DjV;
import X.C420420GTt;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import com.bytedance.als.ui.UIStateComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public final /* synthetic */ class BaseNativeTextInputUIComponent$getBaseActions$15 extends FunctionReferenceImpl implements Function0<Unit> {
    public BaseNativeTextInputUIComponent$getBaseActions$15(Object obj) {
        super(0, obj, BaseNativeTextInputUIComponent.class, "onResetMentionList", "onResetMentionList()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        boolean zIsLogin;
        InterfaceC497690JWy accountService;
        UIStateComponent uIStateComponent = (UIStateComponent) this.receiver;
        uIStateComponent.getClass();
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        new C420420GTt(zIsLogin);
        if (zIsLogin) {
            uIStateComponent.setState(AFLambdaS373S0000000_17.get$arr$(22));
        }
    }
}
