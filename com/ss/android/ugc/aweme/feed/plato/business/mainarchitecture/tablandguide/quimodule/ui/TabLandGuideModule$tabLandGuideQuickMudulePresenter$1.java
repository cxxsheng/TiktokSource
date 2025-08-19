package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.quimodule.ui;

import X.C1027820ckD;
import X.C13IA;
import X.C13K4;
import X.C20191113sg;
import X.C905303Yy;
import X.C979703lY;
import X.InterfaceC1659530tB6;
import Y.ACListenerS56S0100000_19;
import Y.AObjectS92S0200000_40;
import Y.ATListenerS645S0100000_40;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.FeedSelectLiveDataOptAB;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideDirection;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandNotShowReason;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.ability.TabLandGuideTriggerEventConsumer;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabLandingExperiment;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.settings.TabLandItemConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.land.IHomePageTabsChangeService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.JumpTabInfoStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes36.dex */
public final class TabLandGuideModule$tabLandGuideQuickMudulePresenter$1 implements QIPresenter {
    public IHomePageTabsChangeService a;
    public final AObjectS92S0200000_40 b;
    public final /* synthetic */ TabLandGuideModule c;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final boolean hasBind() {
        return this.c.e;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void unbind() {
        String aid;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        InterfaceC1659530tB6 interfaceC1659530tB62;
        String aid2;
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData;
        Aweme aweme;
        TabLandGuideModule tabLandGuideModule = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unbind for aid = ");
        VideoItemParams videoItemParams = this.c.y;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        tabLandGuideModule.LJJII(StringBuilderCache.release(sb));
        TabLandGuideModule tabLandGuideModule2 = this.c;
        BuildersKt__Builders_commonKt.async$default(tabLandGuideModule2.C, null, null, new TabLandGuideModule$tabLandGuideQuickMudulePresenter$1$unbind$1(tabLandGuideModule2, null), 3, null);
        VideoItemParams videoItemParams2 = this.c.y;
        if (videoItemParams2 != null && (interfaceC1659530tB62 = videoItemParams2.mFeedContext) != null) {
            Aweme aweme2 = videoItemParams2.getAweme();
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            IFeedViewHolder viewHolderByAwemeId = interfaceC1659530tB62.getViewHolderByAwemeId(aid2);
            if (viewHolderByAwemeId != null && (feedVM = viewHolderByAwemeId.getFeedVM()) != null && (qLiveData = feedVM.b) != null) {
                qLiveData.removeObserver(this.b);
            }
        }
        TabLandGuideModule tabLandGuideModule3 = this.c;
        tabLandGuideModule3.z = false;
        tabLandGuideModule3.q = null;
        tabLandGuideModule3.r = null;
        tabLandGuideModule3.s = null;
        tabLandGuideModule3.f9984t = null;
        tabLandGuideModule3.u = null;
        tabLandGuideModule3.v.set(false);
        VideoItemParams videoItemParams3 = this.c.y;
        if (videoItemParams3 != null && (interfaceC1659530tB6 = videoItemParams3.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(this.c.E);
        }
        TabLandGuideModule tabLandGuideModule4 = this.c;
        tabLandGuideModule4.y = null;
        TabLandGuideTriggerEventConsumer tabLandGuideTriggerEventConsumer = tabLandGuideModule4.x;
        if (tabLandGuideTriggerEventConsumer != null) {
            EventBusWrapper.unregister(tabLandGuideTriggerEventConsumer);
        }
        this.c.x = null;
    }

    public TabLandGuideModule$tabLandGuideQuickMudulePresenter$1(TabLandGuideModule tabLandGuideModule) {
        this.c = tabLandGuideModule;
        this.b = new AObjectS92S0200000_40(tabLandGuideModule, this, 9);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void bind(QModel qModel, View view, QUIManager qUIManager) {
        String aid;
        List<JumpTabInfoStruct> list;
        Integer numLJFF;
        Integer numLJIIIZ;
        Integer numLJ;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        String aid2;
        QLiveData<Boolean> qLiveData;
        String aid3;
        Aweme aweme;
        String aid4;
        Aweme aweme2;
        String aid5;
        Aweme aweme3;
        String str;
        Aweme aweme4;
        Intrinsics.checkNotNullParameter(view, "view");
        if (qModel == null || !(qModel instanceof VideoItemParams)) {
            return;
        }
        TabLandGuideModule tabLandGuideModule = this.c;
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        tabLandGuideModule.y = videoItemParams;
        tabLandGuideModule.e = true;
        StringBuilder sb = new StringBuilder("bind for aid = ");
        VideoItemParams videoItemParams2 = this.c.y;
        LifecycleOwner lifecycleOwner = null;
        if (videoItemParams2 != null && (aweme4 = videoItemParams2.getAweme()) != null) {
            aid = aweme4.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        tabLandGuideModule.LJJII(sb.toString());
        if (C979703lY.LIZ(this.c.y)) {
            this.c.LJJII("videoItemParams detached, skip bind");
            return;
        }
        Aweme aweme5 = videoItemParams.getAweme();
        TabLandGuideModule tabLandGuideModule2 = this.c;
        tabLandGuideModule2.getClass();
        if (aweme5 != null && (list = aweme5.jumpTabInfoList) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                JumpTabInfoStruct jumpTabInfoStruct = (JumpTabInfoStruct) obj;
                String str2 = jumpTabInfoStruct.id;
                if (str2 != null && str2.length() != 0 && (str = jumpTabInfoStruct.id) != null && C13K4.LIZIZ(str)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str3 = ((JumpTabInfoStruct) it.next()).id;
                Intrinsics.checkNotNull(str3);
                arrayList2.add(str3);
            }
            if (!arrayList2.isEmpty()) {
                Lazy lazy = TabLandGuideStrategy.LIZ;
                String strLJI = TabLandGuideStrategy.LJI(arrayList2);
                tabLandGuideModule2.q = strLJI;
                if (strLJI != null) {
                    C905303Yy c905303Yy = FeedTabLandingExperiment.LIZ;
                    Intrinsics.checkNotNull(strLJI);
                    String str4 = "";
                    if (!FeedTabLandingExperiment.LIZ(strLJI)) {
                        String str5 = tabLandGuideModule2.c;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("not in exp,don't show cur tab ");
                        sb2.append(tabLandGuideModule2.q);
                        ALog.i(str5, StringBuilderCache.release(sb2));
                        VideoItemParams videoItemParams3 = tabLandGuideModule2.y;
                        if (videoItemParams3 == null || (aweme3 = videoItemParams3.getAweme()) == null || (aid5 = aweme3.getAid()) == null) {
                            aid5 = "";
                        }
                        String str6 = tabLandGuideModule2.q;
                        if (str6 != null) {
                            str4 = str6;
                        }
                        EventBusWrapper.post(new C13IA(aid5, str4, TabLandNotShowReason.NotHitAb));
                        return;
                    }
                    TabLandItemConfig tabLandItemConfigLJFF = TabLandGuideStrategy.LJFF(tabLandGuideModule2.q);
                    if (tabLandItemConfigLJFF != null) {
                        numLJFF = tabLandItemConfigLJFF.LJFF();
                    } else {
                        numLJFF = null;
                    }
                    tabLandGuideModule2.s = numLJFF;
                    TabLandItemConfig tabLandItemConfigLJFF2 = TabLandGuideStrategy.LJFF(tabLandGuideModule2.q);
                    if (tabLandItemConfigLJFF2 != null) {
                        numLJIIIZ = tabLandItemConfigLJFF2.LJIIIZ();
                    } else {
                        numLJIIIZ = null;
                    }
                    tabLandGuideModule2.u = numLJIIIZ;
                    TabLandItemConfig tabLandItemConfigLJFF3 = TabLandGuideStrategy.LJFF(tabLandGuideModule2.q);
                    if (tabLandItemConfigLJFF3 != null) {
                        numLJ = tabLandItemConfigLJFF3.LJ();
                    } else {
                        numLJ = null;
                    }
                    tabLandGuideModule2.f9984t = numLJ;
                    C1027820ckD c1027820ckDLIZ = C20191113sg.LIZ(aweme5, tabLandGuideModule2.q);
                    tabLandGuideModule2.r = c1027820ckDLIZ;
                    if (c1027820ckDLIZ == null) {
                        VideoItemParams videoItemParams4 = tabLandGuideModule2.y;
                        if (videoItemParams4 == null || (aweme2 = videoItemParams4.getAweme()) == null || (aid4 = aweme2.getAid()) == null) {
                            aid4 = "";
                        }
                        String str7 = tabLandGuideModule2.q;
                        if (str7 != null) {
                            str4 = str7;
                        }
                        EventBusWrapper.post(new C13IA(aid4, str4, TabLandNotShowReason.NoSettings));
                        return;
                    }
                    TabLandGuideDirection tabLandGuideDirectionLJIIZILJ = tabLandGuideModule2.LJIIZILJ();
                    tabLandGuideModule2.w = tabLandGuideDirectionLJIIZILJ;
                    if (tabLandGuideDirectionLJIIZILJ == TabLandGuideDirection.UnKnow) {
                        ALog.w(tabLandGuideModule2.c, "tab loc direction cal not right");
                        VideoItemParams videoItemParams5 = tabLandGuideModule2.y;
                        if (videoItemParams5 == null || (aweme = videoItemParams5.getAweme()) == null || (aid3 = aweme.getAid()) == null) {
                            aid3 = "";
                        }
                        String str8 = tabLandGuideModule2.q;
                        if (str8 != null) {
                            str4 = str8;
                        }
                        EventBusWrapper.post(new C13IA(aid3, str4, TabLandNotShowReason.NotFindDirection));
                        return;
                    }
                    BuildersKt__Builders_commonKt.async$default(tabLandGuideModule2.C, null, null, new TabLandGuideModule$checkValidAndInitStruct$3(tabLandGuideModule2, aweme5, null), 3, null);
                    tabLandGuideModule2.v.set(false);
                    TabLandGuideModule tabLandGuideModule3 = this.c;
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(tabLandGuideModule3.LJIL(), new ATListenerS645S0100000_40(tabLandGuideModule3, 1));
                    View view2 = tabLandGuideModule3.i;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabLandingVideoClickBtn");
                        view2 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS56S0100000_19(tabLandGuideModule3, 55));
                    VideoItemParams videoItemParams6 = this.c.y;
                    if (videoItemParams6 == null || (interfaceC1659530tB6 = videoItemParams6.mFeedContext) == null) {
                        return;
                    }
                    Aweme aweme6 = videoItemParams6.getAweme();
                    if (aweme6 != null) {
                        aid2 = aweme6.getAid();
                    } else {
                        aid2 = null;
                    }
                    IFeedViewHolder viewHolderByAwemeId = interfaceC1659530tB6.getViewHolderByAwemeId(aid2);
                    if (viewHolderByAwemeId == null) {
                        return;
                    }
                    TabLandGuideModule tabLandGuideModule4 = this.c;
                    if (viewHolderByAwemeId.getVideoItemParams() == null) {
                        return;
                    }
                    if (ViewLeakFixV3.LIZ()) {
                        VideoItemParams videoItemParams7 = viewHolderByAwemeId.getVideoItemParams();
                        if (videoItemParams7 != null) {
                            lifecycleOwner = videoItemParams7.feedItemFragment;
                        }
                    } else {
                        VideoItemParams videoItemParams8 = viewHolderByAwemeId.getVideoItemParams();
                        if (videoItemParams8 != null) {
                            lifecycleOwner = videoItemParams8.fragment;
                        }
                    }
                    Intrinsics.checkNotNull(lifecycleOwner);
                    FeedItemFragmentVM feedVM = viewHolderByAwemeId.getFeedVM();
                    if (feedVM != null && (qLiveData = feedVM.b) != null) {
                        try {
                            if (FeedSelectLiveDataOptAB.LIZ()) {
                                qLiveData.delayObserve(lifecycleOwner, this.b);
                                return;
                            } else {
                                qLiveData.observe(lifecycleOwner, this.b);
                                return;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.tab4.qui8.ui.TabLandGuideModule$tabLandGuideQuickMudulePresenter$1", "bi", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.log("Try exception occur " + e.getMessage());
                            return;
                        }
                    }
                    tabLandGuideModule4.LJJII("for unknow reason, for feed context the holder some context may be null");
                    return;
                }
                return;
            }
        }
        ALog.w(tabLandGuideModule2.c, "tabIDListFromServer is null");
    }
}
