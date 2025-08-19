package com.ss.android.ugc.aweme.im.feedguide;

import X.C1084110eD0;
import X.C1655810t56;
import X.C1754050vdY;
import X.C1849400y7L;
import X.C1D94;
import X.C21643019gH;
import X.C2248961CtX;
import X.C3262018f;
import Y.AObserverS102S0101000_48;
import Y.AObserverS272S0100000_44;
import Y.AObserverS274S0100000_48;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.cache.CacheBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.feedguide.mob.FeedImShareGuideStatistics;
import com.ss.android.ugc.aweme.im.feedguide.mob.MobTriggerMode;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFeedShareGuideBarExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.ImDebugShareBtnSetting;
import com.ss.android.ugc.aweme.im.service.experiment.ImShareBtnNotShowBugSetting;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.LongPressRealShareCompleteEvent;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class FeedImShareGuidePresenter extends BaseFeedImShareGuidePresenter {
    public static final C1D94 Companion = new C1D94();
    public static final ArrayList<Double> FREQ_HOURS_LIST = CollectionsKt__CollectionsKt.arrayListOf(Double.valueOf(IMFeedShareGuideBarExperiment.LIZIZ().LJ()));
    public static final ArrayList<Integer> SHOW_COUNT_LIST = CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(IMFeedShareGuideBarExperiment.LIZIZ().LJII()));
    public static final ConcurrentMap<String, Boolean> canModuleShowMap;
    public static WeakReference<FeedImShareGuidePresenter> currentP;
    public boolean isExit;
    public boolean mIsSelected;
    public MobTriggerMode mobTriggerType = MobTriggerMode.NONE;
    public FeedImShareGuideObserver observer;
    public boolean sharePanelShowed;

    public final FeedImShareGuideObserver getObserver() {
        return this.observer;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public void doSpecialTaskAfterShareComplete() {
        mobValidateClear("finish_share_operation");
    }

    public void makeUiStateWaiting() {
        setUiState(0);
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter, X.C818150VwQ
    public void unBindSafe() {
        super.unBindSafe();
        EventBusWrapper.unregister(this);
    }

    private final void resetExitRecord() {
        C1754050vdY.LJ().LIZ.storeInt("key_feed_share_guide_bar_show_count", 0);
    }

    public void doShowModule() {
        VideoItemParams videoItemParams = this.videoItemParams;
        Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
        tryShowModule(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public boolean enableRunTask() {
        C1D94 c1d94 = Companion;
        Aweme aweme = this.videoItemParams.getAweme();
        c1d94.getClass();
        return C1D94.LIZLLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public void reset() {
        super.reset();
        this.sharePanelShowed = false;
        this.mobTriggerType = MobTriggerMode.NONE;
        this.isExit = false;
    }

    public final boolean checkBtnStatues() {
        if (!this.sharePanelShowed && hasBind()) {
            VideoItemParams videoItemParams = this.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
            if (shouldShow(videoItemParams)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean isParentShow() {
        View view;
        View view2 = getView();
        if (view2 != null) {
            Object parent = view2.getParent();
            if ((parent instanceof View) && (view = (View) parent) != null && view.getVisibility() == 0) {
                return true;
            }
        }
        return false;
    }

    public boolean isPitayaAllowShow() {
        if (!pitayaEnable(this.videoItemParams.getAweme())) {
            Companion.getClass();
            C21643019gH.LIZ(IMLog.LIZ, "FeedImShareGuidePresent prepareShow() but 端智能不允许展示， return");
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public boolean meetPitayaGuideBtnType() {
        Aweme aweme = this.videoItemParams.getAweme();
        if ((aweme != null && aweme.getGuideBtnType() == 7) || ImDebugShareBtnSetting.LJ(7)) {
            return true;
        }
        return false;
    }

    public void tryToQueryData() {
        queryRelationDataAsync(new ALambdaS932S0100000_48(this, 176), new ALambdaS928S0100000_44(this, 142));
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public void showWithAnimation() {
        String aid;
        Aweme aweme;
        super.showWithAnimation();
        C1D94 c1d94 = Companion;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        ConcurrentMap[] concurrentMapArr = {canModuleShowMap};
        c1d94.getClass();
        C1D94.LIZ(aid, true, concurrentMapArr);
    }

    static {
        CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
        cacheBuilderNewBuilder.maximumSize(C3262018f.LIZ);
        ConcurrentMap<String, Boolean> concurrentMapAsMap = cacheBuilderNewBuilder.build().asMap();
        Intrinsics.checkNotNullExpressionValue(concurrentMapAsMap, "asMap(...)");
        canModuleShowMap = concurrentMapAsMap;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public void onLeavePage() {
        String aid;
        super.onLeavePage();
        Aweme aweme = this.videoItemParams.getAweme();
        if (aweme != null && (aid = aweme.getAid()) != null) {
            IMLog iMLog = IMLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FeedImShareGuidePresent canModuleShowMap remove aid ");
            sb.append(aid);
            C21643019gH.LIZ(iMLog, StringBuilderCache.release(sb));
            if (C3262018f.LIZ <= 0) {
                canModuleShowMap.remove(aid);
            }
            Object obj = FeedImShareGuideStatistics.LIZ;
            try {
                Result.m1866constructorimpl(FeedImShareGuideStatistics.LIZJ.remove(aid));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.fee40.mob.fee205", "olea1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        FeedImShareGuideObserver feedImShareGuideObserver = this.observer;
        if (feedImShareGuideObserver != null) {
            feedImShareGuideObserver.LJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public void onShowed() {
        super.onShowed();
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        c1754050vdYLJ.LIZ.storeInt("key_feed_share_guide_bar_show_count", C1754050vdY.LJ().LJIILIIL() + 1);
        IMLog iMLog = IMLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("increase show count");
        sb.append(C1754050vdY.LJ().LJIILIIL());
        C21643019gH.LIZ(iMLog, StringBuilderCache.release(sb));
        C1D94 c1d94 = Companion;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("底部弹窗显示第");
        sb2.append(C1754050vdY.LJ().LJIILIIL());
        sb2.append((char) 27425);
        StringBuilderCache.release(sb2);
        this.videoItemParams.getClass();
        c1d94.getClass();
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public PTYTaskData getPTYTaskData() throws JSONException {
        int guideBtnType;
        String str;
        Double dValueOf;
        Aweme aweme = this.videoItemParams.getAweme();
        try {
            JSONObject jSONObject = new JSONObject();
            String eventType = this.videoItemParams.getEventType();
            if (eventType == null) {
                eventType = "";
            }
            jSONObject.put("feed_scene", eventType);
            Aweme aweme2 = this.videoItemParams.getAweme();
            if (aweme2 != null && aweme2.lowActiveRecommendShareScoreRate >= 1.0E-8d) {
                Aweme aweme3 = this.videoItemParams.getAweme();
                if (aweme3 != null) {
                    dValueOf = Double.valueOf(aweme3.lowActiveRecommendShareScoreRate);
                } else {
                    dValueOf = null;
                }
                jSONObject.put("share_rate", dValueOf);
            }
            jSONObject.put("freq_hours", FREQ_HOURS_LIST);
            jSONObject.put("show_count", SHOW_COUNT_LIST);
            if (aweme != null) {
                guideBtnType = aweme.getGuideBtnType();
            } else {
                guideBtnType = 0;
            }
            jSONObject.put("guide_btn_type", guideBtnType);
            C1849400y7L c1849400y7L = FeedImShareGuidePresenterV2.Companion;
            VideoItemParams videoItemParams = this.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
            c1849400y7L.getClass();
            jSONObject.put("share_btn_recall_type", C1849400y7L.LIZ(videoItemParams));
            if (aweme != null) {
                str = aweme.shareRecExtra;
            } else {
                str = null;
            }
            jSONObject.put("share_rec_extra", str);
            return new PTYTaskData(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.fee40.fee350", "gptytad", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public void onEnterPage() {
        View view;
        String aid;
        super.onEnterPage();
        Object parent = getView().getParent();
        String aid2 = null;
        if (parent instanceof View) {
            view = (View) parent;
        } else {
            view = null;
        }
        if (view == null || view.getVisibility() != 0) {
            C21643019gH.LIZJ(IMLog.LIZ, "FeedImShareGuidePresent parent do not show, so will not show");
            Aweme aweme = this.videoItemParams.getAweme();
            if (aweme != null && (aid = aweme.getAid()) != null) {
                C1D94 c1d94 = Companion;
                ConcurrentMap[] concurrentMapArr = {canModuleShowMap};
                c1d94.getClass();
                C1D94.LIZ(aid, false, concurrentMapArr);
            }
        }
        IMLog iMLog = IMLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedImShareGuidePresent canModuleShowMap is ");
        sb.append(canModuleShowMap);
        C21643019gH.LIZIZ(iMLog, StringBuilderCache.release(sb));
        this.sharePanelShowed = false;
        currentP = new WeakReference<>(this);
        Aweme aweme2 = this.videoItemParams.getAweme();
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        if (C2248961CtX.LIZ(getShareBtnShowKey(aid2))) {
            prepareShow("enter_page", MobTriggerMode.ENTERPAGE);
        }
        FeedImShareGuideObserver feedImShareGuideObserver = this.observer;
        if (feedImShareGuideObserver != null) {
            feedImShareGuideObserver.LIZIZ();
        }
    }

    private final void setMob(MobTriggerMode mobTriggerMode) {
        this.mobTriggerType = mobTriggerMode;
    }

    public final void setObserver(FeedImShareGuideObserver feedImShareGuideObserver) {
        this.observer = feedImShareGuideObserver;
    }

    public final void setSharePanelShowed(boolean z) {
        this.sharePanelShowed = z;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter, X.AbstractC1079860e69, X.C818150VwQ
    public void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public void hideWithAnimation(boolean z) {
        if (getUiState() == 2) {
            super.hideWithAnimation(z);
        }
        tryResetExitRecord(z);
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public void addMobParam(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        super.addMobParam(eventMapBuilder);
        eventMapBuilder.appendParam("show_type", "quick_share");
        String value = this.mobTriggerType.getValue();
        if (value != null) {
            eventMapBuilder.appendParam("trigger_mode", value);
        }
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

    public void storeFeedShareGuideBarFreqTime(long j) {
        C21643019gH.LIZ(IMLog.LIZ, "FeedImShareGuidePresent storeFeedShareGuideBarFreqTime");
        C1754050vdY.LJ().LIZ.storeLong("key_feed_share_guide_bar_freq_time", j);
    }

    public final void updateUIAndStoreFreqTime(List<FastShareTarget> users) {
        Intrinsics.checkNotNullParameter(users, "users");
        updateShowUI(users);
        Companion.getClass();
        long jLIZIZ = C1D94.LIZIZ();
        storeFeedShareGuideBarFreqTime(jLIZIZ);
        C1754050vdY.LJ().LIZ.storeLong("key_feed_share_guide_bar_last_show_time", jLIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter, X.C818150VwQ
    public void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        feedItemFragmentVM.m5.observe(fragment, new AObserverS272S0100000_44(this, 27));
        feedItemFragmentVM.n6.observe(fragment, new AObserverS272S0100000_44(this, 28));
        if (needObserveToPrepareShow()) {
            observeToPrepareShow(fragment, feedItemFragmentVM);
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSharePanelShowEvent(C1084110eD0 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog iMLog = IMLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedImShareGuidePresentonSharePanelShowEvent() called with: event = ");
        sb.append(event);
        C21643019gH.LIZ(iMLog, StringBuilderCache.release(sb));
        hideWithAnimation(true);
        this.sharePanelShowed = true;
        mobValidateClear("display_share_panel");
    }

    public void tryResetExitRecord(boolean z) {
        if (z && CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 3}).contains(Integer.valueOf(getUiState()))) {
            resetExitRecord();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public boolean shouldShowAfterPriority(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        C1D94 c1d94 = Companion;
        Aweme aweme = videoItemParams.getAweme();
        String eventType = videoItemParams.getEventType();
        c1d94.getClass();
        String aid = null;
        if (!C1D94.LJI(this, aweme, eventType)) {
            Aweme aweme2 = videoItemParams.getAweme();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            }
            C1D94.LIZ(aid, false, canModuleShowMap);
            return false;
        }
        Aweme aweme3 = videoItemParams.getAweme();
        if ((aweme3 != null && aweme3.getGuideBtnType() == 7) || ImDebugShareBtnSetting.LJ(7)) {
            if (!ImDebugShareBtnSetting.LIZLLL(7)) {
                return true;
            }
            Aweme aweme4 = videoItemParams.getAweme();
            if (aweme4 != null) {
                aid = aweme4.getAid();
            }
            C1D94.LIZ(aid, false, canModuleShowMap);
            C21643019gH.LIZ(IMLog.LIZ, "FeedImShareGuidePresent force other btn show, so not show");
            return false;
        }
        Aweme aweme5 = videoItemParams.getAweme();
        if (aweme5 != null) {
            aid = aweme5.getAid();
        }
        C1D94.LIZ(aid, false, canModuleShowMap);
        IMLog iMLog = IMLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedImShareGuidePresent aweme type is not 7 , is ");
        sb.append(videoItemParams.getAweme().getGuideBtnType());
        String text = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(iMLog, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        return false;
    }

    public final void tryToBindAndShowData(List<FastShareTarget> users) {
        String aid;
        Aweme aweme;
        Aweme aweme2;
        String aid2;
        Aweme aweme3;
        Aweme aweme4;
        Intrinsics.checkNotNullParameter(users, "users");
        String aid3 = null;
        if (!checkBtnStatues()) {
            makeUiStateWaiting();
            C1D94 c1d94 = Companion;
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null && (aweme4 = videoItemParams.getAweme()) != null) {
                aid2 = aweme4.getAid();
            } else {
                aid2 = null;
            }
            FeedImShareGuidePresenterV2.Companion.getClass();
            ConcurrentMap[] concurrentMapArr = {canModuleShowMap, FeedImShareGuidePresenterV2.canModuleShowMapV2};
            c1d94.getClass();
            C1D94.LIZ(aid2, false, concurrentMapArr);
            Object obj = FeedImShareGuideStatistics.LIZ;
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null && (aweme3 = videoItemParams2.getAweme()) != null) {
                aid3 = aweme3.getAid();
            }
            FeedImShareGuideStatistics.LIZ("check_state", aid3, this.mobTriggerType.getValue(), null, null, getClass().getSimpleName(), 24);
            return;
        }
        if (!users.isEmpty()) {
            if (!((Boolean) ImShareBtnNotShowBugSetting.LIZ.getValue()).booleanValue()) {
                updateUIAndStoreFreqTime(users);
                VideoItemParams videoItemParams3 = this.videoItemParams;
                Intrinsics.checkNotNullExpressionValue(videoItemParams3, "videoItemParams");
                tryShowModule(videoItemParams3);
                return;
            }
            updateShowUI(users);
            VideoItemParams videoItemParams4 = this.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams4, "videoItemParams");
            tryShowModule(videoItemParams4);
            Companion.getClass();
            long jLIZIZ = C1D94.LIZIZ();
            storeFeedShareGuideBarFreqTime(jLIZIZ);
            C1754050vdY.LJ().LIZ.storeLong("key_feed_share_guide_bar_last_show_time", jLIZIZ);
            return;
        }
        C1D94 c1d942 = Companion;
        VideoItemParams videoItemParams5 = this.videoItemParams;
        if (videoItemParams5 != null && (aweme2 = videoItemParams5.getAweme()) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        FeedImShareGuidePresenterV2.Companion.getClass();
        ConcurrentMap[] concurrentMapArr2 = {canModuleShowMap, FeedImShareGuidePresenterV2.canModuleShowMapV2};
        c1d942.getClass();
        C1D94.LIZ(aid, false, concurrentMapArr2);
        makeUiStateWaiting();
        Object obj2 = FeedImShareGuideStatistics.LIZ;
        VideoItemParams videoItemParams6 = this.videoItemParams;
        if (videoItemParams6 != null && (aweme = videoItemParams6.getAweme()) != null) {
            aid3 = aweme.getAid();
        }
        FeedImShareGuideStatistics.LIZ("empty_share", aid3, this.mobTriggerType.getValue(), null, null, getClass().getSimpleName(), 24);
    }

    private final void doShareComplete(String str, List<? extends IMContact> list) {
        doCommonTaskAfterShareComplete(str, list);
        this.sharePanelShowed = true;
    }

    private final void observeNotPersist(Fragment fragment, FeedItemFragmentVM feedItemFragmentVM) {
        observeDiggPrepareShow(fragment, feedItemFragmentVM);
        observePlayCompletePrepareShow(fragment, feedItemFragmentVM);
        observePlayXSecondPrepareShow(16, fragment, feedItemFragmentVM);
    }

    private final void observePlayCompletePrepareShowInFeed(Fragment fragment, FeedItemFragmentVM feedItemFragmentVM) {
        feedItemFragmentVM.O4.observe(fragment, new AObserverS274S0100000_48(this, 15));
        feedItemFragmentVM.P3.observe(fragment, new AObserverS274S0100000_48(this, 16));
    }

    private final void observePlayCompletePrepareShowInStory(Fragment fragment, FeedItemFragmentVM feedItemFragmentVM) {
        ((C1655810t56) getQContext().vmOfFragment(C1655810t56.class, fragment)).b.observe(fragment, new AObserverS274S0100000_48(this, 17));
    }

    public void observeDiggPrepareShow(Fragment fragment, FeedItemFragmentVM feedItemViewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(feedItemViewModel, "feedItemViewModel");
        feedItemViewModel.A4.observe(fragment, new AObserverS274S0100000_48(this, 14));
    }

    public void observePlayCompletePrepareShow(Fragment fragment, FeedItemFragmentVM feedItemViewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(feedItemViewModel, "feedItemViewModel");
        observePlayCompletePrepareShowInFeed(fragment, feedItemViewModel);
        observePlayCompletePrepareShowInStory(fragment, feedItemViewModel);
    }

    public final void observePersist(Fragment fragment, FeedItemFragmentVM feedItemViewModel) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(feedItemViewModel, "feedItemViewModel");
        QLiveData<String> qLiveData2 = feedItemViewModel.k;
        if (qLiveData2 != null) {
            qLiveData2.observe(fragment, new AObserverS272S0100000_44(this, 23));
        }
        QLiveData<Boolean> qLiveData3 = feedItemViewModel.b;
        if (qLiveData3 != null) {
            qLiveData3.observe(fragment, new AObserverS272S0100000_44(this, 24));
        }
        QLiveData<Boolean> qLiveData4 = feedItemViewModel.s;
        if (qLiveData4 != null) {
            qLiveData4.observe(fragment, new AObserverS272S0100000_44(this, 25));
        }
        C1655810t56 c1655810t56 = (C1655810t56) getQContext().vmOfFragment(C1655810t56.class, fragment);
        if (c1655810t56 != null && (qLiveData = c1655810t56.f3556m) != null) {
            qLiveData.observe(fragment, new AObserverS272S0100000_44(this, 26));
        }
    }

    public void observeToPrepareShow(Fragment fragment, FeedItemFragmentVM feedItemViewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(feedItemViewModel, "feedItemViewModel");
        VideoItemParams videoItemParams = this.videoItemParams;
        Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
        if (!shouldShow(videoItemParams)) {
            Intrinsics.checkNotNullParameter(IMLog.LIZ, "<this>");
            return;
        }
        if (ImDebugShareBtnSetting.LIZIZ().LIZ()) {
            QContext qContext = getQContext();
            VideoItemParams videoItemParams2 = this.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams2, "videoItemParams");
            ALambdaS984S0100000_48 aLambdaS984S0100000_48 = new ALambdaS984S0100000_48(this, 25);
            ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(this, 175);
            Intrinsics.checkNotNullParameter(qContext, "qContext");
            FeedImShareGuideObserver feedImShareGuideObserver = new FeedImShareGuideObserver(qContext, videoItemParams2, aLambdaS984S0100000_48, aLambdaS932S0100000_48);
            this.observer = feedImShareGuideObserver;
            feedImShareGuideObserver.LIZJ(fragment, feedItemViewModel);
            return;
        }
        observeNotPersist(fragment, feedItemViewModel);
    }

    public final void prepareShow(String source, MobTriggerMode mob) {
        String aid;
        String aid2;
        String aid3;
        String aid4;
        String aid5;
        String aid6;
        String aid7;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(mob, "mob");
        Aweme aweme = this.videoItemParams.getAweme();
        IMLog iMLog = IMLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedImShareGuidePresent prepareShow() called, source=");
        sb.append(source);
        C21643019gH.LIZ(iMLog, StringBuilderCache.release(sb));
        VideoItemParams videoItemParams = this.videoItemParams;
        Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
        if (!shouldShow(videoItemParams, mob.getValue())) {
            return;
        }
        if (!isPitayaAllowShow()) {
            C1D94 c1d94 = Companion;
            String aid8 = aweme.getAid();
            c1d94.getClass();
            if (!C2248961CtX.LIZ(C1D94.LIZJ(this, aid8))) {
                C21643019gH.LIZJ(iMLog, "FeedImShareGuidePresent pitaya not allow， return");
                String aid9 = aweme.getAid();
                FeedImShareGuidePresenterV2.Companion.getClass();
                C1D94.LIZ(aid9, false, canModuleShowMap, FeedImShareGuidePresenterV2.canModuleShowMapV2);
                Object obj = FeedImShareGuideStatistics.LIZ;
                FeedImShareGuideStatistics.LIZ("freq_not_allowed_by_pitaya", aweme.getAid(), mob.getValue(), null, null, getClass().getSimpleName(), 24);
                return;
            }
        }
        String aid10 = null;
        if (!hasBind()) {
            C21643019gH.LIZJ(iMLog, "FeedImShareGuidePresent prepareShow() but hasBind== false， return");
            C1D94 c1d942 = Companion;
            if (aweme != null) {
                aid7 = aweme.getAid();
            } else {
                aid7 = null;
            }
            FeedImShareGuidePresenterV2.Companion.getClass();
            ConcurrentMap[] concurrentMapArr = {canModuleShowMap, FeedImShareGuidePresenterV2.canModuleShowMapV2};
            c1d942.getClass();
            C1D94.LIZ(aid7, false, concurrentMapArr);
            Object obj2 = FeedImShareGuideStatistics.LIZ;
            if (aweme != null) {
                aid10 = aweme.getAid();
            }
            FeedImShareGuideStatistics.LIZ("has_shown_or_bound_or_exited", aid10, mob.getValue(), null, null, getClass().getSimpleName(), 24);
            return;
        }
        if (this.sharePanelShowed) {
            Companion.getClass();
            C21643019gH.LIZJ(iMLog, "FeedImShareGuidePresent prepareShow() but sharePanel showed， return");
            if (aweme != null) {
                aid6 = aweme.getAid();
            } else {
                aid6 = null;
            }
            FeedImShareGuidePresenterV2.Companion.getClass();
            C1D94.LIZ(aid6, false, canModuleShowMap, FeedImShareGuidePresenterV2.canModuleShowMapV2);
            Object obj3 = FeedImShareGuideStatistics.LIZ;
            if (aweme != null) {
                aid10 = aweme.getAid();
            }
            FeedImShareGuideStatistics.LIZ("share_panel_showed", aid10, mob.getValue(), null, null, getClass().getSimpleName(), 24);
            return;
        }
        if (getUiState() > 0) {
            Companion.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("FeedImShareGuidePresent prepareShow already prepare, state=");
            sb2.append(getUiState());
            C21643019gH.LIZJ(iMLog, StringBuilderCache.release(sb2));
            if (aweme != null) {
                aid5 = aweme.getAid();
            } else {
                aid5 = null;
            }
            FeedImShareGuidePresenterV2.Companion.getClass();
            C1D94.LIZ(aid5, false, canModuleShowMap, FeedImShareGuidePresenterV2.canModuleShowMapV2);
            Object obj4 = FeedImShareGuideStatistics.LIZ;
            if (aweme != null) {
                aid10 = aweme.getAid();
            }
            FeedImShareGuideStatistics.LIZ("check_state", aid10, mob.getValue(), null, null, getClass().getSimpleName(), 24);
            return;
        }
        if (this.isExit) {
            Companion.getClass();
            C21643019gH.LIZJ(iMLog, "FeedImShareGuidePresent prepareShow already exit");
            if (aweme != null) {
                aid4 = aweme.getAid();
            } else {
                aid4 = null;
            }
            FeedImShareGuidePresenterV2.Companion.getClass();
            C1D94.LIZ(aid4, false, canModuleShowMap, FeedImShareGuidePresenterV2.canModuleShowMapV2);
            Object obj5 = FeedImShareGuideStatistics.LIZ;
            if (aweme != null) {
                aid10 = aweme.getAid();
            }
            FeedImShareGuideStatistics.LIZ("has_shown_or_bound_or_exited", aid10, mob.getValue(), null, null, getClass().getSimpleName(), 24);
            return;
        }
        if (!canShow()) {
            Companion.getClass();
            if (aweme != null) {
                aid3 = aweme.getAid();
            } else {
                aid3 = null;
            }
            FeedImShareGuidePresenterV2.Companion.getClass();
            C1D94.LIZ(aid3, false, canModuleShowMap, FeedImShareGuidePresenterV2.canModuleShowMapV2);
            Object obj6 = FeedImShareGuideStatistics.LIZ;
            if (aweme != null) {
                aid10 = aweme.getAid();
            }
            FeedImShareGuideStatistics.LIZ("has_shown_or_bound_or_exited", aid10, mob.getValue(), null, null, getClass().getSimpleName(), 24);
            return;
        }
        if (!isParentShow()) {
            C21643019gH.LIZJ(iMLog, "FeedImShareGuidePresent prepareShow but parentView is not visible");
            C1D94 c1d943 = Companion;
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            FeedImShareGuidePresenterV2.Companion.getClass();
            ConcurrentMap[] concurrentMapArr2 = {canModuleShowMap, FeedImShareGuidePresenterV2.canModuleShowMapV2};
            c1d943.getClass();
            C1D94.LIZ(aid2, false, concurrentMapArr2);
            Object obj7 = FeedImShareGuideStatistics.LIZ;
            if (aweme != null) {
                aid10 = aweme.getAid();
            }
            FeedImShareGuideStatistics.LIZ("parent_view_gone", aid10, mob.getValue(), null, null, getClass().getSimpleName(), 24);
            return;
        }
        Companion.getClass();
        if (!C1D94.LJ(true)) {
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            FeedImShareGuidePresenterV2.Companion.getClass();
            C1D94.LIZ(aid, false, canModuleShowMap, FeedImShareGuidePresenterV2.canModuleShowMapV2);
            storeFeedShareGuideBarFreqTime(C1D94.LIZIZ());
            this.isExit = true;
            Object obj8 = FeedImShareGuideStatistics.LIZ;
            if (aweme != null) {
                aid10 = aweme.getAid();
            }
            FeedImShareGuideStatistics.LIZ("frequency_control", aid10, mob.getValue(), null, null, getClass().getSimpleName(), 24);
            return;
        }
        setUiState(1);
        setMob(mob);
        tryToQueryData();
    }

    private final void observePlayXSecondPrepareShowInFeed(int i, Fragment fragment, FeedItemFragmentVM feedItemFragmentVM) {
        feedItemFragmentVM.v2.observe(fragment, new AObserverS102S0101000_48(this, i * 1000, 0));
    }

    private final void observePlayXSecondPrepareShowInStory(int i, Fragment fragment, FeedItemFragmentVM feedItemFragmentVM) {
        ((C1655810t56) getQContext().vmOfFragment(C1655810t56.class, fragment)).b.observe(fragment, new AObserverS102S0101000_48(this, i, 1));
    }

    public void observePlayXSecondPrepareShow(int i, Fragment fragment, FeedItemFragmentVM feedItemViewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(feedItemViewModel, "feedItemViewModel");
        observePlayXSecondPrepareShowInFeed(i, fragment, feedItemViewModel);
        observePlayXSecondPrepareShowInStory(i, fragment, feedItemViewModel);
    }
}
