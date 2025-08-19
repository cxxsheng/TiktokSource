package com.ss.android.ugc.aweme.homepage.tab.mob;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy$mobHomepageRedDotIntercept$1", f = "HpGuideComponentMobHelperProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class HpGuideComponentMobHelperProxy$mobHomepageRedDotIntercept$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $componentId;
    public final /* synthetic */ String $interceptReason;
    public final /* synthetic */ String $tabId;
    public final /* synthetic */ float $tabShowPercent;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HpGuideComponentMobHelperProxy$mobHomepageRedDotIntercept$1(String str, String str2, float f, String str3, Continuation<? super HpGuideComponentMobHelperProxy$mobHomepageRedDotIntercept$1> continuation) {
        super(2, continuation);
        this.$componentId = str;
        this.$tabId = str2;
        this.$tabShowPercent = f;
        this.$interceptReason = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HpGuideComponentMobHelperProxy$mobHomepageRedDotIntercept$1(this.$componentId, this.$tabId, this.$tabShowPercent, this.$interceptReason, continuation);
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
            eventMapBuilderNewBuilder.appendParam("component_id", this.$componentId);
            eventMapBuilderNewBuilder.appendParam("req_tab_id", this.$tabId);
            eventMapBuilderNewBuilder.appendParam("tab_show_percent", Boxing.boxFloat(this.$tabShowPercent));
            eventMapBuilderNewBuilder.appendParam("intercept_reason", this.$interceptReason);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("red_dot_show_intercept", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy", "com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy$mobHomepageRedDotIntercept$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
