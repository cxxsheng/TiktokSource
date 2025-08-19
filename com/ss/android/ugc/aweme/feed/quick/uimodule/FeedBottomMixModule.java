package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C1699130uCy;
import X.C21577819Px;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMixPresenter;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.grass.ILegouInterestCollectionService;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarShowSwitchAB;
import com.ss.ugc.aweme.FeedComponentHideCtrl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class FeedBottomMixModule extends FeedBottomBaseModule {
    public final String d;
    public final FeedBottomMixPresenter e;

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final void LJJIJIIJI() {
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final DisplayStatus LJIL() {
        return DisplayStatus.MASTER_AND_GUEST_STATE;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return BottomBarName.COMPILATION_DETAIL.getNameValue();
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJJ;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(this.e);
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public boolean handleVisibility(int i) {
        User curUser;
        Aweme awemeLJJIJLIJ;
        if (Intrinsics.areEqual("personal_homepage", this.d) && (curUser = AccountProxyService.userService().getCurUser()) != null && curUser.getMixCreatePermission() > 0) {
            FeedBottomMixPresenter feedBottomMixPresenter = this.e;
            if (feedBottomMixPresenter.isViewInitialized()) {
                Aweme awemeLJJIJLIJ2 = feedBottomMixPresenter.LJJIJLIJ();
                if (((awemeLJJIJLIJ2 != null && awemeLJJIJLIJ2.getMixInfo() != null) || ((awemeLJJIJLIJ = feedBottomMixPresenter.LJJIJLIJ()) != null && awemeLJJIJLIJ.seriesInfo != null)) && i == 0) {
                    feedBottomMixPresenter.getView().setVisibility(0);
                    return true;
                }
                feedBottomMixPresenter.getView().setVisibility(8);
                return true;
            }
            return true;
        }
        return super.handleVisibility(i);
    }

    public FeedBottomMixModule(int i, String str) {
        super(i);
        this.d = str;
        this.e = new FeedBottomMixPresenter();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        MixStruct mixInfo;
        Integer num;
        User curUser;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        QUIModuleBusinessScene businessScene = LJIJ();
        Intrinsics.checkNotNullParameter(businessScene, "businessScene");
        if (businessScene == QUIModuleBusinessScene.FEED && Intrinsics.areEqual("homepage_hot", eventType)) {
            if (C1699130uCy.LJIIJJI(aweme)) {
                FeedComponentHideCtrl feedComponentHideCtrl = aweme.feedComponentHideCtrl;
                if (feedComponentHideCtrl != null && feedComponentHideCtrl.hidePlaylist) {
                    return 8;
                }
            } else {
                FeedComponentHideCtrl feedComponentHideCtrl2 = aweme.feedComponentHideCtrl;
                if (feedComponentHideCtrl2 != null && feedComponentHideCtrl2.hideMix) {
                    return 8;
                }
            }
        }
        ILegouInterestCollectionService.Companion.getClass();
        ILegouInterestCollectionService iLegouInterestCollectionService = (ILegouInterestCollectionService) ServiceManager.get().getService(ILegouInterestCollectionService.class);
        if (iLegouInterestCollectionService != null && iLegouInterestCollectionService.inCollectionDetailPage(eventType)) {
            return 8;
        }
        if (Intrinsics.areEqual("personal_homepage", eventType) && (curUser = AccountProxyService.userService().getCurUser()) != null && curUser.getMixCreatePermission() > 0 && aweme.getMixInfo() != null) {
            return 0;
        }
        if ((!SearchBottomBarShowSwitchAB.LIZ() || !Intrinsics.areEqual("general_search", eventType) || params.isInFlowFeed || !C1699130uCy.LJIIIIZZ(aweme) || !C1699130uCy.LJIIIZ(aweme.getMixInfo()) || (mixInfo = aweme.getMixInfo()) == null || (num = mixInfo.disableDisplayInner) == null || num.intValue() != 1) && C1699130uCy.LJJIFFI(aweme, eventType)) {
            return 0;
        }
        return 8;
    }
}
