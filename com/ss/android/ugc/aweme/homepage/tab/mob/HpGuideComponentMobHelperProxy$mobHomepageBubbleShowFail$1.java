package com.ss.android.ugc.aweme.homepage.tab.mob;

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

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy$mobHomepageBubbleShowFail$1", f = "HpGuideComponentMobHelperProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class HpGuideComponentMobHelperProxy$mobHomepageBubbleShowFail$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $bizId;
    public final /* synthetic */ String $bubbleType;
    public final /* synthetic */ String $componentId;
    public final /* synthetic */ String $failMsg;
    public final /* synthetic */ String $failType;
    public final /* synthetic */ String $tabId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HpGuideComponentMobHelperProxy$mobHomepageBubbleShowFail$1(String str, String str2, String str3, String str4, String str5, String str6, Continuation<? super HpGuideComponentMobHelperProxy$mobHomepageBubbleShowFail$1> continuation) {
        super(2, continuation);
        this.$tabId = str;
        this.$bizId = str2;
        this.$bubbleType = str3;
        this.$componentId = str4;
        this.$failType = str5;
        this.$failMsg = str6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HpGuideComponentMobHelperProxy$mobHomepageBubbleShowFail$1(this.$tabId, this.$bizId, this.$bubbleType, this.$componentId, this.$failType, this.$failMsg, continuation);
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
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("tab_id", this.$tabId);
            eventMapBuilderNewBuilder.appendParam("biz_id", this.$bizId);
            eventMapBuilderNewBuilder.appendParam("bubble_type", this.$bubbleType);
            eventMapBuilderNewBuilder.appendParam("component_id", this.$componentId);
            eventMapBuilderNewBuilder.appendParam("fail_type", this.$failType);
            eventMapBuilderNewBuilder.appendParamIfNotNull("fail_msg", this.$failMsg);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_bubble_fail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy", "com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy$mobHomepageBubbleShowFail$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
