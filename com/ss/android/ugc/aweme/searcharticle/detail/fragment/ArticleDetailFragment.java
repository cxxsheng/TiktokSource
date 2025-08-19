package com.ss.android.ugc.aweme.searcharticle.detail.fragment;

import X.AbstractC1071290dsK;
import X.C1226630hus;
import X.C2177108Yc;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleDeletePresenter;
import com.ss.android.ugc.aweme.searcharticle.detail.uimodule.ArticleBottomUIModule;
import com.ss.android.ugc.aweme.searcharticle.detail.uimodule.ArticleContentContainerUIModule;
import com.ss.android.ugc.aweme.searcharticle.detail.uimodule.ArticleHeaderUIModule;
import com.ss.android.ugc.aweme.searcharticle.detail.uimodule.ArticleStatusBarUIModule;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ArticleDetailFragment extends AbstractC1071290dsK {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 705));

    @Override // X.AbstractC1071290dsK
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d2f31;
    }

    @Override // X.AbstractC1071290dsK, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/searcharticle/detail/fragment/ArticleDetailFragment";
    }

    @Override // X.AbstractC1071290dsK, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ArticleDetailFragment";
    }

    @Override // X.AbstractC1071290dsK, X.InterfaceC1071550dsk
    public final QIPresenter uN() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new ArticleDeletePresenter());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        C1226630hus c1226630hus = (C1226630hus) this.d.getValue();
        Disposable disposable = c1226630hus.d;
        if (disposable != null) {
            disposable.dispose();
        }
        c1226630hus.d = null;
        super.onDestroy();
    }

    @Override // X.AbstractC1071290dsK
    public final QModel uV() {
        return new C2177108Yc(((C1226630hus) this.d.getValue()).c, ((C1226630hus) this.d.getValue()).b);
    }

    @Override // X.AbstractC1071290dsK, X.InterfaceC1071550dsk
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.mutableListOf(new ArticleStatusBarUIModule(), new ArticleHeaderUIModule(), new ArticleContentContainerUIModule(), new ArticleBottomUIModule());
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("is_recreate", true);
    }
}
