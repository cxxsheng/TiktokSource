package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.presenter;

import X.C861140XjZ;
import X.InterfaceC866780Xsf;
import X.ViewOnAttachStateChangeListenerC866770Xse;
import Y.ACListenerS42S0100000_4;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class StaggerVideoRootPresenter extends SearchCardBasePresenter {
    public StaggerVideoRootPresenter(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        ViewOnAttachStateChangeListenerC866770Xse viewOnAttachStateChangeListenerC866770Xse = new ViewOnAttachStateChangeListenerC866770Xse(rootView, new InterfaceC866780Xsf() { // from class: X.0Xt3
            @Override // X.InterfaceC866780Xsf
            public final Aweme getAweme() {
                SearchCardStaggerModel searchCardStaggerModel = this.LIZ.i;
                if (searchCardStaggerModel != null) {
                    return searchCardStaggerModel.f8617m;
                }
                return null;
            }

            @Override // X.InterfaceC866780Xsf
            public final void setAweme(Aweme aweme) {
                QLiveData<Aweme> qLiveData;
                Aweme aweme2;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                SearchCardStaggerModel searchCardStaggerModel = this.LIZ.i;
                if (searchCardStaggerModel != null) {
                    aweme.setSearchFeedType(Aweme.SEARCH_SOURCE_MIX);
                    C877420YNl.LIZ(aweme).setSearchResultId(aweme.getAid());
                    searchCardStaggerModel.LJI(aweme);
                }
                C861150Xja c861150Xja = (C861150Xja) this.LIZ.e.getValue();
                if (c861150Xja != null && (qLiveData = c861150Xja.b) != null) {
                    SearchCardStaggerModel searchCardStaggerModel2 = this.LIZ.i;
                    if (searchCardStaggerModel2 != null) {
                        aweme2 = searchCardStaggerModel2.f8617m;
                    } else {
                        aweme2 = null;
                    }
                    qLiveData.postValue(aweme2);
                }
            }
        });
        viewOnAttachStateChangeListenerC866770Xse.a.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC866770Xse);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
    public final void Y(SearchCardStaggerModel model) {
        String str;
        Intrinsics.checkNotNullParameter(model, "model");
        b0();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.c47);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS42S0100000_4(this, 234));
        }
        ItemMobParam itemMobParamLIZJ = model.LIZJ();
        if (itemMobParamLIZJ != null) {
            if (getQContext().vmOfManager(C861140XjZ.class) != null && (str = (String) ((HashMap) C861140XjZ.Yk1(model, model.f8617m, itemMobParamLIZJ)).get("search_params")) != null) {
                itemMobParamLIZJ.LJIILIIL = str;
            }
            itemMobParamLIZJ.LJIJJLI(AFLambdaS377S0000000_19.get$arr$(305));
            itemMobParamLIZJ.LJIIZILJ = model.p;
        }
    }
}
