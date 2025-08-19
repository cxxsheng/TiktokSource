package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C16DV;
import X.C16EO;
import X.C21577819Px;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.profile.FansToolBarStruct;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.following.fans.FansToolsEntry;
import com.ss.android.ugc.aweme.following.fans.RelationFansToolsServiceImpl;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FeedBottomFansToolModule extends FeedBottomBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomFansToolModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final DisplayStatus LJIL() {
        return DisplayStatus.MASTER_STATE;
    }

    public FeedBottomFansToolModule() {
        super((Object) null);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return BottomBarName.FANS_TOOL.getNameValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedBottomBasePresenter() { // from class: X.0kNV
            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final int LJJJJZ() {
                return R.color.__res_0x7f060095;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJJLL() {
                String aid;
                String authorUid;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                String eventType = LJJIZ().getEventType();
                String str = "";
                if (eventType == null) {
                    eventType = "";
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
                    aid = "";
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                if (awemeLJJIJLIJ2 != null && (authorUid = awemeLJJIJLIJ2.getAuthorUid()) != null) {
                    str = authorUid;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", str);
                eventMapBuilderNewBuilder.appendParam("bar_name", "fanstong");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("bottom_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomFansToolPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomFansToolPresenter", "mobClickImpl", "()V", "0");
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJL() {
                FansToolBarStruct fansToolBarStruct;
                String aid;
                String authorUid;
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null && (fansToolBarStruct = awemeLJJIJLIJ.fansToolBar) != null) {
                    RelationFansToolsServiceImpl.LJIILJJIL().LJIIIZ(fansToolBarStruct.getType());
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    String eventType = LJJIZ().getEventType();
                    String str = "";
                    if (eventType == null) {
                        eventType = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                    Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                    if (awemeLJJIJLIJ2 == null || (aid = awemeLJJIJLIJ2.getAid()) == null) {
                        aid = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", aid);
                    Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
                    if (awemeLJJIJLIJ3 != null && (authorUid = awemeLJJIJLIJ3.getAuthorUid()) != null) {
                        str = authorUid;
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", str);
                    eventMapBuilderNewBuilder.appendParam("bar_name", "fanstong");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("bottom_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomFansToolPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomFansToolPresenter", "mobShowRealImpl", "()V", "0");
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void onClick(View view) {
                super.onClick(view);
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null && awemeLJJIJLIJ.fansToolBar != null) {
                    RelationFansToolsServiceImpl.LJIILJJIL().LJI(FansToolsEntry.PROFILE_BOTTOM_BAR, null, null);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJIL(View view, QModel qModel) {
                FansToolBarStruct fansToolBarStruct;
                Intrinsics.checkNotNullParameter(view, "view");
                super.LJJJIL(view, qModel);
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null && (fansToolBarStruct = awemeLJJIJLIJ.fansToolBar) != null) {
                    AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.kj8);
                    asyncQueryLJIIJ.LJIILIIL(R.drawable.__res_0x7f082fd4);
                    asyncQueryLJIIJ.LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.ConstTextInverse));
                    getQuery().LJIIJ(R.id.kk0).LJJIII(fansToolBarStruct.getText());
                    getQuery().LJIIJ(R.id.kk0).LJJIJLIJ(0);
                    getQuery().LJIIJ(R.id.z0k).LJIILIIL(R.drawable.__res_0x7f0813e6);
                }
            }
        };
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJJII;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        C16DV.LIZ.getClass();
        FansToolBarStruct fansToolBarStruct = aweme.fansToolBar;
        if (fansToolBarStruct != null && TextUtils.equals(eventType, "personal_homepage") && C16EO.LJJJJJL(aweme) && StringUtilsKt.isNonNullOrEmpty(fansToolBarStruct.getText()) && RelationFansToolsServiceImpl.LJIILJJIL().LIZLLL(fansToolBarStruct.getType())) {
            return 0;
        }
        return 8;
    }
}
