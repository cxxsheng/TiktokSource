package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import X.C553500LgX;
import androidx.core.view.MotionEventCompat;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$2", f = "ConvChatThemeViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ConvChatThemeViewModel$special$$inlined$transform$2 extends SuspendLambda implements Function2<FlowCollector<? super C553500LgX>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Flow $this_transform;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ConvChatThemeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConvChatThemeViewModel$special$$inlined$transform$2(Flow flow, Continuation continuation, ConvChatThemeViewModel convChatThemeViewModel) {
        super(2, continuation);
        this.$this_transform = flow;
        this.this$0 = convChatThemeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ConvChatThemeViewModel$special$$inlined$transform$2 convChatThemeViewModel$special$$inlined$transform$2 = new ConvChatThemeViewModel$special$$inlined$transform$2(this.$this_transform, continuation, this.this$0);
        convChatThemeViewModel$special$$inlined$transform$2.L$0 = obj;
        return convChatThemeViewModel$special$$inlined$transform$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super C553500LgX> flowCollector, Continuation<? super Unit> continuation) {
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

    /* renamed from: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$2$1, reason: invalid class name */
    public static final class AnonymousClass1<T> implements FlowCollector {
        public final /* synthetic */ FlowCollector<C553500LgX> a;
        public final /* synthetic */ ConvChatThemeViewModel b;

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$2$1", f = "ConvChatThemeViewModel.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$2$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02761 extends ContinuationImpl {
            public int label;
            public /* synthetic */ Object result;

            public C02761(Continuation continuation) {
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
        /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$2.AnonymousClass1.C02761
                if (r0 == 0) goto L56
                r6 = r9
                com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$2$1$1 r6 = (com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$2.AnonymousClass1.C02761) r6
                int r2 = r6.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L56
                int r2 = r2 - r1
                r6.label = r2
            L12:
                java.lang.Object r1 = r6.result
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r6.label
                r4 = 1
                if (r0 == 0) goto L25
                if (r0 != r4) goto L5c
                kotlin.ResultKt.throwOnFailure(r1)
            L22:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L25:
                kotlin.ResultKt.throwOnFailure(r1)
                kotlinx.coroutines.flow.FlowCollector<X.0LgX> r3 = r7.a
                com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme r8 = (com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme) r8
                com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel r0 = r7.b
                com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeBusiness r2 = r0.a
                com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBg r0 = r8.getUsingBgV3()
                java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r0)
                r2.getClass()
                java.lang.String r0 = "infoList"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BatchUrlListUseCase r0 = r2.LIZ
                kotlinx.coroutines.flow.Flow r2 = r0.LIZ(r1)
                com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$convChatThemeUiState$lambda$5$$inlined$mapNotNull$1 r1 = new com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$convChatThemeUiState$lambda$5$$inlined$mapNotNull$1
                com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel r0 = r7.b
                r1.<init>()
                r6.label = r4
                java.lang.Object r0 = kotlinx.coroutines.flow.FlowKt.emitAll(r3, r1, r6)
                if (r0 != r5) goto L22
                return r5
            L56:
                com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$2$1$1 r6 = new com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$2$1$1
                r6.<init>(r9)
                goto L12
            L5c:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$special$$inlined$transform$2.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
