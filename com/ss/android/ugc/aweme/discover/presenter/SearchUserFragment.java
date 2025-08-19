package com.ss.android.ugc.aweme.discover.presenter;

import X.AbstractC897200Z1n;
import X.C0YIW;
import X.C0Z27;
import X.C0Z54;
import X.C0Z5A;
import X.C0Z5F;
import X.C0Z5H;
import X.C0Z5J;
import X.C0Z5O;
import X.C0ZC7;
import X.C0ZDW;
import X.C1165780gKj;
import X.C1193130h2q;
import X.C19471010zp;
import X.C1972707hK;
import X.C3255017y;
import X.C769102sg;
import X.C819590Vyk;
import X.C882420Ycn;
import X.C885570Yhs;
import X.C891400YrH;
import X.C893280YuJ;
import X.C894520YwJ;
import X.C928630aAE;
import X.InterfaceC19319110bK;
import X.InterfaceC19359610hr;
import X.InterfaceC890390Ype;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmPage;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.absettings.SearchTemplateConfig;
import com.ss.android.ugc.aweme.discover.absettings.SearchTemplatePreloadConfigExperiment;
import com.ss.android.ugc.aweme.discover.mob.SearchResultStatistics;
import com.ss.android.ugc.aweme.discover.model.SearchApiResult;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.GuideSearchData;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.dynamic.business.config.TabDynamicDocumentFactory;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.mob.SearchFeedbackShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

