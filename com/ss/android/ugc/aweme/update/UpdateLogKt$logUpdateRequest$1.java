package com.ss.android.ugc.aweme.update;

import X.C19765312Eu;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.update.UpdateLogKt$logUpdateRequest$1", f = "UpdateLog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class UpdateLogKt$logUpdateRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C19765312Eu $data;
    public final /* synthetic */ String $msg;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateLogKt$logUpdateRequest$1(C19765312Eu c19765312Eu, String str, Continuation<? super UpdateLogKt$logUpdateRequest$1> continuation) {
        super(2, continuation);
        this.$data = c19765312Eu;
        this.$msg = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateLogKt$logUpdateRequest$1(this.$data, this.$msg, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLIZIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            C19765312Eu c19765312Eu = this.$data;
            if (c19765312Eu != null) {
                GsonUtil.LIZ.getClass();
                strLIZIZ = GsonUtil.LIZIZ(c19765312Eu);
            } else {
                strLIZIZ = null;
            }
            eventMapBuilderNewBuilder.appendParamIfNotNull("request_data", strLIZIZ);
            eventMapBuilderNewBuilder.appendParam("msg", this.$msg);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("update_request_mob", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.update.UpdateLogKt", "com.ss.android.ugc.aweme.update.UpdateLogKt$logUpdateRequest$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
