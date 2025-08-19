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

@DebugMetadata(c = "com.bytedance.android.shopping.mall.feed.help.EventExposureTime$gulShowReport$1", f = "EventExposureTime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class EventExposureTime$gulShowReport$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $end;
    public final /* synthetic */ long $start;
    public int label;
    public final /* synthetic */ EventExposureTime this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventExposureTime$gulShowReport$1(EventExposureTime eventExposureTime, long j, long j2, Continuation<? super EventExposureTime$gulShowReport$1> continuation) {
        super(2, continuation);
        this.this$0 = eventExposureTime;
        this.$start = j;
        this.$end = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EventExposureTime$gulShowReport$1(this.this$0, this.$start, this.$end, continuation);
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
            long j = this.$start;
            long j2 = this.$end;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("page_name", eventExposureTime.LIZ.LIZ);
                jSONObject.putOpt("btm", eventExposureTime.LJIIIIZZ());
                jSONObject.putOpt("exposure_start", Boxing.boxLong(j));
                jSONObject.putOpt("exposure_end", Boxing.boxLong(j2));
                jSONObject.putOpt("exposure_time", Boxing.boxLong(j2 - j));
                int i = eventExposureTime.LJ + 1;
                eventExposureTime.LJ = i;
                jSONObject.putOpt("exposure_num", Boxing.boxInt(i));
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("mall_gyl_show_time", jSONObject, "com.bytedance.android.shopping.mall.feed.help.EventExposureTime", "com.bytedance.android.shopping.mall.feed.help.EventExposureTime$gulShowReport$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
                Result.m1866constructorimpl(jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.hel.EventExposureTime$gulShowReport$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
