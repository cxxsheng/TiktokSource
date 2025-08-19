package com.bytedance.user.engagement.sys.suggestion;

import X.C463080Hz5;
import X.C463640Hzz;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.user.engagement.sys.suggestion.SysSuggestionServiceImpl$onSysSuggestionClick$1$1", f = "SysSuggestionServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class SysSuggestionServiceImpl$onSysSuggestionClick$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ JSONObject $extraParams;
    public final /* synthetic */ String $schema;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SysSuggestionServiceImpl$onSysSuggestionClick$1$1(String str, JSONObject jSONObject, Continuation<? super SysSuggestionServiceImpl$onSysSuggestionClick$1$1> continuation) {
        super(2, continuation);
        this.$schema = str;
        this.$extraParams = jSONObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SysSuggestionServiceImpl$onSysSuggestionClick$1$1(this.$schema, this.$extraParams, continuation);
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
            C463640Hzz c463640Hzz = C463640Hzz.a;
            String schema = this.$schema;
            JSONObject jSONObject = this.$extraParams;
            c463640Hzz.getClass();
            Intrinsics.checkNotNullParameter(schema, "schema");
            try {
                Uri uri = Uri.parse(schema);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(schema)");
                c463640Hzz.LJJII(uri, "user_engagement_suggestion_click", jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.us.eng1.sys6.sug.se.im.sys14", "osys2sug2cl", "java/lang/Throwable", ProfileManager.VERSION);
                C463080Hz5.LIZJ("SysSuggestionEventServiceImpl", "error when onSysSuggestionClick ", th);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
