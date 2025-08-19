package com.ss.android.excitingvideo.feed;

import X.C0LTT;
import X.C0LU0;
import X.C21465218sh;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.Response;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.excitingvideo.feed.FeedAdNGModelFactory$requestAd$1$success$1", f = "FeedAdNGModelFactory.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_6}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FeedAdNGModelFactory$requestAd$1$success$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<BaseAd> $adList;
    public final /* synthetic */ C21465218sh $adRequest;
    public final /* synthetic */ C0LTT $callback;
    public final /* synthetic */ ExcitingAdParamsModel $paramsModel;
    public final /* synthetic */ Response $response;
    public int label;
    public final /* synthetic */ FeedAdNGModelFactory$requestAd$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedAdNGModelFactory$requestAd$1$success$1(List<BaseAd> list, FeedAdNGModelFactory$requestAd$1 feedAdNGModelFactory$requestAd$1, Response response, C0LTT c0ltt, C21465218sh c21465218sh, ExcitingAdParamsModel excitingAdParamsModel, Continuation<? super FeedAdNGModelFactory$requestAd$1$success$1> continuation) {
        super(2, continuation);
        this.$adList = list;
        this.this$0 = feedAdNGModelFactory$requestAd$1;
        this.$response = response;
        this.$callback = c0ltt;
        this.$adRequest = c21465218sh;
        this.$paramsModel = excitingAdParamsModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedAdNGModelFactory$requestAd$1$success$1(this.$adList, this.this$0, this.$response, this.$callback, this.$adRequest, this.$paramsModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            List<BaseAd> list = this.$adList;
            this.label = 1;
            obj = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new FeedAdNGModelFactory$createModelList$2(list, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<C0LU0> list2 = (List) obj;
        if (list2.isEmpty()) {
            this.this$0.error(4, "Lynx模板加载失败", null, this.$response);
        } else {
            this.$callback.onSuccess(list2);
            ExcitingSdkMonitorUtils.monitorAdRequest(this.$adRequest, 1, 0, null, this.$adList.get(0), this.$adList.size(), 5, this.$paramsModel.isPreload());
        }
        return Unit.INSTANCE;
    }
}
