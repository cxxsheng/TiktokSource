package com.bytedance.android.shopping.abscontainer.arch.core.starter;

import X.C355940Dqf;
import X.C356100Dqv;
import X.C356920DsF;
import X.InterfaceC356010Dqm;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes53.dex */
public final class QueryFetcher {
    public final InterfaceC356010Dqm LIZ;
    public final C356920DsF LIZIZ;

    public QueryFetcher(InterfaceC356010Dqm queryAPI, C356920DsF record) {
        Intrinsics.checkNotNullParameter(queryAPI, "queryAPI");
        Intrinsics.checkNotNullParameter(record, "record");
        this.LIZ = queryAPI;
        this.LIZIZ = record;
    }

    public final void LIZ(Function1<? super C355940Dqf, Unit> successCallback, Function1<? super C356100Dqv, Unit> failureCallback) {
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failureCallback, "failureCallback");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new QueryFetcher$fetch$1(this, successCallback, failureCallback, null), 3, null);
    }
}
