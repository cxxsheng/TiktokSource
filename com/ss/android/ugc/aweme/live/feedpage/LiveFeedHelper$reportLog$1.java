package com.ss.android.ugc.aweme.live.feedpage;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper$reportLog$1", f = "LiveFeedHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class LiveFeedHelper$reportLog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $dataFrom;
    public final /* synthetic */ int $refreshFailReason;
    public final /* synthetic */ String $replaceAuthorUid;
    public final /* synthetic */ int $replaceCount;
    public final /* synthetic */ int $requestCount;
    public final /* synthetic */ String $requestIdsAfter;
    public final /* synthetic */ String $requestIdsBefore;
    public final /* synthetic */ int $responseCount;
    public final /* synthetic */ String $roomIdsAfter;
    public final /* synthetic */ String $roomIdsBefore;
    public final /* synthetic */ String $scene;
    public final /* synthetic */ String $targetAuthorUid;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveFeedHelper$reportLog$1(int i, int i2, int i3, int i4, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Continuation<? super LiveFeedHelper$reportLog$1> continuation) {
        super(2, continuation);
        this.$requestCount = i;
        this.$responseCount = i2;
        this.$replaceCount = i3;
        this.$refreshFailReason = i4;
        this.$scene = str;
        this.$roomIdsBefore = str2;
        this.$requestIdsBefore = str3;
        this.$roomIdsAfter = str4;
        this.$requestIdsAfter = str5;
        this.$dataFrom = str6;
        this.$targetAuthorUid = str7;
        this.$replaceAuthorUid = str8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveFeedHelper$reportLog$1(this.$requestCount, this.$responseCount, this.$replaceCount, this.$refreshFailReason, this.$scene, this.$roomIdsBefore, this.$requestIdsBefore, this.$roomIdsAfter, this.$requestIdsAfter, this.$dataFrom, this.$targetAuthorUid, this.$replaceAuthorUid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("exempt_impression_count", this.$requestCount);
            eventMapBuilderNewBuilder.appendParam("return_count", this.$responseCount);
            eventMapBuilderNewBuilder.appendParam("replace_count", this.$replaceCount);
            if (this.$replaceCount > 0) {
                i = 1;
            } else {
                i = 0;
            }
            eventMapBuilderNewBuilder.appendParam("replace_success", i);
            eventMapBuilderNewBuilder.appendParam("refresh_fail_reason", this.$refreshFailReason);
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, this.$scene);
            eventMapBuilderNewBuilder.appendParam("room_ids_before", this.$roomIdsBefore);
            eventMapBuilderNewBuilder.appendParam("request_ids_before", this.$requestIdsBefore);
            eventMapBuilderNewBuilder.appendParam("room_ids_after", this.$roomIdsAfter);
            eventMapBuilderNewBuilder.appendParam("request_ids_after", this.$requestIdsAfter);
            eventMapBuilderNewBuilder.appendParam("data_from", this.$dataFrom);
            eventMapBuilderNewBuilder.appendParam("before_author_uid", this.$targetAuthorUid);
            eventMapBuilderNewBuilder.appendParam("after_author_uid", this.$replaceAuthorUid);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_feed_refresh", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper", "com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper$reportLog$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
