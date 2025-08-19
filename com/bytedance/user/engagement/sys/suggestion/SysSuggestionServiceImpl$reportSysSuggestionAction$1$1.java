package com.bytedance.user.engagement.sys.suggestion;

import X.C463080Hz5;
import X.C463640Hzz;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.user.engagement.service.model.ReportAction;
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
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.user.engagement.sys.suggestion.SysSuggestionServiceImpl$reportSysSuggestionAction$1$1", f = "SysSuggestionServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class SysSuggestionServiceImpl$reportSysSuggestionAction$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ReportAction $action;
    public final /* synthetic */ JSONObject $extraParams;
    public final /* synthetic */ Uri $schema;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SysSuggestionServiceImpl$reportSysSuggestionAction$1$1(ReportAction reportAction, Uri uri, JSONObject jSONObject, Continuation<? super SysSuggestionServiceImpl$reportSysSuggestionAction$1$1> continuation) {
        super(2, continuation);
        this.$action = reportAction;
        this.$schema = uri;
        this.$extraParams = jSONObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SysSuggestionServiceImpl$reportSysSuggestionAction$1$1(this.$action, this.$schema, this.$extraParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[reportSysSuggestionAction] action:");
            sb.append(this.$action.getActionValue());
            sb.append(" \t schema:");
            sb.append(this.$schema);
            sb.append(" extraParams:");
            sb.append(this.$extraParams);
            C463080Hz5.LIZ("SysSuggestionServiceImpl", StringBuilderCache.release(sb));
            C463640Hzz c463640Hzz = C463640Hzz.a;
            ReportAction action = this.$action;
            Uri schema = this.$schema;
            JSONObject jSONObject = this.$extraParams;
            c463640Hzz.getClass();
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(schema, "schema");
            c463640Hzz.LJJII(schema, action.getActionValue(), jSONObject);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
