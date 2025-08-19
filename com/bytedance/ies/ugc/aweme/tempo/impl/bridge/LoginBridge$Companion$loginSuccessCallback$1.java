package com.bytedance.ies.ugc.aweme.tempo.impl.bridge;

import X.C1868210ybg;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.script.core.FunctionToken;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.tempo.impl.bridge.LoginBridge$Companion$loginSuccessCallback$1", f = "LoginBridge.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class LoginBridge$Companion$loginSuccessCallback$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FunctionToken $callback;
    public final /* synthetic */ C1868210ybg $hostInfo;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginBridge$Companion$loginSuccessCallback$1(C1868210ybg c1868210ybg, FunctionToken functionToken, Continuation<? super LoginBridge$Companion$loginSuccessCallback$1> continuation) {
        super(2, continuation);
        this.$hostInfo = c1868210ybg;
        this.$callback = functionToken;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginBridge$Companion$loginSuccessCallback$1(this.$hostInfo, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.tempo.impl.bridge.LoginBridge$Companion$loginSuccessCallback$1$1", f = "LoginBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.tempo.impl.bridge.LoginBridge$Companion$loginSuccessCallback$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public final /* synthetic */ FunctionToken $callback;
        public final /* synthetic */ C1868210ybg $hostInfo;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C1868210ybg c1868210ybg, FunctionToken functionToken, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$hostInfo = c1868210ybg;
            this.$callback = functionToken;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$hostInfo, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Card card;
            FunctionToken functionToken;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C1868210ybg c1868210ybg = this.$hostInfo;
                Object obj2 = null;
                if (c1868210ybg != null) {
                    obj2 = c1868210ybg.LJFF;
                }
                if ((obj2 instanceof Card) && (card = (Card) obj2) != null && card.LJI() && (functionToken = this.$callback) != null) {
                    functionToken.invoke(Boxing.boxBoolean(true));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Card card;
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
            C1868210ybg c1868210ybg = this.$hostInfo;
            if (c1868210ybg != null) {
                obj2 = c1868210ybg.LJFF;
            } else {
                obj2 = null;
            }
            if ((obj2 instanceof Card) && (card = (Card) obj2) != null) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(c1868210ybg, this.$callback, null);
                this.label = 1;
                if (card.LJIIIIZZ(this, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
