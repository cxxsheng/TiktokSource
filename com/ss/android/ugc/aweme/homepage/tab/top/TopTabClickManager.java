package com.ss.android.ugc.aweme.homepage.tab.top;

import X.C140Z;
import X.C1B2O;
import X.C1BTG;
import X.C1BXF;
import X.C2208721BPv;
import X.C2209671BTm;
import X.C2397141Ilx;
import X.C788130Up6;
import X.C854630XXu;
import X.C985903mY;
import X.C997103oM;
import X.InterfaceC2206011BFk;
import X.InterfaceC997503oQ;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.base.IComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.C2RefreshOptExp;
import com.ss.android.ugc.aweme.experiment.FeedRefreshViewModel;
import com.ss.android.ugc.aweme.experiment.HpDisableTopTabSingleClickListExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionHelper;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionType;
import com.ss.android.ugc.aweme.main.landing.publish.PublishLandingServiceImpl;
import com.ss.android.ugc.aweme.tools.external.publish.ToolsPublishServiceImpl;
import com.ss.android.ugc.aweme.ug.report.FrameTabReporter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class TopTabClickManager implements C1BXF {
    public final FragmentActivity LIZ;

    @Override // X.C1BXF
    public final boolean LIZ(int i) {
        return LIZIZ(i, 5, null);
    }

    public TopTabClickManager(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZIZ(int i, int i2, Function1<? super Integer, Unit> function1) {
        int iGc1;
        Fragment fragmentPc1;
        C2209671BTm viewModel;
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInterceptClick position:");
        sb.append(i);
        c1btg.LIZLLL("TopTabClickManager", StringBuilderCache.release(sb));
        EventBusWrapper.post(new C985903mY());
        Map<String, Boolean> map = FrameTabReporter.LIZ;
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        int iGc12 = -1;
        if (iMFPageAbility != null) {
            iGc1 = iMFPageAbility.gc1(i, false);
        } else {
            iGc1 = -1;
        }
        String strLIZJ = FrameTabReporter.LIZJ(iGc1);
        if (FrameTabReporter.LJFF.contains(strLIZJ)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("current_tab", strLIZJ);
            Map map2 = (Map) ((LinkedHashMap) FrameTabReporter.LJI).get(strLIZJ);
            if (map2 != null) {
                ArrayList arrayList = new ArrayList(map2.size());
                for (Map.Entry entry : map2.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
                    arrayList.add(eventMapBuilderNewBuilder);
                }
            }
            eventMapBuilderNewBuilder.appendParam("is_foreground", !FrameTabReporter.LJIIL ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("app_launch_duration", SystemClock.uptimeMillis() - C997103oM.LIZ.LJJIFFI);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_homepage_tab_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ug.report.FrameTabReporter", "com.ss.android.ugc.aweme.ug.report.FrameTabReporter", "reportTabClickEvent", "(I)V", "0");
        }
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return true;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            ComplianceServiceProvider.businessService().showExitGuestModeDialog(this.LIZ);
            return true;
        }
        IMFPageAbility.Companion companion = IMFPageAbility.LLZ;
        FragmentActivity fragmentActivity = this.LIZ;
        companion.getClass();
        C1B2O c1b2o = (C1B2O) IMFPageAbility.Companion.LIZ(fragmentActivity);
        if (c1b2o == null) {
            return false;
        }
        FragmentActivity fragmentActivity2 = this.LIZ;
        if (fragmentActivity2 != null && fragmentActivity2.getWindow() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LIZ.getWindow()).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getResources(), R.color.ConstBGInverse));
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (viewModel = topTabAbility.getViewModel()) != null) {
            viewModel.g.setValue(Integer.valueOf(i2));
        }
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity fragmentActivity3 = this.LIZ;
        c788130Up6.getClass();
        InterfaceC997503oQ interfaceC997503oQ = (InterfaceC997503oQ) C788130Up6.LJFF(InterfaceC997503oQ.class, fragmentActivity3);
        if (interfaceC997503oQ != null && interfaceC997503oQ.q3()) {
            return true;
        }
        C1BTG c1btg2 = C1BTG.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MainTabStrip click, position is ");
        sb2.append(i);
        c1btg2.LIZLLL("TopTabClickManager", StringBuilderCache.release(sb2));
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 == null) {
            return true;
        }
        if (topTabAbility2.currentTabPosition() != i) {
            if (!c1b2o.uV()) {
                c1btg2.LJIIIIZZ("TopTabClickManager", "FeedFragment.couldPageChange return false");
                return true;
            }
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i));
            }
            c1b2o.handlePageStop(false);
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        MobClickCombiner.onEvent(this.LIZ, "homepage_fresh", "show");
                    }
                } else {
                    MobClickCombiner.onEvent(this.LIZ, "homepage_hot", "show");
                }
            } else {
                MobClickCombiner.onEvent(this.LIZ, "homepage_follow", "show");
            }
            PageExecutionHelper.INSTANCE.toggle(PageExecutionType.HOME_TAB_CLICK);
            FragmentActivity fragmentActivity4 = this.LIZ;
            if (fragmentActivity4 instanceof IComponent) {
                Intrinsics.checkNotNull(fragmentActivity4, "null cannot be cast to non-null type com.bytedance.ies.uikit.base.IComponent");
                if (((IComponent) fragmentActivity4).isViewValid() && !PublishLandingServiceImpl.LJI().LJ() && !PublishLandingServiceImpl.LJI().LIZJ()) {
                    Fragment fragmentLIZ = IMFPageAbility.Companion.LIZ(this.LIZ);
                    if (i != 0) {
                        ToolsPublishServiceImpl.LIZIZ().hidePublishView(this.LIZ);
                    } else if (C2397141Ilx.LIZIZ.LJJLIIIJILLIZJL().LIZ(fragmentLIZ)) {
                        ToolsPublishServiceImpl.LIZIZ().tryShowPublishView(this.LIZ);
                        return false;
                    }
                }
            }
            return false;
        }
        if (HpDisableTopTabSingleClickListExp.LIZ()) {
            return false;
        }
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        IMFPageAbility iMFPageAbility2 = ezHomePage.getIMFPageAbility();
        Aweme currentAweme = null;
        if (iMFPageAbility2 != null) {
            fragmentPc1 = iMFPageAbility2.Pc1();
        } else {
            fragmentPc1 = null;
        }
        IMFPageAbility iMFPageAbility3 = ezHomePage.getIMFPageAbility();
        if (iMFPageAbility3 != null) {
            iGc12 = iMFPageAbility3.gc1(i, false);
        }
        String strCurrentShowTab = topTabAbility2.currentShowTab(false);
        if (strCurrentShowTab == null) {
            strCurrentShowTab = "";
        }
        if (fragmentPc1 instanceof C140Z) {
            C140Z c140z = (C140Z) fragmentPc1;
            if (c140z.HV() != null) {
                currentAweme = c140z.HV().getCurrentAweme();
            }
        }
        C2208721BPv.LJII(currentAweme, "click_top_tab", strCurrentShowTab, C2208721BPv.LIZ(iGc12));
        ((LiveData) ((FeedRefreshViewModel) ViewModelProviders.of(this.LIZ).get(FeedRefreshViewModel.class)).a.getValue()).setValue(2);
        if (((Boolean) C2RefreshOptExp.LIZJ.getValue()).booleanValue()) {
            EventBusWrapper.post(new C854630XXu(true, 2, 4, 0));
        }
        InterfaceC2206011BFk iMFSwipeRefreshAbility = EzHomePage.getIMFSwipeRefreshAbility();
        if (iMFSwipeRefreshAbility != null) {
            iMFSwipeRefreshAbility.lp(2, "refresh");
        }
        return false;
    }
}
