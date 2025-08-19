package com.ss.android.ugc.aweme.teen.host.utils;

import android.app.Activity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.teen.host.utils.TeenWebMonitor$monitorIllegalWebLoad$1", f = "TeenWebMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class TeenWebMonitor$monitorIllegalWebLoad$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $loadType;
    public final /* synthetic */ Throwable $stacktrace;
    public final /* synthetic */ String $url;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenWebMonitor$monitorIllegalWebLoad$1(String str, Throwable th, String str2, Continuation<? super TeenWebMonitor$monitorIllegalWebLoad$1> continuation) {
        super(2, continuation);
        this.$loadType = str;
        this.$stacktrace = th;
        this.$url = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TeenWebMonitor$monitorIllegalWebLoad$1(this.$loadType, this.$stacktrace, this.$url, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String localClassName;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            Activity[] activityStack = ActivityStack.getActivityStack();
            Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
            for (Activity activity : activityStack) {
                String name = activity.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                arrayList.add(name);
            }
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity == null || (localClassName = topActivity.getLocalClassName()) == null) {
                localClassName = "";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("type", this.$loadType);
            eventMapBuilderNewBuilder.appendParam("stack_track", this.$stacktrace.getStackTrace());
            eventMapBuilderNewBuilder.appendParam("activity_stack", FormatExtensionKtKt.toJSONString(arrayList));
            eventMapBuilderNewBuilder.appendParam("top_activity", localClassName);
            eventMapBuilderNewBuilder.appendParam("value", this.$url);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_illegal_view", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.host.utils.TeenWebMonitor", "com.ss.android.ugc.aweme.teen.host.utils.TeenWebMonitor$monitorIllegalWebLoad$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
