package com.ss.android.ugc.aweme.teen.host.utils;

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

@DebugMetadata(c = "com.ss.android.ugc.aweme.teen.host.utils.TeenPopupWindowMonitor$reportWindowIntercepted$1", f = "TeenPopupWindowMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class TeenPopupWindowMonitor$reportWindowIntercepted$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $associatedActivityName;
    public final /* synthetic */ String $interceptType;
    public final /* synthetic */ String $textContent;
    public final /* synthetic */ String $topActivityName;
    public final /* synthetic */ String $windowClassName;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenPopupWindowMonitor$reportWindowIntercepted$1(String str, String str2, String str3, String str4, String str5, Continuation<? super TeenPopupWindowMonitor$reportWindowIntercepted$1> continuation) {
        super(2, continuation);
        this.$interceptType = str;
        this.$windowClassName = str2;
        this.$associatedActivityName = str3;
        this.$topActivityName = str4;
        this.$textContent = str5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TeenPopupWindowMonitor$reportWindowIntercepted$1(this.$interceptType, this.$windowClassName, this.$associatedActivityName, this.$topActivityName, this.$textContent, continuation);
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
            eventMapBuilderNewBuilder.appendParam("intercept_type", this.$interceptType);
            eventMapBuilderNewBuilder.appendParam("window_name", this.$windowClassName);
            eventMapBuilderNewBuilder.appendParam("window_owner_activity", this.$associatedActivityName);
            eventMapBuilderNewBuilder.appendParam("window_top_activity", this.$topActivityName);
            eventMapBuilderNewBuilder.appendParam("window_content", this.$textContent);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_intercept_popupwindow_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.host.utils.TeenPopupWindowMonitor", "com.ss.android.ugc.aweme.teen.host.utils.TeenPopupWindowMonitor$reportWindowIntercepted$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
