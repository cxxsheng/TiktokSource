package com.bytedance.locallife.host.poi.plugin.poi.preload;

import X.C1903670zWs;
import X.C1905160zZH;
import android.app.Activity;
import com.bytedance.locallife.poi.preload.PoiCardPreloadManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.lang.ref.WeakReference;
import java.util.Map;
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

@DebugMetadata(c = "com.bytedance.locallife.host.poi.plugin.poi.preload.PoiPreloadManager$doSmartPreload$job$1$getDataCallBack$1$invoke$1$onNext$1$1$2$job$1", f = "PoiPreloadManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class PoiPreloadManager$doSmartPreload$job$1$getDataCallBack$1$invoke$1$onNext$1$1$2$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Pair<C1905160zZH, Map<String, Object>> $it;
    public final /* synthetic */ PoiBundle $poiBundle;
    public final /* synthetic */ C1903670zWs $preloadAssembler;
    public final /* synthetic */ WeakReference<Activity> $weakActivity;
    public int label;
    public final /* synthetic */ PoiPreloadManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PoiPreloadManager$doSmartPreload$job$1$getDataCallBack$1$invoke$1$onNext$1$1$2$job$1(C1903670zWs c1903670zWs, WeakReference<Activity> weakReference, Pair<C1905160zZH, ? extends Map<String, Object>> pair, PoiBundle poiBundle, PoiPreloadManager poiPreloadManager, Continuation<? super PoiPreloadManager$doSmartPreload$job$1$getDataCallBack$1$invoke$1$onNext$1$1$2$job$1> continuation) {
        super(2, continuation);
        this.$preloadAssembler = c1903670zWs;
        this.$weakActivity = weakReference;
        this.$it = pair;
        this.$poiBundle = poiBundle;
        this.this$0 = poiPreloadManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiPreloadManager$doSmartPreload$job$1$getDataCallBack$1$invoke$1$onNext$1$1$2$job$1(this.$preloadAssembler, this.$weakActivity, this.$it, this.$poiBundle, this.this$0, continuation);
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
            String str = null;
            if ((obj2 instanceof PoiCardPreloadManager) && (poiCardPreloadManager = (PoiCardPreloadManager) obj2) != null) {
                Activity activity = this.$weakActivity.get();
                C1905160zZH first = this.$it.getFirst();
                PoiBundle poiBundle = this.$poiBundle;
                if (poiBundle != null) {
                    str = poiBundle.bizCode;
                }
                if (poiCardPreloadManager.LIZLLL(activity, first, str, this.$it.getSecond())) {
                    PoiPreloadManager poiPreloadManager = this.this$0;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("预渲染卡片：");
                    sb.append(this.$it.getFirst().LIZ);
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
