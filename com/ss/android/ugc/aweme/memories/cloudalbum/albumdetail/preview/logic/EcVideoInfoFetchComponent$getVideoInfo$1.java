package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.logic;

import X.AbstractC1294700jgf;
import X.C1294680jgd;
import com.GlobalProxyLancet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS228S1100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.logic.EcVideoInfoFetchComponent$getVideoInfo$1", f = "EcVideoInfoFetchComponent.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class EcVideoInfoFetchComponent$getVideoInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $assetId;
    public final /* synthetic */ Function1<AbstractC1294700jgf, Unit> $callback;
    public int label;
    public final /* synthetic */ EcVideoInfoFetchComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EcVideoInfoFetchComponent$getVideoInfo$1(EcVideoInfoFetchComponent ecVideoInfoFetchComponent, String str, Function1<? super AbstractC1294700jgf, Unit> function1, Continuation<? super EcVideoInfoFetchComponent$getVideoInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = ecVideoInfoFetchComponent;
        this.$assetId = str;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcVideoInfoFetchComponent$getVideoInfo$1(this.this$0, this.$assetId, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C1294680jgd c1294680jgd = (C1294680jgd) ((ConcurrentHashMap) this.this$0.c.getValue()).get(this.$assetId);
            this.this$0.getClass();
            if (c1294680jgd != null && Math.abs(c1294680jgd.LIZJ - System.currentTimeMillis()) <= 3600000) {
                Function1<AbstractC1294700jgf, Unit> function1 = this.$callback;
                Intrinsics.checkNotNull(c1294680jgd);
                function1.invoke(c1294680jgd);
                return Unit.INSTANCE;
            }
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            EcVideoInfoFetchComponent$getVideoInfo$1$diskInfo$1 ecVideoInfoFetchComponent$getVideoInfo$1$diskInfo$1 = new EcVideoInfoFetchComponent$getVideoInfo$1$diskInfo$1(this.this$0, this.$assetId, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, ecVideoInfoFetchComponent$getVideoInfo$1$diskInfo$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C1294680jgd c1294680jgd2 = (C1294680jgd) obj;
        this.this$0.getClass();
        if (c1294680jgd2 != null && Math.abs(c1294680jgd2.LIZJ - System.currentTimeMillis()) <= 3600000) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.this$0.c.getValue();
            String str = this.$assetId;
            Intrinsics.checkNotNull(c1294680jgd2);
            concurrentHashMap.put(str, c1294680jgd2);
            this.$callback.invoke(c1294680jgd2);
            return Unit.INSTANCE;
        }
        EcVideoInfoFetchComponent ecVideoInfoFetchComponent = this.this$0;
        List assetIds = CollectionsKt__CollectionsJVMKt.listOf(this.$assetId);
        ALambdaS228S1100000_8 aLambdaS228S1100000_8 = new ALambdaS228S1100000_8((Function1) this.$callback, (Function1<? super AbstractC1294700jgf, Unit>) this.$assetId, (String) 2);
        ecVideoInfoFetchComponent.getClass();
        Intrinsics.checkNotNullParameter(assetIds, "assetIds");
        BuildersKt__Builders_commonKt.launch$default(ecVideoInfoFetchComponent, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new EcVideoInfoFetchComponent$fetchVideoInfo$1(assetIds, ecVideoInfoFetchComponent, aLambdaS228S1100000_8, null), 2, null);
        return Unit.INSTANCE;
    }
}
