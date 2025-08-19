package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.AutoRefreshRecallComponent$handlePauseP$1", f = "AutoRefreshRecallComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AutoRefreshRecallComponent$handlePauseP$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Integer $param;
    public int label;
    public final /* synthetic */ AutoRefreshRecallComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoRefreshRecallComponent$handlePauseP$1(Integer num, AutoRefreshRecallComponent autoRefreshRecallComponent, Continuation<? super AutoRefreshRecallComponent$handlePauseP$1> continuation) {
        super(2, continuation);
        this.$param = num;
        this.this$0 = autoRefreshRecallComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AutoRefreshRecallComponent$handlePauseP$1(this.$param, this.this$0, continuation);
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
            Integer num = this.$param;
            AutoRefreshRecallComponent autoRefreshRecallComponent = this.this$0;
            Unit unit = null;
            if (num != null) {
                try {
                    int iIntValue = num.intValue();
                    if (iIntValue != 6 && iIntValue != 1 && iIntValue != -1) {
                        num.intValue();
                        ((Set) autoRefreshRecallComponent.i.getValue()).clear();
                        unit = Unit.INSTANCE;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.new9.com3.AutoRefreshRecallComponent$handlePauseP$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
