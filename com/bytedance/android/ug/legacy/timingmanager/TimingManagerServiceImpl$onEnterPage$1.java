package com.bytedance.android.ug.legacy.timingmanager;

import X.C15G1;
import X.C15G2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.android.ug.legacy.timingmanager.TimingManagerServiceImpl$onEnterPage$1", f = "TimingManagerServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes38.dex */
public final class TimingManagerServiceImpl$onEnterPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $pageName;
    public final /* synthetic */ JSONObject $params;
    public int label;
    public final /* synthetic */ TimingManagerServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimingManagerServiceImpl$onEnterPage$1(JSONObject jSONObject, String str, TimingManagerServiceImpl timingManagerServiceImpl, Continuation<? super TimingManagerServiceImpl$onEnterPage$1> continuation) {
        super(2, continuation);
        this.$params = jSONObject;
        this.$pageName = str;
        this.this$0 = timingManagerServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimingManagerServiceImpl$onEnterPage$1(this.$params, this.$pageName, this.this$0, continuation);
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
            JSONObject jSONObject = this.$params;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put("page_name", this.$pageName);
            C15G2 c15g2 = new C15G2(1, "page", "enter", jSONObject);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on signal event, channel = ");
            sb.append(c15g2.LIZ);
            sb.append(", channel_timing = ");
            sb.append(c15g2.LIZIZ);
            sb.append(", page_name = ");
            sb.append(this.$pageName);
            CrashlyticsWrapper.log(4, "TimingManagerService", StringBuilderCache.release(sb));
            C15G1 c15g1 = this.this$0.LIZ.get(TimingManagerServiceImpl.LJFF(c15g2.LIZ, c15g2.LIZIZ));
            if (c15g1 != null) {
                c15g1.onEvent(c15g2);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
