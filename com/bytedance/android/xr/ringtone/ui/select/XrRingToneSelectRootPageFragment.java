package com.bytedance.android.xr.ringtone.ui.select;

import X.C1305104ww;
import X.C1369710lde;
import X.C1374850llw;
import X.C1820090xM4;
import X.C1825870xVO;
import X.C1828160xZ5;
import X.InterfaceC1817040xH9;
import X.InterfaceC1819490xL6;
import X.InterfaceC1828280xZH;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.ringtone.XrRingToneManager;
import com.bytedance.android.xr.ringtone.ui.XrBaseRingToneDlgFragment;
import com.bytedance.android.xr.ringtone.ui.XrBaseRingToneInnerDlg;
import com.bytedance.android.xr.ringtone.ui.XrRingToneSelectRootPageDlg;
import com.bytedance.android.xr.ringtone.ui.select.XrRingTonePageType;
import com.bytedance.android.xr.ringtone.ui.select.XrRingToneSelectRootPageFragment;
import com.bytedance.android.xr.ringtone.ui.select.page.XrRingToneBasePageFragment;
import com.bytedance.android.xr.ringtone.ui.select.page.XrRingToneSearchPage;
import com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneBasePageViewModel;
import com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneCollectPageViewModel;
import com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneHistoryPageViewModel;
import com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneHotPageViewModel;
import com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneRecommendPageViewModel;
import com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneMediatorViewModel;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.model.JumpRingToneParams;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import defpackage.v2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class XrRingToneSelectRootPageFragment extends XrBaseRingToneDlgFragment implements InterfaceC1828280xZH {
    public static final C1825870xVO Companion = new Object() { // from class: X.0xVO
    };
    public View btnResetDefaultMusic;
    public View btnSearch;
    public View exitSearchBtn;
    public XrRingToneMediatorViewModel mediatorViewModel;
    public View normalPageContainer;
    public JumpRingToneParams params;
    public EditText searchEtView;
    public XrRingToneSearchPage searchPage;
    public ViewGroup searchPageContainer;
    public StyleTabLayout tabLayout;
    public ViewPager viewPager;
    public List<XrRingTonePageType> tabList = new ArrayList();
    public List<Fragment> fragmentList = new ArrayList();

    @Override // com.bytedance.android.xr.ringtone.ui.XrBaseRingToneDlgFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/xr/ringtone/ui/select/XrRingToneSelectRootPageFragment";
    }

    @Override // com.bytedance.android.xr.ringtone.ui.XrBaseRingToneDlgFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "XrRingToneSelectRootPageFragment";
    }

    @Override // com.bytedance.android.xr.ringtone.ui.XrBaseRingToneDlgFragment
    public int layoutResId() {
        return R.layout.__res_0x7f0d4568;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        XrRingToneMediatorViewModel xrRingToneMediatorViewModel = this.mediatorViewModel;
        if (xrRingToneMediatorViewModel != null) {
            xrRingToneMediatorViewModel.pause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        XrRingToneMediatorViewModel xrRingToneMediatorViewModel = this.mediatorViewModel;
        if (xrRingToneMediatorViewModel != null) {
            xrRingToneMediatorViewModel.al1();
        }
    }

    private final void initObservers() {
        MutableLiveData mutableLiveData;
        XrRingToneMediatorViewModel xrRingToneMediatorViewModel = this.mediatorViewModel;
        if (xrRingToneMediatorViewModel != null && (mutableLiveData = xrRingToneMediatorViewModel.e) != null) {
            mutableLiveData.observe(this, new C1305104ww(new ALambdaS920S0100000_36(this, 57)));
        }
    }

    @Override // com.bytedance.android.xr.ringtone.ui.XrBaseRingToneDlgFragment
    public XrBaseRingToneInnerDlg dialog() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        XrRingToneSelectRootPageDlg xrRingToneSelectRootPageDlg = new XrRingToneSelectRootPageDlg(contextRequireContext);
        Window window = xrRingToneSelectRootPageDlg.getWindow();
        if (window != null) {
            window.setSoftInputMode(48);
        }
        return xrRingToneSelectRootPageDlg;
    }

    @Override // X.InterfaceC1828280xZH
    public ViewGroup getDecorView() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(requireActivity().getWindow());
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
    }

    private final void initSearchView() {
        EditText editText = this.searchEtView;
        if (editText != null) {
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0xYz
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    XrRingToneMediatorViewModel xrRingToneMediatorViewModel;
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("search view focus change ");
                    sb.append(z);
                    xrRtcLogger.LJI("XrRingToneSelectRootPageFragment", StringBuilderCache.release(sb));
                    if (z) {
                        XrRingToneMediatorViewModel xrRingToneMediatorViewModel2 = this.a.mediatorViewModel;
                        if (xrRingToneMediatorViewModel2 != null) {
                            XrRingTonePageType pageType = XrRingTonePageType.SEARCH;
                            Intrinsics.checkNotNullParameter(pageType, "pageType");
                            xrRingToneMediatorViewModel2.d.setValue(pageType);
                            return;
                        }
                        return;
                    }
                    XrRingToneSelectRootPageFragment xrRingToneSelectRootPageFragment = this.a;
                    StyleTabLayout styleTabLayout = xrRingToneSelectRootPageFragment.tabLayout;
                    if (styleTabLayout != null && (xrRingToneMediatorViewModel = xrRingToneSelectRootPageFragment.mediatorViewModel) != null) {
                        XrRingTonePageType pageType2 = xrRingToneSelectRootPageFragment.tabList.get(styleTabLayout.getSelectedTabPosition());
                        Intrinsics.checkNotNullParameter(pageType2, "pageType");
                        xrRingToneMediatorViewModel.d.setValue(pageType2);
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    }
                    XrRingToneMediatorViewModel xrRingToneMediatorViewModel3 = this.a.mediatorViewModel;
                    if (xrRingToneMediatorViewModel3 == null) {
                        return;
                    }
                    XrRingTonePageType pageType3 = XrRingTonePageType.UNKNOWN;
                    Intrinsics.checkNotNullParameter(pageType3, "pageType");
                    xrRingToneMediatorViewModel3.d.setValue(pageType3);
                }
            });
        }
        View view = this.exitSearchBtn;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 1009));
        }
        View view2 = this.btnSearch;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 1010));
        }
    }

    private final void initTabAndViews() {
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
        if (interfaceC1817040xH9LJ != null && interfaceC1817040xH9LJ.isPersonalRecommendOn()) {
            this.tabList.add(XrRingTonePageType.RECOMMEND);
            this.fragmentList.add(new XrRingToneBasePageFragment() { // from class: X.0xZE
                @Override // com.bytedance.android.xr.ringtone.ui.select.page.XrRingToneBasePageFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneFullName() {
                    return "com/bytedance/android/xr/ringtone/ui/select/page/XrRingToneRecommendPageFragment";
                }

                @Override // com.bytedance.android.xr.ringtone.ui.select.page.XrRingToneBasePageFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneSimpleName() {
                    return "XrRingToneRecommendPageFragment";
                }

                @Override // com.bytedance.android.xr.ringtone.ui.select.page.XrRingToneBasePageFragment
                public final Class<? extends XrRingToneBasePageViewModel> wV() {
                    return XrRingToneRecommendPageViewModel.class;
                }
            });
        }
        this.tabList.add(XrRingTonePageType.HOT);
        this.tabList.add(XrRingTonePageType.COLLECT);
        this.tabList.add(XrRingTonePageType.HISTORY);
        this.fragmentList.add(new XrRingToneBasePageFragment() { // from class: X.0xZD
            @Override // com.bytedance.android.xr.ringtone.ui.select.page.XrRingToneBasePageFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/bytedance/android/xr/ringtone/ui/select/page/XrRingToneHotPageFragment";
            }

            @Override // com.bytedance.android.xr.ringtone.ui.select.page.XrRingToneBasePageFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "XrRingToneHotPageFragment";
            }

            @Override // com.bytedance.android.xr.ringtone.ui.select.page.XrRingToneBasePageFragment
            public final Class<? extends XrRingToneBasePageViewModel> wV() {
                return XrRingToneHotPageViewModel.class;
            }
        });
        this.fragmentList.add(new XrRingToneBasePageFragment() { // from class: X.0xZB
            @Override // com.bytedance.android.xr.ringtone.ui.select.page.XrRingToneBasePageFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/bytedance/android/xr/ringtone/ui/select/page/XrRingToneCollectPageFragment";
            }

            @Override // com.bytedance.android.xr.ringtone.ui.select.page.XrRingToneBasePageFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "XrRingToneCollectPageFragment";
            }

            @Override // com.bytedance.android.xr.ringtone.ui.select.page.XrRingToneBasePageFragment
            public final Class<? extends XrRingToneBasePageViewModel> wV() {
                return XrRingToneCollectPageViewModel.class;
            }
        });
        this.fragmentList.add(new XrRingToneBasePageFragment() { // from class: X.0xZC
            @Override // com.bytedance.android.xr.ringtone.ui.select.page.XrRingToneBasePageFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/bytedance/android/xr/ringtone/ui/select/page/XrRingToneHistoryPageFragment";
            }

            @Override // com.bytedance.android.xr.ringtone.ui.select.page.XrRingToneBasePageFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "XrRingToneHistoryPageFragment";
            }

            @Override // com.bytedance.android.xr.ringtone.ui.select.page.XrRingToneBasePageFragment
            public final Class<? extends XrRingToneBasePageViewModel> wV() {
                return XrRingToneHistoryPageViewModel.class;
            }
        });
    }

    private final void initTabs() throws Resources.NotFoundException {
        Context context;
        final StyleTabLayout styleTabLayout = this.tabLayout;
        if (styleTabLayout == null || (context = getContext()) == null) {
            return;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f062546);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f062547);
        int iDp = (int) UExKt.dp(10);
        final int i = 0;
        for (Object obj : this.tabList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1369710lde c1369710lde = new C1369710lde(context, 0);
            c1369710lde.setPadding(iDp, 0, iDp, 0);
            c1369710lde.setText(((XrRingTonePageType) obj).getTitleResId());
            c1369710lde.f = 15.0f;
            c1369710lde.g = 15.0f;
            c1369710lde.setUnSelectColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
            c1369710lde.setSelectColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1369710lde, new View.OnClickListener() { // from class: X.0GcI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC423470GcI.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC423470GcI viewOnClickListenerC423470GcI, View view) {
                    String simpleName;
                    StyleTabLayout styleTabLayout2 = styleTabLayout;
                    styleTabLayout2.selectTab(styleTabLayout2.getTabAt(i));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC423470GcI.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.x.ringtone.ui.sel2.XrRingToneSelectRootPageFragment$initTabs$1$1", "com_bytedance_android_xr_ringtone_ui_select_XrRingToneSelectRootPageFragment$initTabs$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            C1374850llw c1374850llwNewTab = styleTabLayout.newTab();
            c1374850llwNewTab.LJ = c1369710lde;
            c1374850llwNewTab.LIZJ();
            styleTabLayout.addTab(c1374850llwNewTab);
            i = i2;
        }
        styleTabLayout.setTabMargin(0);
    }

    private final void logPanelShow() {
        String enterFrom;
        String enterMethod;
        String ringtoneSetPanelEnterMethod;
        String toUserId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        JumpRingToneParams jumpRingToneParams = this.params;
        String str = "";
        if (jumpRingToneParams == null || (enterFrom = jumpRingToneParams.getEnterFrom()) == null) {
            enterFrom = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        JumpRingToneParams jumpRingToneParams2 = this.params;
        if (jumpRingToneParams2 == null || (enterMethod = jumpRingToneParams2.getEnterMethod()) == null) {
            enterMethod = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        JumpRingToneParams jumpRingToneParams3 = this.params;
        if (jumpRingToneParams3 != null && (toUserId = jumpRingToneParams3.getToUserId()) != null) {
            str = toUserId;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", str);
        JumpRingToneParams jumpRingToneParams4 = this.params;
        String ringtoneSetPanelEnterFrom = null;
        if (jumpRingToneParams4 != null) {
            ringtoneSetPanelEnterMethod = jumpRingToneParams4.getRingtoneSetPanelEnterMethod();
        } else {
            ringtoneSetPanelEnterMethod = null;
        }
        JumpRingToneParams jumpRingToneParams5 = this.params;
        if (jumpRingToneParams5 != null) {
            ringtoneSetPanelEnterFrom = jumpRingToneParams5.getRingtoneSetPanelEnterFrom();
        }
        if (IMExtensionsKt.isNonNullOrEmpty(ringtoneSetPanelEnterFrom)) {
            eventMapBuilderNewBuilder.appendParam("ringtone_set_panel_enter_from", ringtoneSetPanelEnterFrom);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(ringtoneSetPanelEnterMethod)) {
            eventMapBuilderNewBuilder.appendParam("ringtone_set_panel_enter_method", ringtoneSetPanelEnterMethod);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("call_ringtone_choose_panel_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.ringtone.ui.select.XrRingToneSelectRootPageFragment", "com.bytedance.android.xr.ringtone.ui.select.XrRingToneSelectRootPageFragment", "logPanelShow", "()V", "0");
    }

    @Subscribe
    public final void onRingToneRing(C1820090xM4 event) {
        XrRingToneMediatorViewModel xrRingToneMediatorViewModel;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ && (xrRingToneMediatorViewModel = this.mediatorViewModel) != null) {
            xrRingToneMediatorViewModel.pause();
        }
    }

    private final void initViews(View view) throws Resources.NotFoundException {
        this.viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v_h_res_0x7f0a920b);
        this.normalPageContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_4_res_0x7f0a78f2);
        this.searchPageContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xdi);
        this.exitSearchBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.chy);
        this.btnSearch = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cnp);
        this.tabLayout = (StyleTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v_e_res_0x7f0a9208);
        this.searchEtView = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hx__res_0x7f0a3718);
        this.btnResetDefaultMusic = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cm_);
        ViewGroup viewGroup = this.searchPageContainer;
        if (viewGroup != null) {
            this.searchPage = new XrRingToneSearchPage(this, viewGroup);
        }
        initSearchView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bex), new ACListenerS40S0100000_2(this, 1011));
        View view2 = this.btnResetDefaultMusic;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 1012));
        }
        initTabAndViews();
        ViewPager viewPager = this.viewPager;
        if (viewPager != null) {
            final List<Fragment> list = this.fragmentList;
            final List<XrRingTonePageType> list2 = this.tabList;
            viewPager.setAdapter(new FragmentPagerAdapter(this, list, list2) { // from class: X.0xZ1
                public final Fragment a;
                public final List<Fragment> b;
                public final List<XrRingTonePageType> c;

                @Override // androidx.viewpager.widget.PagerAdapter
                public final void destroyItem(View container, int i, Object object) {
                    Intrinsics.checkNotNullParameter(container, "container");
                    Intrinsics.checkNotNullParameter(object, "object");
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getCount() {
                    return this.b.size();
                }

                @Override // com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter
                public final Fragment getItem(int i) {
                    return this.b.get(i);
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final CharSequence getPageTitle(int i) {
                    return this.a.getString(this.c.get(i).getTitleResId());
                }

                @Override // com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
                public final Object instantiateItem(ViewGroup container, int i) {
                    Intrinsics.checkNotNullParameter(container, "container");
                    Object objInstantiateItem = super.instantiateItem(container, i);
                    Intrinsics.checkNotNullExpressionValue(objInstantiateItem, "instantiateItem(...)");
                    return objInstantiateItem;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(this.getChildFragmentManager());
                    Intrinsics.checkNotNullParameter(this, "root");
                    Intrinsics.checkNotNullParameter(list, "childFragment");
                    Intrinsics.checkNotNullParameter(list2, "tabs");
                    this.a = this;
                    this.b = list;
                    this.c = list2;
                }
            });
        }
        ViewPager viewPager2 = this.viewPager;
        if (viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(3);
        }
        StyleTabLayout styleTabLayout = this.tabLayout;
        if (styleTabLayout != null) {
            styleTabLayout.setDefaultAddTab(false);
            styleTabLayout.setSelectedTabIndicatorColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(styleTabLayout.getContext(), R.color.__res_0x7f062546));
            styleTabLayout.setTabTextColors(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(styleTabLayout.getContext(), R.color.__res_0x7f062547), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(styleTabLayout.getContext(), R.color.__res_0x7f062546));
            styleTabLayout.setupWithViewPager(this.viewPager);
            initTabs();
        }
        ViewPager viewPager3 = this.viewPager;
        if (viewPager3 != null) {
            viewPager3.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0xXy
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    C1374850llw tabAt;
                    StyleTabLayout styleTabLayout2 = this.a.tabLayout;
                    if (styleTabLayout2 != null && (tabAt = styleTabLayout2.getTabAt(i)) != null) {
                        tabAt.LIZIZ();
                    }
                }
            });
        }
        ViewPager viewPager4 = this.viewPager;
        if (viewPager4 != null) {
            viewPager4.setCurrentItem(0, false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Serializable serializable;
        ViewPager viewPager;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        EventBusWrapper.register(this);
        Bundle arguments = getArguments();
        JumpRingToneParams jumpRingToneParams = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("jump_ring_tone_params");
        } else {
            serializable = null;
        }
        if (serializable instanceof JumpRingToneParams) {
            jumpRingToneParams = (JumpRingToneParams) serializable;
        }
        this.params = jumpRingToneParams;
        initViews(view);
        XrRingToneMediatorViewModel xrRingToneMediatorViewModelLIZ = C1828160xZ5.LIZ(this);
        this.mediatorViewModel = xrRingToneMediatorViewModelLIZ;
        if (xrRingToneMediatorViewModelLIZ != null) {
            xrRingToneMediatorViewModelLIZ.b = this.params;
        }
        XrRingToneManager.LIZ.getClass();
        if (XrRingToneManager.LIZIZ() > 0 && (viewPager = this.viewPager) != null) {
            viewPager.setCurrentItem(this.tabList.indexOf(XrRingTonePageType.HISTORY), false);
        }
        initObservers();
        logPanelShow();
    }
}
