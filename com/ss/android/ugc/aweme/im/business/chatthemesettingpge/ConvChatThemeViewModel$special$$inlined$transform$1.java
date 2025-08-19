package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$1", f = "ConvChatThemeViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ConvChatThemeViewModel$special$$inlined$transform$1 extends SuspendLambda implements Function2<FlowCollector<? super ChatTheme>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Flow $this_transform;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ConvChatThemeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConvChatThemeViewModel$special$$inlined$transform$1(Flow flow, Continuation continuation, ConvChatThemeViewModel convChatThemeViewModel) {
        super(2, continuation);
        this.$this_transform = flow;
        this.this$0 = convChatThemeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ConvChatThemeViewModel$special$$inlined$transform$1 convChatThemeViewModel$special$$inlined$transform$1 = new ConvChatThemeViewModel$special$$inlined$transform$1(this.$this_transform, continuation, this.this$0);
        convChatThemeViewModel$special$$inlined$transform$1.L$0 = obj;
        return convChatThemeViewModel$special$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super ChatTheme> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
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
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Flow flow = this.$this_transform;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(flowCollector, this.this$0);
            this.label = 1;
            if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$1$1, reason: invalid class name */
    public static final class AnonymousClass1<T> implements FlowCollector {
        public final /* synthetic */ FlowCollector<ChatTheme> a;
        public final /* synthetic */ ConvChatThemeViewModel b;

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$1$1", f = "ConvChatThemeViewModel.kt", i = {0, 0, 0, 1, 1}, l = {220, 227}, m = "emit", n = {"this", "it", "$this$convChatThemeUiState_u24lambda_u242", "this", "it"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
        /* renamed from: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02751 extends ContinuationImpl {
            public Object L$0;
            public Object L$1;
            public Object L$2;
            public int label;
            public /* synthetic */ Object result;

            public C02751(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass1.this.emit(null, this);
            }
        }

        public AnonymousClass1(FlowCollector flowCollector, ConvChatThemeViewModel convChatThemeViewModel) {
            this.b = convChatThemeViewModel;
            this.a = flowCollector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00cb  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) throws java.lang.NumberFormatException {
            /*
                r13 = this;
                boolean r0 = r15 instanceof com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$1.AnonymousClass1.C02751
                if (r0 == 0) goto Lcb
                r12 = r15
                com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$1$1$1 r12 = (com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$1.AnonymousClass1.C02751) r12
                int r2 = r12.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto Lcb
                int r2 = r2 - r1
                r12.label = r2
            L12:
                java.lang.Object r1 = r12.result
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r12.label
                r4 = 0
                r6 = 2
                r3 = 1
                if (r0 == 0) goto L81
                if (r0 == r3) goto L6b
                if (r0 != r6) goto Ld2
                java.lang.Object r7 = r12.L$2
                java.lang.Object r14 = r12.L$1
                X.0LVI r14 = (X.C0LVI) r14
                java.lang.Object r8 = r12.L$0
                com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$1$1 r8 = (com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$1.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r1)
            L30:
                java.lang.Throwable r5 = kotlin.Result.m1869exceptionOrNullimpl(r7)
                if (r5 == 0) goto L66
                com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel r0 = r8.b
                androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r0.c
                java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
                r1.setValue(r0)
                com.bytedance.im.core.model.Conversation r0 = r14.LIZLLL
                if (r0 == 0) goto L69
                java.lang.String r1 = r0.getConversationId()
            L49:
                r0 = 3
                X.C552350Leg.LIZJ(r0, r1)
                com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.CHAT_THEME
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "fetchOrPutChatTheme fail "
                r1.append(r0)
                java.lang.String r0 = r5.getMessage()
                r1.append(r0)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r4)
            L66:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L69:
                r1 = r4
                goto L49
            L6b:
                java.lang.Object r2 = r12.L$2
                kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                java.lang.Object r14 = r12.L$1
                X.0LVI r14 = (X.C0LVI) r14
                java.lang.Object r8 = r12.L$0
                com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$1$1 r8 = (com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$1.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r1)
                kotlin.Result r1 = (kotlin.Result) r1
                java.lang.Object r7 = r1.m1875unboximpl()
                goto Lab
            L81:
                kotlin.ResultKt.throwOnFailure(r1)
                kotlinx.coroutines.flow.FlowCollector<com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme> r2 = r13.a
                X.0LVI r14 = (X.C0LVI) r14
                com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.CHAT_THEME
                java.lang.String r0 = "fetch or put chat theme"
                com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZ(r1, r0, r4)
                com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel r0 = r13.b
                com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeBusiness r7 = r0.a
                java.lang.String r8 = r14.LIZ
                int r9 = r14.LIZIZ
                boolean r10 = r14.LIZJ
                com.bytedance.im.core.model.Conversation r11 = r14.LIZLLL
                r12.L$0 = r13
                r12.L$1 = r14
                r12.L$2 = r2
                r12.label = r3
                java.lang.Object r7 = r7.LIZJ(r8, r9, r10, r11, r12)
                if (r7 != r5) goto Laa
                return r5
            Laa:
                r8 = r13
            Lab:
                boolean r0 = kotlin.Result.m1873isSuccessimpl(r7)
                if (r0 == 0) goto L30
                com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel r0 = r8.b
                androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r0.c
                java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
                r1.setValue(r0)
                r12.L$0 = r8
                r12.L$1 = r14
                r12.L$2 = r7
                r12.label = r6
                java.lang.Object r0 = r2.emit(r7, r12)
                if (r0 != r5) goto L30
                return r5
            Lcb:
                com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$1$1$1 r12 = new com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$1$1$1
                r12.<init>(r15)
                goto L12
            Ld2:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
