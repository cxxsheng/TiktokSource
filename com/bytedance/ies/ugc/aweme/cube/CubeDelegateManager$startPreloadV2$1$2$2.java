package com.bytedance.ies.ugc.aweme.cube;

import X.C1905260zZR;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.cube.CubeDelegateManager$startPreloadV2$1$2$2", f = "CubeDelegateManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CubeDelegateManager$startPreloadV2$1$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, Object> $initData;
    public final /* synthetic */ IPoiLynxKitDelegate $it;
    public final /* synthetic */ int $key;
    public final /* synthetic */ CubeInternalSchemaModel $schemaModel;
    public final /* synthetic */ C1905260zZR $urlConfig;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CubeDelegateManager$startPreloadV2$1$2$2(int i, C1905260zZR c1905260zZR, CubeInternalSchemaModel cubeInternalSchemaModel, IPoiLynxKitDelegate iPoiLynxKitDelegate, Map<String, Object> map, Continuation<? super CubeDelegateManager$startPreloadV2$1$2$2> continuation) {
        super(2, continuation);
        this.$key = i;
        this.$urlConfig = c1905260zZR;
        this.$schemaModel = cubeInternalSchemaModel;
        this.$it = iPoiLynxKitDelegate;
        this.$initData = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CubeDelegateManager$startPreloadV2$1$2$2(this.$key, this.$urlConfig, this.$schemaModel, this.$it, this.$initData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CubeDelegateManager.LJIIIZ(this.$key, this.$urlConfig, this.$schemaModel, this.$it, this.$initData);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
