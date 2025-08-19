package com.ss.android.ugc.aweme.live.feedpage;

import X.C0AG6;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper$reportMessage$1", f = "LiveFeedHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class LiveFeedHelper$reportMessage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $enterMethod;
    public final /* synthetic */ C0AG6 $message;
    public int label;
    public final /* synthetic */ LiveFeedHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveFeedHelper$reportMessage$1(C0AG6 c0ag6, LiveFeedHelper liveFeedHelper, String str, Continuation<? super LiveFeedHelper$reportMessage$1> continuation) {
        super(2, continuation);
        this.$message = c0ag6;
        this.this$0 = liveFeedHelper;
        this.$enterMethod = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveFeedHelper$reportMessage$1(this.$message, this.this$0, this.$enterMethod, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        int i;
        long jLongValue;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Map<String, String> map = this.$message.g;
            String str2 = null;
            if (map != null) {
                str = map.get("event_src");
            } else {
                str = null;
            }
            if (TextUtils.equals(str, "subscribe_resp")) {
                i = 3;
            } else {
                i = 4;
            }
            Map<String, String> map2 = this.$message.g;
            if (map2 != null) {
                str2 = map2.get("close_live_hot_update");
            }
            boolean zEquals = TextUtils.equals(str2, "true");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("room_id", this.$message.b);
            eventMapBuilderNewBuilder.appendParam("anchor_id", this.$message.a);
            eventMapBuilderNewBuilder.appendParam("source", this.$message.c);
            eventMapBuilderNewBuilder.appendParam("live_status", this.$message.e);
            eventMapBuilderNewBuilder.appendParam("notify_type", this.$message.d);
            eventMapBuilderNewBuilder.appendParam(PushMessageHelper.MESSAGE_TYPE, i);
            eventMapBuilderNewBuilder.appendParam("action", zEquals ? 1 : 0);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = this.$message.f;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            eventMapBuilderNewBuilder.appendParam("event_delay_ms", jCurrentTimeMillis - jLongValue);
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", this.this$0.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("enter_method", this.$enterMethod);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_serve_status_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper", "com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper$reportMessage$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
