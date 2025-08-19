package com.ss.android.ugc.aweme.feed.quick.uimodule.poi;

import X.C16DV;
import X.C21577819Px;
import Y.ACListenerS37S0200000_24;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.AwemeEnterpriseInfo;
import com.ss.android.ugc.aweme.commerce.AwemeEnterpriseTagInfo;
import com.ss.android.ugc.aweme.commerce.AwemeEnterpriseToastInfo;
import com.ss.android.ugc.aweme.commercialize.model.LinkData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedBottomEnterpriseRecommendModule extends FeedBottomBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomEnterpriseRecommendModule";
    }

    public FeedBottomEnterpriseRecommendModule() {
        super((Object) null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedBottomBasePresenter() { // from class: X.0e5M
            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final int LJJJJZ() {
                return R.color.__res_0x7f060095;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJJLL() {
            }

            static {
                new Object() { // from class: X.0e5N
                };
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJL() {
                Integer numValueOf;
                String groupIdForMob;
                Integer numValueOf2;
                String eventType;
                User author;
                String text;
                AwemeEnterpriseInfo enterpriseInfo;
                AwemeEnterpriseToastInfo toastInfo;
                AwemeEnterpriseInfo enterpriseInfo2;
                AwemeEnterpriseToastInfo toastInfo2;
                FeedParam feedParamLJJ;
                LinkData linkAdData;
                AwemeEnterpriseInfo enterpriseInfo3;
                AwemeEnterpriseToastInfo toastInfo3;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("page_name", "video_play_page");
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                String jumpUrl = null;
                if (awemeLJJIJLIJ != null && (enterpriseInfo3 = awemeLJJIJLIJ.getEnterpriseInfo()) != null && (toastInfo3 = enterpriseInfo3.getToastInfo()) != null) {
                    numValueOf = Integer.valueOf(toastInfo3.getType());
                } else {
                    numValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("toast_type", numValueOf);
                eventMapBuilderNewBuilder.appendParam("label_source", "video_play");
                eventMapBuilderNewBuilder.appendParam("source_page", "video_output");
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                if (awemeLJJIJLIJ2 != null) {
                    groupIdForMob = awemeLJJIJLIJ2.getGroupIdForMob();
                } else {
                    groupIdForMob = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", groupIdForMob);
                Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
                if (awemeLJJIJLIJ3 != null && (linkAdData = awemeLJJIJLIJ3.getLinkAdData()) != null) {
                    numValueOf2 = Integer.valueOf(linkAdData.saiyanLinkType);
                } else {
                    numValueOf2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("saiyan_link_type", numValueOf2);
                VideoItemParams videoItemParamsLJJIZ = LJJIZ();
                if (videoItemParamsLJJIZ != null && (feedParamLJJ = videoItemParamsLJJIZ.LJJ()) != null) {
                    eventType = feedParamLJJ.getEventType();
                } else {
                    eventType = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                eventMapBuilderNewBuilder.appendParam("extra_ad_type", C1084570eDk.LIZ(LJJIJLIJ()));
                IEnterpriseService iEnterpriseServiceLJJJJLL = EnterpriseServiceImpl.LJJJJLL();
                Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
                if (awemeLJJIJLIJ4 != null) {
                    author = awemeLJJIJLIJ4.getAuthor();
                } else {
                    author = null;
                }
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) iEnterpriseServiceLJJJJLL.LJJIJ(author));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("video_play_label_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomEnterpriseRecommendPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomEnterpriseRecommendPresenter", "mobShowRealImpl", "()V", "0");
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
                if (awemeLJJIJLIJ5 != null && (enterpriseInfo2 = awemeLJJIJLIJ5.getEnterpriseInfo()) != null && (toastInfo2 = enterpriseInfo2.getToastInfo()) != null) {
                    text = toastInfo2.getText();
                } else {
                    text = null;
                }
                eventMapBuilderNewBuilder2.appendParam("text", text);
                Aweme awemeLJJIJLIJ6 = LJJIJLIJ();
                if (awemeLJJIJLIJ6 != null && (enterpriseInfo = awemeLJJIJLIJ6.getEnterpriseInfo()) != null && (toastInfo = enterpriseInfo.getToastInfo()) != null) {
                    jumpUrl = toastInfo.getJumpUrl();
                }
                eventMapBuilderNewBuilder2.appendParam("url", jumpUrl);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("ads_enterprise_video_bar_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomEnterpriseRecommendPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomEnterpriseRecommendPresenter", "mobShowRealImpl", "()V", "0");
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJIL(View view, QModel qModel) {
                AwemeEnterpriseInfo enterpriseInfo;
                AwemeEnterpriseToastInfo toastInfo;
                String text;
                AwemeEnterpriseInfo enterpriseInfo2;
                List<AwemeEnterpriseTagInfo> tagInfos;
                AwemeEnterpriseTagInfo awemeEnterpriseTagInfo;
                Intrinsics.checkNotNullParameter(view, "view");
                super.LJJJIL(view, qModel);
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null && (enterpriseInfo = awemeLJJIJLIJ.getEnterpriseInfo()) != null && (toastInfo = enterpriseInfo.getToastInfo()) != null) {
                    Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                    if (awemeLJJIJLIJ2 != null && (enterpriseInfo2 = awemeLJJIJLIJ2.getEnterpriseInfo()) != null && (tagInfos = enterpriseInfo2.getTagInfos()) != null && (awemeEnterpriseTagInfo = (AwemeEnterpriseTagInfo) CollectionsKt___CollectionsKt.firstOrNull((List) tagInfos)) != null) {
                        text = awemeEnterpriseTagInfo.getText();
                    } else {
                        text = null;
                    }
                    if (toastInfo.getNeedTagInfo() && StringUtilKt.isNotNullOrEmpty(text)) {
                        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.kj3);
                        asyncQueryLJIIJ.LJJIJLIJ(0);
                        asyncQueryLJIIJ.LJJIIZI(11.0f);
                        asyncQueryLJIIJ.LJJIII(text);
                        asyncQueryLJIIJ.LJJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getQContext().context().getResources(), R.color.__res_0x7f060097));
                        asyncQueryLJIIJ.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getQContext().context().getResources(), R.color.__res_0x7f06009d));
                        asyncQueryLJIIJ.LJIJJ(new Rect((int) UIUtils.dip2Px(getQContext().context(), 4.0f), (int) UIUtils.dip2Px(getQContext().context(), 1.0f), (int) UIUtils.dip2Px(getQContext().context(), 4.0f), (int) UIUtils.dip2Px(getQContext().context(), 1.0f)));
                    } else {
                        getQuery().LJIIJ(R.id.kj3).LJJIJLIJ(8);
                    }
                    AsyncQuery asyncQueryLJIIJ2 = getQuery().LJIIJ(R.id.kk0);
                    String text2 = toastInfo.getText();
                    if (text2 == null) {
                        text2 = "";
                    }
                    asyncQueryLJIIJ2.LJJIII(text2);
                    getQuery().LJIIJ(R.id.z0k).LJIILIIL(R.drawable.__res_0x7f0813e6);
                    getQuery().LJIIJ(R.id.kj8).LJJIJLIJ(8);
                    getQuery().LJFF(new ACListenerS37S0200000_24(toastInfo, this, 37));
                }
            }
        };
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        String from;
        AwemeEnterpriseInfo enterpriseInfo;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        C16DV.LIZ.getClass();
        FeedParam feedParamLJJ = params.LJJ();
        Boolean boolValueOf = null;
        if (feedParamLJJ != null) {
            from = feedParamLJJ.getFrom();
        } else {
            from = null;
        }
        boolean zEquals = TextUtils.equals("from_profile_self", from);
        FeedParam feedParamLJJ2 = params.LJJ();
        if (feedParamLJJ2 != null) {
            boolValueOf = Boolean.valueOf(feedParamLJJ2.isFromPostList());
        }
        if (zEquals && Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && EnterpriseServiceImpl.LJJJJLL().LJIJJLI() && (enterpriseInfo = aweme.getEnterpriseInfo()) != null && enterpriseInfo.getToastInfo() != null) {
            return 0;
        }
        return 8;
    }
}
