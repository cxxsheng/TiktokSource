package com.ss.android.excitingvideo.feed;

import X.C0LU0;
import com.bytedance.android.ad.rewarded.lynx.ITemplateReadTask;
import com.ss.android.ad.lynx.api.model.TemplateDataInfo;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.excitingvideo.feed.FeedAdNGModelFactory$createModelList$2$1$1", f = "FeedAdNGModelFactory.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FeedAdNGModelFactory$createModelList$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0LU0 $feedAdNGCacheModel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedAdNGModelFactory$createModelList$2$1$1(C0LU0 c0lu0, Continuation<? super FeedAdNGModelFactory$createModelList$2$1$1> continuation) {
        super(2, continuation);
        this.$feedAdNGCacheModel = c0lu0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedAdNGModelFactory$createModelList$2$1$1(this.$feedAdNGCacheModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        TemplateDataInfo templateDataInfoLIZ;
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C0LU0 c0lu0 = this.$feedAdNGCacheModel;
            ITemplateReadTask templateReadTask = c0lu0.LIZ.getTemplateReadTask();
            if (templateReadTask != null) {
                templateDataInfoLIZ = templateReadTask.LIZ();
            } else {
                templateDataInfoLIZ = null;
            }
            if (templateDataInfoLIZ != null && templateDataInfoLIZ.isSuccess()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                RewardLogUtils.aLogInfo("FeedAdNGCacheModel read template success");
                c0lu0.LIZJ = templateDataInfoLIZ.getSource();
                c0lu0.LIZIZ = templateDataInfoLIZ;
                ExcitingSdkMonitorUtils.monitorLynxTemplateLoadTime(c0lu0.LIZ, true, 5);
            } else {
                ExcitingSdkMonitorUtils.monitorLoadTemplateError(c0lu0.LIZ, c0lu0.LIZJ, 0, "FeedAdNGCacheModel read template fail", 5);
                RewardLogUtils.error("Feed Ad load template fail.");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
