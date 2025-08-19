package com.ss.android.ugc.aweme.discover.discuss.ui.panel;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.comment.IHeaderViewDependency;
import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PanelHeaderViewDependency implements IHeaderViewDependency {
    public final Comment comment;
    public final Fragment fragment;
    public final Lazy headerView$delegate;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View createHeaderView() throws java.lang.Throwable {
        /*
            r6 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchCommentHeaderThemeFixExp.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchCommentHeaderThemeFixExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r3 = 0
            if (r0 == 0) goto L5f
            androidx.fragment.app.Fragment r0 = r6.fragment
            android.content.Context r2 = r0.getContext()
            if (r2 == 0) goto L6c
            android.content.res.Configuration r1 = new android.content.res.Configuration
            android.content.res.Resources r0 = r2.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            r1.<init>(r0)
            int r0 = r1.uiMode
            r0 = r0 & (-49)
            r0 = r0 | 16
            r1.uiMode = r0
            android.content.Context r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(r2, r1)
        L32:
            if (r5 == 0) goto L6c
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r5)
            r0 = 2131571183(0x7f0d31ef, float:1.8768042E38)
            r2 = 0
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r1, r0, r3, r2)
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r3 = new com.ss.android.ugc.aweme.kiwi.ui.QUIManager
            r3.<init>()
            com.ss.android.ugc.aweme.discover.discuss.ui.panel.PanelRootModule r1 = new com.ss.android.ugc.aweme.discover.discuss.ui.panel.PanelRootModule
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r1.<init>(r4)
            androidx.fragment.app.Fragment r0 = r6.fragment
            r3.init(r1, r5, r0, r2)
            java.lang.Class<com.ss.android.ugc.aweme.discover.discuss.ui.panel.PanelRootModule> r2 = com.ss.android.ugc.aweme.discover.discuss.ui.panel.PanelRootModule.class
            X.0ddN r1 = new X.0ddN
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r6.comment
            r1.<init>(r0)
            r3.bind(r2, r1)
            return r4
        L5f:
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            if (r0 != 0) goto L6c
            androidx.fragment.app.Fragment r0 = r6.fragment
            android.content.Context r5 = r0.getContext()
            goto L32
        L6c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.discuss.ui.panel.PanelHeaderViewDependency.createHeaderView():android.view.View");
    }

    @Override // com.ss.android.ugc.aweme.comment.IHeaderViewDependency
    public View getCmtHeaderView(LifecycleOwner lifecycleOwner) {
        return (View) this.headerView$delegate.getValue();
    }

    public PanelHeaderViewDependency(Fragment fragment, Comment comment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.fragment = fragment;
        this.comment = comment;
        this.headerView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 453));
    }
}
