package com.ss.android.ugc.aweme.searcharticle.detail.fragment;

import X.AbstractC1071290dsK;
import X.C03B7;
import X.C0LNI;
import X.C1226630hus;
import X.C2177108Yc;
import X.C858760Xfj;
import X.InterfaceC1067450dm8;
import X.InterfaceC1079350e5K;
import X.InterfaceC1296730jjw;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ArticleMainFragment extends AbstractC1071290dsK implements C0LNI, InterfaceC1079350e5K, InterfaceC1067450dm8 {
    public ScrollableViewPager d;
    public InterfaceC1296730jjw e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1154));

    @Override // X.AbstractC1071290dsK
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d2f34;
    }

    @Override // X.AbstractC1071290dsK, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/searcharticle/detail/fragment/ArticleMainFragment";
    }

    @Override // X.AbstractC1071290dsK, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ArticleMainFragment";
    }

    @Override // X.InterfaceC1067450dm8
    public final ITrackContext mh() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 parentTrackNode() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 referrerTrackNode() {
        return null;
    }

    @Override // X.AbstractC1071290dsK, X.InterfaceC1071550dsk
    public final List<QUIModule> subModules() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
    public final void w9(C03B7 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C0LNI
    public final InterfaceC1296730jjw getHelper() {
        return this.e;
    }

    @Override // X.AbstractC1071290dsK
    public final QModel uV() {
        return new C2177108Yc(((C1226630hus) this.f.getValue()).c, ((C1226630hus) this.f.getValue()).b);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
    @Override // X.AbstractC1071290dsK, X.InterfaceC1071550dsk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter uN() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2 r3 = new com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2
            r3.<init>()
            X.0Xfa r0 = new X.0Xfa
            r0.<init>()
            r3.add(r0)
            com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleProfileScrollManagerPresenter r0 = new com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleProfileScrollManagerPresenter
            r0.<init>()
            r3.add(r0)
            com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleProfilePageSwitchPresenter r0 = new com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleProfilePageSwitchPresenter
            r0.<init>()
            r3.add(r0)
            com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleHandleBackPressPresenter r0 = new com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleHandleBackPressPresenter
            r0.<init>()
            r3.add(r0)
            kotlin.Lazy r0 = r4.f
            java.lang.Object r0 = r0.getValue()
            X.0hus r0 = (X.C1226630hus) r0
            com.ss.android.ugc.aweme.article.ArticleDetailParams r0 = r0.c
            if (r0 == 0) goto L58
            int r0 = r0.getAnimType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L58
            int r1 = r2.intValue()
            r0 = 1
            if (r1 != r0) goto L4b
            com.ss.android.ugc.aweme.searcharticle.detail.presenter.anim.ArticleScaleAnimPresenter r0 = new com.ss.android.ugc.aweme.searcharticle.detail.presenter.anim.ArticleScaleAnimPresenter
            r0.<init>()
        L47:
            r3.add(r0)
            return r3
        L4b:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L58
            X.0Wtm r0 = new X.0Wtm
            r0.<init>()
            goto L47
        L58:
            X.0Wto r0 = new X.0Wto
            r0.<init>()
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.searcharticle.detail.fragment.ArticleMainFragment.uN():com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter");
    }

    @Override // X.InterfaceC1079350e5K
    public final InterfaceC1067450dm8 hQ0(String str, String str2) {
        String aid;
        Aweme aweme = ((C1226630hus) this.f.getValue()).b;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(str2, aid)) {
            return null;
        }
        return this;
    }

    @Override // X.AbstractC1071290dsK, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C858760Xfj c858760Xfj;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a41);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ScrollableViewPager scrollableViewPager = (ScrollableViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = scrollableViewPager;
        ScrollableViewPager scrollableViewPager2 = null;
        if (scrollableViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            scrollableViewPager = null;
        }
        PagerAdapter adapter = scrollableViewPager.getAdapter();
        if ((adapter instanceof C858760Xfj) && (c858760Xfj = (C858760Xfj) adapter) != null) {
            FragmentActivity activity = getActivity();
            ScrollableViewPager scrollableViewPager3 = this.d;
            if (scrollableViewPager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            } else {
                scrollableViewPager2 = scrollableViewPager3;
            }
            this.e = BusinessComponentServiceUtils.newScrollSwitchHelper(activity, scrollableViewPager2, c858760Xfj);
        }
    }
}