@BtmPage("a1128.b3541")
/* loaded from: classes15.dex */
public final class SearchUserFragment extends C0ZC7<SearchUser> implements InterfaceC19359610hr, C0Z5O {
    public InterfaceC19319110bK T1;
    public boolean V1 = true;

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.C0Z53
    public final String cx() {
        return "search_user";
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/presenter/SearchUserFragment";
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchUserFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void nW() {
    }

    @Override // X.InterfaceC1176160gbT
    public final String o2() {
        return "user";
    }

    @Override // X.C0ZC7
    public final boolean uW() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void dW() {
        super.dW();
        xQ(null);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final boolean mW() {
        return AccountProxyService.userService().isLogin();
    }

    public final C0Z5A zW() {
        C0Z54<?> c0z54VW = vW();
        if (c0z54VW instanceof C0Z5A) {
            return (C0Z5A) c0z54VW;
        }
        return null;
    }

    public SearchUserFragment() {
        BtmSDK.INSTANCE.registerPageClass(SearchUserFragment.class, "a1128.b3541", true);
        this.f = C1165780gKj.LIZLLL;
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        InterfaceC19319110bK interfaceC19319110bK;
        C1193130h2q.a.getClass();
        C1193130h2q.LJIIJ();
        super.onDestroy();
        if (C3255017y.LIZ && (interfaceC19319110bK = this.T1) != null) {
            interfaceC19319110bK.unBindView();
        }
    }

    public final LogPbBean yW() {
        T t2;
        C0Z5A c0z5aZW = zW();
        if (c0z5aZW == null || (t2 = c0z5aZW.mModel) == 0 || t2.getData() == null) {
            return null;
        }
        return ((SearchApiResult) c0z5aZW.mModel.getData()).getLogPb();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final int GV() {
        int i = 0;
        for (Object obj : VV()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Integer num = ((TabFeedModel) obj).feedType;
            if (num != null && num.intValue() == 3) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void initPresenter() {
        T t2;
        T t3;
        C0Z5A c0z5a = new C0Z5A();
        FragmentActivity activity = getActivity();
        if (activity != null && (t3 = c0z5a.mModel) != 0) {
            ((AbstractC897200Z1n) t3).LJJJJZ(activity);
        }
        if (C0Z27.LIZIZ && (t2 = c0z5a.mModel) != 0) {
            C0Z5H c0z5h = (C0Z5H) t2;
            c0z5h.b = this;
            xQ(c0z5h.a);
        }
        c0z5a.LJJ(this);
        c0z5a.b = this;
        c0z5a.LJJLIIIJ(this);
        this.L1 = c0z5a;
        InterfaceC19319110bK interfaceC19319110bKLIZJ = C19471010zp.LIZIZ.LIZJ();
        this.T1 = interfaceC19319110bKLIZJ;
        Intrinsics.checkNotNull(interfaceC19319110bKLIZJ);
        interfaceC19319110bKLIZJ.LJIIIZ(this);
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        InterfaceC19319110bK interfaceC19319110bK;
        InterfaceC890390Ype userSearchService;
        super.onDestroyView();
        if (C769102sg.LIZ && (userSearchService = LiveOuterService.LLLLLLIL().getLive().getUserSearchService()) != null) {
            userSearchService.clear();
        }
        if (!C3255017y.LIZ && (interfaceC19319110bK = this.T1) != null) {
            interfaceC19319110bK.unBindView();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void ZV() {
        String imprId;
        String imprId2;
        String imprId3;
        super.ZV();
        xQ(null);
        LogPbBean logPbBeanYW = yW();
        SearchFeedbackShowMobEvent searchFeedbackShowMobEvent = new SearchFeedbackShowMobEvent();
        String str = "";
        if (logPbBeanYW == null || (imprId = logPbBeanYW.getImprId()) == null) {
            imprId = "";
        }
        searchFeedbackShowMobEvent.LJJLIIIJ(imprId);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (logPbBeanYW == null || (imprId2 = logPbBeanYW.getImprId()) == null) {
            imprId2 = "";
        }
        searchFeedbackShowMobEvent.LJJLIIIJL(c882420Ycn.LJFF(imprId2));
        searchFeedbackShowMobEvent.LJJZ(zV());
        if (logPbBeanYW != null && (imprId3 = logPbBeanYW.getImprId()) != null) {
            str = imprId3;
        }
        searchFeedbackShowMobEvent.LJJLL(str);
        searchFeedbackShowMobEvent.LJJIJIIJI("search_result");
        searchFeedbackShowMobEvent.LJJI("search_content_type", "aweme_user_page");
        searchFeedbackShowMobEvent.LJJI("feedback_rank", GeckoXAdapter.INVALID_BUCKET_ID);
        searchFeedbackShowMobEvent.post();
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0G80] */
    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void eW() {
        String str;
        String str2;
        ?? model;
        C0Z5A c0z5aZW = zW();
        if (c0z5aZW != null && (model = c0z5aZW.getModel()) != 0 && model.isLoading()) {
            return;
        }
        C0Z5F c0z5f = new C0Z5F(4);
        FilterOption filterOptionVV = vV();
        C0Z5J c0z5j = c0z5f.LIZ;
        c0z5j.LJIIJJI = filterOptionVV;
        c0z5j.LJIIJ = this.f9484m;
        C0ZDW c0zdwUV = UV();
        String str3 = null;
        if (c0zdwUV != null) {
            str = c0zdwUV.d;
        } else {
            str = null;
        }
        c0z5f.LIZ().LJI = str;
        Intrinsics.checkNotNull(c0z5f, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
        C0ZDW c0zdwUV2 = UV();
        if (c0zdwUV2 != null) {
            str2 = c0zdwUV2.e;
        } else {
            str2 = null;
        }
        c0z5f.LIZ().LJII = str2;
        Intrinsics.checkNotNull(c0z5f, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
        C0ZDW c0zdwUV3 = UV();
        if (c0zdwUV3 != null) {
            str3 = c0zdwUV3.f;
        }
        c0z5f.LIZ().LJFF = str3;
        Intrinsics.checkNotNull(c0z5f, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
        C0Z5J c0z5j2 = c0z5f.LIZ;
        C0Z5A c0z5aZW2 = zW();
        if (c0z5aZW2 != null) {
            c0z5aZW2.LJJLIIIJJI(c0z5j2);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0YRG] */
    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void initAdapter() {
        T t2;
        Context context;
        SearchResultParam searchResultParam = this.c;
        ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenterAV = AV();
        ?? r2 = new C0YIW() { // from class: X.0YRG
            @Override // X.C0YIW
            public final void LIZLLL(User user) throws JSONException {
                String str;
                String str2 = "search_history";
                Intrinsics.checkNotNullParameter(user, "user");
                JSONObject jSONObject = new JSONObject();
                try {
                    if (!Intrinsics.areEqual(this.LIZ.g, "search_history")) {
                        str2 = "search_recommend";
                    }
                    jSONObject.put("enter_from", str2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.pre.sea130", "ofol", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                String str3 = "follow";
                if (user.getFollowStatus() != 0) {
                    MobClick mobClickObtain = MobClick.obtain();
                    mobClickObtain.setEventName("follow_cancel");
                    mobClickObtain.setLabelName("discovery");
                    mobClickObtain.setValue(user.getUid());
                    mobClickObtain.setJsonObject(jSONObject);
                    MobClickHelper.onEvent(mobClickObtain);
                } else {
                    try {
                        jSONObject.put("follow_from", "search_result");
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.pre.sea130", "ofol", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    MobClick mobClickObtain2 = MobClick.obtain();
                    mobClickObtain2.setEventName("follow");
                    mobClickObtain2.setLabelName("discovery");
                    mobClickObtain2.setValue(user.getUid());
                    mobClickObtain2.setJsonObject(jSONObject);
                    MobClickHelper.onEvent(mobClickObtain2);
                }
                if (user.getFollowStatus() != 0) {
                    str3 = "follow_cancel";
                }
                FollowUserEvent followUserEvent = new FollowUserEvent(str3);
                followUserEvent.LIZJ = "search_result";
                followUserEvent.LJJLI = "follow_button";
                String uid = user.getUid();
                followUserEvent.LJJJLL = uid;
                followUserEvent.LLFII = uid;
                followUserEvent.LJJJJZI = "search_result";
                followUserEvent.LJJJLIIL = "follow_button";
                followUserEvent.LJJJLZIJ = user.getRequestId();
                followUserEvent.post();
                SearchResultStatistics searchResultStatistics = SearchResultStatistics.INSTANCE;
                if (user.getFollowStatus() == 0) {
                    str = "search_follow";
                } else {
                    str = "search_follow_cancel";
                }
                String uid2 = user.getUid();
                if (uid2 == null) {
                    uid2 = "";
                }
                searchResultStatistics.sendFollowEvent(new C1191630h0Q(str, uid2, "search_user", "", true, 96));
            }

            @Override // X.C0YIW
            public final void LIZIZ(int i, User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                View view = this.LIZ.getView();
                String strZV = this.LIZ.zV();
                String requestId = user.getRequestId();
                String uid = user.getUid();
                String strLIZIZ = C0YSV.LIZIZ(this.LIZ.zV());
                C1176270gbe.LIZ(i, uid, view);
                EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
                enterPersonalDetailEvent.LJJJJJ();
                String strLIZ = C0YSV.LIZ(0);
                enterPersonalDetailEvent.LIZJ = strLIZ;
                enterPersonalDetailEvent.LLIIJI = strLIZ;
                enterPersonalDetailEvent.LJJLIIIJILLIZJL = requestId;
                enterPersonalDetailEvent.LJJJJJL();
                enterPersonalDetailEvent.LJJJJL(String.valueOf(i));
                enterPersonalDetailEvent.LJJLI = uid;
                enterPersonalDetailEvent.LJLL = "";
                enterPersonalDetailEvent.appendExtraParams(C0YR2.LJ(null, "enter_personal_detail", C0YSV.LIZ(0), null));
                C0YSV.LIZLLL(i, strZV, requestId, enterPersonalDetailEvent, 0, strLIZIZ);
                C0YSV.LJIILIIL(0, requestId, uid);
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ.getActivity(), "//user/profile");
                smartRouteBuildRoute.withParam("uid", user.getUid());
                smartRouteBuildRoute.withParam("sec_user_id", user.getSecUid());
                smartRouteBuildRoute.withParam("enter_from", "search_result");
                smartRouteBuildRoute.withParam("profile_enterprise_type", user.getCommerceUserLevel());
                smartRouteBuildRoute.withParam("extra_previous_page_position", "main_head");
                smartRouteBuildRoute.open();
            }
        };
        RecyclerView mRecyclerView = getMRecyclerView();
        DynamicDocument dynamicDocumentLIZ = null;
        if (C894520YwJ.LJ("user") && (context = getContext()) != null) {
            dynamicDocumentLIZ = TabDynamicDocumentFactory.LIZ.LIZ(new C893280YuJ(null, "user", null, this, context, new C885570Yhs(getMRecyclerView()), false, false, null, 1989));
        }
        C891400YrH c891400YrH = new C891400YrH(searchResultParam, iSearchKeywordContract$IKeywordPresenterAV, r2, this, mRecyclerView, dynamicDocumentLIZ);
        c891400YrH.N = new ALambdaS852S0100000_21(this, 508);
        this.T = c891400YrH;
        if (C0Z27.LIZ) {
            C0Z54<?> c0z54VW = vW();
            if ((c0z54VW instanceof C0Z5A) && c0z54VW != null && (t2 = c0z54VW.mModel) != 0) {
                C0Z5H c0z5h = (C0Z5H) t2;
                c0z5h.b = this;
                xQ(c0z5h.a);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void YV(boolean z) {
        super.YV(z);
        if (!z) {
            OV().setShowFooter(false);
        }
    }

    @Subscribe
    public final void onFollowStatus(FollowStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (isViewValid()) {
            OV();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void XV(boolean z) {
        IV();
        if (!z) {
            BaseAdapter<SearchUser> baseAdapterOV = OV();
            if (baseAdapterOV != null) {
                baseAdapterOV.setShowFooter(false);
                return;
            }
            return;
        }
        BaseAdapter<SearchUser> baseAdapterOV2 = OV();
        if (baseAdapterOV2 == null) {
            return;
        }
        baseAdapterOV2.resetLoadMoreState();
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        List<SearchTemplateConfig> userSearch = SearchTemplatePreloadConfigExperiment.LIZ().getUserSearch();
        if (userSearch != null) {
            SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
            SearchDynamicTools.LJIILLIIL(userSearch);
        }
    }

    @Override // X.InterfaceC19359610hr
    public final void onFollowFail(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!isViewValid()) {
            return;
        }
        C819590Vyk.LJFF(getContext(), e, R.string.__res_0x7f11316d);
    }

    @Override // X.InterfaceC19359610hr
    public final void onFollowSuccess(FollowStatus followStatus) {
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        if (isViewValid() && isViewValid()) {
            OV();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.C0Z56
    public final boolean u(GuideSearchData guideSearchData) {
        if (!isViewValid()) {
            return false;
        }
        TV().Zk1(zV(), "user");
        return false;
    }

    @Override // X.C0Z5O
    public final void xQ(String str) {
        if (OV() instanceof C0Z5O) {
            Object objOV = OV();
            Intrinsics.checkNotNull(objOV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.adapter.IRiskWarning");
            ((C0Z5O) objOV).xQ(str);
        }
    }

    @Subscribe
    public final void onProfileFollowEvent(C928630aAE event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Object obj = event.LIZIZ;
        if (!(obj instanceof User)) {
            return;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
        FollowStatus followStatus = new FollowStatus();
        followStatus.setUserId(((User) obj).getUid());
        followStatus.setFollowStatus(event.LIZ);
        if (isViewValid()) {
            OV();
        }
    }

    @Override // X.C0ZC7
    public final void wW(int i) {
        String str;
        String str2;
        String str3;
        C0Z5F c0z5f = new C0Z5F(1);
        FilterOption filterOptionVV = vV();
        C0Z5J c0z5j = c0z5f.LIZ;
        c0z5j.LJIIJJI = filterOptionVV;
        c0z5j.LJIIJ = this.f9484m;
        C0ZDW c0zdwUV = UV();
        String str4 = null;
        if (c0zdwUV != null) {
            str = c0zdwUV.d;
        } else {
            str = null;
        }
        c0z5f.LIZ().LJI = str;
        Intrinsics.checkNotNull(c0z5f, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
        C0ZDW c0zdwUV2 = UV();
        if (c0zdwUV2 != null) {
            str2 = c0zdwUV2.f;
        } else {
            str2 = null;
        }
        c0z5f.LIZ().LJFF = str2;
        Intrinsics.checkNotNull(c0z5f, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
        C0ZDW c0zdwUV3 = UV();
        if (c0zdwUV3 != null) {
            str3 = c0zdwUV3.e;
        } else {
            str3 = null;
        }
        c0z5f.LIZ().LJII = str3;
        Intrinsics.checkNotNull(c0z5f, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
        if (Intrinsics.areEqual("switch_tab", this.h)) {
            c0z5f.LIZ().LIZLLL = PV();
            Intrinsics.checkNotNull(c0z5f, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
            c0z5f.LIZ().LJIIIIZZ = RV();
            Intrinsics.checkNotNull(c0z5f, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
        }
        C0ZDW c0zdwUV4 = UV();
        if (c0zdwUV4 != null) {
            str4 = c0zdwUV4.g;
        }
        c0z5f.LIZ().LJ = str4;
        Intrinsics.checkNotNull(c0z5f, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.presenter.SearchCommonPassRequestParam.Builder");
        C0Z5J c0z5j2 = c0z5f.LIZ;
        C0Z5A c0z5aZW = zW();
        if (c0z5aZW != null) {
            c0z5aZW.LJJLIIIJJI(c0z5j2);
        }
        Context context = getContext();
        if (context != null) {
            C1193130h2q.a.LIZLLL(this.f, context, this.V1);
        }
        this.V1 = false;
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void kW(int i, FilterOption filterOption) {
        super.kW(i, filterOption);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.C0XH9
    public final void onLoadMoreResult(List<? extends SearchUser> list, boolean z) {
        C0Z54<?> presenter = vW();
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        super.onLoadMoreResult(list, z);
    }
}
