package com.ss.android.ugc.tools.mob.bus;

import X.AbstractC727990SaI;
import X.InterfaceC383980Eun;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes54.dex */
public final class MobClickBus {
    public static final MutableSharedFlow<InterfaceC383980Eun> LIZ = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    public static final Lazy<CoroutineScope> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(408));
    public static final Lazy<PublishSubject<InterfaceC383980Eun>> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(409));

    @JvmStatic
    public static final void LIZ(AbstractC727990SaI o) {
        Intrinsics.checkNotNullParameter(o, "o");
        BuildersKt__Builders_commonKt.launch$default(LIZIZ.getValue(), null, null, new MobClickBus$send$1(o, null), 3, null);
    }
}
