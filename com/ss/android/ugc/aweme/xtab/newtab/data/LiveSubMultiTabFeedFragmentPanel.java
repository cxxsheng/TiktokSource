package com.ss.android.ugc.aweme.xtab.newtab.data;

import X.C0APH;
import X.C1024360ced;
import X.C1231970i3U;
import X.C1318760kJT;
import X.C1351460lAD;
import X.C14HE;
import X.C1669240tQl;
import X.C19353610gt;
import X.C283910Axm;
import X.C513400Jy3;
import X.C904480ZTn;
import X.C928050a9I;
import X.C932210aG0;
import X.C932530aGW;
import X.C942140aW1;
import X.InterfaceC1968107ga;
import X.InterfaceC929420aBV;
import X.InterfaceC931920aFX;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.ui.SkyLightTouchEventFrameLayout;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.metrics.ShowVideoMetricsEvent;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.xtab.newtab.common.LiveSubMultiTabExtensionsFactory;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptEnhancedSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabSubFeedLoadMoreEmptyFix;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.aweme.xtab.singlefeed.AbsLiveTabExtensionsFactory$getMobDataContributor$1;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveSubMultiTabFeedFragmentPanel extends C1231970i3U implements InterfaceC929420aBV {
    public boolean C2;
    public boolean G2;
    public boolean H2;
    public int P2;
    public final LiveSubMultiTabExtensionsFactory b2;
    public ViewGroup g2;
    public SkyLightTouchEventFrameLayout p2;
    public View u2;
    public InterfaceC931920aFX v2;
    public C0APH x2;
    public boolean y2;

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isSkylightShowing() {
        return false;
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.InterfaceC929420aBV
    public final InterfaceC931920aFX nD() {
        return this.v2;
    }

    @Override // X.C1231970i3U
    public final void LLLLIL() {
        this.b2.getClass();
    }

    @Override // X.C1231970i3U
    public final void LLLLILI() {
        this.b2.getClass();
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // X.C1231970i3U
    public final boolean LLLFF() {
        this.b2.getClass();
        return super.LLLFF();
    }

    public final int LLLZLZ() {
        int height;
        View view = this.mTopSpace;
        if (view != null && (height = view.getHeight()) > 0) {
            return height;
        }
        return C14HE.LJIIJJI();
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handlePageResume() {
        this.G2 = LiveTabPerformanceOptSetting.LIZ(8);
        super.handlePageResume();
        this.G2 = false;
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isUnderMainTab() {
        this.b2.getClass();
        return super.isUnderMainTab();
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void checkLoadMore() {
        if (LiveTabPerformanceOptEnhancedSetting.LIZ().LJIIIIZZ()) {
            LLLZZ();
        } else {
            super.checkLoadMore();
            LLLZZ();
        }
    }

    @Override // X.C1231970i3U
    public final void LLLLLLZZ() {
        String str;
        super.LLLLLLZZ();
        LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_default_graph", ProfileManager.VERSION);
        C0APH c0aph = this.x2;
        if (c0aph == null || (str = c0aph.LIZJ) == null) {
            str = "";
        }
        linkedHashMap.put("tab_name", str);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("page_name", "homepage_tablive");
        linkedHashMap2.putAll(linkedHashMap);
        LiveChannelLogger.LJIIJJI("livesdk_tab_page_show", linkedHashMap2);
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void showLoadEmpty() {
        super.showLoadEmpty();
        String TAG = BaseListFragmentPanel.TAG;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sub tab showLoadEmpty mHasLoaded：");
        sb.append(this.P0);
        C932530aGW.LJ(TAG, StringBuilderCache.release(sb));
        if (this.P0) {
            DmtToast.makeNegativeToast(getContext(), R.string.__res_0x7f115289).show();
        }
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void showLoading() {
        String TAG = BaseListFragmentPanel.TAG;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sub tab showLoading mHasLoaded：");
        sb.append(this.P0);
        sb.append(", skipShowLoading: ");
        sb.append(this.y2);
        C932530aGW.LJ(TAG, StringBuilderCache.release(sb));
        if (this.y2) {
            this.y2 = false;
        } else {
            super.showLoading();
        }
    }

    @Override // X.C1231970i3U
    public final void LLLIZZ() {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        MutableLiveData<Integer> mutableLiveData;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ2;
        MutableLiveData<Boolean> mutableLiveData2;
        boolean z;
        super.LLLIZZ();
        InterfaceC931920aFX interfaceC931920aFX = this.v2;
        if (interfaceC931920aFX != null && (liveTabFeedCommonViewModelLIZ2 = interfaceC931920aFX.LIZ()) != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZ2.k) != null) {
            if (getCurrentIndex() == 0) {
                z = true;
            } else {
                z = false;
            }
            mutableLiveData2.setValue(Boolean.valueOf(z));
        }
        InterfaceC931920aFX interfaceC931920aFX2 = this.v2;
        if (interfaceC931920aFX2 != null && (liveTabFeedCommonViewModelLIZ = interfaceC931920aFX2.LIZ()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ.p) != null) {
            mutableLiveData.setValue(Integer.valueOf(getCurrentIndex()));
        }
        LLZ(getCurrentIndex());
    }

    public final void LLLZZ() {
        InterfaceC1968107ga interfaceC1968107ga;
        int iLIZJ = LiveTabPerformanceOptEnhancedSetting.LIZ().LIZJ();
        if (iLIZJ > 0 && this.mCurIndex >= this.mAdapter.getCount() - iLIZJ && (interfaceC1968107ga = this.mCheckLoadMoreListener) != null) {
            boolean zVE = interfaceC1968107ga.VE();
            String TAG = BaseListFragmentPanel.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkLoadMore mCurIndex：");
            sb.append(this.mCurIndex);
            sb.append("， loadMoreCount：");
            sb.append(iLIZJ);
            sb.append(", total:");
            sb.append(this.mAdapter.getCount());
            sb.append(", checkResult: ");
            sb.append(zVE);
            C932530aGW.LJ(TAG, StringBuilderCache.release(sb));
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void invokeSelectCallback(int i) {
        super.invokeSelectCallback(i);
        LLZ(i);
    }

    public final void LLZL(boolean z) {
        C283910Axm c283910Axm;
        DmtStatusView statusViewSafely = getStatusViewSafely(!LiveTabPerformanceOptSetting.LIZ(8));
        if ((statusViewSafely instanceof C283910Axm) && (c283910Axm = (C283910Axm) statusViewSafely) != null) {
            c283910Axm.LIZJ(LLLZLZ(), z);
        }
    }

    @Override // X.C1231970i3U
    public void onDislikeAwemeEvent(C1351460lAD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.onDislikeAwemeEvent(event);
        Activity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.hashCode();
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        super.showLoadMoreError(exc);
        if (!isViewValid()) {
            return;
        }
        DmtToast.makeNegativeToast(getContext(), R.string.__res_0x7f11853d).show();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveSubMultiTabFeedFragmentPanel(LiveSubMultiTabExtensionsFactory extensions) {
        super(new AbsLiveTabExtensionsFactory$getMobDataContributor$1(extensions).getEventType(), new AbsLiveTabExtensionsFactory$getMobDataContributor$1(extensions).getPageType());
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        extensions.getClass();
        this.b2 = extensions;
        this.C2 = true;
        this.P2 = 1;
    }

    public final void LLLZZIL(int i) {
        ShowVideoMetricsEvent showVideoMetricsEvent = new ShowVideoMetricsEvent();
        showVideoMetricsEvent.LIZJ = this.param.getEventType();
        showVideoMetricsEvent.LJIJJLI(getPageType(), this.mAdapter.getItem(i));
        this.param.getTabName();
        showVideoMetricsEvent.LJJIJLIJ = String.valueOf(i + 1);
        showVideoMetricsEvent.LJJIIJ = "full";
        showVideoMetricsEvent.post();
    }

    @Override // X.C1231970i3U
    public final void onLivePreviewPlayEventListener(C928050a9I event) {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        C904480ZTn<Boolean> c904480ZTn;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onLivePreviewPlayEventListener(event);
        if (C932210aG0.LIZLLL()) {
            InterfaceC931920aFX interfaceC931920aFX = this.v2;
            if (interfaceC931920aFX != null && (liveTabFeedCommonViewModelLIZ = interfaceC931920aFX.LIZ()) != null && (c904480ZTn = liveTabFeedCommonViewModelLIZ.d) != null) {
                c904480ZTn.postValue(Boolean.TRUE);
            }
            LLZILL("play_event");
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final DmtStatusView getStatusViewSafely(boolean z) {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        boolean zBooleanValue = false;
        if (this.G2) {
            z = false;
        }
        DmtStatusView statusViewSafely = super.getStatusViewSafely(z);
        if (statusViewSafely != null) {
            if (this.C2 && LiveTabPerformanceOptSetting.LIZ(8) && (statusViewSafely instanceof C283910Axm)) {
                this.C2 = false;
                InterfaceC931920aFX interfaceC931920aFX = this.v2;
                if (interfaceC931920aFX != null && (liveTabFeedCommonViewModelLIZ = interfaceC931920aFX.LIZ()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ.e) != null && (value = mutableLiveData.getValue()) != null) {
                    zBooleanValue = value.booleanValue();
                }
                ((C283910Axm) statusViewSafely).LIZJ(LLLZLZ(), !zBooleanValue);
            }
            return statusViewSafely;
        }
        return null;
    }

    public final void LLZ(int i) {
        C0APH c0aph;
        String str;
        String str2;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        MutableLiveData<Long> mutableLiveData;
        try {
            Aweme awemeByIndex = getAwemeByIndex(i);
            if (awemeByIndex != null) {
                Room roomLIZ = AwemeUtilsKt.LIZ(awemeByIndex);
                if (roomLIZ != null) {
                    long id = roomLIZ.getId();
                    InterfaceC931920aFX interfaceC931920aFX = this.v2;
                    if (interfaceC931920aFX != null && (liveTabFeedCommonViewModelLIZ = interfaceC931920aFX.LIZ()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ.q) != null) {
                        mutableLiveData.setValue(Long.valueOf(id));
                    }
                }
                Room roomLIZ2 = AwemeUtilsKt.LIZ(awemeByIndex);
                if (roomLIZ2 != null && roomLIZ2.isLiveTabPreviewBackup && !this.H2) {
                    this.H2 = true;
                    if (getActivity() != null && (c0aph = this.x2) != null && (str = c0aph.LIZJ) != null && str.length() > 0) {
                        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                        Activity activity = getActivity();
                        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
                        String string = getActivity().getString(R.string.__res_0x7f115288);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        Object[] objArr = new Object[1];
                        C0APH c0aph2 = this.x2;
                        if (c0aph2 == null || (str2 = c0aph2.LIZJ) == null) {
                            str2 = "";
                        }
                        objArr[0] = str2;
                        String str3 = String.format(string, Arrays.copyOf(objArr, 1));
                        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                        duxToastV2.LJFF(activity, new DuxToastContent.DuxToastTextContent(str3), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xt.new10.dat.liv753", "pocufeaw", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LLZILL(String str) {
        C0APH c0aph;
        VerticalViewPager verticalViewPager;
        Integer numValueOf;
        if (LiveTabPerformanceOptEnhancedSetting.LIZ().LIZ() && (c0aph = this.x2) != null && c0aph.LIZ == C932210aG0.LJIIIZ.LIZ && (verticalViewPager = this.mViewPager) != null && verticalViewPager.getOffscreenPageLimit() == 0) {
            String TAG = BaseListFragmentPanel.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("restoreViewPagerLimit before ");
            VerticalViewPager viewPager = getViewPager();
            Integer numValueOf2 = null;
            if (viewPager != null) {
                numValueOf = Integer.valueOf(viewPager.getOffscreenPageLimit());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", trigger:");
            sb.append(str);
            C932530aGW.LJ(TAG, StringBuilderCache.release(sb));
            VerticalViewPager viewPager2 = getViewPager();
            if (viewPager2 != null) {
                C942140aW1.LIZ(viewPager2, this.P2);
            }
            VerticalViewPager viewPager3 = getViewPager();
            if (viewPager3 != null) {
                viewPager3.setHeightNeeded(2.0f);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("restoreViewPagerLimit end ");
            VerticalViewPager viewPager4 = getViewPager();
            if (viewPager4 != null) {
                numValueOf2 = Integer.valueOf(viewPager4.getOffscreenPageLimit());
            }
            sb2.append(numValueOf2);
            sb2.append(' ');
            C932530aGW.LJ(TAG, StringBuilderCache.release(sb2));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onAttach(Activity activity, Fragment fragment) throws Exception {
        HashMap<String, String> extra = getFeedParamP().getExtra();
        if (extra != null) {
            extra.put("feed_params_tab_label", this.b2.b);
        }
        super.onAttach(activity, fragment);
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
        super.onLoadMoreResult(list, z);
        LLZILL("onLoadMoreResult");
        if (LiveTabSubFeedLoadMoreEmptyFix.LIZ()) {
            if (!z) {
                LoadMoreFrameLayout loadMoreFrameLayout = this.mLoadMoreLayout;
                if (loadMoreFrameLayout != null) {
                    loadMoreFrameLayout.LJIIJJI();
                    return;
                }
                return;
            }
            LoadMoreFrameLayout loadMoreFrameLayout2 = this.mLoadMoreLayout;
            if (loadMoreFrameLayout2 == null) {
                return;
            }
            loadMoreFrameLayout2.LJIIIZ();
        }
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void onRefreshResult(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        LiveSubMultiTabExtensionsFactory liveSubMultiTabExtensionsFactory = this.b2;
        liveSubMultiTabExtensionsFactory.getClass();
        C19353610gt.LIZJ(new AbsLiveTabExtensionsFactory$getMobDataContributor$1(liveSubMultiTabExtensionsFactory).getEventType()).LJII(list.size());
        if (LiveTabPerformanceOptEnhancedSetting.LIZ().LIZIZ()) {
            this.G2 = !Lists.isEmpty(list);
        }
        super.onRefreshResult(list, z);
        if (LiveTabSubFeedLoadMoreEmptyFix.LIZ()) {
            if (!z) {
                LoadMoreFrameLayout loadMoreFrameLayout = this.mLoadMoreLayout;
                if (loadMoreFrameLayout != null) {
                    loadMoreFrameLayout.LJIIJJI();
                }
            } else {
                LoadMoreFrameLayout loadMoreFrameLayout2 = this.mLoadMoreLayout;
                if (loadMoreFrameLayout2 != null) {
                    loadMoreFrameLayout2.LJIIIZ();
                }
            }
        }
        this.G2 = false;
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ2;
        MutableLiveData<Boolean> mutableLiveData2;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ3;
        MutableLiveData<Integer> mutableLiveData3;
        Integer numValueOf;
        super.onViewCreated(view, bundle);
        if (view != null && getContext() != null) {
            this.g2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ij2);
            this.p2 = (SkyLightTouchEventFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r0k);
            this.u2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.byq);
        }
        this.mViewPager.setBackgroundResource(R.color.ConstBGInverse);
        this.mViewPager.LJFF(new ViewPager.OnPageChangeListener() { // from class: X.0aHl
            public boolean a;
            public int b;
            public int c;

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                this.c = i;
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ4;
                MutableLiveData<Long> mutableLiveData4;
                Long lValueOf;
                InterfaceC931920aFX interfaceC931920aFX;
                LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ5;
                MutableLiveData<Integer> mutableLiveData5;
                InterfaceC931920aFX interfaceC931920aFX2;
                LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ6;
                MutableLiveData<Long> mutableLiveData6;
                LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ7;
                MutableLiveData<Integer> mutableLiveData7;
                LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ8;
                MutableLiveData<Boolean> mutableLiveData8;
                boolean z;
                this.d.LLLZZIL(i);
                this.b = i;
                String str = BaseListFragmentPanel.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-1224998489(...)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPageSelected ");
                sb.append(this.b);
                C932530aGW.LJ(str, StringBuilderCache.release(sb));
                InterfaceC931920aFX interfaceC931920aFX3 = this.d.v2;
                if (interfaceC931920aFX3 != null && (liveTabFeedCommonViewModelLIZ8 = interfaceC931920aFX3.LIZ()) != null && (mutableLiveData8 = liveTabFeedCommonViewModelLIZ8.k) != null) {
                    if (this.b == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mutableLiveData8.setValue(Boolean.valueOf(z));
                }
                InterfaceC931920aFX interfaceC931920aFX4 = this.d.v2;
                if (interfaceC931920aFX4 != null && (liveTabFeedCommonViewModelLIZ7 = interfaceC931920aFX4.LIZ()) != null && (mutableLiveData7 = liveTabFeedCommonViewModelLIZ7.p) != null) {
                    mutableLiveData7.setValue(Integer.valueOf(i));
                }
                if (LiveTabPerformanceOptSetting.LIZ(4) && i > 2 && (interfaceC931920aFX = this.d.v2) != null && (liveTabFeedCommonViewModelLIZ5 = interfaceC931920aFX.LIZ()) != null && (mutableLiveData5 = liveTabFeedCommonViewModelLIZ5.l) != null) {
                    Integer value = mutableLiveData5.getValue();
                    int i2 = C932210aG0.LJIIIZ.LIZ;
                    if (value != null && value.intValue() == i2 && (interfaceC931920aFX2 = this.d.v2) != null && (liveTabFeedCommonViewModelLIZ6 = interfaceC931920aFX2.LIZ()) != null && (mutableLiveData6 = liveTabFeedCommonViewModelLIZ6.z) != null) {
                        mutableLiveData6.setValue(-1L);
                    }
                }
                this.d.LLZ(i);
                InterfaceC931920aFX interfaceC931920aFX5 = this.d.v2;
                if (interfaceC931920aFX5 != null && (liveTabFeedCommonViewModelLIZ4 = interfaceC931920aFX5.LIZ()) != null && (mutableLiveData4 = liveTabFeedCommonViewModelLIZ4.x) != null) {
                    Long value2 = mutableLiveData4.getValue();
                    if (value2 != null) {
                        lValueOf = Long.valueOf(value2.longValue() + 1);
                    } else {
                        lValueOf = null;
                    }
                    mutableLiveData4.setValue(lValueOf);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                if (this.b == 0) {
                    this.b = i;
                }
                if (this.c == 1) {
                    this.d.LLZILL("onPageScrolled");
                }
                if (this.a) {
                    return;
                }
                this.a = true;
                this.d.LLLZZIL(i);
                if (this.d.mViewPager.getChildCount() > 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.d.mViewPager, 0).getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0aHm
                        @Override // android.view.ViewTreeObserver.OnPreDrawListener
                        public final boolean onPreDraw() {
                            OnPreDrawLancet.cancelCount = 0;
                            return true;
                        }
                    });
                }
            }
        });
        if (LiveTabPerformanceOptEnhancedSetting.LIZ().LIZ()) {
            C0APH c0aph = this.x2;
            int offscreenPageLimit = 1;
            if (c0aph != null && c0aph.LIZ == C932210aG0.LJIIIZ.LIZ) {
                String TAG = BaseListFragmentPanel.TAG;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setViewPagerLimit mOffscreenPageLimit before ");
                VerticalViewPager viewPager = getViewPager();
                Integer numValueOf2 = null;
                if (viewPager != null) {
                    numValueOf = Integer.valueOf(viewPager.getOffscreenPageLimit());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                C932530aGW.LJ(TAG, StringBuilderCache.release(sb));
                VerticalViewPager viewPager2 = getViewPager();
                if (viewPager2 != null) {
                    offscreenPageLimit = viewPager2.getOffscreenPageLimit();
                }
                this.P2 = offscreenPageLimit;
                VerticalViewPager viewPager3 = getViewPager();
                if (viewPager3 != null) {
                    C942140aW1.LIZ(viewPager3, 0);
                }
                VerticalViewPager viewPager4 = getViewPager();
                if (viewPager4 != null) {
                    viewPager4.setHeightNeeded(1.0f);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setViewPagerLimit mOffscreenPageLimit end ");
                VerticalViewPager viewPager5 = getViewPager();
                if (viewPager5 != null) {
                    numValueOf2 = Integer.valueOf(viewPager5.getOffscreenPageLimit());
                }
                sb2.append(numValueOf2);
                C932530aGW.LJ(TAG, StringBuilderCache.release(sb2));
            }
        }
        C1318760kJT.Yk1(C1669240tQl.LIZ(getFragment(), getFragment()), getFragment());
        EventBusWrapper.register(this);
        InterfaceC931920aFX interfaceC931920aFX = this.v2;
        if (interfaceC931920aFX != null && (liveTabFeedCommonViewModelLIZ3 = interfaceC931920aFX.LIZ()) != null && (mutableLiveData3 = liveTabFeedCommonViewModelLIZ3.f) != null) {
            mutableLiveData3.setValue(Integer.valueOf(LLLZLZ()));
        }
        InterfaceC931920aFX interfaceC931920aFX2 = this.v2;
        if (interfaceC931920aFX2 != null && (liveTabFeedCommonViewModelLIZ2 = interfaceC931920aFX2.LIZ()) != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZ2.e) != null) {
            mutableLiveData2.observe(getFragment(), new C513400Jy3(new ALambdaS906S0100000_22(this, OpenOptimizeTakePhotoMaxW.OPTION_W)));
        }
        InterfaceC931920aFX interfaceC931920aFX3 = this.v2;
        if (interfaceC931920aFX3 != null && (liveTabFeedCommonViewModelLIZ = interfaceC931920aFX3.LIZ()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ.j) != null) {
            mutableLiveData.observe(getFragment(), new C513400Jy3(new ALambdaS906S0100000_22(this, 721)));
        }
    }
}
