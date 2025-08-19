package com.ss.android.ugc.aweme.payment.qpresenter.payment;

import X.InterfaceC1659530tB6;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.payment.inneranniex.OpenAnnieXCardVM;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes26.dex */
public final class PlayletAnnieXCardPresenter extends QPresenter {
    public final IDetailFeedContext<FeedParam> a;
    public final Lazy b;
    public final Lazy c;
    public Job d;
    public FrameLayout e;
    public View f;
    public Aweme g;
    public Uri h;
    public final Map<String, AnnieXLynxModel> i;
    public final CoroutineScope j;
    public final CoroutineScope k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public View f11553m;
    public TextView n;
    public String o;

    public final String T() {
        return (String) this.l.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS862S0100000_31(this, 404));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter$onBind$2", f = "PlayletAnnieXCardPresenter.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter$onBind$2, reason: invalid class name */
    /* loaded from: classes13.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayletAnnieXCardPresenter.this.new AnonymousClass2(continuation);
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
                PlayletAnnieXCardPresenter playletAnnieXCardPresenter = PlayletAnnieXCardPresenter.this;
                Context context = playletAnnieXCardPresenter.getQContext().context();
                this.label = 1;
                if (playletAnnieXCardPresenter.U(context, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            TextView textView = PlayletAnnieXCardPresenter.this.n;
            if (textView != null) {
                textView.setText("未找到注入数据");
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.o = "iap_ent_bill";
        Job job = this.d;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.d = null;
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS862S0100000_31(this, 403));
        BuildersKt__Builders_commonKt.launch$default(this.j, null, null, new AnonymousClass2(null), 3, null);
    }

    public PlayletAnnieXCardPresenter(IDetailFeedContext<FeedParam> detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = detailFeedContext;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 405));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 651));
        Uri uri = Uri.parse("");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        this.h = uri;
        this.i = new LinkedHashMap();
        this.j = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));
        this.k = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 542));
        this.o = "";
    }

    public final void W(Aweme aweme) {
        VideoItemParams videoItemParams;
        String eventType;
        String aid;
        IFeedViewHolder currentViewHolderP;
        AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder("webcast", new LinkedHashMap(), new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f), false);
        Uri uri = this.h;
        InterfaceC1659530tB6 feedContextNullable = this.a.getFeedContextNullable();
        if (feedContextNullable != null && (currentViewHolderP = feedContextNullable.getCurrentViewHolderP()) != null) {
            videoItemParams = currentViewHolderP.getVideoItemParams();
        } else {
            videoItemParams = null;
        }
        String str = "";
        if (videoItemParams == null || (eventType = videoItemParams.getEventType()) == null) {
            eventType = "";
        }
        AnnieXLynxModel annieXLynxModelBuild = annieXLynxModelBuilder.build(uri, true, null, null, eventType);
        Map<String, AnnieXLynxModel> map = this.i;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str = aid;
        }
        map.put(str, annieXLynxModelBuild);
    }

    public final void Y(boolean z, String str) {
        String strT = T();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setViewsState show=");
        sb.append(false);
        sb.append(",source=");
        sb.append(str);
        ALog.i(strT, StringBuilderCache.release(sb));
        View view = this.f;
        if (view != null) {
            ViewExtentionKt.LIZIZ(view, false);
        }
        OpenAnnieXCardVM openAnnieXCardVM = (OpenAnnieXCardVM) this.c.getValue();
        if (openAnnieXCardVM != null) {
            openAnnieXCardVM.d = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0089 A[Catch: Exception -> 0x00b0, TryCatch #0 {Exception -> 0x00b0, blocks: (B:28:0x007a, B:29:0x007d, B:32:0x0089, B:34:0x008e, B:35:0x0095, B:37:0x009a, B:38:0x00a1), top: B:46:0x007a }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008e A[Catch: Exception -> 0x00b0, TryCatch #0 {Exception -> 0x00b0, blocks: (B:28:0x007a, B:29:0x007d, B:32:0x0089, B:34:0x008e, B:35:0x0095, B:37:0x009a, B:38:0x00a1), top: B:46:0x007a }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009a A[Catch: Exception -> 0x00b0, TryCatch #0 {Exception -> 0x00b0, blocks: (B:28:0x007a, B:29:0x007d, B:32:0x0089, B:34:0x008e, B:35:0x0095, B:37:0x009a, B:38:0x00a1), top: B:46:0x007a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object U(android.content.Context r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter$initAnnieEnv$1
            if (r0 == 0) goto L28
            r5 = r8
            com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter$initAnnieEnv$1 r5 = (com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter$initAnnieEnv$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L28
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L36
            if (r0 != r3) goto L2e
            java.lang.Object r7 = r5.L$1
            android.content.Context r7 = (android.content.Context) r7
            java.lang.Object r5 = r5.L$0
            com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter r5 = (com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter) r5
            goto L7a
        L28:
            com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter$initAnnieEnv$1 r5 = new com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter$initAnnieEnv$1
            r5.<init>(r6, r8)
            goto L12
        L2e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L36:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.Class<com.bytedance.android.livesdkapi.jsb.IExternalBrowserService> r0 = com.bytedance.android.livesdkapi.jsb.IExternalBrowserService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)     // Catch: java.lang.Exception -> Lb2
            com.bytedance.android.livesdkapi.jsb.IExternalBrowserService r2 = (com.bytedance.android.livesdkapi.jsb.IExternalBrowserService) r2     // Catch: java.lang.Exception -> Lb2
            com.ss.android.ugc.aweme.live.ILiveOuterService r1 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()     // Catch: java.lang.Exception -> Lb2
            if (r1 != 0) goto L4a
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> Lb2
            return r0
        L4a:
            boolean r0 = r1.LIZIZ()     // Catch: java.lang.Exception -> Lb2
            if (r0 == 0) goto L5e
            boolean r0 = r1.LJLLLL()     // Catch: java.lang.Exception -> Lb2
            if (r0 != 0) goto L5e
            r6.T()     // Catch: java.lang.Exception -> Lb2
            r0 = 0
            kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: java.lang.Exception -> Lb2
            goto L86
        L5e:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)     // Catch: java.lang.Exception -> Lb2
            io.reactivex.subjects.BehaviorSubject r1 = r1.LLILLIZIL(r0)     // Catch: java.lang.Exception -> Lb2
            java.lang.String r0 = "getLiveInitObservable(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> Lb2
            r5.L$0 = r6     // Catch: java.lang.Exception -> Lb2
            r5.L$1 = r7     // Catch: java.lang.Exception -> Lb2
            r5.label = r3     // Catch: java.lang.Exception -> Lb2
            java.lang.Object r0 = X.C0LXE.LIZ(r1, r5)     // Catch: java.lang.Exception -> Lb2
            if (r0 != r4) goto L78
            return r4
        L78:
            r5 = r6
            goto L7d
        L7a:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> Lb0
        L7d:
            java.lang.Class<com.bytedance.android.livesdkapi.jsb.IExternalBrowserService> r0 = com.bytedance.android.livesdkapi.jsb.IExternalBrowserService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)     // Catch: java.lang.Exception -> Lb0
            com.bytedance.android.livesdkapi.jsb.IExternalBrowserService r2 = (com.bytedance.android.livesdkapi.jsb.IExternalBrowserService) r2     // Catch: java.lang.Exception -> Lb0
            goto L87
        L86:
            r5 = r6
        L87:
            if (r2 == 0) goto L8c
            r2.initAnnie()     // Catch: java.lang.Exception -> Lb0
        L8c:
            if (r2 == 0) goto L95
            boolean r0 = r2.initAnnieXCardLiveEnv()     // Catch: java.lang.Exception -> Lb0
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)     // Catch: java.lang.Exception -> Lb0
        L95:
            r5.T()     // Catch: java.lang.Exception -> Lb0
            if (r2 == 0) goto La1
            int r0 = r2.hashCode()     // Catch: java.lang.Exception -> Lb0
            kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: java.lang.Exception -> Lb0
        La1:
            com.bytedance.android.annie.business.AnnieBusinessUtil r2 = com.bytedance.android.annie.business.AnnieBusinessUtil.INSTANCE     // Catch: java.lang.Exception -> Lb0
            android.net.Uri r1 = r5.h     // Catch: java.lang.Exception -> Lb0
            java.lang.String r0 = "card"
            r2.initBulletSDK(r7, r1, r0)     // Catch: java.lang.Exception -> Lb0
            com.bytedance.android.anniex.assemble.AnnieX r0 = com.bytedance.android.anniex.assemble.AnnieX.INSTANCE     // Catch: java.lang.Exception -> Lb0
            r0.ensureLynxInitialized(r7)     // Catch: java.lang.Exception -> Lb0
            goto Ld4
        Lb0:
            r4 = move-exception
            goto Lb4
        Lb2:
            r4 = move-exception
            r5 = r6
        Lb4:
            java.lang.String r3 = "c.s.a.u.aw.pay.qp.pay.PlayletAnnieXCardPresenter"
            java.lang.String r2 = "initAnnieEnv"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r2 = r5.T()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "initAnnieEnv: crash "
            r1.<init>(r0)
            r1.append(r4)
            java.lang.String r0 = r1.toString()
            com.ss.android.agilelogger.ALog.i(r2, r0)
        Ld4:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter.U(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object V(X.C1573880qwx r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter$onReceiveOpenFlow$1
            if (r0 == 0) goto L8e
            r4 = r9
            com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter$onReceiveOpenFlow$1 r4 = (com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter$onReceiveOpenFlow$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L8e
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 1
            if (r0 == 0) goto L3e
            if (r0 != r5) goto L95
            java.lang.Object r8 = r4.L$1
            X.0qwx r8 = (X.C1573880qwx) r8
            java.lang.Object r4 = r4.L$0
            com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter r4 = (com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter) r4
            kotlin.ResultKt.throwOnFailure(r1)
        L2a:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.LJFF
            r4.W(r0)
            r2 = 0
            kotlin.jvm.internal.ALambdaS556S0200000_31 r1 = new kotlin.jvm.internal.ALambdaS556S0200000_31
            r0 = 80
            r1.<init>(r4, r8, r0)
            com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt.runOnUiThread(r4, r2, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3e:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.String r6 = r7.T()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "receive openAnnieXCardFlow for aid:"
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.LJFF
            r2 = 0
            if (r0 == 0) goto L8a
            java.lang.String r0 = r0.getAid()
        L57:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r6, r0)
            android.widget.TextView r1 = r7.n
            if (r1 == 0) goto L6a
            java.lang.String r0 = "未找到注入数据"
            r1.setText(r0)
        L6a:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.LJFF
            if (r0 == 0) goto L72
            java.lang.String r2 = r0.getAid()
        L72:
            com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieCardStep r0 = com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieCardStep.RECEIVE_OPEN_FLOW
            com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieXCardMonitor.LIZIZ(r2, r0)
            java.lang.String r2 = r8.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r8.LJFF
            r4.L$0 = r7
            r4.L$1 = r8
            r4.label = r5
            java.lang.String r0 = "receive_anniex_card_flow"
            java.lang.Object r0 = r7.X(r2, r1, r0, r4)
            if (r0 != r3) goto L8c
            return r3
        L8a:
            r0 = r2
            goto L57
        L8c:
            r4 = r7
            goto L2a
        L8e:
            com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter$onReceiveOpenFlow$1 r4 = new com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter$onReceiveOpenFlow$1
            r4.<init>(r7, r9)
            goto L12
        L95:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter.V(X.0qwx, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object X(java.lang.String r11, com.ss.android.ugc.aweme.feed.model.Aweme r12, java.lang.String r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter.X(java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
