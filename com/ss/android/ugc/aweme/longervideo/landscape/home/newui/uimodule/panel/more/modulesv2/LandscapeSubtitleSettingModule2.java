package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2;

import X.C23645098e;
import X.C23671099e;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationExp;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.view.MorePanelCommonItemView;
import com.ss.ugc.aweme.ClaInfo;
import com.ss.ugc.aweme.SubtitleItem;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeSubtitleSettingModule2 extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeSubtitleSettingModule2";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new C23645098e(fragment);
        }
        return null;
    }

    public LandscapeSubtitleSettingModule2(int i) {
        super(-1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        ClaInfo claInfo;
        List<SubtitleItem> list;
        if (!SubtitleAndTranslationExp.LIZ("landscape_mode") || !AccountProxyService.userService().isLogin() || !(qModel instanceof LandscapeFeedItem) || (landscapeFeedItem = (LandscapeFeedItem) qModel) == null || (aweme = landscapeFeedItem.getAweme()) == null || (claInfo = aweme.claInfo) == null || (list = claInfo.list) == null || !(!list.isEmpty())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = MorePanelCommonItemView.n;
        MorePanelCommonItemView morePanelCommonItemViewLIZ = C23671099e.LIZ(context);
        MorePanelCommonItemView.E1(morePanelCommonItemViewLIZ, R.drawable.__res_0x7f082f2f);
        morePanelCommonItemViewLIZ.I1("视频字幕");
        morePanelCommonItemViewLIZ.setSortedPriority(128);
        return morePanelCommonItemViewLIZ;
    }
}
