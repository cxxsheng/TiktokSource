package com.ss.android.ugc.aweme.mix.refactor.extension.component;

import Y.AObjectS170S0100000_33;
import android.view.View;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class RelatedCompilationPageComponent extends AbsCompilationComponent {
    public final Lazy e;
    public View f;
    public final AObjectS170S0100000_33 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelatedCompilationPageComponent(IDetailFeedContext<CompilationPageParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(detailFeedContext, 632));
        this.g = new AObjectS170S0100000_33(this, 296);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void afterOnViewCreated(android.view.View r6, android.os.Bundle r7) {
        /*
            r5 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0uD6 r0 = r5.LIZLLL()
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r0.Zk1()
            r2 = 0
            if (r0 != 0) goto L1a
            com.ss.android.ugc.aweme.mix.model.MixVideoParam r0 = r5.LJI()
            if (r0 == 0) goto Le9
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r0.getMixInfo()
        L1a:
            boolean r0 = X.C1699130uCy.LJIILJJIL(r0)
            r4 = 0
            if (r0 == 0) goto Le2
            com.ss.android.ugc.aweme.mix.model.MixVideoParam r0 = r5.LJI()
            if (r0 == 0) goto L41
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r0.getMixInfo()
            if (r0 == 0) goto L41
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.author
            if (r0 == 0) goto L41
            java.lang.String r1 = r0.getUid()
            if (r1 == 0) goto L41
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isMe(r1)
            if (r0 != 0) goto Le2
        L41:
            com.ss.android.ugc.aweme.mix.model.MixVideoParam r0 = r5.LJI()
            if (r0 == 0) goto Le6
            java.lang.String r1 = r0.getPreviousPage()
        L4b:
            java.lang.String r0 = "general_search"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Le2
            com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam r0 = r5.LJII()
            if (r0 == 0) goto L61
            com.ss.android.ugc.aweme.mix.model.MixVideoParam r0 = r0.getMixParam()
            if (r0 == 0) goto L61
            java.lang.String r2 = r0.compilationPageType
        L61:
            java.lang.String r0 = "compilation_immersion_page"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto Le2
            r3 = 2131388934(0x7f0a6a06, float:1.8398397E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r3)
            com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout r2 = (com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout) r2
            android.view.View r0 = r5.f
            if (r0 != 0) goto L87
            android.content.Context r0 = r6.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 2131560984(0x7f0d0a18, float:1.8747356E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r1, r0, r2, r4)
            r5.f = r0
        L87:
            android.view.View r0 = r5.f
            if (r0 == 0) goto Le3
            r2.setLoadMoreEmptyView(r0)
        L8e:
            X.0uCg r0 = new X.0uCg
            r0.<init>()
            r2.LIZIZ(r0)
        L96:
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r3)
            com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout r1 = (com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout) r1
            if (r1 == 0) goto La6
            X.0uCh r0 = new X.0uCh
            r0.<init>()
            r1.setReleaseListener(r0)
        La6:
            androidx.fragment.app.FragmentActivity r2 = r5.LIZ()
            if (r2 == 0) goto Le2
            X.0uDp r0 = r5.LJFF()
            if (r0 == 0) goto Lc7
            com.ss.android.ugc.aweme.mix.api.CompilationFlow r0 = r0.LIZ()
            if (r0 == 0) goto Lc7
            com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel<T, K>$a r0 = r0.f10126t
            if (r0 == 0) goto Lc7
            com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel<T, K extends X.0Lhw<T>> r0 = com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel.this
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<java.lang.Boolean> r1 = r0.j
            if (r1 == 0) goto Lc7
            Y.AObjectS170S0100000_33 r0 = r5.g
            r1.observe(r2, r0)
        Lc7:
            X.0uDp r0 = r5.LJFF()
            if (r0 == 0) goto Le2
            com.ss.android.ugc.aweme.mix.api.CompilationFlow r0 = r0.LIZ()
            if (r0 == 0) goto Le2
            com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel<T, K>$a r0 = r0.f10126t
            if (r0 == 0) goto Le2
            com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel<T, K extends X.0Lhw<T>> r0 = com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel.this
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<java.lang.Boolean> r1 = r0.n
            if (r1 == 0) goto Le2
            Y.AObjectS170S0100000_33 r0 = r5.g
            r1.observe(r2, r0)
        Le2:
            return
        Le3:
            if (r2 == 0) goto L96
            goto L8e
        Le6:
            r1 = r2
            goto L4b
        Le9:
            r0 = r2
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.refactor.extension.component.RelatedCompilationPageComponent.afterOnViewCreated(android.view.View, android.os.Bundle):void");
    }
}
