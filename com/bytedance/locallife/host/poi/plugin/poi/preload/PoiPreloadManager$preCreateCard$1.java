package com.bytedance.locallife.host.poi.plugin.poi.preload;

import android.app.Activity;
import com.bytedance.locallife.cube.api.config.CubeCreateThreadStrategy;
import com.bytedance.locallife.poi.preload.PoiCardPreloadManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.host.poi.plugin.poi.preload.PoiPreloadManager$preCreateCard$1", f = "PoiPreloadManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PoiPreloadManager$preCreateCard$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ String $bizCode;
    public final /* synthetic */ PoiCardPreloadManager $poiCardPreloadManager;
    public final /* synthetic */ int $remainPreCreateCount;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiPreloadManager$preCreateCard$1(PoiCardPreloadManager poiCardPreloadManager, Activity activity, String str, int i, Continuation<? super PoiPreloadManager$preCreateCard$1> continuation) {
        super(2, continuation);
        this.$poiCardPreloadManager = poiCardPreloadManager;
        this.$activity = activity;
        this.$bizCode = str;
        this.$remainPreCreateCount = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiPreloadManager$preCreateCard$1(this.$poiCardPreloadManager, this.$activity, this.$bizCode, this.$remainPreCreateCount, continuation);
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
            PoiCardPreloadManager poiCardPreloadManager = this.$poiCardPreloadManager;
            if (poiCardPreloadManager != null) {
                poiCardPreloadManager.LIZJ(this.$activity, this.$bizCode, this.$remainPreCreateCount, CubeCreateThreadStrategy.ON_IO_THREAD, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
