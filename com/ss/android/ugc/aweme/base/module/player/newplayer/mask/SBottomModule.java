package com.ss.android.ugc.aweme.base.module.player.newplayer.mask;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.module.player.controller.PlayBtnModule;
import com.ss.android.ugc.aweme.base.module.player.newplayer.module.SBottomBarModule;
import com.ss.android.ugc.aweme.base.module.player.newplayer.module.SBottomDescModule;
import com.ss.android.ugc.aweme.base.module.player.widget.function.SearchVideoMusicTimeModule;
import com.ss.android.ugc.aweme.base.module.selection.bottom.SelectionBottomAvatarModule;
import com.ss.android.ugc.aweme.base.module.selection.bottom.SelectionBottomPublishTimeModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SBottomModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SBottomModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new SearchBasePresenter() { // from class: X.0XjW
            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Y(SearchCardParams model) {
                Intrinsics.checkNotNullParameter(model, "model");
                if (model.f8615J != null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4cs_res_0x7f0ac519);
                    int i = C864710XpK.LJFF;
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    }
                }
            }
        };
    }

    public SBottomModule() {
        super(null, R.id.xd4, null, null, 13);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SBottomBarModule());
        arrayList.add(new SMaskBottomLeftModule());
        arrayList.add(new PlayBtnModule());
        arrayList.add(new SearchVideoMusicTimeModule());
        arrayList.add(new SelectionBottomAvatarModule());
        arrayList.add(new SelectionBottomPublishTimeModule());
        arrayList.add(new SBottomDescModule());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        SearchCardParams searchCardParams;
        if ((qModel instanceof SearchCardParams) && (searchCardParams = (SearchCardParams) qModel) != null && searchCardParams.f8617m != null) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d3586);
    }
}
