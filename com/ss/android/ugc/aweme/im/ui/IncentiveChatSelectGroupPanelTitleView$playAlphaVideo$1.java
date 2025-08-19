package com.ss.android.ugc.aweme.im.ui;

import X.C1743760vMx;
import X.C530440KkR;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.o.common.alphavideo.AlphaVideoView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.ui.IncentiveChatSelectGroupPanelTitleView$playAlphaVideo$1", f = "IncentiveChatSelectGroupPanelTitleView.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class IncentiveChatSelectGroupPanelTitleView$playAlphaVideo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Continuation<? super C1743760vMx>, Object> $loader;
    public int label;
    public final /* synthetic */ IncentiveChatSelectGroupPanelTitleView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IncentiveChatSelectGroupPanelTitleView$playAlphaVideo$1(Function1<? super Continuation<? super C1743760vMx>, ? extends Object> function1, IncentiveChatSelectGroupPanelTitleView incentiveChatSelectGroupPanelTitleView, Continuation<? super IncentiveChatSelectGroupPanelTitleView$playAlphaVideo$1> continuation) {
        super(2, continuation);
        this.$loader = function1;
        this.this$0 = incentiveChatSelectGroupPanelTitleView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IncentiveChatSelectGroupPanelTitleView$playAlphaVideo$1(this.$loader, this.this$0, continuation);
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$loader, this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.ui.IncentiveChatSelectGroupPanelTitleView$playAlphaVideo$1$1", f = "IncentiveChatSelectGroupPanelTitleView.kt", i = {1}, l = {191, 198, 202}, m = "invokeSuspend", n = {"config"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.im.ui.IncentiveChatSelectGroupPanelTitleView$playAlphaVideo$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<Continuation<? super C1743760vMx>, Object> $loader;
        public Object L$0;
        public int label;
        public final /* synthetic */ IncentiveChatSelectGroupPanelTitleView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super Continuation<? super C1743760vMx>, ? extends Object> function1, IncentiveChatSelectGroupPanelTitleView incentiveChatSelectGroupPanelTitleView, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$loader = function1;
            this.this$0 = incentiveChatSelectGroupPanelTitleView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$loader, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.ui.IncentiveChatSelectGroupPanelTitleView$playAlphaVideo$1$1$1", f = "IncentiveChatSelectGroupPanelTitleView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.ui.IncentiveChatSelectGroupPanelTitleView$playAlphaVideo$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ AlphaVideoView $alphaVideoView;
            public final /* synthetic */ C1743760vMx $config;
            public int label;
            public final /* synthetic */ IncentiveChatSelectGroupPanelTitleView this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02911(AlphaVideoView alphaVideoView, C1743760vMx c1743760vMx, IncentiveChatSelectGroupPanelTitleView incentiveChatSelectGroupPanelTitleView, Continuation<? super C02911> continuation) {
                super(2, continuation);
                this.$alphaVideoView = alphaVideoView;
                this.$config = c1743760vMx;
                this.this$0 = incentiveChatSelectGroupPanelTitleView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02911(this.$alphaVideoView, this.$config, this.this$0, continuation);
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
                    try {
                        AlphaVideoView alphaVideoView = this.$alphaVideoView;
                        C1743760vMx c1743760vMx = this.$config;
                        alphaVideoView.getClass();
                        alphaVideoView.LIZLLL(AlphaVideoView.LIZ(c1743760vMx, true));
                        ViewExtensionsKt.LJIIIIZZ(this.$alphaVideoView);
                        this.this$0.LIZ(true);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ui.IncentiveChatSelectGroupPanelTitleView$playAlphaVideo$1$1$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                        C530440KkR.LIZ("IncentiveChatCircleGroupPanelTitleView", String.valueOf(th.getMessage()));
                        this.this$0.LIZ(false);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r8.label
                r7 = 3
                r3 = 2
                r1 = 1
                r5 = 0
                if (r0 == 0) goto L18
                if (r0 == r1) goto L26
                if (r0 == r3) goto L51
                if (r0 != r7) goto L77
                kotlin.ResultKt.throwOnFailure(r9)
            L15:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L18:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super X.0vMx>, java.lang.Object> r0 = r8.$loader     // Catch: java.util.concurrent.CancellationException -> L80
                r8.label = r1     // Catch: java.util.concurrent.CancellationException -> L80
                java.lang.Object r9 = r0.invoke(r8)     // Catch: java.util.concurrent.CancellationException -> L80
                if (r9 != r6) goto L29
                goto L7f
            L26:
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.util.concurrent.CancellationException -> L80
            L29:
                r4 = r9
                X.0vMx r4 = (X.C1743760vMx) r4     // Catch: java.util.concurrent.CancellationException -> L80
                com.ss.android.ugc.aweme.im.ui.IncentiveChatSelectGroupPanelTitleView r2 = r8.this$0
                r8.L$0 = r4
                r8.label = r3
                r2.getClass()
                kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
                kotlinx.coroutines.MainCoroutineDispatcher r1 = r0.getImmediate()
                com.ss.android.ugc.aweme.im.ui.IncentiveChatSelectGroupPanelTitleView$ensureAlphaPlayer$2 r0 = new com.ss.android.ugc.aweme.im.ui.IncentiveChatSelectGroupPanelTitleView$ensureAlphaPlayer$2
                r0.<init>(r2, r5)
                java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r8)
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r1 == r0) goto L4e
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
            L4e:
                if (r1 != r6) goto L58
                return r6
            L51:
                java.lang.Object r4 = r8.L$0
                X.0vMx r4 = (X.C1743760vMx) r4
                kotlin.ResultKt.throwOnFailure(r9)
            L58:
                com.ss.android.ugc.aweme.im.ui.IncentiveChatSelectGroupPanelTitleView r0 = r8.this$0
                com.ss.android.ugc.aweme.o.common.alphavideo.AlphaVideoView r3 = r0.d
                if (r3 != 0) goto L61
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L61:
                kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
                com.ss.android.ugc.aweme.im.ui.IncentiveChatSelectGroupPanelTitleView$playAlphaVideo$1$1$1 r1 = new com.ss.android.ugc.aweme.im.ui.IncentiveChatSelectGroupPanelTitleView$playAlphaVideo$1$1$1
                com.ss.android.ugc.aweme.im.ui.IncentiveChatSelectGroupPanelTitleView r0 = r8.this$0
                r1.<init>(r3, r4, r0, r5)
                r8.L$0 = r5
                r8.label = r7
                java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r8)
                if (r0 != r6) goto L15
                return r6
            L77:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L7f:
                return r6
            L80:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.i.ui.IncentiveChatSelectGroupPanelTitleView$playAlphaVideo$1$1"
                java.lang.String r2 = "invokeSuspend"
                java.lang.String r1 = "java/util/concurrent/CancellationException"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                com.ss.android.ugc.aweme.im.ui.IncentiveChatSelectGroupPanelTitleView r1 = r8.this$0
                r0 = 0
                r1.LIZ(r0)
                java.lang.String r0 = r4.getMessage()
                java.lang.String r1 = java.lang.String.valueOf(r0)
                java.lang.String r0 = "IncentiveChatCircleGroupPanelTitleView"
                X.C530440KkR.LIZ(r0, r1)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.ui.IncentiveChatSelectGroupPanelTitleView$playAlphaVideo$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
