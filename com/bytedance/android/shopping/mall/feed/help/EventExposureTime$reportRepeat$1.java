package com.bytedance.android.shopping.mall.feed.help;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.android.shopping.mall.feed.help.EventExposureTime$reportRepeat$1", f = "EventExposureTime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class EventExposureTime$reportRepeat$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $index;
    public final /* synthetic */ String $logId1;
    public final /* synthetic */ String $logId2;
    public final /* synthetic */ int $repeatNum;
    public final /* synthetic */ String $type;
    public int label;
    public final /* synthetic */ EventExposureTime this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventExposureTime$reportRepeat$1(EventExposureTime eventExposureTime, int i, int i2, String str, String str2, String str3, Continuation<? super EventExposureTime$reportRepeat$1> continuation) {
        super(2, continuation);
        this.this$0 = eventExposureTime;
        this.$repeatNum = i;
        this.$index = i2;
        this.$logId1 = str;
        this.$logId2 = str2;
        this.$type = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EventExposureTime$reportRepeat$1(this.this$0, this.$repeatNum, this.$index, this.$logId1, this.$logId2, this.$type, continuation);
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
            EventExposureTime eventExposureTime = this.this$0;
            int i = this.$repeatNum;
            int i2 = this.$index;
            String str = this.$logId1;
            String str2 = this.$logId2;
            String str3 = this.$type;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("page_name", eventExposureTime.LIZ.LIZ);
                jSONObject.putOpt("btm", eventExposureTime.LJIIIIZZ());
                jSONObject.putOpt("repeat_num", Boxing.boxInt(i));
                jSONObject.putOpt("index", Boxing.boxInt(i2));
                jSONObject.putOpt("log1", str);
                jSONObject.putOpt("log2", str2);
                jSONObject.putOpt("business_type", str3);
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("mall_card_type_repeat", jSONObject, "com.bytedance.android.shopping.mall.feed.help.EventExposureTime", "com.bytedance.android.shopping.mall.feed.help.EventExposureTime$reportRepeat$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
                Result.m1866constructorimpl(jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.hel.EventExposureTime$reportRepeat$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
