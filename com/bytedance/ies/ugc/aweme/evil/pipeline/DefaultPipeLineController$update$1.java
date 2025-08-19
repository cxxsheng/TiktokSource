package com.bytedance.ies.ugc.aweme.evil.pipeline;

import X.C1868540ycD;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.EvilView;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.pipeline.DefaultPipeLineController$update$1", f = "DefaultPipeLineController.kt", i = {}, l = {186}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class DefaultPipeLineController$update$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Card $card;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Map $data;
    public final /* synthetic */ Function0 $endCallback;
    public final /* synthetic */ C1868540ycD $oldLoadConfig;
    public final /* synthetic */ EvilView $rootView;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultPipeLineController$update$1(Card card, Map map, Context context, EvilView evilView, C1868540ycD c1868540ycD, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.$card = card;
        this.$data = map;
        this.$context = context;
        this.$rootView = evilView;
        this.$oldLoadConfig = c1868540ycD;
        this.$endCallback = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new DefaultPipeLineController$update$1(this.$card, this.$data, this.$context, this.$rootView, this.$oldLoadConfig, this.$endCallback, completion);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.pipeline.DefaultPipeLineController$update$1$1", f = "DefaultPipeLineController.kt", i = {}, l = {187}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.evil.pipeline.DefaultPipeLineController$update$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return DefaultPipeLineController$update$1.this.new AnonymousClass1(completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                DefaultPipeLineController defaultPipeLineController = DefaultPipeLineController.LIZ;
                DefaultPipeLineController$update$1 defaultPipeLineController$update$1 = DefaultPipeLineController$update$1.this;
                Map map = defaultPipeLineController$update$1.$data;
                Card card = defaultPipeLineController$update$1.$card;
                Context context = defaultPipeLineController$update$1.$context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                DefaultPipeLineController$update$1 defaultPipeLineController$update$12 = DefaultPipeLineController$update$1.this;
                EvilView evilView = defaultPipeLineController$update$12.$rootView;
                C1868540ycD c1868540ycD = defaultPipeLineController$update$12.$oldLoadConfig;
                Function0 function0 = defaultPipeLineController$update$12.$endCallback;
                this.label = 1;
                if (defaultPipeLineController.LIZLLL(card, map, context, evilView, c1868540ycD, function0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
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
            Card card = this.$card;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
            this.label = 1;
            if (card.LJIIIIZZ(this, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
