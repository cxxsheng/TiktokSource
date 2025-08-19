package com.ss.android.ugc.aweme.teen.host.utils;

import android.app.Activity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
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
import org.json.JSONArray;

@DebugMetadata(c = "com.ss.android.ugc.aweme.teen.host.utils.TeenPopupWindowMonitor$reportGrayWindowShow$1", f = "TeenPopupWindowMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class TeenPopupWindowMonitor$reportGrayWindowShow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $associatedActivityName;
    public final /* synthetic */ ArrayList<String> $textList;
    public final /* synthetic */ String $topActivityName;
    public final /* synthetic */ String $windowClassName;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenPopupWindowMonitor$reportGrayWindowShow$1(String str, String str2, String str3, ArrayList<String> arrayList, Continuation<? super TeenPopupWindowMonitor$reportGrayWindowShow$1> continuation) {
        super(2, continuation);
        this.$windowClassName = str;
        this.$associatedActivityName = str2;
        this.$topActivityName = str3;
        this.$textList = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TeenPopupWindowMonitor$reportGrayWindowShow$1(this.$windowClassName, this.$associatedActivityName, this.$topActivityName, this.$textList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String name;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            JSONArray jSONArray = new JSONArray();
            Activity[] activityStack = ActivityStack.getActivityStack();
            Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
            for (Activity activity : activityStack) {
                if (activity != null) {
                    name = activity.getClass().getName();
                } else {
                    name = null;
                }
                jSONArray.put(name);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("window_name", this.$windowClassName);
            eventMapBuilderNewBuilder.appendParam("window_owner_activity", this.$associatedActivityName);
            eventMapBuilderNewBuilder.appendParam("window_top_activity", this.$topActivityName);
            eventMapBuilderNewBuilder.appendParam("activity_stack", jSONArray);
            eventMapBuilderNewBuilder.appendParam("window_content", this.$textList);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_gray_popupwindow_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.host.utils.TeenPopupWindowMonitor", "com.ss.android.ugc.aweme.teen.host.utils.TeenPopupWindowMonitor$reportGrayWindowShow$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
