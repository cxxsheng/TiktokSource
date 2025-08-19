package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player;

import X.C1685390tqo;
import X.C1685430tqs;
import X.C1B0L;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes28.dex */
public final class LazyOPlayerBridgePresenter extends C1685430tqs {
    public final C1685390tqo b;
    public View c;
    public boolean d;
    public Job e;
    public Aweme f;
    public final Lazy g;

    public final void LIZIZ() {
        if (this.d) {
            return;
        }
        this.d = true;
        QUIManager qUIManagerLIZ = LIZ();
        QUIModule qUIModule = (QUIModule) this.g.getValue();
        View view = this.c;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
            view = null;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManagerLIZ.init(qUIModule, context, getPageContext().getFragment());
        View view3 = this.c;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
        } else {
            view2 = view3;
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, this.b.LIZ);
        if (viewGroup != null) {
            viewGroup.addView(LIZ().rootView());
        }
    }

    public LazyOPlayerBridgePresenter(C1685390tqo clientConfig) {
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        this.b = clientConfig;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 678));
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        getCardContext().LIZLLL(LIZ());
        Set<String> set = C1B0L.LIZ;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        if (C1B0L.LIZ(aid)) {
            this.f = aweme;
            return;
        }
        Job job = this.e;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.e = null;
        LIZIZ();
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        this.c = itemView;
        getCardContext().LIZLLL(LIZ());
        this.e = BuildersKt__Builders_commonKt.launch$default(getPageContext().LLJIJIL(), null, null, new AnonymousClass1(itemView, null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.LazyOPlayerBridgePresenter$onCardViewCreated$1", f = "LazyOPlayerBridgePresenter.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_12, 53}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.LazyOPlayerBridgePresenter$onCardViewCreated$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ View $itemView;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$itemView = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LazyOPlayerBridgePresenter.this.new AnonymousClass1(this.$itemView, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r6.label
                r5 = 2
                r3 = 0
                r2 = 1
                if (r0 == 0) goto L35
                if (r0 == r2) goto L4d
                if (r0 != r5) goto Lc9
                kotlin.ResultKt.throwOnFailure(r7)
            L12:
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.LazyOPlayerBridgePresenter r0 = com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.LazyOPlayerBridgePresenter.this
                com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext r1 = r0.getCardContext()
                java.lang.Class<com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter> r0 = com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter.class
                kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                X.1B8i r5 = r1.LJIIIIZZ(r0)
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter r5 = (com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter) r5
                if (r5 == 0) goto L32
                com.ss.android.ugc.aweme.o.focusplay.common.CardContextState r4 = new com.ss.android.ugc.aweme.o.focusplay.common.CardContextState
                com.ss.android.ugc.aweme.o.focusplay.common.CardContextState$TriggerReason r1 = com.ss.android.ugc.aweme.o.focusplay.common.CardContextState.TriggerReason.INIT
                com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper$ScrollDirection r0 = com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper.ScrollDirection.NONE
                r4.<init>(r3, r1, r2, r0)
                r5.LJJZZIII(r4)
            L32:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L35:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.ml.video.channel.experiment.CacheCardPlayExperiment.LIZIZ
                java.lang.Object r0 = r0.getValue()
                X.0LRO r0 = (X.C0LRO) r0
                long r0 = r0.LIZIZ()
                r6.label = r2
                java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r6)
                if (r0 != r4) goto L50
                return r4
            L4d:
                kotlin.ResultKt.throwOnFailure(r7)
            L50:
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.LazyOPlayerBridgePresenter r1 = com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.LazyOPlayerBridgePresenter.this
                boolean r0 = r1.d
                r1.LIZIZ()
                if (r0 != 0) goto L32
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.LazyOPlayerBridgePresenter r1 = com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.LazyOPlayerBridgePresenter.this
                boolean r0 = r1.d
                if (r0 == 0) goto L32
                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.f
                if (r0 == 0) goto L32
                com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext r1 = r1.getCardContext()
                java.lang.Class<com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter> r0 = com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter.class
                kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                X.1B8i r0 = r1.LJIIIIZZ(r0)
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter r0 = (com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter) r0
                if (r0 == 0) goto L32
                boolean r0 = r0.LJJIII()
                if (r0 != r2) goto L32
                android.view.View r0 = r6.$itemView
                boolean r0 = r0.isAttachedToWindow()
                if (r0 == 0) goto L32
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.LazyOPlayerBridgePresenter r0 = com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.LazyOPlayerBridgePresenter.this
                com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext r1 = r0.getCardContext()
                java.lang.Class<com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter> r0 = com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.PlayVideoPresenter.class
                kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                X.1B8i r1 = r1.LJIIIIZZ(r0)
                if (r1 == 0) goto L9f
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.LazyOPlayerBridgePresenter r0 = com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.LazyOPlayerBridgePresenter.this
                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.f
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                r1.onBindData(r0)
            L9f:
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.LazyOPlayerBridgePresenter r0 = com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.LazyOPlayerBridgePresenter.this
                com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext r1 = r0.getCardContext()
                java.lang.Class<X.0aZC> r0 = X.C944110aZC.class
                kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                X.1B8i r1 = r1.LJIIIIZZ(r0)
                if (r1 == 0) goto Lbb
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.LazyOPlayerBridgePresenter r0 = com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.LazyOPlayerBridgePresenter.this
                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.f
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                r1.onBindData(r0)
            Lbb:
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.LazyOPlayerBridgePresenter r1 = com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.LazyOPlayerBridgePresenter.this
                r0 = 0
                r1.f = r0
                r6.label = r5
                java.lang.Object r0 = kotlinx.coroutines.YieldKt.yield(r6)
                if (r0 != r4) goto L12
                return r4
            Lc9:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player.LazyOPlayerBridgePresenter.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
