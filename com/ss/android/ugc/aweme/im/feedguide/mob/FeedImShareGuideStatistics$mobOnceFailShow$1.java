package com.ss.android.ugc.aweme.im.feedguide.mob;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.feedguide.mob.FeedImShareGuideStatistics$mobOnceFailShow$1", f = "FeedImShareGuideStatistics.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class FeedImShareGuideStatistics$mobOnceFailShow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $awemeId;
    public final /* synthetic */ String $clazz;
    public final /* synthetic */ String $conflictModule;
    public final /* synthetic */ String $errorMsg;
    public final /* synthetic */ String $reasonType;
    public final /* synthetic */ String $triggerMode;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedImShareGuideStatistics$mobOnceFailShow$1(String str, String str2, String str3, String str4, String str5, String str6, Continuation<? super FeedImShareGuideStatistics$mobOnceFailShow$1> continuation) {
        super(2, continuation);
        this.$awemeId = str;
        this.$reasonType = str2;
        this.$triggerMode = str3;
        this.$conflictModule = str4;
        this.$errorMsg = str5;
        this.$clazz = str6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedImShareGuideStatistics$mobOnceFailShow$1(this.$awemeId, this.$reasonType, this.$triggerMode, this.$conflictModule, this.$errorMsg, this.$clazz, continuation);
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
            String str = this.$awemeId;
            String str2 = this.$reasonType;
            String str3 = this.$triggerMode;
            String str4 = this.$conflictModule;
            String str5 = this.$errorMsg;
            String str6 = this.$clazz;
            try {
                ConcurrentHashMap<String, List<String>> concurrentHashMap = FeedImShareGuideStatistics.LIZJ;
                if (concurrentHashMap.get(str) == null) {
                    concurrentHashMap.put(str, new ArrayList());
                }
                List<String> list = concurrentHashMap.get(str);
                if (list != null && !list.contains(str2)) {
                    synchronized (FeedImShareGuideStatistics.LIZ) {
                        List<String> list2 = concurrentHashMap.get(str);
                        if (list2 != null && !list2.contains(str2)) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("aweme_id", str);
                            eventMapBuilderNewBuilder.appendParam("reason_type", str2);
                            eventMapBuilderNewBuilder.appendParamIfNotNull("trigger_mode", str3);
                            eventMapBuilderNewBuilder.appendParamIfNotNull("higher_priority", str4);
                            eventMapBuilderNewBuilder.appendParamIfNotNull("reason_detail", str5);
                            eventMapBuilderNewBuilder.appendParamIfNotNull("clazz", str6);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("im_share_quick_share_fail_to_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.feedguide.mob.FeedImShareGuideStatistics", "com.ss.android.ugc.aweme.im.feedguide.mob.FeedImShareGuideStatistics$mobOnceFailShow$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
                            List<String> list3 = concurrentHashMap.get(str);
                            if (list3 != null) {
                                Boxing.boxBoolean(list3.add(str2));
                            }
                        }
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.fee40.mob.FeedImShareGuideStatistics$mobOnceFailShow$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
