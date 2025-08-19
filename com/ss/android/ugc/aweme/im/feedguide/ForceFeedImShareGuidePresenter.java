package com.ss.android.ugc.aweme.im.feedguide;

import X.C1750190vXK;
import X.C1844250xz2;
import X.C193E;
import X.C1D9K;
import X.C2248961CtX;
import X.C784110Uic;
import X.C786502vU;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.im.feedguide.mob.FeedImShareGuideStatistics;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.experiment.OutsideShareRecomIMExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.LongPressRealShareCompleteEvent;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS169S1100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public class ForceFeedImShareGuidePresenter extends BaseFeedImShareGuidePresenter {
    public static final C1D9K Companion = new Object() { // from class: X.1D9K
    };
    public static final ArrayList<Integer> FREQ_HOURS_LIST = new ArrayList<>();
    public static final ArrayList<Integer> SHOW_COUNT_LIST = new ArrayList<>();
    public List<FastShareTarget> currentContactList;
    public String triggerAid = "";

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public boolean enableRunTask() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public boolean meetPitayaGuideBtnType() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter, X.AbstractC1079860e69, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustUnbind() {
        super.mustUnbind();
        EventBusWrapper.unregister(this);
        IMLog.i("mustUnbind");
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public void onEnterPage() {
        String aid;
        super.onEnterPage();
        Aweme aweme = this.videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (C2248961CtX.LIZ(getShareBtnShowKey(aid))) {
            tryTriggerShowUI("enter_page");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public PTYTaskData getPTYTaskData() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("feed_scene", this.videoItemParams.getEventType());
        if (this.videoItemParams.getAweme().lowActiveRecommendShareScoreRate >= 1.0E-8d) {
            jSONObject.put("share_rate", this.videoItemParams.getAweme().lowActiveRecommendShareScoreRate);
        }
        jSONObject.put("freq_hours", FREQ_HOURS_LIST);
        jSONObject.put("show_count", SHOW_COUNT_LIST);
        return new PTYTaskData(jSONObject);
    }

    public final void showUI() {
        boolean z;
        Aweme aweme;
        View view;
        Aweme aweme2;
        Aweme aweme3;
        List<FastShareTarget> list = this.currentContactList;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        String aid = null;
        if (z) {
            setModuleVisibility(8);
            Object obj = FeedImShareGuideStatistics.LIZ;
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null && (aweme3 = videoItemParams.getAweme()) != null) {
                aid = aweme3.getAid();
            }
            FeedImShareGuideStatistics.LIZ("empty_share", aid, "force_show", null, null, getClass().getSimpleName(), 24);
            return;
        }
        if (!pitayaEnable(this.videoItemParams.getAweme())) {
            Object obj2 = FeedImShareGuideStatistics.LIZ;
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null && (aweme2 = videoItemParams2.getAweme()) != null) {
                aid = aweme2.getAid();
            }
            FeedImShareGuideStatistics.LIZ("freq_not_allowed_by_pitaya", aid, "force_show", null, null, getClass().getSimpleName(), 24);
            return;
        }
        View view2 = getView();
        if (view2 != null) {
            Object parent = view2.getParent();
            if ((parent instanceof View) && (view = (View) parent) != null && view.getVisibility() == 0) {
                setUiState(1);
                IMLog.i("prepareShow  start show");
                List<FastShareTarget> list2 = this.currentContactList;
                Intrinsics.checkNotNull(list2);
                updateShowUI(list2);
                return;
            }
        }
        setUiState(0);
        setModuleVisibility(8);
        IMLog.i("prepareShow but parentView is not visible");
        Object obj3 = FeedImShareGuideStatistics.LIZ;
        VideoItemParams videoItemParams3 = this.videoItemParams;
        if (videoItemParams3 != null && (aweme = videoItemParams3.getAweme()) != null) {
            aid = aweme.getAid();
        }
        FeedImShareGuideStatistics.LIZ("parent_view_gone", aid, "force_show", null, null, getClass().getSimpleName(), 24);
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public void addMobParam(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        super.addMobParam(eventMapBuilder);
        eventMapBuilder.appendParam("show_type", "inapp_share_guide");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onShareCompleteEvent(ShareCompleteEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<? extends IMContact> listArrayListOf = event.contactList;
        if (listArrayListOf == null) {
            listArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(event.contact);
        }
        doShareComplete(event.aid, listArrayListOf);
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter, X.AbstractC1079860e69, X.C818150VwQ
    public void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindSafe ");
        sb.append(this.videoItemParams.getAweme().getDesc());
        IMLog.i(StringBuilderCache.release(sb));
        TimonTransmit.android_view_View_postDelayed(getView(), new Runnable() { // from class: X.1D9G
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.showUI();
            }
        }, 50L);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onForceShowEvent(C1844250xz2 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, this.videoItemParams.getAweme().getAid())) {
            this.triggerAid = event.LIZ;
            tryTriggerShowUI("force_show");
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onShareCompleteEvent(LongPressRealShareCompleteEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<IMContact> contactList = event.getContactList();
        if (contactList == null) {
            contactList = CollectionsKt__CollectionsKt.arrayListOf(event.getContact());
        }
        doShareComplete(event.getAid(), contactList);
    }

    public boolean internalShouldShow(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        if (!OutsideShareRecomIMExperiment.LIZLLL()) {
            return false;
        }
        String eventType = videoItemParams.getEventType();
        Integer numLIZ = getDelegate().LIZ(videoItemParams);
        C784110Uic c784110Uic = BottomActionReverseConfig.LIZ;
        if (BottomActionReverseConfig.LIZIZ(aweme, numLIZ, eventType, getBtnName()) || aweme == null || !canShow() || !AccountProxyService.get().userService().isLogin() || !C786502vU.LIZ.contains(eventType) || C193E.LIZIZ(aweme) || CoCreatorUtils.LJI(aweme) != -1) {
            return false;
        }
        return true;
    }

    public final void tryTriggerShowUI(String source) {
        Aweme aweme;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(source, "source");
        IMLog.i("zyh ttt tryTriggerShowUI");
        VideoItemParams videoItemParams = this.videoItemParams;
        Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
        if (!shouldShow(videoItemParams, source)) {
            return;
        }
        String aid = null;
        if (!pitayaEnable(this.videoItemParams.getAweme())) {
            IMLog.i("tryTriggerShowUI but 端智能不允许， return");
            Object obj = FeedImShareGuideStatistics.LIZ;
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null && (aweme2 = videoItemParams2.getAweme()) != null) {
                aid = aweme2.getAid();
            }
            FeedImShareGuideStatistics.LIZ("freq_not_allowed_by_pitaya", aid, source, null, null, getClass().getSimpleName(), 24);
            return;
        }
        if (getUiState() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareShow already prepare, state=");
            sb.append(getUiState());
            IMLog.i(StringBuilderCache.release(sb));
            Object obj2 = FeedImShareGuideStatistics.LIZ;
            VideoItemParams videoItemParams3 = this.videoItemParams;
            if (videoItemParams3 != null && (aweme = videoItemParams3.getAweme()) != null) {
                aid = aweme.getAid();
            }
            FeedImShareGuideStatistics.LIZ("check_state", aid, source, null, null, getClass().getSimpleName(), 24);
            return;
        }
        queryRelationDataAsync(new ALambdaS169S1100000_44(this, source, 4), new ALambdaS169S1100000_44(this, source, 5));
    }

    private final void doShareComplete(String str, List<? extends IMContact> list) {
        doCommonTaskAfterShareComplete(str, list);
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter, X.AbstractC1079860e69, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        this.triggerAid = "";
        EventBusWrapper.register(this);
        IMLog.i("mustBind");
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public boolean shouldShow(VideoItemParams videoItemParams, String str) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        if (!Intrinsics.areEqual(this.triggerAid, aweme.getAid()) && !C2248961CtX.LIZ(getShareBtnShowKey(aweme.getAid()))) {
            IMLog iMLog = IMLog.LIZ;
            return false;
        }
        String aid = null;
        if (!internalShouldShow(videoItemParams)) {
            Object obj = FeedImShareGuideStatistics.LIZ;
            Aweme aweme2 = videoItemParams.getAweme();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            }
            FeedImShareGuideStatistics.LIZ("internal_not_show", aid, str, null, null, getClass().getSimpleName(), 24);
            return false;
        }
        BaseFeedImShareGuidePresenter.Companion.getClass();
        IMKevaConfig.Companion.getClass();
        if (C1750190vXK.LIZ().getFeedRecommendShareSwitch() == 0) {
            return true;
        }
        Object obj2 = FeedImShareGuideStatistics.LIZ;
        Aweme aweme3 = videoItemParams.getAweme();
        if (aweme3 != null) {
            aid = aweme3.getAid();
        }
        FeedImShareGuideStatistics.LIZ("share_closed", aid, str, null, null, getClass().getSimpleName(), 24);
        return false;
    }
}
