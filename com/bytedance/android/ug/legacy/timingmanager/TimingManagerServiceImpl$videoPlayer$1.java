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

@DebugMetadata(c = "com.bytedance.android.ug.legacy.timingmanager.TimingManagerServiceImpl$videoPlayer$1", f = "TimingManagerServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes38.dex */
public final class TimingManagerServiceImpl$videoPlayer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ JSONObject $params;
    public final /* synthetic */ String $playerState;
    public int label;
    public final /* synthetic */ TimingManagerServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimingManagerServiceImpl$videoPlayer$1(String str, TimingManagerServiceImpl timingManagerServiceImpl, JSONObject jSONObject, Continuation<? super TimingManagerServiceImpl$videoPlayer$1> continuation) {
        super(2, continuation);
        this.$playerState = str;
        this.this$0 = timingManagerServiceImpl;
        this.$params = jSONObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimingManagerServiceImpl$videoPlayer$1(this.$playerState, this.this$0, this.$params, continuation);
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
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on signal event, channel = videoPlayer, eventName=");
            sb.append(this.$playerState);
            CrashlyticsWrapper.log(4, "TimingManagerService", StringBuilderCache.release(sb));
            C15G1 c15g1 = this.this$0.LIZ.get(TimingManagerServiceImpl.LJFF("videoPlayer", this.$playerState));
            if (c15g1 != null) {
                c15g1.onEvent(new C15G2(2, "videoPlayer", this.$playerState, this.$params));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
