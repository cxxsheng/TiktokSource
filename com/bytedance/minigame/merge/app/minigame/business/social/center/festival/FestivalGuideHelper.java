package com.bytedance.minigame.merge.app.minigame.business.social.center.festival;

import X.C0JJ3;
import X.C0XNL;
import X.C483820IrR;
import X.C496360JRv;
import X.InterfaceC487070Iwg;
import X.RunnableC483950Ire;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate;
import com.bytedance.minigame.merge.appbase.helper.SettingsHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.activity.ActivityServiceInterface;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class FestivalGuideHelper extends AbsFloatViewDelegate<LuckyBagFloatLayout> {
    public static final Companion Companion = new Companion();
    public final String centerLink;
    public final String centerType;
    public final BdpAppContext context;
    public boolean hasRedDot;
    public boolean hasShown;
    public final String iconType;
    public final String iconUrl;
    public boolean isInCloseArea;
    public final String launchFrom;
    public final Lazy mActivityLifeListener$delegate;
    public final Lazy mLoginListener$delegate;
    public final String scene;
    public FestivalViewStatus status;

    public static final class Companion {
    }

    public final String getCenterLink() {
        return this.centerLink;
    }

    public final String getCenterType() {
        return this.centerType;
    }

    public final BdpAppContext getContext() {
        return this.context;
    }

    public final String getIconType() {
        return this.iconType;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    private final FestivalGuideHelper$mActivityLifeListener$2$1 getMActivityLifeListener() {
        return (FestivalGuideHelper$mActivityLifeListener$2$1) this.mActivityLifeListener$delegate.getValue();
    }

    public final FestivalGuideHelper$mLoginListener$2$1 getMLoginListener() {
        return (FestivalGuideHelper$mLoginListener$2$1) this.mLoginListener$delegate.getValue();
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate, com.bytedance.minigame.merge.app.minigame.basic.floatview.FloatViewEventListener
    public void informMoveStart() {
        super.informMoveStart();
        setStatus(FestivalViewStatus.MIDDLE);
        ((FestivalGuideService) this.context.getService(FestivalGuideService.class)).showCloseArea();
    }

    public final void tryEnterFestivalCenter() {
        ((UserInfoManager) this.context.getService(UserInfoManager.class)).fetchHostClientUserInfo(new InterfaceC487070Iwg() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.center.festival.FestivalGuideHelper.tryEnterFestivalCenter.1
            @Override // X.InterfaceC487070Iwg
            public void onFetched(C0JJ3 userInfo) {
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                if (userInfo.LJFF && !TextUtils.isEmpty(userInfo.LJI)) {
                    FestivalGuideHelper festivalGuideHelper = FestivalGuideHelper.this;
                    String str = userInfo.LJIIIIZZ;
                    Intrinsics.checkNotNullExpressionValue(str, "userInfo.sessionId");
                    festivalGuideHelper.realEnterFestivalCenter(str);
                    return;
                }
                if (FestivalGuideHelper.this.getContext().getCurrentActivity() == null) {
                    return;
                }
                BdpPool.runOnAsyncIfMain(new ALambdaS878S0100000_47(FestivalGuideHelper.this, 107));
            }
        });
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate
    public void hide() {
        super.hide();
        if (this.hasShown) {
            this.hasShown = false;
            FestivalGuideEventHelper.mpFloatCloseEvent(Boolean.valueOf(this.context.getAppInfo().isGame()), this.context.getAppInfo(), this.centerType, this.centerLink, this.iconType, this.iconUrl);
            ((FestivalGuideService) this.context.getService(FestivalGuideService.class)).updateLastCloseTime();
            ((ActivityServiceInterface) this.context.getService(ActivityServiceInterface.class)).unregisterActivityLifecycleCallbacks(getMActivityLifeListener());
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate
    public void show() {
        if (!TextUtils.isEmpty(this.centerLink) && !TextUtils.isEmpty(this.centerType)) {
            super.show();
            if (!this.hasShown) {
                this.hasShown = true;
                if (Intrinsics.areEqual(this.centerType, "micro_game") || Intrinsics.areEqual(this.centerType, "micro_app")) {
                    FestivalGuideEventHelper.mpShowEvent(Boolean.valueOf(Intrinsics.areEqual(this.centerType, "micro_game")), this.centerLink, this.launchFrom, "hover_button", this.scene, this.context.getAppInfo().getAppId(), this.context.getAppInfo().getAppName());
                }
                FestivalGuideEventHelper.mpFloatShowEvent(Boolean.valueOf(this.context.getAppInfo().isGame()), this.context.getAppInfo(), this.centerType, this.centerLink, this.iconType, this.iconUrl);
                ((ActivityServiceInterface) this.context.getService(ActivityServiceInterface.class)).registerActivityLifecycleCallbacks(getMActivityLifeListener());
            }
        }
    }

    private final void enterH5(String str) {
        BdpPool.runOnAsyncIfMain(new ALambdaS842S0100000_11(this, 315));
    }

    private final void enterMiniApp(final boolean z) {
        try {
            BdpPool.runOnAsyncIfMain(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.center.festival.FestivalGuideHelper.enterMiniApp.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    SchemaInfo.VersionType versionType;
                    SchemaInfo.Host host;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("launch_from", "in_mp");
                        jSONObject.put("entrance_form", "in_mp");
                        jSONObject.put("location", "hover_button");
                        if (!FestivalGuideHelper.this.getContext().getAppInfo().isLocalTest() || (versionType = SchemaInfo.VersionType.latest) != FestivalGuideHelper.this.getContext().getAppInfo().getVersionType()) {
                            versionType = SchemaInfo.VersionType.current;
                        }
                        SchemaInfo.Builder builder = new SchemaInfo.Builder();
                        builder.appId(FestivalGuideHelper.this.getCenterLink());
                        builder.bdpLog(jSONObject);
                        builder.versionType(versionType);
                        builder.scene(FestivalGuideHelper.this.scene);
                        if (z) {
                            host = SchemaInfo.Host.MICROGAME;
                        } else {
                            host = SchemaInfo.Host.MICROAPP;
                        }
                        builder.host(host);
                        SchemaInfo schemaInfoBuild = builder.build();
                        String jsonString = null;
                        if (FestivalGuideHelper.this.getContext().getAppInfo().isLandScape()) {
                            if (schemaInfoBuild != null) {
                                jsonString = schemaInfoBuild.toSchema();
                            }
                            C483820IrR.LJFF(jsonString, z, FestivalGuideHelper.this.getContext());
                            return;
                        }
                        String appId = FestivalGuideHelper.this.getContext().getAppInfo().getAppId();
                        Boolean boolValueOf = Boolean.valueOf(z);
                        MiniAppLaunchConfig miniAppLaunchConfig = FestivalGuideHelper.this.getMiniAppLaunchConfig(false, true);
                        String schema = schemaInfoBuild.toSchema();
                        if (miniAppLaunchConfig != null) {
                            jsonString = miniAppLaunchConfig.toJsonString();
                        }
                        BdpPool.execute(BdpTask.TaskType.IO, new RunnableC483950Ire(schema, appId, boolValueOf, jsonString));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.cen.fes.FestivalGuideHelper$enterMiniApp$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.cen.fes.fes5", "enmiapp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private final void setHasRedDot(boolean z) {
        this.hasRedDot = z;
        getFloatView().changeLayout(this.status, this.hasRedDot, false);
    }

    private final void setStatus(FestivalViewStatus festivalViewStatus) {
        this.status = festivalViewStatus;
        getFloatView().changeLayout(this.status, this.hasRedDot, false);
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate, com.bytedance.minigame.merge.app.minigame.basic.floatview.FloatViewEventListener
    public void informFallEnd(int i) {
        super.informFallEnd(i);
        if (i != 0) {
            if (i == 1) {
                setStatus(FestivalViewStatus.RIGHT);
                return;
            }
            return;
        }
        setStatus(FestivalViewStatus.LEFT);
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate, com.bytedance.minigame.merge.app.minigame.basic.floatview.FloatViewEventListener
    public void informEventUp(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.informEventUp(event);
        ((FestivalGuideService) this.context.getService(FestivalGuideService.class)).hideCloseArea();
        if (isPositionInCloseArea(getFloatView().getX(), getFloatView().getY())) {
            hide();
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate, com.bytedance.minigame.merge.app.minigame.basic.floatview.FloatViewEventListener
    public void informEventMove(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.informEventMove(event);
        if (!this.isInCloseArea && isPositionInCloseArea(getFloatView().getX(), getFloatView().getY())) {
            this.isInCloseArea = true;
            ((FestivalGuideService) this.context.getService(FestivalGuideService.class)).enterCloseArea();
        }
        if (this.isInCloseArea && !isPositionInCloseArea(getFloatView().getX(), getFloatView().getY())) {
            this.isInCloseArea = false;
            ((FestivalGuideService) this.context.getService(FestivalGuideService.class)).outCloseArea();
        }
    }

    public final void realEnterFestivalCenter(String str) {
        getFloatView().setVisibility(4);
        String str2 = this.centerType;
        int iHashCode = str2.hashCode();
        if (iHashCode != -94837210) {
            if (iHashCode != 3277) {
                if (iHashCode == 1355178125 && str2.equals("micro_game")) {
                    enterMiniApp(true);
                    return;
                }
                return;
            }
            if (!str2.equals("h5")) {
                return;
            }
            enterH5(str);
            return;
        }
        if (!str2.equals("micro_app")) {
            return;
        }
        enterMiniApp(false);
    }

    public final MiniAppLaunchConfig getMiniAppLaunchConfig(boolean z, boolean z2) {
        MiniAppLaunchConfig miniAppLaunchConfig = new MiniAppLaunchConfig();
        miniAppLaunchConfig.setHideStatusBarWhenFloat(true);
        miniAppLaunchConfig.setHideCapsuleButtonWhenFloat(z2);
        miniAppLaunchConfig.setContainerViewInitHeightRate(0.7f);
        miniAppLaunchConfig.setEnableContainerViewScrollInContainer(z);
        miniAppLaunchConfig.setCloseOnTouchOutside(true);
        return miniAppLaunchConfig;
    }

    private final boolean isPositionInCloseArea(float f, float f2) {
        float f3;
        double width = f + (getFloatView().getWidth() / 2.0d);
        double height = f2 + (getFloatView().getHeight() / 2.0d);
        if (!this.isInCloseArea) {
            f3 = 150.0f;
        } else {
            f3 = 164.0f;
        }
        this.context.getApplicationContext();
        if (width <= C496360JRv.LIZIZ(f3) && height >= getViewParentHeight() - r7) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate
    public int getAutoFallDirection(float f, float f2, int i) {
        float f3;
        double height = f2 + (getFloatView().getHeight() / 2.0d);
        if (!this.isInCloseArea) {
            f3 = 150.0f;
        } else {
            f3 = 164.0f;
        }
        this.context.getApplicationContext();
        if (height >= getViewParentHeight() - C496360JRv.LIZIZ(f3)) {
            return 1;
        }
        return i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FestivalGuideHelper(FrameLayout rootView, LuckyBagFloatLayout floatView, FestivalViewStatus initStatus, float f, BdpAppContext context, AbsFloatViewDelegate.Property property, String centerType, String centerLink, String iconUrl, String iconType) {
        super(rootView, floatView, property);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(floatView, "floatView");
        Intrinsics.checkNotNullParameter(initStatus, "initStatus");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(centerType, "centerType");
        Intrinsics.checkNotNullParameter(centerLink, "centerLink");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(iconType, "iconType");
        this.context = context;
        this.centerType = centerType;
        this.centerLink = centerLink;
        this.iconUrl = iconUrl;
        this.iconType = iconType;
        this.mActivityLifeListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS572S0200000_47(floatView, this, 20));
        int iLJIIL = C496360JRv.LJIIL(context.getApplicationContext(), context.getAppInfo().isLandScape());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(floatView, new FrameLayout.LayoutParams(-2, -2));
        floatView.setVisibility(8);
        floatView.init(initStatus, f, iconUrl, iconType, new ShowFloatBallCallback() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.center.festival.FestivalGuideHelper.1
            @Override // com.bytedance.minigame.merge.app.minigame.business.social.center.festival.ShowFloatBallCallback
            public void onSuccess() {
                FestivalGuideHelper.this.show();
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.center.festival.ShowFloatBallCallback
            public void onFail(String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                FestivalGuideHelper.this.hide();
            }
        });
        bindMoveWithChildView(floatView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(floatView, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.center.festival.FestivalGuideHelper$2$1

            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[FestivalViewStatus.values().length];
                    try {
                        iArr[FestivalViewStatus.LEFT.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.cen.fes.FestivalGuideHelper$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[FestivalViewStatus.RIGHT.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.ap.mi.bu.so.cen.fes.FestivalGuideHelper$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_app_minigame_business_social_center_festival_FestivalGuideHelper$2$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_bytedance_minigame_merge_app_minigame_business_social_center_festival_FestivalGuideHelper$2$1__onClick$___twin___(View view) throws JSONException {
                int i = WhenMappings.$EnumSwitchMapping$0[this.this$0.status.ordinal()];
                if (i != 1 && i != 2) {
                    return;
                }
                if (Intrinsics.areEqual(this.this$0.getCenterType(), "micro_game") || Intrinsics.areEqual(this.this$0.getCenterType(), "micro_app")) {
                    Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(this.this$0.getCenterType(), "micro_game"));
                    String centerLink2 = this.this$0.getCenterLink();
                    FestivalGuideHelper festivalGuideHelper = this.this$0;
                    FestivalGuideEventHelper.mpClickEvent(boolValueOf, centerLink2, festivalGuideHelper.launchFrom, "hover_button", festivalGuideHelper.scene, festivalGuideHelper.getContext().getAppInfo().getAppId(), this.this$0.getContext().getAppInfo().getAppName());
                }
                FestivalGuideEventHelper.mpFloatClickEvent(Boolean.valueOf(this.this$0.getContext().getAppInfo().isGame()), this.this$0.getContext().getAppInfo(), this.this$0.getCenterType(), this.this$0.getCenterLink(), this.this$0.getIconType(), this.this$0.getIconUrl());
                this.this$0.tryEnterFestivalCenter();
            }

            public static void com_bytedance_minigame_merge_app_minigame_business_social_center_festival_FestivalGuideHelper$2$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(FestivalGuideHelper$2$1 festivalGuideHelper$2$1, View view) throws JSONException {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_app_minigame_business_social_center_festival_FestivalGuideHelper$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(festivalGuideHelper$2$1, view);
                } else {
                    OperateMonitor.onClick(view, festivalGuideHelper$2$1.getClass().getName());
                    com_bytedance_minigame_merge_app_minigame_business_social_center_festival_FestivalGuideHelper$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(festivalGuideHelper$2$1, view);
                }
            }

            public static void com_bytedance_minigame_merge_app_minigame_business_social_center_festival_FestivalGuideHelper$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(FestivalGuideHelper$2$1 festivalGuideHelper$2$1, View view) throws JSONException {
                String simpleName;
                festivalGuideHelper$2$1.com_bytedance_minigame_merge_app_minigame_business_social_center_festival_FestivalGuideHelper$2$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(festivalGuideHelper$2$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.cen.fes.FestivalGuideHelper$2$1", "com_bytedance_minigame_merge_app_minigame_business_social_center_festival_FestivalGuideHelper$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        AbsFloatViewDelegate.AttachArea attachArea = getAttachArea();
        setAttachArea(attachArea.copy(attachArea.lStart, attachArea.lEnd, iLJIIL, attachArea.rEnd));
        this.launchFrom = "in_mp";
        this.scene = SettingsHelper.INSTANCE.getHostSettingsScene("in_mp");
        this.mLoginListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 106));
        this.status = FestivalViewStatus.RIGHT;
    }
}
