package com.bytedance.ies.ugc.aweme.hangout.service;

import X.C1226810hvA;
import X.C1270020j2r;
import X.C14MK;
import X.C1561810qdU;
import X.C1BFF;
import X.C1BFM;
import X.C1BKF;
import X.C1BKS;
import X.C1BKT;
import X.C1BSK;
import X.C1BTA;
import X.C1DYZ;
import X.C20293314Lw;
import X.C20293614Lz;
import X.C440180H7t;
import X.C788130Up6;
import X.C997103oM;
import X.InterfaceC1665400tKZ;
import X.InterfaceC1667310tNe;
import X.InterfaceC1682730tmW;
import X.InterfaceC2180751AGg;
import X.InterfaceC2206161BFz;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutAndLearningMarkConfig;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutAndLearningMarkConfigData;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutNotesLandingStyleAB;
import com.bytedance.ies.ugc.aweme.hangout.ab.SightMemoryLeakFixAB;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedApi;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.C2FeedForHangoutFragmentKt;
import com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.LongPressVHPresenter;
import com.bytedance.ies.ugc.aweme.hangout.service.HangoutWidgetGuideServiceImpl;
import com.bytedance.ies.ugc.aweme.hangout.settings.SearchLFeedInnerTopConfig;
import com.bytedance.ies.ugc.aweme.hangout.task.HangoutPreloadTask;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.bytedance.ies.ugc.aweme.hunter.service.IHunterPreActiveService;
import com.bytedance.ies.ugc.aweme.slides.ab.LivePhotoSlidesToPhotosDetail;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2CommonParamExp;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.controller.FeedVolumeMocHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.MuteModeServiceImpl;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.model.IAvVideoPublishEditModelService;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import dmt.viewpager.DmtViewPager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS76S1000000_25;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class HangoutServiceImpl implements IHangoutService {
    public static volatile HangoutServiceImpl LIZ;

    public static HangoutServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (HangoutServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new HangoutServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final AbsGlobalNitaView LJIJ() {
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final String getEventType() {
        return "homepage_hangout";
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final C1DYZ LIZ() {
        return new C1DYZ() { // from class: X.12nV
            @Override // X.C1DYZ
            public final Drawable LIZ() {
                return ContextCompat.getDrawable(AppContextManager.INSTANCE.getApplicationContext(), R.drawable.__res_0x7f0823f2);
            }

            @Override // X.C1DYZ
            public final Drawable LIZIZ() {
                return ContextCompat.getDrawable(AppContextManager.INSTANCE.getApplicationContext(), R.drawable.__res_0x7f0823f3);
            }

            @Override // X.C1DYZ
            public final Drawable LIZJ() {
                return ContextCompat.getDrawable(AppContextManager.INSTANCE.getApplicationContext(), R.drawable.__res_0x7f0823f4);
            }
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final Object LJIIIIZZ() {
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final C1BKT LJJI() {
        return HangoutWidgetGuideServiceImpl.a;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final C1BSK LJJIIJZLJL() {
        return HangoutRouteService.a;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final InterfaceC2180751AGg getFeedService() {
        return new InterfaceC2180751AGg() { // from class: X.1AGk
            @Override // X.InterfaceC2180751AGg
            public final InterfaceC2180701AGb LIZIZ(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return (InterfaceC2180701AGb) CommonUtilsKt.LJJIJIIJI(C20295714Mu.class, fragment);
            }

            @Override // X.InterfaceC2180751AGg
            public final <Response, ReqParam> C1AGZ<Response, ReqParam> LIZJ(C1AGH<Response, ReqParam> config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return new C2180731AGe(config);
            }

            @Override // X.InterfaceC2180751AGg
            public final C14N3 LIZ(View itemView, C1AIX vhContext) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(vhContext, "vhContext");
                return new LongPressVHPresenter(itemView, vhContext);
            }

            @Override // X.InterfaceC2180751AGg
            public final C14N3 LIZLLL(View itemView, C1AIX vhContext) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(vhContext, "vhContext");
                return new C14MP(itemView, vhContext);
            }
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final InterfaceC1667310tNe LJJIIJ() {
        return C1226810hvA.LIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final Fragment LJIILL() {
        C1BKS.b.LJI();
        return C2FeedForHangoutFragmentKt.LIZ();
    }

    public static IHangoutService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHangoutService.class, false);
        if (serviceFromMap != null) {
            return (IHangoutService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final Map<String, String> LJIIIZ() {
        if (C14MK.LJ) {
            C14MK.LJ = false;
            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_method", "hangout_return_hot_click"));
        }
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final boolean LJIIJJI() {
        if (C1BTA.LIZIZ.LJIIJ("homepage_hangout", "homepage_home") && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final String LJIILIIL() {
        String title;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || (title = topTabAbility.getTitle("homepage_hangout")) == null) {
            title = "";
        }
        if (StringsKt__StringsKt.isBlank(title)) {
            return "经验";
        }
        return title;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final void init() {
        if (!C440180H7t.LIZJ()) {
            return;
        }
        if (!HangoutWidgetGuideServiceImpl.b.compareAndSet(false, true)) {
            Lazy lazy = HangoutWidgetUtils.LIZ;
            HangoutWidgetUtils.LIZLLL("init service duplicate", null);
        } else {
            Task.callInBackground(new Callable() { // from class: X.0fBE
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    HangoutWidgetGuideServiceImpl hangoutWidgetGuideServiceImpl = HangoutWidgetGuideServiceImpl.a;
                    Lazy lazy2 = HangoutWidgetUtils.LIZ;
                    HangoutWidgetUtils.LIZJ("init", "hangout_widget");
                    HangoutWidgetGuideServiceImpl.LJIJ(AFLambdaS383S0000000_25.get$arr$(208));
                    HangoutWidgetGuideServiceImpl.LJIJ(new ALambdaS76S1000000_25(null, 0));
                    IDesktopAppService iDesktopAppService = (IDesktopAppService) HangoutWidgetGuideServiceImpl.g.getValue();
                    if (iDesktopAppService != null) {
                        iDesktopAppService.LJI("homepage_hangout", hangoutWidgetGuideServiceImpl);
                    }
                    if (HangoutWidgetGuideServiceImpl.LJIJJLI()) {
                        Iterator<T> it = HangoutWidgetGuideServiceImpl.f.iterator();
                        while (it.hasNext()) {
                            for (C0FG1 c0fg1 : (List) it.next()) {
                                Lazy lazy3 = HangoutWidgetUtils.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("preloadFetcher ");
                                sb.append(c0fg1.LIZJ());
                                sb.append(' ');
                                sb.append(c0fg1.LJ());
                                HangoutWidgetUtils.LIZJ(StringBuilderCache.release(sb), "hangout_widget");
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public HangoutServiceImpl() {
        List<InterfaceC2206161BFz> list = C1BFM.LIZ;
        C1BFM.LJFF = true;
        C1BFF c1bff = new C1BFF() { // from class: X.1BFE
            @Override // X.C1BFI
            public final void LIZ(boolean z) {
                C1BFM.LIZJ(z);
            }

            @Override // X.C1BFF
            public final void LIZIZ(Activity topActivity) {
                Intrinsics.checkNotNullParameter(topActivity, "topActivity");
                List<InterfaceC2206161BFz> list2 = C1BFM.LIZ;
                C1BFM.LIZLLL = new WeakReference<>(topActivity);
            }
        };
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        CommonUtilsKt.LJIIIIZZ(appMonitor.getAppEnterBackgroundOb(), new ALambdaS930S0100000_46(c1bff, 25));
        Activity currentActivity = appMonitor.getCurrentActivity();
        if (currentActivity != null) {
            c1bff.LIZIZ(currentActivity);
        }
        CommonUtilsKt.LJIIIIZZ(appMonitor.getActivityResumedOb(), new ALambdaS930S0100000_46(c1bff, 26));
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ((ArrayList) C1BFM.LIZ).add(0, new InterfaceC2206161BFz() { // from class: X.1BFp
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.ref.WeakReference] */
            /* JADX WARN: Type inference failed for: r3v0, types: [X.1BR7] */
            @Override // X.InterfaceC2206161BFz
            public final AbstractC2206101BFt LIZ(View ancestor) {
                Intrinsics.checkNotNullParameter(ancestor, "ancestor");
                C2397401ImN c2397401ImN = null;
                View view = null;
                if (ancestor instanceof DmtViewPager) {
                    DmtViewPager dmtViewPager = (DmtViewPager) ancestor;
                    WeakReference<View> weakReference = objectRef.element;
                    if (weakReference != null) {
                        view = weakReference.get();
                    }
                    c2397401ImN = new C1BR7(dmtViewPager, view);
                } else if (ancestor instanceof FragmentTabHost) {
                    c2397401ImN = new C2397401ImN((FragmentTabHost) ancestor);
                }
                objectRef.element = new WeakReference(ancestor);
                return c2397401ImN;
            }
        });
        Lazy lazy = SightMemoryLeakFixAB.LIZ;
        C1BFM.LJIIIIZZ = ((Boolean) SightMemoryLeakFixAB.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final void LJIJJLI() {
        ComponentActivity componentActivity;
        Aweme currentItem;
        String aid;
        String strCurrentShowTab;
        if (C2CommonParamExp.LIZ()) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null && (strCurrentShowTab = topTabAbility.currentShowTab(true)) != null) {
                C2VariableStore.INSTANCE.getClass();
                C2VariableStore.LJIJJLI("homepage_hangout", strCurrentShowTab);
            }
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if ((currentActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) currentActivity) != null) {
                C788130Up6.LIZ.getClass();
                InterfaceC1682730tmW interfaceC1682730tmW = (InterfaceC1682730tmW) C788130Up6.LJFF(InterfaceC1665400tKZ.class, componentActivity);
                if (interfaceC1682730tmW != null && (currentItem = interfaceC1682730tmW.getCurrentItem()) != null && (aid = currentItem.getAid()) != null) {
                    C2VariableStore.INSTANCE.getClass();
                    C2VariableStore.LJIL("homepage_hangout", aid);
                }
            }
        }
        HangoutFeedApi.LIZLLL(null);
        IHunterPreActiveService.LIZ.getClass();
        C1561810qdU.LIZIZ.LIZ("hangout_tab_show", "homepage_hangout", new ArrayList());
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final boolean LJJIII(FeedParam feedParam) {
        return SearchLFeedInnerTopConfig.LIZJ.LIZIZ(feedParam);
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final void LJIIL(Lego.Transaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        transaction.add((LegoTask) new HangoutPreloadTask());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final boolean LJII(Fragment fragment) {
        C1BKF c1bkf;
        if (fragment == 0) {
            return false;
        }
        String eventType = null;
        if ((fragment instanceof C1BKF) && (c1bkf = (C1BKF) fragment) != null) {
            eventType = c1bkf.getEventType();
        }
        return Intrinsics.areEqual(eventType, "homepage_hangout");
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final boolean LJIIZILJ(Aweme aweme) {
        if (aweme == null || !HangoutUtilsKt.LJ(aweme) || !HangoutUtilsKt.LIZLLL(aweme.hangoutCardStruct)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final boolean LJJII(FeedParam feedParam) {
        String from;
        if (feedParam != null) {
            from = feedParam.getFrom();
        } else {
            from = null;
        }
        if (!Intrinsics.areEqual(from, "from_homepage_hangout") && !Intrinsics.areEqual(from, "from_slides_detail")) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final void LJIILJJIL(C20293614Lz param) {
        Intrinsics.checkNotNullParameter(param, "param");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", param.LIZ);
        eventMapBuilderNewBuilder.appendParam("aweme_type", param.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("duration", param.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("enter_from", param.LIZJ);
        eventMapBuilderNewBuilder.appendParam("enter_method", param.LJ);
        eventMapBuilderNewBuilder.appendParam("pre_enter_method", param.LJFF);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hangout_inflow_exit", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "mobHangoutInflowExit", "(Lcom/bytedance/ies/ugc/aweme/hangout/bean/InnerBackParam;)V", "0");
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final void LJJ(String toTabId, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        Intrinsics.checkNotNullParameter(toTabId, "toTabId");
        if ((Intrinsics.areEqual(toTabId, "homepage_hot") || Intrinsics.areEqual(toTabId, "homepage_hot_container")) && C14MK.LJ) {
            C14MK.LJ = false;
            eventMapBuilder.appendParam("enter_method", "hangout_return_hot_click");
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final boolean LJIILLIIL(Object args, String publishId) {
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        Intrinsics.checkNotNullParameter(args, "args");
        if (AccountProxyService.userService().getCurUser().isSecret()) {
            return false;
        }
        IAvVideoPublishEditModelService iAvVideoPublishEditModelServiceVideoPublishEditModelService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).modelService().videoPublishEditModelService();
        if (!iAvVideoPublishEditModelServiceVideoPublishEditModelService.isNotes(args) || iAvVideoPublishEditModelServiceVideoPublishEditModelService.getPrivateType(args) > 0) {
            return false;
        }
        HangoutNotesLandingStyleAB.INSTANCE.getClass();
        if (!HangoutNotesLandingStyleAB.LIZ()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final void LJIJJ(EventMapBuilder eventMapBuilder, boolean z) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        eventMapBuilder.appendParam("elapse_since_launch", (System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ) / 1000);
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            eventMapBuilder.appendParam("homepage_hangout_order", topTabAbility.getTabCount() - topTabAbility.getTabPosition("homepage_hangout"));
        }
        HangoutRouteService hangoutRouteService = HangoutRouteService.a;
        C20293314Lw c20293314Lw = HangoutRouteService.e;
        if (StringUtilsKt.isNonNullOrEmpty(c20293314Lw.LIZIZ("enter_from", null))) {
            eventMapBuilder.appendParam("enter_from", c20293314Lw.LIZIZ("enter_from", null));
        } else if (StringUtilsKt.isNonNullOrEmpty(c20293314Lw.LIZIZ("clear_enter_from", null))) {
            eventMapBuilder.builder().remove("enter_from");
        }
        if (StringUtilsKt.isNonNullOrEmpty(c20293314Lw.LIZIZ("enter_method", null))) {
            eventMapBuilder.appendParam("enter_method", c20293314Lw.LIZIZ("enter_method", null));
        }
        if (StringUtilsKt.isNonNullOrEmpty(c20293314Lw.LIZ())) {
            eventMapBuilder.appendParam("from_group_id", c20293314Lw.LIZ());
        }
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        C14MK.LIZ = mapBuilder.get("enter_from");
        C14MK.LIZIZ = mapBuilder.get("enter_method");
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final Map<String, String> LJIL(String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZLLL("elapse_since_launch", String.valueOf((System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ) / 1000), linkedHashMap);
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            linkedHashMap.put("homepage_hangout_order", String.valueOf(topTabAbility.getTabCount() - topTabAbility.getTabPosition("homepage_hangout")));
        }
        HangoutRouteService hangoutRouteService = HangoutRouteService.a;
        C20293314Lw c20293314Lw = HangoutRouteService.e;
        if (StringUtilsKt.isNonNullOrEmpty(enterFrom)) {
            LIZLLL("enter_from", enterFrom, linkedHashMap);
        } else if (StringUtilsKt.isNonNullOrEmpty(c20293314Lw.LIZIZ("clear_enter_from", null))) {
            linkedHashMap.remove("enter_from");
        }
        LIZLLL("enter_method", enterMethod, linkedHashMap);
        boolean zLIZIZ = MuteModeServiceImpl.LJJ().LIZIZ();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str = FeedVolumeMocHelper.LIZ;
        linkedHashMap2.put("volume_pct", String.valueOf(FeedVolumeMocHelper.LJFF(4)));
        linkedHashMap2.put("if_default_mute", String.valueOf(ObjectExtKt.toInt(zLIZIZ)));
        linkedHashMap.putAll(linkedHashMap2);
        C14MK.LIZ = enterFrom;
        C14MK.LIZIZ = enterMethod;
        return linkedHashMap;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:24|(4:26|(1:28)|(1:52)|53)(1:33)|60|34|(1:(1:37)(1:38))(2:(0)|53)|52|53) */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0107, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0108, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, "c.b.ie.u.aw.han.ut.PageJumper", "getVideoInfoExtra", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0113 -> B:52:0x0115). Please report as a decompilation issue!!! */
    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.router.SmartRoute LJIJI(com.bytedance.router.SmartRoute r10, X.C1351490lAG r11) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.service.HangoutServiceImpl.LJIJI(com.bytedance.router.SmartRoute, X.0lAG):com.bytedance.router.SmartRoute");
    }

    public static void LIZLLL(String str, String str2, Map map) {
        if (str2 != null && str2.length() > 0) {
            map.put(str, str2);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final Intent LJJIFFI(Context context, Uri uri, String enterFrom) {
        String queryParameter;
        JSONObject jSONObjectLJJIIJZLJL;
        Object objOpt;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        String queryParameter2 = uri.getQueryParameter("schema_type");
        String string = null;
        if (queryParameter2 == null && ((queryParameter = uri.getQueryParameter("share_extra_params")) == null || (jSONObjectLJJIIJZLJL = CommonUtilsKt.LJJIIJZLJL(queryParameter)) == null || (objOpt = jSONObjectLJJIIJZLJL.opt("schema_type")) == null || (queryParameter2 = objOpt.toString()) == null)) {
            queryParameter2 = ProfileManager.VERSION;
        }
        if (!Intrinsics.areEqual(queryParameter2, "37")) {
            return null;
        }
        String queryParameter3 = uri.getQueryParameter("reflow_time");
        if (queryParameter3 == null) {
            queryParameter3 = "";
        }
        if (!Intrinsics.areEqual(queryParameter3, "cold") && !C1270020j2r.LIZ().LIZ) {
            return null;
        }
        if ((Intrinsics.areEqual(ProfileManager.VERSION, uri.getQueryParameter("is_slides")) && (Intrinsics.areEqual(ProfileManager.VERSION, uri.getQueryParameter("contains_video_type_clip")) || !((Boolean) LivePhotoSlidesToPhotosDetail.LIZ.getValue()).booleanValue())) || !LJIIJJI()) {
            return null;
        }
        String queryParameter4 = uri.getQueryParameter("refer");
        if (queryParameter4 == null) {
            queryParameter4 = "web";
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//slides/detail");
        smartRouteBuildRoute.withParam("enter_from", enterFrom);
        smartRouteBuildRoute.withParam("enter_method", queryParameter4);
        smartRouteBuildRoute.withParam("id", uri.getLastPathSegment());
        smartRouteBuildRoute.withParam("bgm_mute", true);
        smartRouteBuildRoute.withParam("physical_control_volume", true);
        if (uri.getLastPathSegment() != null) {
            StringBuilder sb = new StringBuilder("sslocal://land_tab?tabid=homepage_hangout");
            HangoutUtilsKt.LJIIL(queryParameter4, "enter_method", sb);
            if (Intrinsics.areEqual("web", queryParameter4)) {
                HangoutUtilsKt.LJIIL(Boolean.TRUE, "clear_enter_from", sb);
            }
            string = sb.toString();
        }
        smartRouteBuildRoute.withParam("back_to", string);
        return smartRouteBuildRoute.buildIntent();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService
    public final String LJIIJ(String hangoutOpen, String knowLedgeOpen, String str, String str2) {
        Intrinsics.checkNotNullParameter(hangoutOpen, "hangoutOpen");
        Intrinsics.checkNotNullParameter(knowLedgeOpen, "knowLedgeOpen");
        HangoutAndLearningMarkConfigData hangoutAndLearningMarkConfigData = HangoutAndLearningMarkConfig.LIZ;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("hangout_debug_open", hangoutOpen));
        arrayList.add(new Pair("knowledge_debug_open", knowLedgeOpen));
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            Intrinsics.checkNotNull(str);
            arrayList.add(new Pair("item_id", str));
        }
        if (StringUtilsKt.isNonNullOrEmpty(str2)) {
            Intrinsics.checkNotNull(str2);
            arrayList.add(new Pair("sec_uid", str2));
        }
        String url = ((HangoutAndLearningMarkConfigData) HangoutAndLearningMarkConfig.LIZIZ.getValue()).getUrl();
        if (!arrayList.isEmpty()) {
            Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                builderBuildUpon.appendQueryParameter((String) pair.getFirst(), (String) pair.getSecond());
            }
            url = builderBuildUpon.build().toString();
        }
        if (url == null) {
            return "";
        }
        return url;
    }
}
