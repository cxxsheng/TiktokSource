package com.ss.android.ugc.aweme.hotspot.channeldialog.view;

import X.C0XIR;
import X.C1309704xg;
import X.C1319400kKV;
import X.C1319440kKZ;
import X.C1319610kKq;
import X.C1320070kLa;
import X.C1394705Re;
import X.C14HE;
import X.C1EHU;
import X.C917803bZ;
import X.C920003bv;
import X.C939330aRU;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS165S0100000_28;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetDialog;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.hotspot.channeldialog.view.HotSpotChannelDialog;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class HotSpotChannelDialog extends BottomSheetDialogFragment {
    public static final C1319440kKZ Companion = new Object() { // from class: X.0kKZ
    };
    public long clickOpenTime;
    public View mBottomCover;
    public C1319400kKV mChannelDialogAdapter;
    public int mCurItem;
    public C939330aRU mRecommendWordAdapter;
    public RecyclerView mRecommendWordView;
    public List<? extends HotSearchItem> mRecommendWordsList;
    public DmtTabLayout mTabLayout;
    public ViewPager mViewPager;
    public C1319610kKq stateViewModel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy dialogShowingManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 304));
    public final Lazy mainViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 306));
    public final Lazy fopViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 305));
    public String actionType = "slide";
    public String lastTabName = "";
    public String hotSpotCreatorSecondTab = "";

    public final String getActionType() {
        return this.actionType;
    }

    public final String getHotSpotCreatorSecondTab() {
        return this.hotSpotCreatorSecondTab;
    }

    public final String getLastTabName() {
        return this.lastTabName;
    }

    public final View getMBottomCover() {
        return this.mBottomCover;
    }

    public final C1319400kKV getMChannelDialogAdapter() {
        return this.mChannelDialogAdapter;
    }

    public final int getMCurItem() {
        return this.mCurItem;
    }

    public final C939330aRU getMRecommendWordAdapter() {
        return this.mRecommendWordAdapter;
    }

    public final RecyclerView getMRecommendWordView() {
        return this.mRecommendWordView;
    }

    public final List<HotSearchItem> getMRecommendWordsList() {
        return this.mRecommendWordsList;
    }

    public final DmtTabLayout getMTabLayout() {
        return this.mTabLayout;
    }

    public final ViewPager getMViewPager() {
        return this.mViewPager;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @JvmStatic
    public static final HotSpotChannelDialog createHotSpotChannelDialog() {
        Companion.getClass();
        return new HotSpotChannelDialog();
    }

    public final DialogShowingManager getDialogShowingManager() {
        return (DialogShowingManager) this.dialogShowingManager$delegate.getValue();
    }

    public final C1320070kLa getFopViewModel() {
        return (C1320070kLa) this.fopViewModel$delegate.getValue();
    }

    public final HotSpotMainViewModel getMainViewModel() {
        return (HotSpotMainViewModel) this.mainViewModel$delegate.getValue();
    }

    public final C1319610kKq getStateViewModel() {
        C1319610kKq c1319610kKq = this.stateViewModel;
        if (c1319610kKq != null) {
            return c1319610kKq;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stateViewModel");
        return null;
    }

    private final double calculateDialogHeight() {
        double d;
        double d2;
        int iLIZ = C917803bZ.LIZ(getContext());
        int i = C14HE.LJIIL;
        if (C920003bv.LIZ.LJIIIIZZ) {
            d = iLIZ;
            d2 = 0.843d;
        } else {
            d = iLIZ;
            d2 = 0.835d;
        }
        return d * d2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        ViewGroup.LayoutParams layoutParams;
        super.onStart();
        setPeekHeight();
        ViewPager viewPager = this.mViewPager;
        if (viewPager != null && (layoutParams = viewPager.getLayoutParams()) != null) {
            layoutParams.height = (int) (calculateDialogHeight() - UnitUtils.dp2px(152.0d));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isDestroyed()) {
            DialogShowingManager dialogShowingManager = getDialogShowingManager();
            if (dialogShowingManager != null) {
                dialogShowingManager.setHotSpotDialogShowing(false);
            }
            getStateViewModel().Yk1(false);
            C1EHU.LIZ.clear();
        }
    }

    private final void initData() {
        getFopViewModel().z.observe(getViewLifecycleOwner(), new C1309704xg(new ALambdaS912S0100000_28(this, 153)));
        getMainViewModel().k.observe(this, new AObjectS165S0100000_28(this, 58));
        getStateViewModel().w.observe(getViewLifecycleOwner(), new C1309704xg(new ALambdaS912S0100000_28(this, 154)));
    }

    private final void setPeekHeight() {
        Object parent;
        CoordinatorLayout.LayoutParams layoutParams;
        View view;
        View view2 = getView();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams2 = view.getLayoutParams();
        }
        if (!(layoutParams2 instanceof CoordinatorLayout.LayoutParams) || (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) == null || !(layoutParams.getBehavior() instanceof ViewPagerBottomSheetBehavior)) {
            return;
        }
        CoordinatorLayout.Behavior behavior = layoutParams.getBehavior();
        Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior<android.view.View>");
        ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior = (ViewPagerBottomSheetBehavior) behavior;
        ViewPager viewPager = this.mViewPager;
        viewPagerBottomSheetBehavior.getClass();
        viewPager.addOnPageChangeListener(new C0XIR(viewPager, viewPagerBottomSheetBehavior));
        int iCalculateDialogHeight = (int) calculateDialogHeight();
        ((ViewGroup.MarginLayoutParams) layoutParams).height = iCalculateDialogHeight;
        viewPagerBottomSheetBehavior.setPeekHeight(iCalculateDialogHeight);
    }

    public final void setClickOpenTime(long j) {
        this.clickOpenTime = j;
    }

    public final void setHotSpotCreatorSecondTab(String str) {
        this.hotSpotCreatorSecondTab = str;
    }

    public final void setLastTabName(String str) {
        this.lastTabName = str;
    }

    public final void setMBottomCover(View view) {
        this.mBottomCover = view;
    }

    public final void setMChannelDialogAdapter(C1319400kKV c1319400kKV) {
        this.mChannelDialogAdapter = c1319400kKV;
    }

    public final void setMCurItem(int i) {
        this.mCurItem = i;
    }

    public final void setMRecommendWordAdapter(C939330aRU c939330aRU) {
        this.mRecommendWordAdapter = c939330aRU;
    }

    public final void setMRecommendWordView(RecyclerView recyclerView) {
        this.mRecommendWordView = recyclerView;
    }

    public final void setMRecommendWordsList(List<? extends HotSearchItem> list) {
        this.mRecommendWordsList = list;
    }

    public final void setMTabLayout(DmtTabLayout dmtTabLayout) {
        this.mTabLayout = dmtTabLayout;
    }

    public final void setMViewPager(ViewPager viewPager) {
        this.mViewPager = viewPager;
    }

    public final void setActionType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.actionType = str;
    }

    public final void setStateViewModel(C1319610kKq c1319610kKq) {
        Intrinsics.checkNotNullParameter(c1319610kKq, "<set-?>");
        this.stateViewModel = c1319610kKq;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        ViewPagerBottomSheetDialog viewPagerBottomSheetDialog = new ViewPagerBottomSheetDialog(context, getTheme());
        viewPagerBottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0kKU
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) throws Resources.NotFoundException {
                String mTabName;
                HotSpotBoardTabStruct hotSpotBoardTabStruct;
                long jCurrentTimeMillis = System.currentTimeMillis();
                FpsMonitorFactory.Companion.create("hotspot_channel_open_board").stop();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("dialogOpenTime", jCurrentTimeMillis - this.a.clickOpenTime);
                C1EHU.LIZ.getClass();
                eventMapBuilderNewBuilder.appendParam("recycledViewPoolSize", C1EHU.LJ);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_channel_dialog_open_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.channeldialog.view.HotSpotChannelDialog", "com.ss.android.ugc.aweme.hotspot.channeldialog.view.HotSpotChannelDialog$onCreateDialog$1", "onShow", "(Landroid/content/DialogInterface;)V", "0");
                this.a.getStateViewModel().Yk1(true);
                DialogShowingManager dialogShowingManager = this.a.getDialogShowingManager();
                if (dialogShowingManager != null) {
                    dialogShowingManager.setHotSpotDialogShowing(true);
                }
                ViewPager mViewPager = this.a.getMViewPager();
                if (mViewPager != null) {
                    mViewPager.setCurrentItem(this.a.getMCurItem(), false);
                }
                HotSpotChannelDialog hotSpotChannelDialog = this.a;
                List<HotSpotBoardTabStruct> list = hotSpotChannelDialog.getMainViewModel().g;
                if (list != null && (hotSpotBoardTabStruct = list.get(this.a.getMCurItem())) != null) {
                    mTabName = hotSpotBoardTabStruct.getMTabName();
                } else {
                    mTabName = null;
                }
                hotSpotChannelDialog.setLastTabName(mTabName);
            }
        });
        return viewPagerBottomSheetDialog;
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

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f12091a);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        setStateViewModel((C1319610kKq) ViewModelProviders.of(activity).get(C1319610kKq.class));
    }

    public final void resetRecommendWords(List<? extends HotSearchItem> list) {
        HotSpotBoardTabStruct hotSpotBoardTabStruct;
        if (list != null && !list.isEmpty()) {
            HotSearchItem hotSearchItem = (HotSearchItem) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            if (hotSearchItem != null && (hotSpotBoardTabStruct = hotSearchItem.channelInfo) != null && hotSpotBoardTabStruct.getMHideListName()) {
                return;
            }
            this.mRecommendWordsList = list;
            C939330aRU c939330aRU = this.mRecommendWordAdapter;
            if (c939330aRU != null && list != null && !list.isEmpty()) {
                c939330aRU.b = list;
                c939330aRU.notifyDataSetChanged();
            }
        }
    }

    public final void resetRecommendWordView(HotSearchItem hotSearchItem) {
        ViewGroup.LayoutParams layoutParams;
        CopyOnWriteArrayList<HotSearchItem> relatedWords;
        HotSpotBoardTabStruct hotSpotBoardTabStruct;
        ViewGroup.LayoutParams layoutParams2;
        if (hotSearchItem == null) {
            return;
        }
        if (hotSearchItem.getParentWord() != null || (((relatedWords = hotSearchItem.getRelatedWords()) != null && !relatedWords.isEmpty()) || ((hotSpotBoardTabStruct = hotSearchItem.channelInfo) != null && hotSpotBoardTabStruct.getMBoardType() == 1))) {
            ViewUtils.LJIILIIL(this.mRecommendWordView, 8);
            ViewPager viewPager = this.mViewPager;
            if (viewPager != null && (layoutParams = viewPager.getLayoutParams()) != null) {
                layoutParams.height = (int) (calculateDialogHeight() - UnitUtils.dp2px(117.0d));
                return;
            }
            return;
        }
        ViewUtils.LJIILIIL(this.mRecommendWordView, 0);
        ViewPager viewPager2 = this.mViewPager;
        if (viewPager2 == null || (layoutParams2 = viewPager2.getLayoutParams()) == null) {
            return;
        }
        layoutParams2.height = (int) (calculateDialogHeight() - UnitUtils.dp2px(152.0d));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        List<? extends HotSearchItem> list;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.mBottomCover = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b60);
        this.mViewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4t2_res_0x7f0ac7d1);
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        this.mChannelDialogAdapter = new C1319400kKV(childFragmentManager);
        ViewPager viewPager = this.mViewPager;
        if (viewPager != null) {
            viewPager.setOffscreenPageLimit(1);
        }
        ViewPager viewPager2 = this.mViewPager;
        if (viewPager2 != null) {
            viewPager2.setAdapter(this.mChannelDialogAdapter);
        }
        FpsMonitorFactory.Companion.create("hotspot_channel_viewpager").LJIIJ(this.mViewPager);
        ViewPager viewPager3 = this.mViewPager;
        if (viewPager3 != null) {
            viewPager3.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0kKW
                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(final int i) {
                    super.onPageSelected(i);
                    this.a.setActionType("click");
                    ViewPager mViewPager = this.a.getMViewPager();
                    if (mViewPager != null) {
                        final HotSpotChannelDialog hotSpotChannelDialog = this.a;
                        TimonTransmit.android_view_View_postDelayed(mViewPager, new Runnable() { // from class: X.0kKX
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String mTabName;
                                HotSpotBoardTabStruct hotSpotBoardTabStruct;
                                String eventType;
                                String hotEnterMethod;
                                String previousPage;
                                HotSpotBoardTabStruct hotSpotBoardTabStruct2;
                                if (!hotSpotChannelDialog.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.INITIALIZED)) {
                                    return;
                                }
                                String value = hotSpotChannelDialog.getStateViewModel().v.getValue();
                                FeedParam feedParam = hotSpotChannelDialog.getMainViewModel().j;
                                String actionType = hotSpotChannelDialog.getActionType();
                                String lastTabName = hotSpotChannelDialog.getLastTabName();
                                List<HotSpotBoardTabStruct> list2 = hotSpotChannelDialog.getMainViewModel().g;
                                String mTabName2 = null;
                                if (list2 != null && (hotSpotBoardTabStruct2 = list2.get(i)) != null) {
                                    mTabName = hotSpotBoardTabStruct2.getMTabName();
                                } else {
                                    mTabName = null;
                                }
                                String hotSpotCreatorSecondTab = hotSpotChannelDialog.getHotSpotCreatorSecondTab();
                                if (!TextUtils.equals(lastTabName, mTabName)) {
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    if (feedParam == null || (eventType = feedParam.getEventType()) == null) {
                                        eventType = "";
                                    }
                                    eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                                    if (feedParam != null) {
                                        hotEnterMethod = feedParam.getHotEnterMethod();
                                    } else {
                                        hotEnterMethod = null;
                                    }
                                    eventMapBuilderNewBuilder.appendParam("enter_method", hotEnterMethod);
                                    if (feedParam != null) {
                                        previousPage = feedParam.getPreviousPage();
                                    } else {
                                        previousPage = null;
                                    }
                                    eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
                                    eventMapBuilderNewBuilder.appendParam("trending_topic", value);
                                    eventMapBuilderNewBuilder.appendParam("action_type", actionType);
                                    eventMapBuilderNewBuilder.appendParam("from_tab_name", lastTabName);
                                    eventMapBuilderNewBuilder.appendParam("to_tab_name", mTabName);
                                    eventMapBuilderNewBuilder.appendParam("second_tab", hotSpotCreatorSecondTab);
                                    if (Intrinsics.areEqual(mTabName, "同城榜")) {
                                        eventMapBuilderNewBuilder.appendParam("city_code", C1006140cBF.LIZJ());
                                    }
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_board_change", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.HotSpotMobHelper", "com.ss.android.ugc.aweme.hotspot.HotSpotMobHelper", "reportTrendingBoardChangeEvent", "(Lcom/ss/android/ugc/aweme/feed/param/FeedParam;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                                }
                                HotSpotChannelDialog hotSpotChannelDialog2 = hotSpotChannelDialog;
                                List<HotSpotBoardTabStruct> list3 = hotSpotChannelDialog2.getMainViewModel().g;
                                if (list3 != null && (hotSpotBoardTabStruct = list3.get(i)) != null) {
                                    mTabName2 = hotSpotBoardTabStruct.getMTabName();
                                }
                                hotSpotChannelDialog2.setLastTabName(mTabName2);
                            }
                        }, 500L);
                    }
                }
            });
        }
        DmtTabLayout dmtTabLayout = (DmtTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wn6);
        this.mTabLayout = dmtTabLayout;
        if (dmtTabLayout != null) {
            dmtTabLayout.setCustomTabViewResId(R.layout.__res_0x7f0d15f0);
        }
        DmtTabLayout dmtTabLayout2 = this.mTabLayout;
        if (dmtTabLayout2 != null) {
            dmtTabLayout2.setupWithViewPager(this.mViewPager);
        }
        DmtTabLayout dmtTabLayout3 = this.mTabLayout;
        if (dmtTabLayout3 != null) {
            dmtTabLayout3.addOnTabSelectedListener(new DmtTabLayout.OnTabSelectedListener() { // from class: X.0kKY
                @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                public final void onTabReselected(DmtTabLayout.Tab tab) {
                }

                @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                public final void onTabUnselected(DmtTabLayout.Tab tab) {
                }

                @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                public final void onTabSelected(DmtTabLayout.Tab tab) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    this.a.setActionType("slide");
                    ViewPager mViewPager = this.a.getMViewPager();
                    if (mViewPager != null) {
                        mViewPager.setCurrentItem(tab.getPosition(), false);
                    }
                }
            });
        }
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.vng);
        this.mRecommendWordView = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        C1394705Re c1394705Re = new C1394705Re(0, UnitUtils.dp2px(12.0d));
        RecyclerView recyclerView2 = this.mRecommendWordView;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(c1394705Re);
        }
        if (this.mRecommendWordAdapter == null) {
            this.mRecommendWordAdapter = new C939330aRU(getMainViewModel());
        }
        RecyclerView recyclerView3 = this.mRecommendWordView;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.mRecommendWordAdapter);
        }
        C939330aRU c939330aRU = this.mRecommendWordAdapter;
        if (c939330aRU != null && (list = this.mRecommendWordsList) != null && !list.isEmpty()) {
            c939330aRU.b = list;
            c939330aRU.notifyDataSetChanged();
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.back_btn);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS40S0100000_2(this, 2330));
        }
        initData();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d15d3, viewGroup, false);
    }
}
