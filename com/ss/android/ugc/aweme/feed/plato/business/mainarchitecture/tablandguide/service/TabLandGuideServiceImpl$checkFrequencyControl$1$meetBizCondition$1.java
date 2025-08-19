package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.service;

import X.C23611096w;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandNotShowReason;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.service.TabLandGuideServiceImpl$checkFrequencyControl$1$meetBizCondition$1", f = "TabLandGuideServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class TabLandGuideServiceImpl$checkFrequencyControl$1$meetBizCondition$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Boolean, ? extends TabLandNotShowReason>>, Object> {
    public final /* synthetic */ C23611096w $data;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabLandGuideServiceImpl$checkFrequencyControl$1$meetBizCondition$1(C23611096w c23611096w, Continuation<? super TabLandGuideServiceImpl$checkFrequencyControl$1$meetBizCondition$1> continuation) {
        super(2, continuation);
        this.$data = c23611096w;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TabLandGuideServiceImpl$checkFrequencyControl$1$meetBizCondition$1(this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Boolean, ? extends TabLandNotShowReason>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<Boolean, ? extends TabLandNotShowReason>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Boolean, ? extends TabLandNotShowReason>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Lazy lazy = TabLandGuideStrategy.LIZ;
            return TabLandGuideStrategy.LIZJ(this.$data.LIZ);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
