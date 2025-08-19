package com.minigame.merge.miniapp.business.route;

import X.C0BAH;
import X.C0BAJ;
import X.C0BAM;
import X.C2230701CCj;
import X.C2230711CCk;
import X.C2230731CCm;
import X.C2230751CCo;
import X.C473260IaP;
import X.InterfaceC2230761CCp;
import X.InterfaceC486690Iw4;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS43S0100000_6;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaChecker;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.minigame.merge.miniapp.business.route.AbsSidebarRevisitService;
import com.minigame.merge.miniapp.business.route.SidebarRevisitServiceImpl;
import com.minigame.merge.miniapp.view.revisit.InspireVideoAdSidebarRevisitView;
import com.minigame.merge.miniapp.view.revisit.InterstitialSidebarRevisitView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class SidebarRevisitServiceImpl extends AbsSidebarRevisitService {
    public static final C2230751CCo Companion = new Object() { // from class: X.1CCo
    };
    public boolean a;
    public final C2230701CCj b;
    public InterfaceC2230761CCp callback;
    public boolean hasClickedBtn;

    public final boolean hasReward() {
        String strOptString;
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null || !Intrinsics.areEqual(schemeInfo.getCustomField("bdp_launch_type"), "resume")) {
            return false;
        }
        String launchFrom = schemeInfo.getLaunchFrom();
        JSONObject bdpLog = schemeInfo.getBdpLog();
        String strOptString2 = null;
        if (bdpLog != null) {
            strOptString = bdpLog.optString("oe_launch_from", "");
        } else {
            strOptString = null;
        }
        JSONObject bdpLog2 = schemeInfo.getBdpLog();
        if (bdpLog2 != null) {
            strOptString2 = bdpLog2.optString("oe_location", "");
        }
        if (!Intrinsics.areEqual(launchFrom, "homepage") && (!Intrinsics.areEqual(launchFrom, "mp_center_gc") || !Intrinsics.areEqual(strOptString, "homepage") || !Intrinsics.areEqual(strOptString2, "sidebar"))) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1CCj] */
    public SidebarRevisitServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.b = new InterfaceC486690Iw4() { // from class: X.1CCj
            @Override // X.InterfaceC486690Iw4
            public final void onBackground() {
            }

            @Override // X.InterfaceC486690Iw4
            public final void onBackgroundOverLimitTime() {
            }

            @Override // X.InterfaceC486690Iw4
            public final void onForeground() {
                SidebarRevisitServiceImpl sidebarRevisitServiceImpl = this.LIZ;
                if (sidebarRevisitServiceImpl.hasClickedBtn && sidebarRevisitServiceImpl.hasReward()) {
                    InterfaceC2230761CCp interfaceC2230761CCp = this.LIZ.callback;
                    if (interfaceC2230761CCp != null) {
                        interfaceC2230761CCp.LIZ(1, "close");
                    }
                    this.LIZ.hasClickedBtn = false;
                }
            }
        };
    }

    @Override // com.minigame.merge.miniapp.business.route.AbsSidebarRevisitService
    public void destroySidebarRevisitView(AbsSidebarRevisitService.AdType adType) {
        Intrinsics.checkNotNullParameter(adType, "adType");
        BdpPool.runOnMain(new ALambdaS572S0200000_47(this, adType, 29));
    }

    public final void reportSidebarEducationPageShow(AbsSidebarRevisitService.AdType adType) {
        C473260IaP c473260IaP = new C473260IaP("mp_sidebar_education_page_show", getAppContext(), null, null);
        LIZ(c473260IaP, adType);
        c473260IaP.LIZ();
    }

    public final C0BAJ findExistSidebarRevisitView(AbsSidebarRevisitService.AdType adType) {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null) {
            viewGroup = (ViewGroup) currentActivity.findViewById(R.id.q12);
        } else {
            viewGroup = null;
        }
        if (viewGroup instanceof ViewGroup) {
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    if (viewGroup != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                    }
                    int i2 = C2230711CCk.LIZ[adType.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof InspireVideoAdSidebarRevisitView)) {
                                return (C0BAJ) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                            }
                        } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof InterstitialSidebarRevisitView) {
                            return (C0BAJ) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                        }
                    } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C0BAM) {
                        return (C0BAJ) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    }
                }
            }
        }
        return null;
    }

    public final void reportSidebarEducationPageClick(AbsSidebarRevisitService.AdType adType, String str) {
        C473260IaP c473260IaP = new C473260IaP("mp_sidebar_education_page_click", getAppContext(), null, null);
        LIZ(c473260IaP, adType);
        c473260IaP.LIZ.kv("click_type", str);
        c473260IaP.LIZ();
    }

    @Override // com.minigame.merge.miniapp.business.route.AbsSidebarRevisitService
    public void showSidebarRevisitView(AbsSidebarRevisitService.AdType adType, InterfaceC2230761CCp callback) {
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        BdpPool.runOnMain(new ALambdaS572S0200000_47(this, adType, 32));
        ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZIZ(this.b);
    }

    public final void LIZ(C473260IaP c473260IaP, AbsSidebarRevisitService.AdType adType) {
        String gameType;
        String str;
        c473260IaP.LIZ.kv("_param_for_special", "micro_game");
        c473260IaP.LIZ.kv("mp_id", getAppContext().getAppInfo().getAppId());
        c473260IaP.LIZ.kv("mp_name", getAppContext().getAppInfo().getAppName());
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            gameType = schemeInfo.getGameType();
        } else {
            gameType = null;
        }
        c473260IaP.LIZ.kv("game_type", gameType);
        c473260IaP.LIZ.kv(Scene.SCENE_SERVICE, getAppContext().getAppInfo().getScene());
        c473260IaP.LIZ.kv("launch_from", getAppContext().getAppInfo().getLaunchFrom());
        c473260IaP.LIZ.kv("location", getAppContext().getAppInfo().getLocation());
        c473260IaP.LIZ.kv("function_from", adType.getValue());
        if (C2230731CCm.LIZ(adType).LIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c473260IaP.LIZ.kv("is_task_button_shown", str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.minigame.merge.miniapp.business.route.SidebarRevisitServiceImpl$getOrCreateView$onViewClickListener$1] */
    public final void getOrCreateView(final AbsSidebarRevisitService.AdType adType, final Activity activity) {
        ViewGroup viewGroup;
        boolean z;
        C0BAJ c0baj;
        C0BAJ interstitialSidebarRevisitView;
        Activity currentActivity = getAppContext().getCurrentActivity();
        ViewGroup viewGroup2 = null;
        if (currentActivity != null) {
            viewGroup = (ViewGroup) currentActivity.findViewById(R.id.q12);
        } else {
            viewGroup = null;
        }
        if (viewGroup instanceof ViewGroup) {
            viewGroup2 = viewGroup;
        }
        C0BAJ c0bajFindExistSidebarRevisitView = findExistSidebarRevisitView(adType);
        if (c0bajFindExistSidebarRevisitView == null) {
            int i = C2230711CCk.LIZ[adType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        interstitialSidebarRevisitView = new InspireVideoAdSidebarRevisitView(activity);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    interstitialSidebarRevisitView = new InterstitialSidebarRevisitView(activity);
                }
            } else {
                interstitialSidebarRevisitView = new C0BAJ(activity) { // from class: X.0BAM
                    public Map<Integer, View> b;

                    @Override // X.C0BAJ
                    public AbsSidebarRevisitService.AdType getAdType() {
                        return AbsSidebarRevisitService.AdType.BANNER;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(activity, null, 0);
                        Intrinsics.checkNotNullParameter(activity, "context");
                        LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d247b, this);
                        this.b = new LinkedHashMap();
                    }

                    public final View LIZJ(int i2) {
                        if (this.b == null) {
                            this.b = new LinkedHashMap();
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.b.get(Integer.valueOf(i2));
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i2);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                this.b.put(Integer.valueOf(i2), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                            } else {
                                return null;
                            }
                        }
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }

                    @Override // X.C0BAJ, android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.revisit.BannerSidebarRevisitView", "com_minigame_merge_miniapp_view_revisit_BannerSidebarRevisitView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    @Override // X.C0BAJ
                    public final void LIZ(C192199101a config, boolean z2, final Function0<Unit> onInitComplete) {
                        String strLIZIZ;
                        Intrinsics.checkNotNullParameter(config, "config");
                        Intrinsics.checkNotNullParameter(onInitComplete, "onInitComplete");
                        if (config.LIZ() && (strLIZIZ = config.LIZIZ()) != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZJ(R.id.qxk), new ACListenerS19S0200000_6(this, config, 73));
                            ((ImageView) LIZJ(R.id.qxk)).setVisibility(0);
                        } else {
                            ((ImageView) LIZJ(R.id.qxk)).setVisibility(8);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZJ(R.id.qxm), new ACListenerS43S0100000_6(this, 372));
                        String strLJ = config.LJ();
                        if (strLJ != null && !StringsKt__StringsKt.isBlank(strLJ)) {
                            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(config.LJ());
                            bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0BAN
                                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                                public final void onSuccess() {
                                    onInitComplete.invoke();
                                }

                                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                                public final void onFail(Exception e) {
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    BdpLogger.e("BannerSidebarRevisitView", "load background image failed.");
                                }
                            });
                            bdpLoadImageOptions.fitXY();
                            bdpLoadImageOptions.into(LIZJ(R.id.qxn));
                            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
                            if (!z2) {
                                onInitComplete.invoke();
                            }
                        }
                    }
                };
            }
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            interstitialSidebarRevisitView.setVisibility(8);
            if (viewGroup2 != null) {
                viewGroup2.addView(interstitialSidebarRevisitView, layoutParams);
            }
            z = true;
            c0baj = interstitialSidebarRevisitView;
        } else {
            z = false;
            c0baj = c0bajFindExistSidebarRevisitView;
        }
        ?? r3 = new C0BAH() { // from class: com.minigame.merge.miniapp.business.route.SidebarRevisitServiceImpl$getOrCreateView$onViewClickListener$1
            @Override // X.C0BAH
            public final void onCloseClick() {
                this.LIZ.reportSidebarEducationPageClick(adType, "close");
                this.LIZ.hideSidebarRevisitView(adType, false, true);
            }

            @Override // X.C0BAH
            public final void LIZ(String schema) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                if (SchemaChecker.INSTANCE.isNormalUri(schema)) {
                    SidebarRevisitServiceImpl sidebarRevisitServiceImpl = this.LIZ;
                    sidebarRevisitServiceImpl.hasClickedBtn = true;
                    sidebarRevisitServiceImpl.reportSidebarEducationPageClick(adType, "task");
                    AbsSidebarRevisitService.hideSidebarRevisitView$default(this.LIZ, adType, true, false, 4, null);
                    ((LaunchScheduler) this.LIZ.getAppContext().getService(LaunchScheduler.class)).tryFinishApp(100, null, null);
                    ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openSchema(HostAppInfoUtil.getHostApplication(), schema, (SidebarRevisitServiceImpl$getOrCreateView$onViewClickListener$1$onButtonClick$1) new Function2<Boolean, String, Unit>() { // from class: com.minigame.merge.miniapp.business.route.SidebarRevisitServiceImpl$getOrCreateView$onViewClickListener$1$onButtonClick$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("open sidebar schema result=");
                            sb.append(bool);
                            sb.append(", msg=");
                            sb.append(str);
                            BdpLogger.i("AbsSidebarRevisitService", StringBuilderCache.release(sb));
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
                BdpLogger.e("AbsSidebarRevisitService", "wrong schema, jump failed.");
            }
        };
        if (adType == AbsSidebarRevisitService.AdType.INSPIRE_VIDEO && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity, 1);
            this.a = true;
        }
        c0baj.LIZIZ(r3, C2230731CCm.LIZ(adType), z, new ALambdaS572S0200000_47(this, adType, 30));
        InterfaceC2230761CCp interfaceC2230761CCp = this.callback;
        if (interfaceC2230761CCp != null) {
            interfaceC2230761CCp.onShow();
        }
    }

    @Override // com.minigame.merge.miniapp.business.route.AbsSidebarRevisitService
    public void hideSidebarRevisitView(AbsSidebarRevisitService.AdType adType, boolean z, boolean z2) {
        String str;
        Intrinsics.checkNotNullParameter(adType, "adType");
        if (!z) {
            InterfaceC2230761CCp interfaceC2230761CCp = this.callback;
            if (interfaceC2230761CCp != null) {
                if (z2) {
                    str = "initiative_close";
                } else {
                    str = "close";
                }
                interfaceC2230761CCp.LIZ(0, str);
            }
            ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LJFF(this.b);
        }
        if (this.a) {
            Activity currentActivity = getAppContext().getCurrentActivity();
            if (currentActivity != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(currentActivity, 0);
            }
            this.a = false;
        }
        BdpPool.runOnMain(new ALambdaS572S0200000_47(this, adType, 31));
    }
}
