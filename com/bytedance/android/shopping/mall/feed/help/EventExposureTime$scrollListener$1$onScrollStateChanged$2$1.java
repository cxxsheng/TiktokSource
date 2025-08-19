package com.bytedance.android.shopping.mall.feed.help;

import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.android.shopping.mall.feed.help.EventExposureTime$scrollListener$1$onScrollStateChanged$2$1", f = "EventExposureTime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class EventExposureTime$scrollListener$1$onScrollStateChanged$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ BaseViewHolder $holder;
    public int label;
    public final /* synthetic */ EventExposureTime this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventExposureTime$scrollListener$1$onScrollStateChanged$2$1(EventExposureTime eventExposureTime, BaseViewHolder baseViewHolder, Continuation<? super EventExposureTime$scrollListener$1$onScrollStateChanged$2$1> continuation) {
        super(2, continuation);
        this.this$0 = eventExposureTime;
        this.$holder = baseViewHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EventExposureTime$scrollListener$1$onScrollStateChanged$2$1(this.this$0, this.$holder, continuation);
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
            JSONObject jSONObjectLJII = this.this$0.LJII(this.$holder);
            if (jSONObjectLJII != null) {
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("show_ecom_card_time", jSONObjectLJII, "com.bytedance.android.shopping.mall.feed.help.EventExposureTime", "com.bytedance.android.shopping.mall.feed.help.EventExposureTime$scrollListener$1$onScrollStateChanged$2$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
