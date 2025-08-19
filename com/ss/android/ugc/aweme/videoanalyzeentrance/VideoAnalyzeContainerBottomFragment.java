package com.ss.android.ugc.aweme.videoanalyzeentrance;

import X.AbstractC1228950hyc;
import X.C0G0D;
import X.C0GAV;
import X.C0GAW;
import X.C0XIR;
import X.C1044620dBJ;
import X.C1079970e6K;
import X.C19512111Fk;
import X.C19UK;
import X.C1CUO;
import X.C1HGI;
import X.C21629519e6;
import X.C2264091Dcq;
import X.C2264121Dct;
import X.C2264151Dcw;
import X.C2264171Dcy;
import X.C2264291DdA;
import X.C470480IQh;
import X.C547910LUc;
import X.InterfaceC1058130dX6;
import X.InterfaceC1079990e6M;
import X.InterfaceC2264181Dcz;
import X.InterfaceC2264271Dd8;
import X.InterfaceC2264281Dd9;
import X.InterfaceC2264301DdB;
import X.InterfaceC550250LbI;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetDialog;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.videoanalyzeentrance.PostReachModuleManager;
import com.ss.android.ugc.aweme.videoanalyzeentrance.VideoAnalyzeContainerBottomFragment;
import com.ss.android.ugc.aweme.videoanalyzeentrance.VideoAnalyzePopupData;
import com.ss.android.ugc.aweme.videoanalyzeentrance.eventmanager.chapter.coveredit.CoverEditJsManager;
import com.ss.ugc.aweme.BottomToolBar;
import com.ss.ugc.aweme.CreatorDiagnoseSturct;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS300S0300000_26;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class VideoAnalyzeContainerBottomFragment extends BottomSheetDialogFragment implements InterfaceC1079990e6M, SceneInterface {
    public static final C2264291DdA Companion = new Object() { // from class: X.1DdA
    };
    public ViewPagerBottomSheetBehavior<View> behavior;
    public InterfaceC2264271Dd8 chapterJsEventManager;
    public InterfaceC2264301DdB coverEditJsEventManager;
    public InterfaceC550250LbI mManagerContext;
    public VideoAnalyzePopupData popupData;
    public PostReachModuleManager postReachModuleManager;
    public InterfaceC2264281Dd9 scheduledPublishJsEventManager;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public List<TabType> showTabs = new ArrayList();
    public TabType landingTab = TabType.BROWSE_RECORD;
    public int panelHeight = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 580, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public boolean isPostDiagnoseHideable = true;
    public C2264121Dct pullDownCloseGestureEventSubscriber = new JsEventSubscriber() { // from class: X.1Dct
        /* JADX WARN: Removed duplicated region for block: B:15:0x0049  */
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r4) {
            /*
                r3 = this;
                java.lang.String r0 = "jsEvent"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                com.ss.android.ugc.aweme.videoanalyzeentrance.VideoAnalyzeContainerBottomFragment r1 = r3.a
                r0 = 2131406508(0x7f0aaeac, float:1.8434041E38)
                android.view.View r0 = r1._$_findCachedViewById(r0)
                androidx.viewpager.widget.ViewPager r0 = (androidx.viewpager.widget.ViewPager) r0
                int r0 = r0.getCurrentItem()
                com.ss.android.ugc.aweme.videoanalyzeentrance.VideoAnalyzeContainerBottomFragment$TabType r1 = r1.getTabTypeOnPosition(r0)
                com.ss.android.ugc.aweme.videoanalyzeentrance.VideoAnalyzeContainerBottomFragment$TabType r0 = com.ss.android.ugc.aweme.videoanalyzeentrance.VideoAnalyzeContainerBottomFragment.TabType.POST_DIAGNOSE
                if (r1 != r0) goto L48
                com.bytedance.ies.xbridge.XReadableMap r1 = r4.getParams()
                if (r1 == 0) goto L4b
                java.lang.String r0 = "enable"
                int r0 = r1.getInt(r0)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            L2c:
                com.ss.android.ugc.aweme.videoanalyzeentrance.VideoAnalyzeContainerBottomFragment r2 = r3.a
                if (r0 == 0) goto L49
                int r0 = r0.intValue()
                r1 = 1
                if (r0 != r1) goto L49
            L37:
                r2.isPostDiagnoseHideable = r1
                com.ss.android.ugc.aweme.videoanalyzeentrance.VideoAnalyzeContainerBottomFragment r0 = r3.a
                com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior r1 = r0.getBehavior()
                if (r1 == 0) goto L48
                com.ss.android.ugc.aweme.videoanalyzeentrance.VideoAnalyzeContainerBottomFragment r0 = r3.a
                boolean r0 = r0.isPostDiagnoseHideable
                r1.setHideable(r0)
            L48:
                return
            L49:
                r1 = 0
                goto L37
            L4b:
                r0 = 0
                goto L2c
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C2264121Dct.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
        }
    };
    public C2264091Dcq lynxPopupReadyEventSubscriber = new JsEventSubscriber() { // from class: X.1Dcq
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            VideoItemParams value;
            Aweme aweme;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            InterfaceC550250LbI mManagerContext = this.a.getMManagerContext();
            if (mManagerContext != null && (value = mManagerContext.getViewModel().c.getValue()) != null && (aweme = value.getAweme()) != null) {
                PostReachModuleManager postReachModuleManager = this.a.postReachModuleManager;
                if (postReachModuleManager != null) {
                    postReachModuleManager.LJI(aweme, PostReachModuleManager.ItemStatus.CLICK);
                }
                String itemStatusCacheKey = this.a.getItemStatusCacheKey(aweme, mManagerContext);
                if (itemStatusCacheKey != null && this.a.enableBizPopupFreqReport(aweme, mManagerContext)) {
                    Set<String> set = PostReachModuleManager.LJ;
                    BottomToolBar bottomToolBarLIZ = C2264171Dcy.LIZ(aweme, mManagerContext);
                    if (bottomToolBarLIZ != null) {
                        int popupNumThreshold = bottomToolBarLIZ.getPopupNumThreshold();
                        InterfaceC2264181Dcz recordAbility = C19512111Fk.LIZIZ.getRecordAbility();
                        if (recordAbility.LIZJ(itemStatusCacheKey) < popupNumThreshold && !this.a.hitInReportedSet(aweme, mManagerContext)) {
                            recordAbility.LIZ(itemStatusCacheKey);
                        }
                        if (recordAbility.LIZJ(itemStatusCacheKey) >= popupNumThreshold) {
                            this.a.reportPopupShow(aweme, itemStatusCacheKey, mManagerContext);
                        }
                    }
                }
            }
        }
    };
    public final Map<TabType, Long> tabStartTimeMap = new HashMap();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/videoanalyzeentrance/VideoAnalyzeContainerBottomFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "VideoAnalyzeContainerBottomFragment";
    }

    public final ViewPagerBottomSheetBehavior<View> getBehavior() {
        return this.behavior;
    }

    public final InterfaceC550250LbI getMManagerContext() {
        return this.mManagerContext;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TabType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TabType[] $VALUES;
        public static final TabType BROWSE_RECORD;
        public static final TabType POST_DIAGNOSE;

        public static EnumEntries<TabType> getEntries() {
            return $ENTRIES;
        }

        public static TabType[] values() {
            return (TabType[]) $VALUES.clone();
        }

        static {
            TabType tabType = new TabType("BROWSE_RECORD", 0);
            BROWSE_RECORD = tabType;
            TabType tabType2 = new TabType("POST_DIAGNOSE", 1);
            POST_DIAGNOSE = tabType2;
            TabType[] tabTypeArr = {tabType, tabType2};
            $VALUES = tabTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tabTypeArr);
        }

        public static TabType valueOf(String str) {
            return (TabType) Enum.valueOf(TabType.class, str);
        }

        public TabType(String str, int i) {
        }
    }

    @Override // X.InterfaceC1079990e6M
    public void closePanel() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        super.onStop();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f12033d);
        }
    }

    private final void initHeight() {
        String from;
        float f;
        InterfaceC2264281Dd9 interfaceC2264281Dd9 = this.scheduledPublishJsEventManager;
        if (interfaceC2264281Dd9 != null && interfaceC2264281Dd9.LIZIZ()) {
            f = 0.4f;
        } else {
            VideoAnalyzePopupData videoAnalyzePopupData = this.popupData;
            if (videoAnalyzePopupData != null) {
                from = videoAnalyzePopupData.getFrom();
            } else {
                from = null;
            }
            if (Intrinsics.areEqual(from, "from_only_diagnose")) {
                f = 0.6f;
            } else {
                f = 0.7f;
            }
        }
        this.panelHeight = (int) (ScreenUtils.getScreenHeight() * f);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._0ua_res_0x7f0aaea9);
        if (view_$_findCachedViewById != null) {
            C1044620dBJ.LJJJLL(view_$_findCachedViewById, this.panelHeight);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        EventCenter.unregisterJsEventSubscriber("toggle_pull_down_close_gesture", this.pullDownCloseGestureEventSubscriber);
        EventCenter.unregisterJsEventSubscriber("douyin-item-analysis-popup-new-content-ready", this.lynxPopupReadyEventSubscriber);
        InterfaceC2264271Dd8 interfaceC2264271Dd8 = this.chapterJsEventManager;
        if (interfaceC2264271Dd8 != null) {
            interfaceC2264271Dd8.onDestroyView();
        }
        InterfaceC2264301DdB interfaceC2264301DdB = this.coverEditJsEventManager;
        if (interfaceC2264301DdB != null) {
            interfaceC2264301DdB.onDestroyView();
        }
        InterfaceC2264281Dd9 interfaceC2264281Dd9 = this.scheduledPublishJsEventManager;
        if (interfaceC2264281Dd9 != null) {
            interfaceC2264281Dd9.onDestroyView();
        }
        _$_clearFindViewByIdCache();
    }

    private final void initData() {
        Serializable serializable;
        VideoAnalyzePopupData videoAnalyzePopupData;
        String from;
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("PopupData");
        } else {
            serializable = null;
        }
        if (serializable instanceof VideoAnalyzePopupData) {
            videoAnalyzePopupData = (VideoAnalyzePopupData) serializable;
        } else {
            videoAnalyzePopupData = null;
        }
        this.popupData = videoAnalyzePopupData;
        if (videoAnalyzePopupData != null && (from = videoAnalyzePopupData.getFrom()) != null) {
            int iHashCode = from.hashCode();
            if (iHashCode != -764422353) {
                if (iHashCode != 26522977) {
                    if (iHashCode == 390281500 && from.equals("from_only_diagnose")) {
                        List<TabType> list = this.showTabs;
                        TabType tabType = TabType.POST_DIAGNOSE;
                        list.add(tabType);
                        this.landingTab = tabType;
                        return;
                    }
                    return;
                }
                if (!from.equals("from_merged")) {
                    return;
                }
                this.showTabs.add(TabType.BROWSE_RECORD);
                List<TabType> list2 = this.showTabs;
                TabType tabType2 = TabType.POST_DIAGNOSE;
                list2.add(tabType2);
                this.landingTab = tabType2;
                return;
            }
            if (!from.equals("from_only_record")) {
                return;
            }
            List<TabType> list3 = this.showTabs;
            TabType tabType3 = TabType.BROWSE_RECORD;
            list3.add(tabType3);
            this.landingTab = tabType3;
        }
    }

    private final void initEventManager() {
        Aweme aweme;
        CreatorDiagnoseSturct creatorDiagnoseSturct;
        InterfaceC550250LbI interfaceC550250LbI;
        CreatorDiagnoseSturct creatorDiagnoseSturct2;
        InterfaceC550250LbI interfaceC550250LbI2;
        C547910LUc viewModel;
        MutableLiveData<VideoItemParams> mutableLiveData;
        VideoItemParams value;
        InterfaceC550250LbI interfaceC550250LbI3 = this.mManagerContext;
        if (interfaceC550250LbI3 != null && (viewModel = interfaceC550250LbI3.getViewModel()) != null && (mutableLiveData = viewModel.c) != null && (value = mutableLiveData.getValue()) != null) {
            aweme = value.getAweme();
        } else {
            aweme = null;
        }
        if (aweme != null && (creatorDiagnoseSturct2 = aweme.creatorDiagnose) != null && creatorDiagnoseSturct2.getDiagnoseType() == 11 && (interfaceC550250LbI2 = this.mManagerContext) != null) {
            CoverEditJsManager coverEditJsManager = new CoverEditJsManager(interfaceC550250LbI2, getContext(), this.popupData);
            this.coverEditJsEventManager = coverEditJsManager;
            coverEditJsManager.LIZ(this);
        }
        if (aweme != null && (creatorDiagnoseSturct = aweme.creatorDiagnose) != null && creatorDiagnoseSturct.getDiagnoseType() == 5 && (interfaceC550250LbI = this.mManagerContext) != null) {
            C1079970e6K c1079970e6K = new C1079970e6K(interfaceC550250LbI, getContext());
            this.scheduledPublishJsEventManager = c1079970e6K;
            c1079970e6K.LIZ(this);
        }
    }

    private final void initPager() throws Resources.NotFoundException {
        final FragmentManager childFragmentManager = getChildFragmentManager();
        FragmentPagerAdapter fragmentPagerAdapter = new FragmentPagerAdapter(childFragmentManager) { // from class: X.1Dco
            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return this.a.showTabs.size();
            }

            @Override // androidx.fragment.app.FragmentPagerAdapter
            public final Fragment getItem(int i) {
                int i2 = C2264161Dcx.LIZ[this.a.getTabTypeOnPosition(i).ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        VideoAnalyzePopupData videoAnalyzePopupData = this.a.popupData;
                        C20857016cn c20857016cn = new C20857016cn();
                        Bundle bundle = new Bundle();
                        bundle.putSerializable("popup_data", videoAnalyzePopupData);
                        c20857016cn.setArguments(bundle);
                        return c20857016cn;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return this.a.createBrowseRecordFragment();
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final CharSequence getPageTitle(int i) {
                Aweme aweme;
                long playCount;
                AwemeStatistics statistics;
                C547910LUc viewModel;
                MutableLiveData<VideoItemParams> mutableLiveData;
                VideoItemParams value;
                String tabDesc;
                int i2 = C2264161Dcx.LIZ[this.a.getTabTypeOnPosition(i).ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        VideoAnalyzePopupData videoAnalyzePopupData = this.a.popupData;
                        if (videoAnalyzePopupData != null && (tabDesc = videoAnalyzePopupData.getTabDesc()) != null) {
                            return tabDesc;
                        }
                        return "";
                    }
                    throw new NoWhenBranchMatchedException();
                }
                InterfaceC550250LbI mManagerContext = this.a.getMManagerContext();
                if (mManagerContext != null && (viewModel = mManagerContext.getViewModel()) != null && (mutableLiveData = viewModel.c) != null && (value = mutableLiveData.getValue()) != null) {
                    aweme = value.getAweme();
                } else {
                    aweme = null;
                }
                VideoAnalyzeContainerBottomFragment videoAnalyzeContainerBottomFragment = this.a;
                long playUvCount = 0;
                if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                    playCount = statistics.getPlayCount();
                } else {
                    playCount = 0;
                }
                VideoAnalyzePopupData videoAnalyzePopupData2 = this.a.popupData;
                if (videoAnalyzePopupData2 != null) {
                    playUvCount = videoAnalyzePopupData2.getPlayUvCount();
                }
                return videoAnalyzeContainerBottomFragment.getBrowseRecordTabTitle(aweme, playCount, playUvCount);
            }
        };
        DisableScrollableViewPager disableScrollableViewPager = (DisableScrollableViewPager) _$_findCachedViewById(R.id._0ud_res_0x7f0aaeac);
        disableScrollableViewPager.setDisableScroll(true);
        disableScrollableViewPager.setAdapter(fragmentPagerAdapter);
        ((DuxTabLayout) _$_findCachedViewById(R.id._0ub_res_0x7f0aaeaa)).setupWithViewPager(disableScrollableViewPager);
        disableScrollableViewPager.setCurrentItem(this.showTabs.indexOf(this.landingTab));
        this.tabStartTimeMap.put(this.landingTab, Long.valueOf(System.currentTimeMillis()));
        tabShowMob(getTabName(this.landingTab), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0029 A[PHI: r4
      0x0029: PHI (r4v3 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String) binds: [B:16:0x0027, B:14:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0073 A[PHI: r4
      0x0073: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:16:0x0027, B:18:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.fragment.app.Fragment createBrowseRecordFragment() {
        /*
            r14 = this;
            X.0LbI r0 = r14.mManagerContext
            r8 = 0
            if (r0 == 0) goto L76
            X.0LUc r0 = r0.getViewModel()
            if (r0 == 0) goto L76
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.feed.model.VideoItemParams> r0 = r0.c
            if (r0 == 0) goto L76
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r0
            if (r0 == 0) goto L76
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.getAweme()
        L1b:
            X.114G r3 = X.C114G.LIZIZ
            if (r2 == 0) goto L25
            java.lang.String r4 = r2.getAid()
            if (r4 != 0) goto L29
        L25:
            java.lang.String r4 = ""
            if (r2 == 0) goto L73
        L29:
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r2.getStatistics()
            if (r0 == 0) goto L73
            long r5 = r0.getPlayCount()
        L33:
            X.0LbI r1 = r14.mManagerContext
            if (r1 == 0) goto L71
            r0 = 1
            java.lang.String r7 = r1.getEnterFrom(r0)
        L3c:
            if (r2 == 0) goto L6f
            boolean r9 = r2.isStory()
        L42:
            boolean r13 = X.C21629519e6.LJJJZ(r2)
            r10 = r8
            r11 = r8
            r12 = r8
            androidx.fragment.app.Fragment r3 = r3.LIZIZ(r4, r5, r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = r3 instanceof X.InterfaceC1057810dWa
            if (r0 == 0) goto L5d
            r1 = r3
            X.0dWa r1 = (X.InterfaceC1057810dWa) r1
            if (r1 == 0) goto L5d
            com.ss.android.ugc.aweme.comment.root.CommentRoot r0 = X.C1050820dLJ.LIZ(r2)
            r1.onCommentRootChange(r0)
        L5d:
            boolean r0 = r3 instanceof X.C114B
            if (r0 == 0) goto L6e
            r1 = r3
            X.114B r1 = (X.C114B) r1
            if (r1 == 0) goto L6e
            X.1Dd6 r0 = new X.1Dd6
            r0.<init>()
            r1.setBrowseRecordListListener(r0)
        L6e:
            return r3
        L6f:
            r9 = 0
            goto L42
        L71:
            r7 = r8
            goto L3c
        L73:
            r5 = 0
            goto L33
        L76:
            r2 = r8
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.videoanalyzeentrance.VideoAnalyzeContainerBottomFragment.createBrowseRecordFragment():androidx.fragment.app.Fragment");
    }

    private final void setTabLayoutStyle() {
        if (_$_findCachedViewById(R.id._0ub_res_0x7f0aaeaa) == null) {
            return;
        }
        Context context = getContext();
        if (context != null) {
            ((DuxTabLayout) _$_findCachedViewById(R.id._0ub_res_0x7f0aaeaa)).setSelectedTabIndicatorColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601ae));
            if (this.showTabs.size() == 1) {
                ((DuxTabLayout) _$_findCachedViewById(R.id._0ub_res_0x7f0aaeaa)).setSelectedTabIndicatorHeight(0);
                View view_$_findCachedViewById = _$_findCachedViewById(R.id._47n_res_0x7f0ac9fa);
                if (view_$_findCachedViewById != null) {
                    ViewExtensionsKt.makeGone(view_$_findCachedViewById);
                }
            } else {
                ((DuxTabLayout) _$_findCachedViewById(R.id._0ub_res_0x7f0aaeaa)).setSelectedTabIndicatorHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            ((DuxTabLayout) _$_findCachedViewById(R.id._0ub_res_0x7f0aaeaa)).setTabMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 120, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            ((DuxTabLayout) _$_findCachedViewById(R.id._0ub_res_0x7f0aaeaa)).setTabTextSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            ((DuxTabLayout) _$_findCachedViewById(R.id._0ub_res_0x7f0aaeaa)).LJIIZILJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601ae));
            ((DuxTabLayout) _$_findCachedViewById(R.id._0ub_res_0x7f0aaeaa)).setTabMode(0);
        }
        ((DuxTabLayout) _$_findCachedViewById(R.id._0ub_res_0x7f0aaeaa)).LIZIZ(new C1CUO() { // from class: X.1Dcs
            @Override // X.C1CUO
            public final void LIZIZ(DuxTabLayout.Tab tab) {
            }

            @Override // X.C1CUO
            public final void LIZ(DuxTabLayout.Tab tab) {
                VideoAnalyzeContainerBottomFragment videoAnalyzeContainerBottomFragment = this.LIZ;
                VideoAnalyzeContainerBottomFragment.TabType tabTypeOnPosition = videoAnalyzeContainerBottomFragment.getTabTypeOnPosition(tab.getPosition());
                Long l = videoAnalyzeContainerBottomFragment.tabStartTimeMap.get(tabTypeOnPosition);
                long jCurrentTimeMillis = 0;
                if (l != null) {
                    long jLongValue = l.longValue();
                    if (jLongValue > 0) {
                        jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                    }
                }
                videoAnalyzeContainerBottomFragment.tabDurationMob(videoAnalyzeContainerBottomFragment.getTabName(tabTypeOnPosition), jCurrentTimeMillis);
            }

            @Override // X.C1CUO
            public final void LIZJ(DuxTabLayout.Tab tab) {
                if (tab != null) {
                    VideoAnalyzeContainerBottomFragment videoAnalyzeContainerBottomFragment = this.LIZ;
                    VideoAnalyzeContainerBottomFragment.TabType tabTypeOnPosition = videoAnalyzeContainerBottomFragment.getTabTypeOnPosition(tab.getPosition());
                    videoAnalyzeContainerBottomFragment.tabStartTimeMap.put(tabTypeOnPosition, Long.valueOf(System.currentTimeMillis()));
                    videoAnalyzeContainerBottomFragment.tabShowMob(videoAnalyzeContainerBottomFragment.getTabName(tabTypeOnPosition), false);
                    if (tabTypeOnPosition == VideoAnalyzeContainerBottomFragment.TabType.POST_DIAGNOSE) {
                        ViewPagerBottomSheetBehavior<View> behavior = videoAnalyzeContainerBottomFragment.getBehavior();
                        if (behavior != null) {
                            behavior.setHideable(videoAnalyzeContainerBottomFragment.isPostDiagnoseHideable);
                            return;
                        }
                        return;
                    }
                    ViewPagerBottomSheetBehavior<View> behavior2 = videoAnalyzeContainerBottomFragment.getBehavior();
                    if (behavior2 == null) {
                        return;
                    }
                    behavior2.setHideable(true);
                }
            }
        });
    }

    private final void initListener() {
        Aweme aweme;
        final OnShowHeightChangeListener onShowHeightChangeListener;
        final InterfaceC1058130dX6 onPanelHeightChangeListener;
        CreatorDiagnoseSturct creatorDiagnoseSturct;
        CreatorDiagnoseSturct creatorDiagnoseSturct2;
        boolean z;
        Window window;
        final View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        ViewPagerBottomSheetBehavior<View> viewPagerBottomSheetBehavior;
        BaseListFragmentPanel baseListFragmentPanelD8;
        IFeedViewHolder currentViewHolderP;
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
        BaseListFragmentPanel baseListFragmentPanelD82;
        IFeedViewHolder currentViewHolderP2;
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate2;
        C547910LUc viewModel;
        MutableLiveData<VideoItemParams> mutableLiveData;
        VideoItemParams value;
        InterfaceC550250LbI interfaceC550250LbI = this.mManagerContext;
        if (interfaceC550250LbI != null && (viewModel = interfaceC550250LbI.getViewModel()) != null && (mutableLiveData = viewModel.c) != null && (value = mutableLiveData.getValue()) != null) {
            aweme = value.getAweme();
        } else {
            aweme = null;
        }
        InterfaceC550250LbI interfaceC550250LbI2 = this.mManagerContext;
        if (interfaceC550250LbI2 != null && (baseListFragmentPanelD82 = interfaceC550250LbI2.D8()) != null && (currentViewHolderP2 = baseListFragmentPanelD82.getCurrentViewHolderP()) != null && (contentConsumptionViewHolderDelegate2 = (ContentConsumptionViewHolderDelegate) currentViewHolderP2.getDelegateP(ContentConsumptionViewHolderDelegate.class)) != null) {
            onShowHeightChangeListener = contentConsumptionViewHolderDelegate2.getOnShowHeightChangeListener(AFLambdaS403S0000000_44.get$arr$(182));
        } else {
            onShowHeightChangeListener = null;
        }
        InterfaceC550250LbI interfaceC550250LbI3 = this.mManagerContext;
        if (interfaceC550250LbI3 != null && (baseListFragmentPanelD8 = interfaceC550250LbI3.D8()) != null && (currentViewHolderP = baseListFragmentPanelD8.getCurrentViewHolderP()) != null && (contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) currentViewHolderP.getDelegateP(ContentConsumptionViewHolderDelegate.class)) != null) {
            onPanelHeightChangeListener = contentConsumptionViewHolderDelegate.getOnPanelHeightChangeListener(AFLambdaS403S0000000_44.get$arr$(181));
        } else {
            onPanelHeightChangeListener = null;
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (behavior instanceof ViewPagerBottomSheetBehavior) {
                viewPagerBottomSheetBehavior = (ViewPagerBottomSheetBehavior) behavior;
            } else {
                viewPagerBottomSheetBehavior = null;
            }
            this.behavior = viewPagerBottomSheetBehavior;
            if (viewPagerBottomSheetBehavior != null) {
                ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id._0ud_res_0x7f0aaeac);
                viewPager.addOnPageChangeListener(new C0XIR(viewPager, viewPagerBottomSheetBehavior));
            }
            ViewPagerBottomSheetBehavior<View> viewPagerBottomSheetBehavior2 = this.behavior;
            if (viewPagerBottomSheetBehavior2 != null) {
                viewPagerBottomSheetBehavior2.setPeekHeight(this.panelHeight);
            }
            ViewPagerBottomSheetBehavior<View> viewPagerBottomSheetBehavior3 = this.behavior;
            if (viewPagerBottomSheetBehavior3 != null) {
                viewPagerBottomSheetBehavior3.setState(3);
            }
            ViewPagerBottomSheetBehavior<View> viewPagerBottomSheetBehavior4 = this.behavior;
            if (viewPagerBottomSheetBehavior4 != null) {
                AbstractC1228950hyc abstractC1228950hyc = new AbstractC1228950hyc() { // from class: X.0hzW
                    @Override // X.AbstractC1228950hyc
                    public final void LIZIZ(View v, int i) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        if (i == 5) {
                            this.a.dismissAllowingStateLoss();
                        }
                    }

                    @Override // X.AbstractC1228950hyc
                    public final void LIZ(View p0, float f) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        if (Float.isNaN(f)) {
                            return;
                        }
                        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost((1 + f) * viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getHeight(), viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getHeight());
                        if (GeneralVideoScalingSettings.LIZ()) {
                            C21588719Uc c21588719Uc = new C21588719Uc(fCoerceAtMost, viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getHeight(), PanelType.VIDEO_ANAL);
                            InterfaceC1058130dX6 interfaceC1058130dX6 = onPanelHeightChangeListener;
                            if (interfaceC1058130dX6 != null) {
                                interfaceC1058130dX6.LIZ(c21588719Uc);
                                return;
                            }
                            return;
                        }
                        OnShowHeightChangeListener onShowHeightChangeListener2 = onShowHeightChangeListener;
                        if (onShowHeightChangeListener2 == null) {
                            return;
                        }
                        onShowHeightChangeListener2.onShowHeightChange(fCoerceAtMost, viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getHeight());
                    }
                };
                ((ArrayList) viewPagerBottomSheetBehavior4.q).clear();
                viewPagerBottomSheetBehavior4.LJFF(abstractC1228950hyc);
            }
            Dialog dialog2 = getDialog();
            if (dialog2 != null) {
                dialog2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.ss.android.ugc.aweme.videoanalyzeentrance.VideoAnalyzeContainerBottomFragment$initListener$1$2
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        ((ValueAnimator) LazyKt__LazyJVMKt.lazy(new ALambdaS300S0300000_26(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, onPanelHeightChangeListener, onShowHeightChangeListener, 19)).getValue()).start();
                    }
                });
            }
            Dialog dialog3 = getDialog();
            if (dialog3 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog3, new DialogInterface.OnDismissListener() { // from class: com.ss.android.ugc.aweme.videoanalyzeentrance.VideoAnalyzeContainerBottomFragment$initListener$1$3
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        ((ValueAnimator) LazyKt__LazyJVMKt.lazy(new ALambdaS300S0300000_26(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, onPanelHeightChangeListener, onShowHeightChangeListener, 20)).getValue()).start();
                        this.a.dismissAllowingStateLoss();
                    }
                });
            }
        }
        boolean z2 = false;
        if (aweme != null && (((creatorDiagnoseSturct = aweme.creatorDiagnose) != null && creatorDiagnoseSturct.getDiagnoseType() == 9) || ((creatorDiagnoseSturct2 = aweme.creatorDiagnose) != null && creatorDiagnoseSturct2.getDiagnoseType() == 10))) {
            C19UK.LJIIIZ = aweme;
            InterfaceC550250LbI interfaceC550250LbI4 = this.mManagerContext;
            if (interfaceC550250LbI4 != null) {
                C19UK c19uk = new C19UK(interfaceC550250LbI4, getContext());
                this.chapterJsEventManager = c19uk;
                c19uk.LIZLLL(this);
                ViewPagerBottomSheetBehavior<View> viewPagerBottomSheetBehavior5 = this.behavior;
                if (viewPagerBottomSheetBehavior5 != null) {
                    InterfaceC2264271Dd8 interfaceC2264271Dd8 = this.chapterJsEventManager;
                    if (interfaceC2264271Dd8 != null && !interfaceC2264271Dd8.LIZ()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    viewPagerBottomSheetBehavior5.setHideable(!z);
                }
                Dialog dialog4 = getDialog();
                if (dialog4 != null) {
                    InterfaceC2264271Dd8 interfaceC2264271Dd82 = this.chapterJsEventManager;
                    if (interfaceC2264271Dd82 != null && !interfaceC2264271Dd82.LIZ()) {
                        z2 = true;
                    }
                    dialog4.setCanceledOnTouchOutside(!z2);
                }
                Dialog dialog5 = getDialog();
                if (dialog5 != null) {
                    dialog5.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.1Dd1
                        @Override // android.content.DialogInterface.OnKeyListener
                        public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                            InterfaceC2264271Dd8 interfaceC2264271Dd83;
                            Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
                            if (i != 4 || keyEvent.getAction() != 1 || (interfaceC2264271Dd83 = this.a.chapterJsEventManager) == null || interfaceC2264271Dd83.LIZ()) {
                                return false;
                            }
                            InterfaceC2264271Dd8 interfaceC2264271Dd84 = this.a.chapterJsEventManager;
                            if (interfaceC2264271Dd84 != null) {
                                interfaceC2264271Dd84.LIZIZ();
                            }
                            return true;
                        }
                    });
                }
            }
        } else {
            C19UK.LJIIIZ = null;
        }
        ViewExtensionFunctionsKt.onDebounceClick(500L, _$_findCachedViewById(R.id._0t__res_0x7f0aaea7), new ALambdaS932S0100000_48(this, 495));
        EventCenter.registerJsEventSubscriber("toggle_pull_down_close_gesture", this.pullDownCloseGestureEventSubscriber);
        EventCenter.registerJsEventSubscriber("douyin-item-analysis-popup-new-content-ready", this.lynxPopupReadyEventSubscriber);
    }

    public final void setBehavior(ViewPagerBottomSheetBehavior<View> viewPagerBottomSheetBehavior) {
        this.behavior = viewPagerBottomSheetBehavior;
    }

    public final void setMManagerContext(InterfaceC550250LbI interfaceC550250LbI) {
        this.mManagerContext = interfaceC550250LbI;
    }

    private final int getPositionByTabType(TabType tabType) {
        return this.showTabs.indexOf(tabType);
    }

    public final void setManagerContext(InterfaceC550250LbI bottomBarManagerContext) {
        Intrinsics.checkNotNullParameter(bottomBarManagerContext, "bottomBarManagerContext");
        this.mManagerContext = bottomBarManagerContext;
    }

    private final boolean isMyStory24BrowseRecord(Aweme aweme) {
        if (C21629519e6.LJJJZ(aweme) && C21629519e6.LJJJJLL(aweme)) {
            return true;
        }
        return false;
    }

    public final String getTabName(TabType tabType) {
        int i = C2264151Dcw.LIZ[tabType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return "creator_video_inspiration";
            }
            throw new NoWhenBranchMatchedException();
        }
        return "visitor_list";
    }

    public final TabType getTabTypeOnPosition(int i) {
        TabType tabType;
        List<TabType> list = this.showTabs;
        if (i >= 0 && i < list.size()) {
            tabType = list.get(i);
        } else {
            tabType = TabType.BROWSE_RECORD;
        }
        return tabType;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        initHeight();
        ViewPagerBottomSheetBehavior<View> viewPagerBottomSheetBehavior = this.behavior;
        if (viewPagerBottomSheetBehavior != null) {
            viewPagerBottomSheetBehavior.setPeekHeight(this.panelHeight);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        if (context != null) {
            DialogShowingManager.Companion.getInstance(context).setVideoAnalPanelShowing(true);
        }
        return new ViewPagerBottomSheetDialog(requireContext(), R.style.__res_0x7f120743);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRefreshPostReachModuleEvent(C470480IQh event) {
        C547910LUc viewModel;
        MutableLiveData<VideoItemParams> mutableLiveData;
        VideoItemParams value;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC550250LbI interfaceC550250LbI = this.mManagerContext;
        if (interfaceC550250LbI == null || (viewModel = interfaceC550250LbI.getViewModel()) == null || (mutableLiveData = viewModel.c) == null || (value = mutableLiveData.getValue()) == null || (aweme = value.getAweme()) == null || !Intrinsics.areEqual(event.LIZ, aweme.getAid())) {
            return;
        }
        C19512111Fk.LIZIZ.getProfileWeakPostAbility().LIZIZ(aweme);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Context context = getContext();
        int selectedTabPosition = 0;
        if (context != null) {
            DialogShowingManager.Companion.getInstance(context).setVideoAnalPanelShowing(false);
        }
        DuxTabLayout duxTabLayout = (DuxTabLayout) _$_findCachedViewById(R.id._0ub_res_0x7f0aaeaa);
        if (duxTabLayout != null) {
            selectedTabPosition = duxTabLayout.getSelectedTabPosition();
        }
        TabType tabTypeOnPosition = getTabTypeOnPosition(selectedTabPosition);
        Long l = this.tabStartTimeMap.get(tabTypeOnPosition);
        long jCurrentTimeMillis = 0;
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 0) {
                jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
            }
        }
        tabDurationMob(getTabName(tabTypeOnPosition), jCurrentTimeMillis);
    }

    public final boolean hitInReportedSet(Aweme aweme, InterfaceC550250LbI interfaceC550250LbI) {
        String itemStatusCacheKey = getItemStatusCacheKey(aweme, interfaceC550250LbI);
        if (itemStatusCacheKey == null) {
            return false;
        }
        Set<String> set = PostReachModuleManager.LJ;
        return PostReachModuleManager.LJFF.contains(itemStatusCacheKey);
    }

    public final void addToReportedSet(Aweme aweme, InterfaceC550250LbI interfaceC550250LbI) {
        String itemStatusCacheKey = getItemStatusCacheKey(aweme, interfaceC550250LbI);
        if (itemStatusCacheKey == null) {
            return;
        }
        try {
            Set<String> set = PostReachModuleManager.LJ;
            PostReachModuleManager.LJFF.add(itemStatusCacheKey);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid28.vid217", "atrep12se", "java/lang/Exception", ProfileManager.VERSION);
            Set<String> set2 = PostReachModuleManager.LJ;
            PostReachModuleManager.LJFF.clear();
            ALog.e("PostReachModuleManager", "addToReportedSet exception: itemKey=".concat(itemStatusCacheKey), e);
        }
    }

    public final boolean enableBizPopupFreqReport(Aweme aweme, InterfaceC550250LbI managerContext) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        Set<String> set = PostReachModuleManager.LJ;
        BottomToolBar bottomToolBarLIZ = C2264171Dcy.LIZ(aweme, managerContext);
        if (bottomToolBarLIZ == null || bottomToolBarLIZ.getBanBackupAndExit() == 1 || C0G0D.LJI(Integer.valueOf(bottomToolBarLIZ.getPopupNumThreshold())) <= 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f12016c);
        }
        initEventManager();
        initData();
        initHeight();
        initListener();
        initPager();
        setTabLayoutStyle();
        InterfaceC550250LbI interfaceC550250LbI = this.mManagerContext;
        if (interfaceC550250LbI != null) {
            this.postReachModuleManager = new PostReachModuleManager(interfaceC550250LbI);
        }
    }

    public final String getItemStatusCacheKey(Aweme aweme, InterfaceC550250LbI interfaceC550250LbI) {
        String aid = aweme.getAid();
        if (aid == null) {
            return null;
        }
        Set<String> set = PostReachModuleManager.LJ;
        BottomToolBar bottomToolBarLIZ = C2264171Dcy.LIZ(aweme, interfaceC550250LbI);
        if (bottomToolBarLIZ == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Popup_");
        sb.append(aid);
        sb.append('_');
        sb.append(bottomToolBarLIZ.getSource());
        sb.append('_');
        sb.append(bottomToolBarLIZ.getId());
        sb.append('_');
        sb.append(bottomToolBarLIZ.getUniqueId());
        return StringBuilderCache.release(sb);
    }

    public final void tabDurationMob(String str, long j) {
        String enterFrom;
        Aweme aweme;
        String str2;
        C547910LUc viewModel;
        MutableLiveData<VideoItemParams> mutableLiveData;
        VideoItemParams value;
        if (j <= 0) {
            return;
        }
        InterfaceC550250LbI interfaceC550250LbI = this.mManagerContext;
        if (interfaceC550250LbI == null || (enterFrom = interfaceC550250LbI.getEnterFrom(true)) == null) {
            enterFrom = "";
        }
        InterfaceC550250LbI interfaceC550250LbI2 = this.mManagerContext;
        if (interfaceC550250LbI2 != null && (viewModel = interfaceC550250LbI2.getViewModel()) != null && (mutableLiveData = viewModel.c) != null && (value = mutableLiveData.getValue()) != null) {
            aweme = value.getAweme();
        } else {
            aweme = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        if (aweme != null) {
            eventMapBuilderNewBuilder.appendParam("item_id", aweme.getAid());
            if (C21629519e6.LJJJIL(aweme)) {
                str2 = "picture";
            } else {
                str2 = UGCMonitor.TYPE_VIDEO;
            }
            eventMapBuilderNewBuilder.appendParam("item_type", str2);
            eventMapBuilderNewBuilder.appendParam("duration", j);
            eventMapBuilderNewBuilder.appendParam("tab", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("inner_panel_stay_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.videoanalyzeentrance.VideoAnalyzeContainerBottomFragment", "com.ss.android.ugc.aweme.videoanalyzeentrance.VideoAnalyzeContainerBottomFragment", "tabDurationMob", "(Ljava/lang/String;J)V", "0");
    }

    public final void tabShowMob(String str, boolean z) {
        String enterFrom;
        Aweme aweme;
        String str2;
        C547910LUc viewModel;
        MutableLiveData<VideoItemParams> mutableLiveData;
        VideoItemParams value;
        InterfaceC550250LbI interfaceC550250LbI = this.mManagerContext;
        if (interfaceC550250LbI == null || (enterFrom = interfaceC550250LbI.getEnterFrom(true)) == null) {
            enterFrom = "";
        }
        InterfaceC550250LbI interfaceC550250LbI2 = this.mManagerContext;
        if (interfaceC550250LbI2 != null && (viewModel = interfaceC550250LbI2.getViewModel()) != null && (mutableLiveData = viewModel.c) != null && (value = mutableLiveData.getValue()) != null) {
            aweme = value.getAweme();
        } else {
            aweme = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        if (aweme != null) {
            eventMapBuilderNewBuilder.appendParam("item_id", aweme.getAid());
            if (C21629519e6.LJJJIL(aweme)) {
                str2 = "picture";
            } else {
                str2 = UGCMonitor.TYPE_VIDEO;
            }
            eventMapBuilderNewBuilder.appendParam("item_type", str2);
            eventMapBuilderNewBuilder.appendParam("is_default", z ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("tab", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("inner_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.videoanalyzeentrance.VideoAnalyzeContainerBottomFragment", "com.ss.android.ugc.aweme.videoanalyzeentrance.VideoAnalyzeContainerBottomFragment", "tabShowMob", "(Ljava/lang/String;Z)V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        EventBusWrapper.register(this);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0b58, viewGroup, false);
    }

    public final void updateBrowseRecordTabTitle(Aweme aweme, long j, long j2) {
        String browseRecordTabTitle = getBrowseRecordTabTitle(aweme, j, j2);
        DuxTabLayout.Tab tabLJIIJ = ((DuxTabLayout) _$_findCachedViewById(R.id._0ub_res_0x7f0aaeaa)).LJIIJ(getPositionByTabType(TabType.BROWSE_RECORD));
        if (tabLJIIJ != null) {
            tabLJIIJ.LIZJ = browseRecordTabTitle;
            tabLJIIJ.LIZJ();
        }
    }

    public final String getBrowseRecordTabTitle(Aweme aweme, long j, long j2) {
        Context context = getContext();
        if (context == null) {
            return "";
        }
        if (isMyStory24BrowseRecord(aweme)) {
            j = j2;
        }
        String string = context.getString(R.string.__res_0x7f11243e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{C1HGI.LIZIZ(j)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void reportPopupShow(final Aweme aweme, final String str, final InterfaceC550250LbI interfaceC550250LbI) {
        Integer numValueOf;
        long jLongValue;
        String uid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportPopupShow: key=");
        sb.append(str);
        sb.append(", threshold=");
        Set<String> set = PostReachModuleManager.LJ;
        BottomToolBar bottomToolBarLIZ = C2264171Dcy.LIZ(aweme, interfaceC550250LbI);
        if (bottomToolBarLIZ != null) {
            numValueOf = Integer.valueOf(bottomToolBarLIZ.getPopupNumThreshold());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        Logger.d("PostReachModuleManager", StringBuilderCache.release(sb));
        final InterfaceC2264181Dcz recordAbility = C19512111Fk.LIZIZ.getRecordAbility();
        BottomToolBar bottomToolBarLIZ2 = C2264171Dcy.LIZ(aweme, interfaceC550250LbI);
        if (bottomToolBarLIZ2 != null) {
            String source = bottomToolBarLIZ2.getSource();
            String str2 = "";
            if (source == null) {
                source = "";
            }
            Long id = bottomToolBarLIZ2.getId();
            if (id != null) {
                jLongValue = id.longValue();
            } else {
                jLongValue = 0;
            }
            String disableExtra = bottomToolBarLIZ2.getDisableExtra();
            String fromUserId = aweme.getFromUserId();
            if (fromUserId == null) {
                fromUserId = "";
            }
            User author = aweme.getAuthor();
            if (author == null || (uid = author.getUid()) == null) {
                uid = "";
            }
            String aid = aweme.getAid();
            if (aid != null) {
                str2 = aid;
            }
            recordAbility.LJ(new C0GAW(jLongValue, source, "bottom_toolbar", "click", disableExtra, fromUserId, uid, str2), new C0GAV() { // from class: X.1Dd0
                @Override // X.C0GAV
                public final void onResult(boolean z) {
                    if (!z) {
                        return;
                    }
                    this.addToReportedSet(aweme, interfaceC550250LbI);
                    recordAbility.LIZLLL(str);
                    String aid2 = aweme.getAid();
                    if (aid2 != null) {
                        EventBusWrapper.post(new C19895612m7(aid2, true));
                    }
                }
            });
        }
    }
}
