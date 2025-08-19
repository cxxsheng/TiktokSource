package com.ss.android.ugc.aweme.feedliveshare.ui;

import X.AnonymousClass0945;
import X.C202543146w;
import X.C23476091r;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment$longVideoFeedEventObserver$1$1", f = "FeedVoipShareFragment.kt", i = {}, l = {122, 123, 132}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class FeedVoipShareFragment$longVideoFeedEventObserver$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C23476091r $data;
    public final /* synthetic */ AnonymousClass0945 $request;
    public int label;
    public final /* synthetic */ FeedVoipShareFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedVoipShareFragment$longVideoFeedEventObserver$1$1(FeedVoipShareFragment feedVoipShareFragment, AnonymousClass0945 anonymousClass0945, C23476091r c23476091r, Continuation<? super FeedVoipShareFragment$longVideoFeedEventObserver$1$1> continuation) {
        super(2, continuation);
        this.this$0 = feedVoipShareFragment;
        this.$request = anonymousClass0945;
        this.$data = c23476091r;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedVoipShareFragment$longVideoFeedEventObserver$1$1(this.this$0, this.$request, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment$longVideoFeedEventObserver$1$1$2", f = "FeedVoipShareFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment$longVideoFeedEventObserver$1$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ FeedVoipShareFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(FeedVoipShareFragment feedVoipShareFragment, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = feedVoipShareFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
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
                C202543146w c202543146w = this.this$0.H;
                if (c202543146w != null) {
                    c202543146w.LIZIZ();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.this$0.getContext(), R.string.__res_0x7f116154, 0));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r7 = 3
            r4 = 2
            r3 = 1
            r6 = 0
            if (r0 == 0) goto L1c
            if (r0 == r3) goto L43
            if (r0 == r4) goto L18
            if (r0 != r7) goto L7e
            kotlin.ResultKt.throwOnFailure(r9)
        L15:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L18:
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L5e
            goto L15
        L1c:
            kotlin.ResultKt.throwOnFailure(r9)
            com.ss.android.ugc.aweme.IRelatedVideoService$Companion r0 = com.ss.android.ugc.aweme.IRelatedVideoService.Companion     // Catch: java.lang.Exception -> L5e
            com.ss.android.ugc.aweme.IRelatedVideoService r2 = r0.get()     // Catch: java.lang.Exception -> L5e
            com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment r0 = r8.this$0     // Catch: java.lang.Exception -> L5e
            androidx.fragment.app.FragmentActivity r1 = r0.getActivity()     // Catch: java.lang.Exception -> L5e
            com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment r0 = r8.this$0     // Catch: java.lang.Exception -> L5e
            java.lang.String r0 = r0.d     // Catch: java.lang.Exception -> L5e
            X.091q r2 = r2.LJIILIIL(r1, r0)     // Catch: java.lang.Exception -> L5e
            if (r2 == 0) goto L41
            X.0945 r1 = r8.$request     // Catch: java.lang.Exception -> L5e
            r8.label = r3     // Catch: java.lang.Exception -> L5e
            r0 = 0
            java.lang.Object r9 = r2.St(r1, r0, r8)     // Catch: java.lang.Exception -> L5e
            if (r9 != r5) goto L46
            goto L86
        L41:
            r9 = r6
            goto L48
        L43:
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L5e
        L46:
            com.ss.android.ugc.aweme.feed.model.Aweme r9 = (com.ss.android.ugc.aweme.feed.model.Aweme) r9     // Catch: java.lang.Exception -> L5e
        L48:
            kotlinx.coroutines.MainCoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getMain()     // Catch: java.lang.Exception -> L5e
            com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment$longVideoFeedEventObserver$1$1$1 r2 = new com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment$longVideoFeedEventObserver$1$1$1     // Catch: java.lang.Exception -> L5e
            com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment r1 = r8.this$0     // Catch: java.lang.Exception -> L5e
            X.091r r0 = r8.$data     // Catch: java.lang.Exception -> L5e
            r2.<init>(r1, r9, r0, r6)     // Catch: java.lang.Exception -> L5e
            r8.label = r4     // Catch: java.lang.Exception -> L5e
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r2, r8)     // Catch: java.lang.Exception -> L5e
            if (r0 != r5) goto L15
            goto L87
        L5e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.fee4.ui.FeedVoipShareFragment$longVideoFeedEventObserver$1$1"
            java.lang.String r2 = "invokeSuspend"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment$longVideoFeedEventObserver$1$1$2 r1 = new com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment$longVideoFeedEventObserver$1$1$2
            com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment r0 = r8.this$0
            r1.<init>(r0, r6)
            r8.label = r7
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r8)
            if (r0 != r5) goto L15
            return r5
        L7e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L86:
            return r5
        L87:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment$longVideoFeedEventObserver$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment$longVideoFeedEventObserver$1$1$1", f = "FeedVoipShareFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment$longVideoFeedEventObserver$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Aweme $aweme;
        public final /* synthetic */ C23476091r $data;
        public int label;
        public final /* synthetic */ FeedVoipShareFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FeedVoipShareFragment feedVoipShareFragment, Aweme aweme, C23476091r c23476091r, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = feedVoipShareFragment;
            this.$aweme = aweme;
            this.$data = c23476091r;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$aweme, this.$data, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:52:0x0116  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instructions count: 315
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment$longVideoFeedEventObserver$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
