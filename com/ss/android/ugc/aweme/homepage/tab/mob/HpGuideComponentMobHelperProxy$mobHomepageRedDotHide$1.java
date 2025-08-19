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

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy$mobHomepageRedDotHide$1", f = "HpGuideComponentMobHelperProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class HpGuideComponentMobHelperProxy$mobHomepageRedDotHide$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $actionType;
    public final /* synthetic */ String $bizId;
    public final /* synthetic */ String $componentId;
    public final /* synthetic */ String $dotType;
    public final /* synthetic */ int $downgradeType;
    public final /* synthetic */ long $duration;
    public final /* synthetic */ String $tabId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HpGuideComponentMobHelperProxy$mobHomepageRedDotHide$1(String str, String str2, String str3, String str4, String str5, long j, int i, Continuation<? super HpGuideComponentMobHelperProxy$mobHomepageRedDotHide$1> continuation) {
        super(2, continuation);
        this.$tabId = str;
        this.$bizId = str2;
        this.$dotType = str3;
        this.$componentId = str4;
        this.$actionType = str5;
        this.$duration = j;
        this.$downgradeType = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HpGuideComponentMobHelperProxy$mobHomepageRedDotHide$1(this.$tabId, this.$bizId, this.$dotType, this.$componentId, this.$actionType, this.$duration, this.$downgradeType, continuation);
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
            eventMapBuilderNewBuilder.appendParam("enter_from", HpGuideComponentMobHelperProxy.LJIILL());
            eventMapBuilderNewBuilder.appendParam("tab_id", this.$tabId);
            eventMapBuilderNewBuilder.appendParam("biz_id", this.$bizId);
            eventMapBuilderNewBuilder.appendParam("dot_type", this.$dotType);
            eventMapBuilderNewBuilder.appendParam("component_id", this.$componentId);
            eventMapBuilderNewBuilder.appendParam("action_type", this.$actionType);
            eventMapBuilderNewBuilder.appendParam("duration", this.$duration);
            eventMapBuilderNewBuilder.appendParam("is_reduce", this.$downgradeType);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_red_dot_disappear", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy", "com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy$mobHomepageRedDotHide$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
