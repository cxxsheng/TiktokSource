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
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.android.ug.legacy.timingmanager.TimingManagerServiceImpl$appLaunch$1", f = "TimingManagerServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes38.dex */
public final class TimingManagerServiceImpl$appLaunch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $launchMode;
    public final /* synthetic */ JSONObject $params;
    public int label;
    public final /* synthetic */ TimingManagerServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimingManagerServiceImpl$appLaunch$1(String str, JSONObject jSONObject, TimingManagerServiceImpl timingManagerServiceImpl, Continuation<? super TimingManagerServiceImpl$appLaunch$1> continuation) {
        super(2, continuation);
        this.$launchMode = str;
        this.$params = jSONObject;
        this.this$0 = timingManagerServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimingManagerServiceImpl$appLaunch$1(this.$launchMode, this.$params, this.this$0, continuation);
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
            C15G2 c15g2 = new C15G2(3, "application", this.$launchMode, this.$params);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on signal event, channel = ");
            sb.append(c15g2.LIZ);
            sb.append(", eventName=");
            sb.append(this.$launchMode);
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
