package com.bytedance.locallife.host.poi.plugin.poi.preload;

import X.C1870560yfT;
import X.InterfaceC1902810zVU;
import android.app.Activity;
import com.bytedance.android.ug.Log;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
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

@DebugMetadata(c = "com.bytedance.locallife.host.poi.plugin.poi.preload.PoiPreloadManager$doSmartPreload$job$1$getDataCallBack$1$invoke$1$onNext$1$1$4$job$1", f = "PoiPreloadManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class PoiPreloadManager$doSmartPreload$job$1$getDataCallBack$1$invoke$1$onNext$1$1$4$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ Pair<C1870560yfT, Map<String, Object>> $it;
    public int label;
    public final /* synthetic */ PoiPreloadManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PoiPreloadManager$doSmartPreload$job$1$getDataCallBack$1$invoke$1$onNext$1$1$4$job$1(Activity activity, Pair<? extends C1870560yfT, ? extends Map<String, Object>> pair, PoiPreloadManager poiPreloadManager, Continuation<? super PoiPreloadManager$doSmartPreload$job$1$getDataCallBack$1$invoke$1$onNext$1$1$4$job$1> continuation) {
        super(2, continuation);
        this.$activity = activity;
        this.$it = pair;
        this.this$0 = poiPreloadManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiPreloadManager$doSmartPreload$job$1$getDataCallBack$1$invoke$1$onNext$1$1$4$job$1(this.$activity, this.$it, this.this$0, continuation);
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
            if (this.$activity != null && this.$it.getFirst().LIZJ() != null) {
                InterfaceC1902810zVU interfaceC1902810zVULJJJLIIL = HostServiceUtilsKt.LJJJLIIL();
                Activity activity = this.$activity;
                String strLIZJ = this.$it.getFirst().LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                if (interfaceC1902810zVULJJJLIIL.LIZIZ(activity, strLIZJ, (Map) this.$it.getSecond())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("预渲染卡片");
                    sb.append(this.$it.getFirst().LIZJ());
                    Log.i("smart_preload", StringBuilderCache.release(sb));
                    PoiPreloadManager poiPreloadManager = this.this$0;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("预渲染卡片：");
                    sb2.append(this.$it.getFirst().LIZJ());
                    StringBuilderCache.release(sb2);
                    poiPreloadManager.getClass();
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("预渲染卡片失败");
                    sb3.append(this.$it.getFirst().LIZJ());
                    Log.i("smart_preload", StringBuilderCache.release(sb3));
                    PoiPreloadManager poiPreloadManager2 = this.this$0;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("预渲染卡片失败：");
                    sb4.append(this.$it.getFirst().LIZJ());
                    StringBuilderCache.release(sb4);
                    poiPreloadManager2.getClass();
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
