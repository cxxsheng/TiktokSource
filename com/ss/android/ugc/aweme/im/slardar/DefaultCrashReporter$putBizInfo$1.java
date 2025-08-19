package com.ss.android.ugc.aweme.im.slardar;

import X.AbstractC1279750jIY;
import X.C1279740jIX;
import com.bytedance.crash.Npth;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.slardar.DefaultCrashReporter$putBizInfo$1", f = "DefaultCrashReporter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes21.dex */
public final class DefaultCrashReporter$putBizInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AbstractC1279750jIY[] $info;
    public int label;
    public final /* synthetic */ DefaultCrashReporter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultCrashReporter$putBizInfo$1(AbstractC1279750jIY[] abstractC1279750jIYArr, DefaultCrashReporter defaultCrashReporter, Continuation<? super DefaultCrashReporter$putBizInfo$1> continuation) {
        super(2, continuation);
        this.$info = abstractC1279750jIYArr;
        this.this$0 = defaultCrashReporter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultCrashReporter$putBizInfo$1(this.$info, this.this$0, continuation);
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
            AbstractC1279750jIY[] abstractC1279750jIYArr = this.$info;
            DefaultCrashReporter defaultCrashReporter = this.this$0;
            for (AbstractC1279750jIY abstractC1279750jIY : abstractC1279750jIYArr) {
                if (!defaultCrashReporter.LIZJ.contains(abstractC1279750jIY.LIZ)) {
                    ((ConcurrentHashMap) defaultCrashReporter.LIZLLL).put(abstractC1279750jIY.LIZ, abstractC1279750jIY);
                    int i = C1279740jIX.LIZ[abstractC1279750jIY.LIZJ.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        Npth.addTag(defaultCrashReporter.LIZIZ(abstractC1279750jIY), abstractC1279750jIY.LIZIZ);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
