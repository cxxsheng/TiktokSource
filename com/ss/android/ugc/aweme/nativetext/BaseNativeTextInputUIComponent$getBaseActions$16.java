package com.ss.android.ugc.aweme.nativetext;

import X.C2268221DjV;
import X.C420420GTt;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import com.bytedance.als.ui.UIStateComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS68S1000000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final /* synthetic */ class BaseNativeTextInputUIComponent$getBaseActions$16 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public BaseNativeTextInputUIComponent$getBaseActions$16(Object obj) {
        super(1, obj, BaseNativeTextInputUIComponent.class, "onSearchMentionUser", "onSearchMentionUser(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        boolean zIsLogin;
        InterfaceC497690JWy accountService;
        Intrinsics.checkNotNullParameter(p0, "p0");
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
            uIStateComponent.setState(new ALambdaS68S1000000_17(p0, 4));
        }
    }
}
