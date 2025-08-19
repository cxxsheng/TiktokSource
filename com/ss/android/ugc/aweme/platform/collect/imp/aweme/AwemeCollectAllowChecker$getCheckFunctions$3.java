package com.ss.android.ugc.aweme.platform.collect.imp.aweme;

import X.C1340970ktI;
import X.C1341050ktQ;
import X.InterfaceC1340110kru;
import android.content.Context;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS36S0500000_28;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final /* synthetic */ class AwemeCollectAllowChecker$getCheckFunctions$3 extends FunctionReferenceImpl implements Function4<InterfaceC1340110kru, C1341050ktQ, Function0<? extends Unit>, Function2<? super Integer, ? super Function1<? super Context, ? extends Unit>, ? extends Unit>, Boolean> {
    public AwemeCollectAllowChecker$getCheckFunctions$3(Object obj) {
        super(4, obj, C1340970ktI.class, "checkLogin", "checkLogin(Lcom/ss/android/ugc/aweme/platform/collect/base/ICollectClient;Lcom/ss/android/ugc/aweme/platform/collect/imp/aweme/CollectDataAweme;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Boolean invoke(InterfaceC1340110kru interfaceC1340110kru, C1341050ktQ c1341050ktQ, Function0<? extends Unit> function0, Function2<? super Integer, ? super Function1<? super Context, ? extends Unit>, ? extends Unit> function2) {
        return invoke2(interfaceC1340110kru, c1341050ktQ, (Function0<Unit>) function0, (Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit>) function2);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Boolean invoke2(InterfaceC1340110kru p0, C1341050ktQ p1, Function0<Unit> p2, Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit> p3) {
        boolean z;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        Intrinsics.checkNotNullParameter(p3, "p3");
        C1340970ktI c1340970ktI = (C1340970ktI) this.receiver;
        c1340970ktI.getClass();
        if (!AccountProxyService.userService().isLogin()) {
            p3.invoke(3, new ALambdaS36S0500000_28(p0, (InterfaceC1340110kru) p1, (C1341050ktQ) c1340970ktI, (C1340970ktI) p2, (Function0<Unit>) p3, (Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit>) 4));
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
