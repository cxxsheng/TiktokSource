package com.ss.android.ugc.aweme.base;

import X.C2295391EmE;
import X.C861140XjZ;
import X.InterfaceC862060Xl3;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoLayoutUIPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoRootPresenter extends SearchBasePresenter {
    public final QUIModule i;

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    public SearchVideoRootPresenter(QUIModule module) {
        Intrinsics.checkNotNullParameter(module, "module");
        this.i = module;
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        String str;
        Intrinsics.checkNotNullParameter(model, "model");
        Aweme aweme = model.f8617m;
        if (aweme != null) {
            int[] iArrLIZ = SearchVideoLayoutUIPresenter.Companion.LIZ(QPresenterKt.getContext(this), aweme, null, Boolean.valueOf(model.k));
            model.i = Integer.valueOf(iArrLIZ[0]);
            model.j = Integer.valueOf(iArrLIZ[1]);
        }
        ItemMobParam itemMobParamLIZJ = model.LIZJ();
        if (itemMobParamLIZJ != null) {
            if (getQContext().vmOfManager(C861140XjZ.class) != null && (str = (String) ((HashMap) C861140XjZ.Yk1(model, model.f8617m, itemMobParamLIZJ)).get("search_params")) != null) {
                itemMobParamLIZJ.LJIILIIL = str;
            }
            itemMobParamLIZJ.LJIJJLI(AFLambdaS377S0000000_19.get$arr$(282));
            itemMobParamLIZJ.LJIIZILJ = model.p;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        List<QUIModule> subModules;
        C2295391EmE helper;
        this.h = (SearchCardParams) qModel;
        if (qModel != null && (subModules = this.i.getSubModules()) != null) {
            for (Object obj : subModules) {
                if ((obj instanceof InterfaceC862060Xl3) && (helper = ((InterfaceC862060Xl3) obj).getHelper()) != null) {
                    helper.LIZIZ = qModel;
                }
            }
        }
    }
}
