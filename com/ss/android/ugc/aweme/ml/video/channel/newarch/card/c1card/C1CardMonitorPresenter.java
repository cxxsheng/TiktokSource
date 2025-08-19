package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c1card;

import X.AbstractC2204171B8i;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes6.dex */
public final class C1CardMonitorPresenter extends AbstractC2204171B8i {
    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        BuildersKt__Builders_commonKt.launch$default(getPageContext().LLJIJIL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(aweme, this, CollectionsKt___CollectionsKt.toList(getPageContext().getDataContext()), null), 2, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c1card.C1CardMonitorPresenter$onBindData$1", f = "C1CardMonitorPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c1card.C1CardMonitorPresenter$onBindData$1, reason: invalid class name */
    /* loaded from: classes28.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Aweme $aweme;
        public final /* synthetic */ List<Aweme> $dataList;
        public int label;
        public final /* synthetic */ C1CardMonitorPresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Aweme aweme, C1CardMonitorPresenter c1CardMonitorPresenter, List<? extends Aweme> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$aweme = aweme;
            this.this$0 = c1CardMonitorPresenter;
            this.$dataList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$aweme, this.this$0, this.$dataList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00c8  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r9.label
                if (r0 != 0) goto Leb
                kotlin.ResultKt.throwOnFailure(r10)
                java.util.Set<java.lang.String> r0 = X.C1702040uHf.LIZ
                com.ss.android.ugc.aweme.feed.model.Aweme r3 = r9.$aweme
                com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c1card.C1CardMonitorPresenter r0 = r9.this$0
                com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext r0 = r0.getCardContext()
                int r2 = r0.LJFF()
                java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r6 = r9.$dataList
                java.lang.String r8 = "aweme"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r8)
                java.lang.String r0 = "list"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                if (r2 < 0) goto L93
                int r0 = r6.size()
                if (r0 < r2) goto L93
                r7 = 1
                r4 = 0
                if (r2 == 0) goto Le8
                java.util.List r1 = r6.subList(r4, r2)
                int r0 = r1.size()
                java.util.ListIterator r5 = r1.listIterator(r0)
            L3c:
                boolean r0 = r5.hasPrevious()
                if (r0 == 0) goto Le8
                java.lang.Object r1 = r5.previous()
                com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
                boolean r0 = X.C1688430tvi.LIZJ(r1)
                if (r0 != 0) goto L63
                boolean r0 = com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils.LJIIJJI(r1)
                if (r0 != 0) goto L63
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r8)
                boolean r0 = com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c2card.live.LiveCardUtilsForJingXuan.LIZJ(r1)
                if (r0 == 0) goto L3c
                boolean r0 = com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c2card.live.LiveCardUtilsForJingXuan.LIZIZ(r1)
                if (r0 == 0) goto L3c
            L63:
                int r8 = r5.nextIndex()
            L67:
                int r0 = r2 - r8
                int r1 = r0 + (-1)
                X.1B4Q r5 = com.ss.android.ugc.aweme.ml.video.channel.newarch.layout.MLChannelLayoutConfig.LIZ()
                boolean r0 = r5 instanceof X.C2203081B4d
                if (r0 == 0) goto Lc8
                if (r2 == 0) goto L93
                int r0 = r1 % 2
                if (r0 == 0) goto Laa
                java.lang.Object r6 = kotlin.collections.CollectionsKt.getOrNull(r6, r8)
                com.ss.android.ugc.aweme.feed.model.Aweme r6 = (com.ss.android.ugc.aweme.feed.model.Aweme) r6
                r5 = 0
                java.lang.String r0 = X.C1702050uHg.LIZ(r3)
                java.lang.String r4 = "-1"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
                if (r0 == 0) goto L96
                X.C1702050uHg.LIZJ(r3, r4)
            L8f:
                r0 = 2
                X.C1702040uHf.LIZ(r0, r3, r2, r1, r7)
            L93:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L96:
                if (r6 == 0) goto L9c
                java.lang.String r5 = X.C1702050uHg.LIZ(r6)
            L9c:
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r4)
                if (r0 == 0) goto La8
                if (r6 == 0) goto L8f
                X.C1702050uHg.LIZJ(r6, r4)
                goto L8f
            La8:
                r7 = 0
                goto L8f
            Laa:
                X.1B4v r0 = com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting.LIZLLL()
                int r0 = r0.LJ()
                if (r1 >= r0) goto Lb9
                r0 = 3
                X.C1702040uHf.LIZ(r0, r3, r2, r1, r4)
                goto L93
            Lb9:
                X.1B4v r0 = com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting.LIZLLL()
                int r0 = r0.LJ()
                if (r1 <= r0) goto L93
                r0 = 4
                X.C1702040uHf.LIZ(r0, r3, r2, r1, r4)
                goto L93
            Lc8:
                boolean r0 = r5 instanceof X.C2203071B4c
                if (r0 != 0) goto Le2
                boolean r0 = r5 instanceof X.C1B4S
                if (r0 != 0) goto Le2
                boolean r0 = r5 instanceof X.C2203051B4a
                if (r0 != 0) goto Ld8
                boolean r0 = r5 instanceof X.C2203061B4b
                if (r0 == 0) goto L93
            Ld8:
                boolean r0 = X.C1688430tvi.LIZJ(r3)
                if (r0 == 0) goto L93
                X.C1702040uHf.LIZ(r4, r3, r2, r1, r4)
                goto L93
            Le2:
                if (r2 == 0) goto L93
                X.C1702040uHf.LIZ(r7, r3, r2, r1, r4)
                goto L93
            Le8:
                r8 = -1
                goto L67
            Leb:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c1card.C1CardMonitorPresenter.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
