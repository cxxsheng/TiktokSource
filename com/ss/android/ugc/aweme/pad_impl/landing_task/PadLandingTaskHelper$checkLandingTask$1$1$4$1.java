package com.ss.android.ugc.aweme.pad_impl.landing_task;

import X.C0IIG;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.pad_api.model.PadLandingTask;
import com.ss.android.ugc.aweme.pad_api.model.PadLandingTaskResponse;
import com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingTaskHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingTaskHelper$checkLandingTask$1$1$4$1", f = "PadLandingTaskHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes33.dex */
public final class PadLandingTaskHelper$checkLandingTask$1$1$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $kevaKey;
    public final /* synthetic */ String $kevaShowTimeKey;
    public final /* synthetic */ long $serverTime;
    public final /* synthetic */ int $showCount;
    public final /* synthetic */ PadLandingTaskResponse $task;
    public final /* synthetic */ PadLandingTask $this_with;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadLandingTaskHelper$checkLandingTask$1$1$4$1(PadLandingTask padLandingTask, String str, int i, String str2, long j, PadLandingTaskResponse padLandingTaskResponse, Continuation<? super PadLandingTaskHelper$checkLandingTask$1$1$4$1> continuation) {
        super(2, continuation);
        this.$this_with = padLandingTask;
        this.$kevaKey = str;
        this.$showCount = i;
        this.$kevaShowTimeKey = str2;
        this.$serverTime = j;
        this.$task = padLandingTaskResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadLandingTaskHelper$checkLandingTask$1$1$4$1(this.$this_with, this.$kevaKey, this.$showCount, this.$kevaShowTimeKey, this.$serverTime, this.$task, continuation);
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
            ALog.i("PadLandingTaskHelper", "open directly");
            final PadLandingTaskResponse padLandingTaskResponse = this.$task;
            OpenResultCallback openResultCallback = new OpenResultCallback() { // from class: X.103A
                @Override // com.bytedance.router.OpenResultCallback
                public final void onSuccess() {
                    String id;
                    ALog.i("PadLandingTaskHelper", "onSuccess");
                    PadLandingTaskHelper padLandingTaskHelper = PadLandingTaskHelper.LIZ;
                    Integer numValueOf = Integer.valueOf(padLandingTaskResponse.getStatus_code());
                    PadLandingTask padLandingInfo = padLandingTaskResponse.getPadLandingInfo();
                    if (padLandingInfo != null) {
                        id = padLandingInfo.getId();
                    } else {
                        id = null;
                    }
                    PadLandingTaskHelper.LIZLLL(padLandingTaskHelper, numValueOf, null, id, null, "success", 10);
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onActionResult(Object obj2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onActionResult result=");
                    sb.append(obj2);
                    ALog.i("PadLandingTaskHelper", StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onIntercept(String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onIntercept url=");
                    sb.append(str);
                    ALog.i("PadLandingTaskHelper", StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onMatched(String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onMatched url=");
                    sb.append(str);
                    ALog.i("PadLandingTaskHelper", StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onMissed(String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onMissed url=");
                    sb.append(str);
                    ALog.i("PadLandingTaskHelper", StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onFail(String str, String str2) {
                    String id;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFail url=");
                    sb.append(str);
                    sb.append(", error=");
                    sb.append(str2);
                    ALog.i("PadLandingTaskHelper", StringBuilderCache.release(sb));
                    PadLandingTaskHelper padLandingTaskHelper = PadLandingTaskHelper.LIZ;
                    Integer numValueOf = Integer.valueOf(padLandingTaskResponse.getStatus_code());
                    PadLandingTask padLandingInfo = padLandingTaskResponse.getPadLandingInfo();
                    if (padLandingInfo != null) {
                        id = padLandingInfo.getId();
                    } else {
                        id = null;
                    }
                    PadLandingTaskHelper.LIZLLL(padLandingTaskHelper, numValueOf, null, id, null, str2, 10);
                }
            };
            String schema = this.$this_with.getSchema();
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), this.$this_with.getSchema());
            Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
            C0IIG.LIZIZ("pad_cold_start_landing", "", schema, smartRouteBuildRoute, openResultCallback);
            PadLandingTaskHelper.LIZ.getClass();
            Keva keva = PadLandingTaskHelper.LIZIZ;
            keva.storeInt(this.$kevaKey, this.$showCount + 1);
            keva.storeLong(this.$kevaShowTimeKey, this.$serverTime);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
