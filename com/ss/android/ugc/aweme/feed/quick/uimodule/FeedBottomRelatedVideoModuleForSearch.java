package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C1IUN;
import X.C21577819Px;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.feedliveshare.api.service.FlsUIService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedBottomRelatedVideoModuleForSearch extends FeedBottomBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomRelatedVideoModuleForSearch";
    }

    public FeedBottomRelatedVideoModuleForSearch() {
        super(-1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedBottomBasePresenter() { // from class: X.0uDH
            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final boolean LJJJJLL() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final int LJJJJZ() {
                return R.color.__res_0x7f060095;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final boolean LJJLI() {
                return true;
            }

            static {
                new Object() { // from class: X.0UH1
                };
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJLIIIJJI() {
                LJJLIIIJJIZ(20.0f, 20.0f);
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJJLL() {
                String aid;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", LJJIZ().getEventType());
                eventMapBuilderNewBuilder.appendParam("is_fullscreen", 1);
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null) {
                    aid = awemeLJJIJLIJ.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("search_result_id", aid);
                eventMapBuilderNewBuilder.appendParam(new HashMap<>(C0YR2.LIZLLL(LJJIJLIJ(), "search_related_video_bar_click", this.h)));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_related_video_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomRelatedVideoPresenterForSearch", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomRelatedVideoPresenterForSearch", "mobClickImpl", "()V", "0");
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJL() {
                String aid;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", LJJIZ().getEventType());
                eventMapBuilderNewBuilder.appendParam("is_fullscreen", 1);
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null) {
                    aid = awemeLJJIJLIJ.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("search_result_id", aid);
                eventMapBuilderNewBuilder.appendParam(new HashMap<>(C0YR2.LIZLLL(LJJIJLIJ(), "search_related_video_bar_show", this.h)));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_related_video_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomRelatedVideoPresenterForSearch", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomRelatedVideoPresenterForSearch", "mobShowRealImpl", "()V", "0");
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void onClick(View view) {
                String str;
                String str2;
                super.onClick(view);
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ == null) {
                    return;
                }
                MixStruct mixInfo = awemeLJJIJLIJ.getMixInfo();
                if (mixInfo != null) {
                    str = mixInfo.mixId;
                } else {
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                FlsUIService flsUIServiceLIZ = C14BS.LIZIZ.LIZ();
                Fragment fragment = LJJIZ().fragment;
                C19273410Lp c19273410Lp = new C19273410Lp();
                c19273410Lp.LIZ = awemeLJJIJLIJ.getMixInfo();
                if (flsUIServiceLIZ.LJ(fragment, c19273410Lp)) {
                    return;
                }
                int i = LJJIZ().getAweme().photosCurPos;
                FragmentActivity fragmentActivityActivity = getQContext().activity();
                Intrinsics.checkNotNull(fragmentActivityActivity, "null cannot be cast to non-null type android.app.Activity");
                MixVideoParam mixVideoParam = new MixVideoParam();
                MixStruct mixInfo2 = awemeLJJIJLIJ.getMixInfo();
                if (mixInfo2 != null) {
                    str2 = mixInfo2.mixId;
                } else {
                    str2 = null;
                }
                mixVideoParam.setMixId(str2);
                mixVideoParam.setMixInfo(awemeLJJIJLIJ.getMixInfo());
                mixVideoParam.setAid(awemeLJJIJLIJ.getAid());
                mixVideoParam.setPreviousPage(LJJIZ().getEventType());
                mixVideoParam.enterMethod = UGCMonitor.TYPE_VIDEO;
                mixVideoParam.setFeedMixBar(true);
                mixVideoParam.setPhotoPosition(i);
                C1699130uCy.LJJIIJ(fragmentActivityActivity, mixVideoParam, awemeLJJIJLIJ, null, 24);
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJIL(View view, QModel qModel) {
                Aweme awemeLJJIJLIJ;
                MixStruct mixInfo;
                String string;
                MixStruct mixInfo2;
                Intrinsics.checkNotNullParameter(view, "view");
                if (LJJIJLIJ() == null) {
                    return;
                }
                super.LJJJIL(view, qModel);
                getQuery().LJIIJ(R.id.z0q).LJJIJLIJ(0);
                if (C1IUN.LIZJ.d(LJJIZ().getEventType()) && (awemeLJJIJLIJ = LJJIJLIJ()) != null && (mixInfo = awemeLJJIJLIJ.getMixInfo()) != null && mixInfo.mixType == 5) {
                    getQuery().LJIL(R.id.kj8, AFLambdaS356S0000000_4.get$arr$(313));
                    getQuery().LJIIJ(R.id.z0k).LJIILIIL(R.drawable.__res_0x7f0813e6);
                    getQuery().LJIIJ(R.id.kk0).LJJII(R.string.__res_0x7f111bf5);
                    getQuery().LJIIJ(R.id.dl_).LJJIJLIJ(0);
                    AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.z0q);
                    Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                    if (awemeLJJIJLIJ2 == null || (mixInfo2 = awemeLJJIJLIJ2.getMixInfo()) == null || (string = mixInfo2.mixName) == null) {
                        string = ResUtilKt.getString(R.string.__res_0x7f111bf4);
                    }
                    asyncQueryLJIIJ.LJJIII(string);
                }
            }
        };
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJIJJLI;
    }

    public FeedBottomRelatedVideoModuleForSearch(Object obj) {
        super(-1);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        MixStruct mixInfo;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        if (C1IUN.LIZJ.d(params.getEventType()) && (mixInfo = aweme.getMixInfo()) != null && mixInfo.mixType == 5) {
            return 0;
        }
        return 8;
    }
}
