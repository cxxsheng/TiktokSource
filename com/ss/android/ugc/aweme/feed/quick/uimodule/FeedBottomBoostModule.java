package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C1014170cOC;
import X.C19270310Kk;
import X.C21577819Px;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.ugc.aweme.BoostInfoStruct;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedBottomBoostModule extends FeedBottomBaseModule {
    public final C1014170cOC d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomBoostModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final DisplayStatus LJIL() {
        return DisplayStatus.MASTER_STATE;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return BottomBarName.BOOST.getNameValue();
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJJIFFI;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0cOC] */
    public FeedBottomBoostModule() {
        super((Object) null);
        this.d = new FeedBottomBasePresenter() { // from class: X.0cOC
            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final int LJJJJZ() {
                return R.color.__res_0x7f060095;
            }

            public final String LJJLIIIJLJLI() {
                BoostInfoStruct boostInfoStruct;
                Integer numValueOf;
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null && (boostInfoStruct = awemeLJJIJLIJ.boostInfo) != null && (numValueOf = Integer.valueOf(boostInfoStruct.status)) != null && numValueOf.intValue() == 1) {
                    return "current";
                }
                return "finished";
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJJLL() {
                String aid;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", LJJIZ().getEventType());
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                String authorUid = null;
                if (awemeLJJIJLIJ != null) {
                    aid = awemeLJJIJLIJ.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                if (awemeLJJIJLIJ2 != null) {
                    authorUid = awemeLJJIJLIJ2.getAuthorUid();
                }
                eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                eventMapBuilderNewBuilder.appendParam("bar_type", LJJLIIIJLJLI());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_boost_bar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBoostPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBoostPresenter", "mobClickImpl", "()V", "0");
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJL() {
                String aid;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", LJJIZ().getEventType());
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                String authorUid = null;
                if (awemeLJJIJLIJ != null) {
                    aid = awemeLJJIJLIJ.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                if (awemeLJJIJLIJ2 != null) {
                    authorUid = awemeLJJIJLIJ2.getAuthorUid();
                }
                eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                eventMapBuilderNewBuilder.appendParam("bar_type", LJJLIIIJLJLI());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_boost_bar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBoostPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBoostPresenter", "mobShowRealImpl", "()V", "0");
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void onClick(View view) {
                BoostInfoStruct boostInfoStruct;
                String str;
                super.onClick(view);
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null && (boostInfoStruct = awemeLJJIJLIJ.boostInfo) != null && (str = boostInfoStruct.schema) != null) {
                    SmartRouter.buildRoute(getQContext().context(), str).open();
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJIL(View view, QModel qModel) {
                BoostInfoStruct boostInfoStruct;
                Intrinsics.checkNotNullParameter(view, "view");
                super.LJJJIL(view, qModel);
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null && (boostInfoStruct = awemeLJJIJLIJ.boostInfo) != null) {
                    getQuery().LJIL(R.id.kj8, new ALambdaS907S0100000_23(boostInfoStruct, 391));
                    if (!TextUtils.isEmpty(boostInfoStruct.result)) {
                        getQuery().LJIIJ(R.id.z0q).LJJIJLIJ(0);
                        getQuery().LJIIJ(R.id.z0q).LJJIII(boostInfoStruct.result);
                    } else {
                        CrashlyticsWrapper.log(4, "boost_info", "boost info result empty");
                    }
                    getQuery().LJIIJ(R.id.z0k).LJIILIIL(R.drawable.__res_0x7f0813e6);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        BoostInfoStruct boostInfoStruct = aweme.boostInfo;
        if (C19270310Kk.LIZIZ.LJIILL().LIZJ(aweme, "quality_feedback_bar_close", eventType) || !params.LJJJJIZL() || boostInfoStruct == null) {
            return 8;
        }
        return 0;
    }
}
