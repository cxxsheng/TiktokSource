package com.bytedance.ies.ugc.aweme.cube;

import X.C0M06;
import X.C1534110puo;
import X.C1GFB;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.ALambdaS57S0100100_31;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.cube.CubeDelegateManager$startPreload$2", f = "CubeDelegateManager.kt", i = {0}, l = {499}, m = "invokeSuspend", n = {"error"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class CubeDelegateManager$startPreload$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CubeConfig $config;
    public final /* synthetic */ int $key;
    public final /* synthetic */ CoroutineContext $loadThread;
    public final /* synthetic */ Function2<CubeConfig, Throwable, Unit> $onCompletion;
    public final /* synthetic */ long $openTimeStamp;
    public final /* synthetic */ String $schema;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CubeDelegateManager$startPreload$2(String str, int i, CubeConfig cubeConfig, Function2<? super CubeConfig, ? super Throwable, Unit> function2, CoroutineContext coroutineContext, long j, Continuation<? super CubeDelegateManager$startPreload$2> continuation) {
        super(2, continuation);
        this.$schema = str;
        this.$key = i;
        this.$config = cubeConfig;
        this.$onCompletion = function2;
        this.$loadThread = coroutineContext;
        this.$openTimeStamp = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CubeDelegateManager$startPreload$2 cubeDelegateManager$startPreload$2 = new CubeDelegateManager$startPreload$2(this.$schema, this.$key, this.$config, this.$onCompletion, this.$loadThread, this.$openTimeStamp, continuation);
        cubeDelegateManager$startPreload$2.L$0 = obj;
        return cubeDelegateManager$startPreload$2;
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
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1GFB c1gfb = C1GFB.LIZ;
            String str = this.$schema;
            c1gfb.getClass();
            String strLIZIZ = C1GFB.LIZIZ(str);
            if (strLIZIZ == null) {
                return Unit.INSTANCE;
            }
            CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL = C1GFB.LIZLLL(jCurrentTimeMillis, strLIZIZ);
            objectRef = new Ref.ObjectRef();
            int i2 = this.$key;
            CubeConfig cubeConfig = this.$config;
            IPoiLynxKitDelegate iPoiLynxKitDelegateLJFF = CubeDelegateManager.LJFF(i2, cubeInternalSchemaModelLIZLLL, cubeConfig, OperationType.OPERATION_PRE_LOAD, new ALambdaS227S0300000_4(cubeConfig, (CubeConfig) cubeInternalSchemaModelLIZLLL, (CubeInternalSchemaModel) objectRef, (Ref.ObjectRef<Throwable>) 8));
            if (iPoiLynxKitDelegateLJFF != null) {
                CoroutineContext coroutineContext = this.$loadThread;
                int i3 = this.$key;
                C1534110puo.LIZ(iPoiLynxKitDelegateLJFF, new ALambdaS57S0100100_31(cubeInternalSchemaModelLIZLLL, this.$openTimeStamp, 2));
                if (coroutineContext == null) {
                    CubeDelegateManager.LJIIIIZZ(i3, cubeInternalSchemaModelLIZLLL, iPoiLynxKitDelegateLJFF);
                } else {
                    Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, coroutineContext, null, new CubeDelegateManager$startPreload$2$2$2(i3, cubeInternalSchemaModelLIZLLL, iPoiLynxKitDelegateLJFF, null), 2, null);
                    this.L$0 = objectRef;
                    this.L$1 = iPoiLynxKitDelegateLJFF;
                    this.label = 1;
                    if (jobLaunch$default.join(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        }
        Function2<CubeConfig, Throwable, Unit> function2 = this.$onCompletion;
        if (function2 != null) {
            BuildersKt__Builders_commonKt.launch$default(C0M06.LIZIZ, null, null, new CubeDelegateManager$startPreload$2$3$1(function2, this.$config, objectRef, null), 3, null);
        }
        return Unit.INSTANCE;
    }
}
