package com.ss.android.ugc.aweme.teen.host.utils;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.teen.host.utils.TeenLynxMonitor$monitorIllegalLynxLoad$2", f = "TeenLynxMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class TeenLynxMonitor$monitorIllegalLynxLoad$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $action;
    public final /* synthetic */ List<String> $stackList;
    public final /* synthetic */ Throwable $stacktrace;
    public final /* synthetic */ String $topActivityName;
    public final /* synthetic */ String $url;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenLynxMonitor$monitorIllegalLynxLoad$2(String str, String str2, Throwable th, List<String> list, String str3, Continuation<? super TeenLynxMonitor$monitorIllegalLynxLoad$2> continuation) {
        super(2, continuation);
        this.$action = str;
        this.$url = str2;
        this.$stacktrace = th;
        this.$stackList = list;
        this.$topActivityName = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TeenLynxMonitor$monitorIllegalLynxLoad$2(this.$action, this.$url, this.$stacktrace, this.$stackList, this.$topActivityName, continuation);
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
            eventMapBuilderNewBuilder.appendParam("type", this.$action);
            eventMapBuilderNewBuilder.appendParam("value", this.$url);
            eventMapBuilderNewBuilder.appendParam("stack_track", this.$stacktrace.getStackTrace());
            eventMapBuilderNewBuilder.appendParam("activity_stack", FormatExtensionKtKt.toJSONString(this.$stackList));
            eventMapBuilderNewBuilder.appendParam("top_activity", this.$topActivityName);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_illegal_view", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.host.utils.TeenLynxMonitor", "com.ss.android.ugc.aweme.teen.host.utils.TeenLynxMonitor$monitorIllegalLynxLoad$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
