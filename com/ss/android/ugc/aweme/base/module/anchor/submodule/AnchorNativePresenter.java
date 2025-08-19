package com.ss.android.ugc.aweme.base.module.anchor.submodule;

import X.C860570Xie;
import X.C860710Xis;
import X.C868440XvL;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.component.AbstractFeedTagLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class AnchorNativePresenter extends SearchBasePresenter {
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(21));
    public AbstractFeedTagLayout j;

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() {
        AbstractFeedTagLayout abstractFeedTagLayout = this.j;
        if (abstractFeedTagLayout != null) {
            abstractFeedTagLayout.LJIIIIZZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void a0() {
        AbstractFeedTagLayout abstractFeedTagLayout = this.j;
        if (abstractFeedTagLayout != null) {
            abstractFeedTagLayout.LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        ViewGroup viewGroup;
        C868440XvL c868440XvLLIZ;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(model, "model");
        Aweme aweme = model.f8617m;
        if (aweme == null) {
            return;
        }
        if (this.j == null) {
            this.j = ((C860710Xis) this.i.getValue()).LIZ(getQContext().getUiManager().rootView(), aweme);
        }
        if (this.j != null && (c868440XvLLIZ = C860570Xie.LIZ(getQContext().getUiManager())) != null && (qLiveData = c868440XvLLIZ.a) != null) {
            qLiveData.postValue(Boolean.TRUE);
        }
        AbstractFeedTagLayout abstractFeedTagLayout = this.j;
        if (abstractFeedTagLayout != null) {
            ItemMobParam itemMobParamLIZJ = model.LIZJ();
            View view = getView();
            if (view instanceof ViewGroup) {
                viewGroup = (ViewGroup) view;
            } else {
                viewGroup = null;
            }
            abstractFeedTagLayout.LIZ(aweme, itemMobParamLIZJ, viewGroup);
        }
    }
}
