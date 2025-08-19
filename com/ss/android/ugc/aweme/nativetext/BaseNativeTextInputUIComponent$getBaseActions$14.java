package com.ss.android.ugc.aweme.nativetext;

import X.C2268221DjV;
import X.C420420GTt;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public final /* synthetic */ class BaseNativeTextInputUIComponent$getBaseActions$14 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public BaseNativeTextInputUIComponent$getBaseActions$14(Object obj) {
        super(1, obj, BaseNativeTextInputUIComponent.class, "onMentionTriggerOrDismiss", "onMentionTriggerOrDismiss(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        boolean zIsLogin;
        InterfaceC497690JWy accountService;
        BaseNativeTextInputUIComponent baseNativeTextInputUIComponent = (BaseNativeTextInputUIComponent) this.receiver;
        baseNativeTextInputUIComponent.getClass();
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        new C420420GTt(zIsLogin);
        if (zIsLogin) {
            if (z) {
                baseNativeTextInputUIComponent.o1(true);
                baseNativeTextInputUIComponent.setState(AFLambdaS373S0000000_17.get$arr$(20));
            } else {
                baseNativeTextInputUIComponent.setState(AFLambdaS373S0000000_17.get$arr$(21));
            }
        }
    }
}
