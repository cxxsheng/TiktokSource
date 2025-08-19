package com.bytedance.locallife.host.poi.plugin.poi.preload;

import X.C1903670zWs;
import X.C1905160zZH;
import android.app.Activity;
import com.bytedance.locallife.cube.api.config.CubeCreateThreadStrategy;
import com.bytedance.locallife.poi.preload.PoiCardPreloadManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.host.poi.plugin.poi.preload.PoiPreloadManager$doSmartPreload$job$1$2$1", f = "PoiPreloadManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class PoiPreloadManager$doSmartPreload$job$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ String $bizCode;
    public final /* synthetic */ C1905160zZH $it;
    public final /* synthetic */ C1903670zWs $preloadAssembler;
    public int label;
    public final /* synthetic */ PoiPreloadManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiPreloadManager$doSmartPreload$job$1$2$1(C1903670zWs c1903670zWs, Activity activity, String str, C1905160zZH c1905160zZH, PoiPreloadManager poiPreloadManager, Continuation<? super PoiPreloadManager$doSmartPreload$job$1$2$1> continuation) {
        super(2, continuation);
        this.$preloadAssembler = c1903670zWs;
        this.$activity = activity;
        this.$bizCode = str;
        this.$it = c1905160zZH;
        this.this$0 = poiPreloadManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiPreloadManager$doSmartPreload$job$1$2$1(this.$preloadAssembler, this.$activity, this.$bizCode, this.$it, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PoiCardPreloadManager poiCardPreloadManager;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.$preloadAssembler.LJI;
            if ((obj2 instanceof PoiCardPreloadManager) && (poiCardPreloadManager = (PoiCardPreloadManager) obj2) != null) {
                Activity activity = this.$activity;
                String str = this.$bizCode;
                C1905160zZH c1905160zZH = this.$it;
                CubeCreateThreadStrategy cubeCreateThreadStrategy = CubeCreateThreadStrategy.ON_IO_THREAD;
                if (poiCardPreloadManager.LJFF(activity, str, c1905160zZH, cubeCreateThreadStrategy, cubeCreateThreadStrategy)) {
                    PoiPreloadManager poiPreloadManager = this.this$0;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("预加载卡片：");
                    sb.append(this.$it.LIZ);
                    StringBuilderCache.release(sb);
                    poiPreloadManager.getClass();
                    this.$preloadAssembler.LIZ++;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
