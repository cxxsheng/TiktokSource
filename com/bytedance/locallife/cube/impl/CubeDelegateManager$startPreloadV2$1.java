package com.bytedance.locallife.cube.impl;

import X.C1534120pup;
import X.C1905160zZH;
import X.C1GFA;
import X.C527070Kf0;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS57S0100100_31;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.bytedance.locallife.cube.impl.CubeDelegateManager$startPreloadV2$1", f = "CubeDelegateManager.kt", i = {0}, l = {293}, m = "invokeSuspend", n = {"error"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class CubeDelegateManager$startPreloadV2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CubeConfig $config;
    public final /* synthetic */ Map<String, Object> $initData;
    public final /* synthetic */ int $key;
    public final /* synthetic */ CoroutineContext $loadThread;
    public final /* synthetic */ Function2<CubeConfig, Throwable, Unit> $onCompletion;
    public final /* synthetic */ long $openTime;
    public final /* synthetic */ C1905160zZH $urlConfig;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CubeDelegateManager$startPreloadV2$1(C1905160zZH c1905160zZH, int i, CubeConfig cubeConfig, Function2<? super CubeConfig, ? super Throwable, Unit> function2, CoroutineContext coroutineContext, Map<String, Object> map, long j, Continuation<? super CubeDelegateManager$startPreloadV2$1> continuation) {
        super(2, continuation);
        this.$urlConfig = c1905160zZH;
        this.$key = i;
        this.$config = cubeConfig;
        this.$onCompletion = function2;
        this.$loadThread = coroutineContext;
        this.$initData = map;
        this.$openTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CubeDelegateManager$startPreloadV2$1 cubeDelegateManager$startPreloadV2$1 = new CubeDelegateManager$startPreloadV2$1(this.$urlConfig, this.$key, this.$config, this.$onCompletion, this.$loadThread, this.$initData, this.$openTime, continuation);
        cubeDelegateManager$startPreloadV2$1.L$0 = obj;
        return cubeDelegateManager$startPreloadV2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            C1GFA c1gfa = C1GFA.LIZ;
            String str = this.$urlConfig.LIZ;
            c1gfa.getClass();
            String strLIZIZ = C1GFA.LIZIZ(str);
            if (strLIZIZ == null) {
                return Unit.INSTANCE;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1gfa.getClass();
            CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL = C1GFA.LIZLLL(jCurrentTimeMillis, strLIZIZ);
            objectRef = new Ref.ObjectRef();
            int i2 = this.$key;
            CubeConfig cubeConfig = this.$config;
            IPoiLynxKitDelegate iPoiLynxKitDelegateLJII = CubeDelegateManager.LJII(i2, cubeInternalSchemaModelLIZLLL, cubeConfig, OperationType.OPERATION_PRE_LOAD, new ALambdaS235S0300000_12(cubeConfig, (CubeConfig) cubeInternalSchemaModelLIZLLL, (CubeInternalSchemaModel) objectRef, (Ref.ObjectRef<Throwable>) 10));
            if (iPoiLynxKitDelegateLJII != null) {
                CoroutineContext coroutineContext = this.$loadThread;
                int i3 = this.$key;
                C1905160zZH c1905160zZH = this.$urlConfig;
                Map<String, Object> map = this.$initData;
                C1534120pup.LIZ(iPoiLynxKitDelegateLJII, new ALambdaS57S0100100_31(cubeInternalSchemaModelLIZLLL, this.$openTime, 6));
                if (coroutineContext == null) {
                    CubeDelegateManager.LJIIJJI(i3, c1905160zZH, cubeInternalSchemaModelLIZLLL, iPoiLynxKitDelegateLJII, map);
                } else {
                    Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, coroutineContext, null, new CubeDelegateManager$startPreloadV2$1$2$2(i3, c1905160zZH, cubeInternalSchemaModelLIZLLL, iPoiLynxKitDelegateLJII, map, null), 2, null);
                    this.L$0 = objectRef;
                    this.L$1 = iPoiLynxKitDelegateLJII;
                    this.label = 1;
                    if (jobLaunch$default.join(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        }
        Function2<CubeConfig, Throwable, Unit> function2 = this.$onCompletion;
        if (function2 != null) {
            BuildersKt__Builders_commonKt.launch$default(C527070Kf0.LIZIZ, null, null, new CubeDelegateManager$startPreloadV2$1$3$1(function2, this.$config, objectRef, null), 3, null);
        }
        return Unit.INSTANCE;
    }
}
