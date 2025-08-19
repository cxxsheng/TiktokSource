package com.ss.android.ugc.aweme.platform.collect.imp.aweme;

import X.C1340970ktI;
import X.C1341050ktQ;
import X.InterfaceC1340110kru;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longvideoplus.abtest.AwemeControlExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final /* synthetic */ class AwemeCollectAllowChecker$getCheckFunctions$10 extends FunctionReferenceImpl implements Function4<InterfaceC1340110kru, C1341050ktQ, Function0<? extends Unit>, Function2<? super Integer, ? super Function1<? super Context, ? extends Unit>, ? extends Unit>, Boolean> {
    public AwemeCollectAllowChecker$getCheckFunctions$10(Object obj) {
        super(4, obj, C1340970ktI.class, "checkLVideoControl", "checkLVideoControl(Lcom/ss/android/ugc/aweme/platform/collect/base/ICollectClient;Lcom/ss/android/ugc/aweme/platform/collect/imp/aweme/CollectDataAweme;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)Z", 0);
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
        this.receiver.getClass();
        Aweme aweme = p1.LIZ;
        if (AwemeControlExperiment.LIZ() && aweme.getAwemeControl().disableCollect) {
            p3.invoke(9, AFLambdaS356S0000000_4.get$arr$(503));
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
