package com.ss.android.ugc.aweme.teen.homepage.ui.fragment;

import X.AbstractC1307960k23;
import X.C1304050jvk;
import X.C1304590jwc;
import X.C1305620jyH;
import X.C1313280kAd;
import X.C903803Yj;
import X.InterfaceC1403770mWa;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeSettingResp;
import com.ss.android.ugc.aweme.homepage.ui.view.dot.HomepageDotServiceImp;
import com.ss.android.ugc.aweme.main.dot.IHomepageDotService;
import com.ss.android.ugc.aweme.teen.api.ITeenHomepageService;
import com.ss.android.ugc.aweme.teen.base.fragment.TeenBaseComponentFragment;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeDotEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.TeenEyeRemindEvent;
import com.ss.android.ugc.aweme.teen.creation.api.PublishResultManager;
import com.ss.android.ugc.aweme.teen.creation.api.TeenCreationPublishSuccessEvent;
import com.ss.android.ugc.aweme.teen.homepage.api.GuideToRecommendListener;
import com.ss.android.ugc.aweme.teen.homepage.api.IRefreshAction;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.ui.component.TeenHomePageTopTabComponent;
import com.ss.android.ugc.aweme.teen.homepage.ui.component.TeenHomePageUmbrellaComponent;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class TeenHomePageFragment extends TeenBaseComponentFragment implements IRefreshAction, GuideToRecommendListener {
    public static boolean x;
    public C1313280kAd h;
    public View j;
    public boolean k;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12980m;
    public final String n;
    public final Lazy o;
    public TeenAmeBaseFragment p;
    public TeenAmeBaseFragment q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12981t;
    public final Lazy u;
    public final TeenHomePageFragment$manualTriggerProvider$1 v;
    public final C1304590jwc w;
    public Map<Integer, View> g = new LinkedHashMap();
    public String l = "homepage_hot";

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.TeenBaseComponentFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/homepage/ui/fragment/TeenHomePageFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.TeenBaseComponentFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenHomePageFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.teen.homepage.api.IRefreshAction
    public final void onRefreshFinish() {
        C1313280kAd c1313280kAd = this.h;
        if (c1313280kAd != null) {
            c1313280kAd.onRefreshFinish();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.homepage.api.IRefreshAction
    public final void onRefreshStartManually() {
        C1313280kAd c1313280kAd = this.h;
        if (c1313280kAd != null) {
            c1313280kAd.onRefreshStartManually();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.homepage.api.IRefreshAction
    public final void onReleaseAndRefresh() {
        C1313280kAd c1313280kAd = this.h;
        if (c1313280kAd != null) {
            c1313280kAd.onReleaseAndRefresh();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.homepage.api.IRefreshAction
    public final void onReleaseAndScrollBack() {
        C1313280kAd c1313280kAd = this.h;
        if (c1313280kAd != null) {
            c1313280kAd.onReleaseAndScrollBack();
        }
    }

    public final HomePageTabActivityVM getHomePageTabVM() {
        return (HomePageTabActivityVM) this.r.getValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.TeenBaseComponentFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1305620jyH.LIZIZ.removeTeenAccountChangeListener(this.w);
        ((LinkedHashMap) this.g).clear();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        ModelExtKt.LIZ(sparseArrayRegisterComponents, new TeenHomePageTopTabComponent());
        ModelExtKt.LIZ(sparseArrayRegisterComponents, new TeenHomePageUmbrellaComponent());
        return sparseArrayRegisterComponents;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment$manualTriggerProvider$1] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0jwc] */
    public TeenHomePageFragment() {
        String string = UiExtKt.LJI().getString(R.string.__res_0x7f1188e3);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.n = string;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 824));
        this.r = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 823));
        this.s = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 826));
        this.f12981t = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 822));
        this.u = UiExtKt.LJJI(AFLambdaS326S0000000_28.get$arr$(586));
        this.v = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment$manualTriggerProvider$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        };
        this.w = new AbstractC1307960k23() { // from class: X.0jwc
            @Override // X.AbstractC1307960k23
            public final void LIZIZ() {
                ComplianceServiceProvider.teenModeService().getPersonalRecommendStatus();
                ComplianceServiceProvider.teenModeService().getTeenModeSettings(this.LIZ.v, null);
            }

            @Override // X.AbstractC1307960k23
            public final void LIZJ() {
                ComplianceServiceProvider.teenModeService().getPersonalRecommendStatus();
                ComplianceServiceProvider.teenModeService().getTeenModeSettings(this.LIZ.v, null);
            }
        };
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("is_from_recreated", true);
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onTeenCreationPublishSuccess(TeenCreationPublishSuccessEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getInAppPushActivity() != null) {
            return;
        }
        EventBus.getDefault().removeStickyEvent(event);
        event.setInAppPushActivity(getActivity());
        PublishResultManager.INSTANCE.showSuccessInAppPush(event);
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onTeenModeSettingsResponse(TeenModeSettingResp resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS553S0200000_28(resp, this, 82), AFLambdaS326S0000000_28.get$arr$(588));
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment
    public final void xV(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS544S0200000_19(this, view, 87), AFLambdaS326S0000000_28.get$arr$(585));
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.g.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.teen.homepage.api.GuideToRecommendListener
    public final void goToRecommend(int i) throws Resources.NotFoundException {
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.z3t);
        if (i >= 0 && i < viewPager.getChildCount() && viewPager.getCurrentItem() != i) {
            this.k = true;
            C1304050jvk.LIZ = false;
            viewPager.setCurrentItem(i, true);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSubscribeDotEvent(SubscribeDotEvent event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        if (((DmtTabLayout) _$_findCachedViewById(R.id.z3r)).getSelectedTabPosition() != 0) {
            if (event.getCount() > 0) {
                z = true;
            } else {
                z = false;
            }
            BV(z);
        }
    }

    public final void BV(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        IHomepageDotService iHomepageDotServiceLIZIZ;
        int i = 0;
        if (this.j == null) {
            View viewLJIIL = ((DmtTabLayout) _$_findCachedViewById(R.id.z3r)).LJIIL(0);
            if (viewLJIIL != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIL, R.id.z7y);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ImageView) {
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomepageDotService.class, false);
                if (serviceFromMap != null) {
                    iHomepageDotServiceLIZIZ = (IHomepageDotService) serviceFromMap;
                } else {
                    iHomepageDotServiceLIZIZ = HomepageDotServiceImp.LIZIZ();
                }
                getContext();
                Intrinsics.checkNotNull(this.j, "null cannot be cast to non-null type android.widget.ImageView");
                iHomepageDotServiceLIZIZ.LIZ();
            }
        }
        View view = this.j;
        if (view != null) {
            if (!z) {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEyeRemindEvent(TeenEyeRemindEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isShow()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(_$_findCachedViewById(R.id.z3p));
            arrayList.add(_$_findCachedViewById(R.id.z3q));
            arrayList.add(_$_findCachedViewById(R.id.z7x));
            C903803Yj.LIZIZ(arrayList, null).start();
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(_$_findCachedViewById(R.id.z3p));
        arrayList2.add(_$_findCachedViewById(R.id.z3q));
        arrayList2.add(_$_findCachedViewById(R.id.z7x));
        C903803Yj.LIZ(arrayList2).start();
    }

    @Override // com.ss.android.ugc.aweme.teen.homepage.api.IRefreshAction
    public final void onOverScroll(float f, float f2) {
        C1313280kAd c1313280kAd = this.h;
        if (c1313280kAd != null) {
            c1313280kAd.onOverScroll(f, f2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0257  */
    @Override // com.ss.android.ugc.aweme.teen.base.fragment.TeenBaseComponentFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r13, android.os.Bundle r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    public static void AV(String str, String str2, boolean z) {
        int i;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_success", i);
        eventMapBuilderNewBuilder.appendParam("url", str);
        eventMapBuilderNewBuilder.appendParam("error_desc", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_teen_pendant_load", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment", "com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment", "monitorPendantLoadEvent", "(ZLjava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.TeenBaseComponentFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ITeenHomepageService iTeenHomepageService = (ITeenHomepageService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenHomepageService.class));
        if (iTeenHomepageService != null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = iTeenHomepageService.LIZIZ(fragmentActivityRequireActivity, R.layout.__res_0x7f0d3677, "HomepageNitaView");
            if (viewLIZIZ != null) {
                return viewLIZIZ;
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3677, viewGroup, false);
    }
}
