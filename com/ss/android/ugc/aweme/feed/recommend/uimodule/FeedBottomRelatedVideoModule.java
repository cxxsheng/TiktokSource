package com.ss.android.ugc.aweme.feed.recommend.uimodule;

import X.C1699130uCy;
import X.C21577819Px;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.bottombar.provider.relatedvideo.RelatedLBottomBar2CommonExperiment;
import com.ss.android.ugc.aweme.feed.bottombar.provider.relatedvideo.RelatedMBottomBar2CommonExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.ClickDescLayerMaskRelatedCommendExp;
import com.ss.android.ugc.aweme.feed.quick.uimodule.DisplayStatus;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule;
import com.ss.android.ugc.aweme.feed.recommend.presenter.FeedBottomRelatedVideoPresenter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.ugc.aweme.RelatedVideoStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class FeedBottomRelatedVideoModule extends FeedBottomBaseModule {
    public final FeedBottomRelatedVideoPresenter d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomRelatedVideoModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final DisplayStatus LJIL() {
        return DisplayStatus.MASTER_AND_GUEST_STATE;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return BottomBarName.RELATED_VIDEO.getNameValue();
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJJIJL;
    }

    public FeedBottomRelatedVideoModule() {
        super((Object) null);
        this.d = new FeedBottomRelatedVideoPresenter();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        Integer numValueOf;
        RelatedVideoStruct relatedVideoStruct;
        RelatedVideoStruct relatedVideoStruct2;
        RelatedVideoStruct relatedVideoStruct3;
        RelatedVideoStruct relatedVideoStruct4;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type = ");
        RelatedVideoStruct relatedVideoStruct5 = aweme.relatedVideo;
        if (relatedVideoStruct5 != null) {
            numValueOf = Integer.valueOf(relatedVideoStruct5.type);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",eventType = ");
        sb.append(eventType);
        sb.append(",authorUid = ");
        sb.append(aweme.getAuthorUid());
        CrashlyticsWrapper.log("RelatedVideoModule", StringBuilderCache.release(sb));
        if (((Boolean) ClickDescLayerMaskRelatedCommendExp.LIZJ.getValue()).booleanValue()) {
            return 8;
        }
        if (((Boolean) RelatedMBottomBar2CommonExperiment.LIZ.getValue()).booleanValue() && (relatedVideoStruct4 = aweme.relatedVideo) != null && relatedVideoStruct4.type == 0) {
            return 8;
        }
        if (((Boolean) RelatedLBottomBar2CommonExperiment.LIZ.getValue()).booleanValue() && (relatedVideoStruct3 = aweme.relatedVideo) != null && relatedVideoStruct3.type == 1) {
            return 8;
        }
        if ((Intrinsics.areEqual(eventType, "homepage_mediumvideo") && ((relatedVideoStruct2 = aweme.relatedVideo) == null || relatedVideoStruct2.type != 1)) || (relatedVideoStruct = aweme.relatedVideo) == null || ((relatedVideoStruct.type != 1 && relatedVideoStruct.type != 0) || C1699130uCy.LJIILIIL(aweme) || C1699130uCy.LJI(aweme) || Intrinsics.areEqual(aweme.getAuthorUid(), AccountProxyService.userService().getCurUserId()))) {
            return 8;
        }
        return 0;
    }
}
