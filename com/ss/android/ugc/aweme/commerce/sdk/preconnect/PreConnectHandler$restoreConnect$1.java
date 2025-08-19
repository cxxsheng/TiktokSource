package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import X.C0GBZ;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$restoreConnect$1", f = "PreConnectService.kt", i = {}, l = {129, 136}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PreConnectHandler$restoreConnect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $backgroundTime;
    public int label;
    public final /* synthetic */ PreConnectHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreConnectHandler$restoreConnect$1(long j, PreConnectHandler preConnectHandler, Continuation<? super PreConnectHandler$restoreConnect$1> continuation) {
        super(2, continuation);
        this.$backgroundTime = j;
        this.this$0 = preConnectHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreConnectHandler$restoreConnect$1(this.$backgroundTime, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$restoreConnect$1$1", f = "PreConnectService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$restoreConnect$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<HashMap<String, C0GBZ>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ long $durationChange;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$durationChange = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$durationChange, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(HashMap<String, C0GBZ> map, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(map, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                for (Object obj2 : ((HashMap) this.L$0).values()) {
                    Intrinsics.checkNotNullExpressionValue(obj2, "next(...)");
                    C0GBZ c0gbz = (C0GBZ) obj2;
                    long j = c0gbz.LIZIZ;
                    if (j > 0) {
                        c0gbz.LIZIZ = j + this.$durationChange;
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.$backgroundTime;
            PreConnectHandler preConnectHandler = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(jCurrentTimeMillis, null);
            this.label = 1;
            if (preConnectHandler.LIZJ(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        PreConnectHandler preConnectHandler2 = this.this$0;
        this.label = 2;
        preConnectHandler2.getClass();
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new PreConnectHandler$runPreConnectTask$2(preConnectHandler2, null), this);
        if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objWithContext = Unit.INSTANCE;
        }
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
