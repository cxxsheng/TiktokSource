package com.bytedance.android.shopping.mall.feed.help;

import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.android.shopping.mall.feed.help.EventExposureTime$reportAllCardExposure$2", f = "EventExposureTime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class EventExposureTime$reportAllCardExposure$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<BaseViewHolder> $reportCard;
    public final /* synthetic */ Map<BaseViewHolder, Boolean> $state;
    public int label;
    public final /* synthetic */ EventExposureTime this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventExposureTime$reportAllCardExposure$2(List<BaseViewHolder> list, Map<BaseViewHolder, Boolean> map, EventExposureTime eventExposureTime, Continuation<? super EventExposureTime$reportAllCardExposure$2> continuation) {
        super(2, continuation);
        this.$reportCard = list;
        this.$state = map;
        this.this$0 = eventExposureTime;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EventExposureTime$reportAllCardExposure$2(this.$reportCard, this.$state, this.this$0, continuation);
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
            List<BaseViewHolder> list = this.$reportCard;
            Map<BaseViewHolder, Boolean> map = this.$state;
            EventExposureTime eventExposureTime = this.this$0;
            for (BaseViewHolder baseViewHolder : list) {
                if (map.get(baseViewHolder) == null || Intrinsics.areEqual(map.get(baseViewHolder), Boxing.boxBoolean(true))) {
                    ECHybridListItemVO itemData = baseViewHolder.getItemData();
                    if (itemData != null) {
                        itemData.L = System.currentTimeMillis();
                    }
                    JSONObject jSONObjectLJII = eventExposureTime.LJII(baseViewHolder);
                    if (jSONObjectLJII != null) {
                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("show_ecom_card_time", jSONObjectLJII, "com.bytedance.android.shopping.mall.feed.help.EventExposureTime", "com.bytedance.android.shopping.mall.feed.help.EventExposureTime$reportAllCardExposure$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
