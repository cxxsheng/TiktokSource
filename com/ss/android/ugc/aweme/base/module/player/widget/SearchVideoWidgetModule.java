package com.ss.android.ugc.aweme.base.module.player.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.module.player.controller.PlayBtnModule;
import com.ss.android.ugc.aweme.base.module.player.widget.bottombar.SearchVideoBottomBarModule;
import com.ss.android.ugc.aweme.base.module.player.widget.function.SearchVideoAlignPlayStatusWidgetModule;
import com.ss.android.ugc.aweme.base.module.player.widget.function.SearchVideoMusicTimeModule;
import com.ss.android.ugc.aweme.base.module.player.widget.tag.SearchVideo2TextBtnModule;
import com.ss.android.ugc.aweme.base.module.player.widget.tag.SearchVideoClickGuideModule;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityName;
import com.ss.android.ugc.aweme.base.module.selection.bottom.SelectionBottomAvatarModule;
import com.ss.android.ugc.aweme.base.module.selection.bottom.SelectionBottomPublishTimeModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarStyleAB;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoWidgetModule extends SearchPriorityModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchVideoWidgetModule";
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final SearchPriorityModule.SearchEntry LJJII() {
        return SearchPriorityModule.SearchEntry.VIDEO_WIDGET;
    }

    public SearchVideoWidgetModule() {
        super(R.id.jm, 2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new SearchBasePresenter() { // from class: X.0XjX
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

    @Override // X.C0Y2U
    public final int priority() {
        return SearchPriorityName.DEFAULT.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        if (!SearchBottomBarStyleAB.LIZ()) {
            arrayList.add(new SearchVideoBottomBarModule(R.id.rd2, null));
        }
        arrayList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new SearchBaseUIModule[]{new SearchVideoAlignPlayStatusWidgetModule(), new PlayBtnModule(), new SearchVideoMusicTimeModule(), new SelectionBottomAvatarModule(), new SelectionBottomPublishTimeModule(), new SearchVideo2TextBtnModule(), new SearchVideoClickGuideModule()}));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final int LJJIFFI(QModel qModel) {
        SearchCardParams searchCardParams;
        if ((qModel instanceof SearchCardParams) && (searchCardParams = (SearchCardParams) qModel) != null && searchCardParams.f8617m != null) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d3169);
    }
}
