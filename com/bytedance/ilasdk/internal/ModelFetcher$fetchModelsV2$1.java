package com.bytedance.ilasdk.internal;

import X.C1775490wC8;
import android.os.SystemClock;
import com.bytedance.ilasdk.jni.LogSeverity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.model.LocalModelInfo;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS23S0300100_35;
import kotlin.jvm.internal.ALambdaS43S0200100_35;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ilasdk.internal.ModelFetcher$fetchModelsV2$1", f = "ModelFetcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class ModelFetcher$fetchModelsV2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Exception, Unit> $failed;
    public final /* synthetic */ String[] $modelNames;
    public final /* synthetic */ long $start;
    public final /* synthetic */ Function2<Map<String, ? extends LocalModelInfo>, Boolean, Unit> $success;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ModelFetcher$fetchModelsV2$1(String[] strArr, long j, Function2<? super Map<String, ? extends LocalModelInfo>, ? super Boolean, Unit> function2, Function1<? super Exception, Unit> function1, Continuation<? super ModelFetcher$fetchModelsV2$1> continuation) {
        super(2, continuation);
        this.$modelNames = strArr;
        this.$start = j;
        this.$success = function2;
        this.$failed = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModelFetcher$fetchModelsV2$1(this.$modelNames, this.$start, this.$success, this.$failed, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            ALambdaS23S0300100_35 aLambdaS23S0300100_35 = new ALambdaS23S0300100_35(this.$modelNames, (String[]) booleanRef, (Ref.BooleanRef) this.$start, (long) this.$success, (Function2<? super Map<String, ? extends LocalModelInfo>, ? super Boolean, Unit>) 2);
            ALambdaS43S0200100_35 aLambdaS43S0200100_35 = new ALambdaS43S0200100_35(booleanRef, (Ref.BooleanRef) this.$start, (long) this.$failed, (Function1<? super Exception, Unit>) 1);
            Pair pairLIZLLL = ModelFetcher.LIZLLL(this.$modelNames);
            if (((Boolean) pairLIZLLL.getSecond()).booleanValue()) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.$start;
                ILASDKImpl.LIZIZ.getClass();
                C1775490wC8 c1775490wC8 = ILASDKImpl.LJIIJJI;
                if (c1775490wC8 != null) {
                    int iSwigValue = LogSeverity.kLogInfo.swigValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetchModelsV2 onSuccess, cost = ");
                    sb.append(jElapsedRealtime);
                    sb.append(", hitCache = true");
                    c1775490wC8.print(iSwigValue, "ILA-[Fetcher]", StringBuilderCache.release(sb));
                }
                Function2<Map<String, ? extends LocalModelInfo>, Boolean, Unit> function2 = this.$success;
                if (function2 != 0) {
                    function2.invoke(pairLIZLLL.getFirst(), Boxing.boxBoolean(true));
                }
                booleanRef.element = true;
            }
            ModelFetcher.LIZIZ(aLambdaS23S0300100_35, aLambdaS43S0200100_35, this.$modelNames);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
