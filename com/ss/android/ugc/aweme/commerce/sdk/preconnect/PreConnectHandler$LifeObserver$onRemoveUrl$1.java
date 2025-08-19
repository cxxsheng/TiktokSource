package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import X.C0GBZ;
import X.C415560GBb;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$LifeObserver$onRemoveUrl$1", f = "PreConnectService.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PreConnectHandler$LifeObserver$onRemoveUrl$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ PreConnectHandler this$0;
    public final /* synthetic */ C415560GBb this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreConnectHandler$LifeObserver$onRemoveUrl$1(PreConnectHandler preConnectHandler, C415560GBb c415560GBb, Continuation<? super PreConnectHandler$LifeObserver$onRemoveUrl$1> continuation) {
        super(2, continuation);
        this.this$0 = preConnectHandler;
        this.this$1 = c415560GBb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreConnectHandler$LifeObserver$onRemoveUrl$1(this.this$0, this.this$1, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            PreConnectHandler preConnectHandler = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$1, null);
            this.label = 1;
            if (preConnectHandler.LIZJ(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$LifeObserver$onRemoveUrl$1$1", f = "PreConnectService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$LifeObserver$onRemoveUrl$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<HashMap<String, C0GBZ>, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ C415560GBb this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C415560GBb c415560GBb, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c415560GBb;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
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
                HashMap map = (HashMap) this.L$0;
                C0GBZ c0gbz = (C0GBZ) map.get(this.this$0.a.getHost());
                if (c0gbz != null) {
                    C415560GBb c415560GBb = this.this$0;
                    if (!c0gbz.LIZLLL(c415560GBb.b)) {
                        return Unit.INSTANCE;
                    }
                    int i = c415560GBb.b;
                    if (c0gbz.LJ.contains(Integer.valueOf(i))) {
                        c0gbz.LJ.remove(Integer.valueOf(i));
                    } else if (c0gbz.LIZLLL.contains(Integer.valueOf(i))) {
                        c0gbz.LIZLLL.remove(Integer.valueOf(i));
                    }
                    if (!c0gbz.LIZJ()) {
                        map.remove(c415560GBb.a.getHost());
                    } else {
                        c0gbz.LIZJ = System.currentTimeMillis();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("移除任务 life:count:");
                    sb.append(c0gbz.LIZIZ());
                    sb.append(",duration:");
                    sb.append(c0gbz.LIZ());
                    sb.append(",valid:");
                    sb.append(c0gbz.LIZJ());
                    sb.append(",url:");
                    sb.append(c415560GBb.a.getHost());
                    String strRelease = StringBuilderCache.release(sb);
                    Lazy lazy = PreConnectServiceKt.LIZ;
                    PreConnectAbility.LIZ.getClass();
                    PreConnectAbility.LIZIZ(strRelease, "LifeObserver");
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
