package com.ss.android.ugc.aweme.feed.plato.business.music.card;

import X.C1349370l6q;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.cocreate.FeedCocreateStatusTitleModule;
import com.ss.android.ugc.aweme.feed.cocreate.FeedCocreatorsGroupModule;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerModule;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedDescRootModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedTagRootModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedTitleModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionGroupModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.quick.uimodule.FeedAnchorRootModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MusicCardLeftModule extends FeedBasicModeModule {
    public final View a;
    public final BaseFeedPageParams b;
    public final FeedRootModuleConfig c;
    public final QGroupPresenter2 d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MusicCardLeftModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        FeedParam feedParamLJ = this.b.LJ();
        Intrinsics.checkNotNullExpressionValue(feedParamLJ, "getParam(...)");
        int iLIZ = this.b.LIZ();
        String strLIZIZ = this.b.LIZIZ();
        FeedRootModuleConfig feedRootModuleConfig = this.c;
        List<QUIModule> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new FeedTagRootModule(this.b.LIZIZ(), R.id._4jn_res_0x7f0ac62e), new FeedTitleModule(R.id.mb8), new MusicCardTagModule(), new FeedCocreatorsGroupModule(), new FeedCocreateStatusTitleModule(R.id.d1t), new FeedDescRootModule(this.c, R.id._4lb_res_0x7f0ac672), new FeedBottomActionGroupModule(feedParamLJ, iLIZ, strLIZIZ, feedRootModuleConfig.LJIILLIIL, feedRootModuleConfig.LIZJ, R.id.b37, true));
        FeedAnchorRootModule feedAnchorRootModuleLIZJ = C1349370l6q.LIZLLL().LIZJ(R.id.ikv);
        if (feedAnchorRootModuleLIZJ != null) {
            listMutableListOf.add(feedAnchorRootModuleLIZJ);
        }
        return listMutableListOf;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel == null) {
            return super.visibility(qModel);
        }
        if ((qModel instanceof VideoItemParams) && ((VideoItemParams) qModel).LJJJLZIJ()) {
            return 8;
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    public MusicCardLeftModule(View root, BaseFeedPageParams baseFeedPageParams, FeedRootModuleConfig feedRootModuleConfig) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(feedRootModuleConfig, "feedRootModuleConfig");
        this.a = root;
        this.b = baseFeedPageParams;
        this.c = feedRootModuleConfig;
        new FeedPlayerModule();
        this.d = new QGroupPresenter2();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.ius);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }
}
