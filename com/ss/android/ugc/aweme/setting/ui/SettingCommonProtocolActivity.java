package com.ss.android.ugc.aweme.setting.ui;

import X.AnonymousClass1164;
import X.C01KL;
import X.C01KM;
import X.C03AU;
import X.C0US9;
import X.C0W6G;
import X.C0W6H;
import X.C0XE4;
import X.C0XNL;
import X.C1080600e7L;
import X.C1223340hpZ;
import X.C1254810ieK;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1465205hf;
import X.C1516505pw;
import X.C1516605px;
import X.C1861750yRG;
import X.C18NZ;
import X.C19270310Kk;
import X.C194921117s;
import X.C19512111Fk;
import X.C19UD;
import X.C1ISK;
import X.C1IUN;
import X.C2238101Cc1;
import X.C2238121Cc3;
import X.C2251331CxM;
import X.C2251411CxU;
import X.C2252141Cyf;
import X.C228100nc;
import X.C2397761Imx;
import X.C564520LyJ;
import X.C777202tz;
import X.C797102xC;
import X.C821560W4p;
import X.C831790WdK;
import X.C8386039h;
import X.C855730Xaq;
import X.C855760Xat;
import X.C855780Xav;
import X.C857320XdP;
import X.C857350XdS;
import X.InterfaceC192390108j;
import X.InterfaceC2252091Cya;
import Y.ACListenerS567S0100000_48;
import Y.ACListenerS84S0100000_48;
import Y.AConsumerS182S0000000_19;
import Y.AObjectS206S0200000_48;
import Y.AObjectS310S0100000_19;
import Y.AObjectS311S0100000_20;
import Y.AObjectS335S0100000_48;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.OnActivityResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.ttnet.TTMultiNetwork;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSubscriber;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.request.ImageRequest;
import com.google.gson.Gson;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryEasyQuitExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedSwitchPreviewEntry;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2HomePageLongPressExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewEntrySettingPageSwitchExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commerce.service.productcard.StatusResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.experiment.BrowsingHistoryTitleSettings;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.ab.DetailPagePauseConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.ab.DetailPagePauseEnableSetting;
import com.ss.android.ugc.aweme.feed.experiment.C2RecommendEntrySettingSwitch;
import com.ss.android.ugc.aweme.feed.model.poi.LifeSpuCardStruct;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ab.FeedPauseModeAB;
import com.ss.android.ugc.aweme.feed.screenshot_panel.config.ScreenshotPanelWithUserExperiment;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPanelRepository;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.hubble.api.service.DefaultHubbleSearchServiceImpl;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.INotificationManager;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxPostTabLayoutStyleExp;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lab.inner.service.IMusicDislikeService;
import com.ss.android.ugc.aweme.lab.inner.service.IShakeSwitchVideoService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.miniluna.MusicPluginGlueService;
import com.ss.android.ugc.aweme.mute.api.IMuteModeService;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.MuteModeServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiRequestApiServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.school.api.ISchoolService;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.school.service.SchoolServiceImpl;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.abtest.experiment.GuessSearchEntrySwitchExperiment;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchSettingsDisplayNameSettings;
import com.ss.android.ugc.aweme.search.helper.GuessSearchSwitchHelper;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.InAppUpdateServiceImpl;
import com.ss.android.ugc.aweme.setting.SearchMiddlePageSettings;
import com.ss.android.ugc.aweme.setting.SwitchNetSetting;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.ab.IMOfflinePushShowDetailAb;
import com.ss.android.ugc.aweme.setting.ab.LabelConfig;
import com.ss.android.ugc.aweme.setting.ab.SearchSuggestWordsSwitchSetting;
import com.ss.android.ugc.aweme.setting.serverpush.api.PushSettingsApiManager;
import com.ss.android.ugc.aweme.setting.services.C2PreviewSettingImpl;
import com.ss.android.ugc.aweme.setting.services.DppPauseSettingImpl;
import com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity;
import com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectManager;
import com.ss.android.ugc.aweme.update.HomePageSideBarShowUpdateDotAB;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class SettingCommonProtocolActivity extends C0XE4 implements View.OnClickListener {
    public static final /* synthetic */ int H1 = 0;
    public CommonItemView A;
    public CommonItemView B;
    public CommonItemView C;
    public C855760Xat C1;
    public CommonItemView D;
    public CommonItemView E;
    public CommonItemView F;
    public CommonItemView G;
    public CommonItemView H;
    public CommonItemView I;

    /* renamed from: J, reason: collision with root package name */
    public CommonItemView f12305J;
    public CommonItemView K;
    public CommonItemView L;
    public CommonItemView M;
    public CommonItemView N;

    /* renamed from: O, reason: collision with root package name */
    public CommonItemView f12306O;
    public CommonItemView P;
    public LifeSpuCardStruct P0;
    public CommonItemView Q;
    public CommonItemView R;
    public CommonItemView S;
    public CommonItemView T;
    public CommonItemView U;
    public CommonItemView V;
    public String V0;

    /* renamed from: Y, reason: collision with root package name */
    public LoadingDialog f12308Y;
    public TextView a;
    public CommonItemView b;
    public String b1;
    public CommonItemView c;
    public CommonItemView d;
    public CommonItemView e;
    public CommonItemView f;
    public CommonItemView g;
    public CommonItemView h;
    public View i;
    public CommonItemView j;
    public CommonItemView k;
    public CommonItemView l;

    /* renamed from: m, reason: collision with root package name */
    public CommonItemView f12309m;
    public CommonItemView n;
    public CommonItemView o;
    public CommonItemView p;
    public CommonItemView q;
    public CommonItemView r;
    public CommonItemView s;

    /* renamed from: t, reason: collision with root package name */
    public CommonItemView f12310t;
    public CommonItemView u;
    public CommonItemView v;
    public CommonItemView w;
    public CommonItemView x;
    public CommonItemView y;
    public InterfaceC2252091Cya y1;
    public CommonItemView z;
    public final IMuteModeService W = MuteModeServiceImpl.LJJ();

    /* renamed from: X, reason: collision with root package name */
    public final ISearchService f12307X = ISearchService.CC.getOrDefault();
    public final int Z = 110;
    public int H0 = 1;
    public final String L0 = "screenshots_guide_sharing";
    public final int g1 = 111;
    public final int p1 = 112;
    public final int u1 = 113;
    public final int v1 = 114;
    public final int x1 = 115;

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d327f;
    }

    /* JADX WARN: Type inference failed for: r11v142, types: [X.0Xat] */
    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        ISchoolService iSchoolServiceLJIL;
        boolean z;
        CommonItemView commonItemView;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        if (TextUtils.equals(getIntent().getStringExtra("enter_from"), "fast_entrance")) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("previous_page", "personal_homepage");
            eventMapBuilderNewBuilder.appendParam("enter_method", "teen_fast_entrance_alert");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_setting_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com_ss_android_ugc_aweme_setting_ui_SettingCommonProtocolActivity__onCreate$___twin___", "(Landroid/os/Bundle;)V", "0");
        }
        this.y1 = C19270310Kk.LIZIZ.LJIIIIZZ();
        ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
        layoutParams.height = StatusBarUtil.getStatusBarHeight();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.i, layoutParams);
        InterfaceC2252091Cya interfaceC2252091Cya = this.y1;
        if (interfaceC2252091Cya != null) {
            interfaceC2252091Cya.LIZIZ(this.c);
        }
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.selfWaterMarkSettingExperimentIsEnabled()) {
            IExternalService.Companion companion = IExternalService.Companion;
            if (companion.getOrNull() == null || !companion.getOrNull().abTestService().forbidSaveLocalWaterMark()) {
                this.f.setVisibility(0);
                this.f.setChecked(privacyPermissionService.isWaterMarkChecked(null));
            }
        }
        IExternalService.Companion companion2 = IExternalService.Companion;
        if (companion2.getOrNull() == null) {
            this.e.setVisibility(8);
        } else {
            this.e.setChecked(companion2.getOrDefault().configService().avsettingsConfig().enablePreUploadByUser());
        }
        BusinessComponentServiceUtils.getLabService().getClass();
        ((IMusicDislikeService) LocalTest.get().getInnerLabService(IMusicDislikeService.class)).isOpen();
        BusinessComponentServiceUtils.getLabService().getClass();
        ((IShakeSwitchVideoService) LocalTest.get().getInnerLabService(IShakeSwitchVideoService.class)).LIZIZ();
        if (!IMProxy.get().isImReduction()) {
            IMProxy.get().getExperimentService().LJIIJ();
        }
        this.k.setVisibility(8);
        IMProxy.get().getExperimentService().LJIIJ();
        this.H.setVisibility(8);
        MusicPluginGlueService.LJ().LIZLLL();
        C821560W4p c821560W4p = C821560W4p.LIZ;
        if (c821560W4p.LIZIZ() != 0) {
            this.r.setVisibility(0);
            this.r.setChecked(c821560W4p.LIZIZ() == 1);
        } else {
            this.r.setVisibility(8);
        }
        CommonItemView commonItemView2 = (CommonItemView) findViewById(R.id.dxx);
        if (commonItemView2 != null) {
            BrandService brandService = BrandService.INSTANCE;
            brandService.getClass();
            commonItemView2.setLeftText(C1ISK.LIZIZ.LJIILIIL().LIZJ(brandService.getString(R.string.__res_0x7f117b92, BrandService.LIZIZ)));
            commonItemView2.setRightUIMode(1);
        }
        CommonItemView commonItemView3 = (CommonItemView) findViewById(R.id.zrc);
        if (commonItemView3 != null) {
            commonItemView3.setLeftText(BrandService.INSTANCE.getString(R.string.__res_0x7f117eef));
            commonItemView3.setRightUIMode(1);
        }
        if (C777202tz.LIZ().LIZJ()) {
            this.j.setVisibility(0);
            C564520LyJ.LIZ(this.j);
            X3(Keva.getRepo("video_quality_keva").getInt("video_quality_type", 1));
        }
        this.l.setVisibility(8);
        if (!ABManager.getInstance().getBooleanValue(true, "user_with_play_history", 31744, true) && !C1IUN.LIZJ.LLJJJ()) {
            this.f12309m.setVisibility(8);
        } else {
            CommonItemView commonItemView4 = this.f12309m;
            if (commonItemView4 != null) {
                commonItemView4.setLeftText((String) BrowsingHistoryTitleSettings.LIZ.getValue());
                this.f12309m.setVisibility(0);
                if (C797102xC.LIZ == 0) {
                    this.f12309m.setChecked(C2397761Imx.LIZIZ.hasViewHistoryPermission());
                    this.f12309m.setRightUIMode(1);
                    this.f12309m.setRightText("");
                } else {
                    C564520LyJ.LIZ(this.f12309m);
                    this.f12309m.setRightUIMode(0);
                    CommonItemView commonItemView5 = this.f12309m;
                    C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
                    commonItemView5.setRightText(getString((c2397761Imx.hasViewHistoryPermission() || c2397761Imx.hasFrequentlyVisitedPermission()) ? R.string.__res_0x7f112b5a : R.string.__res_0x7f1124b3));
                }
            }
        }
        if (companion2.getOrNull() != null && companion2.getOrNull().abTestService().getSaveLocalOptV2Ui()) {
            this.f.setLeftText(BrandService.INSTANCE.getString(R.string.__res_0x7f117fad));
        } else {
            this.f.setLeftText(BrandService.INSTANCE.getString(R.string.__res_0x7f117fac));
        }
        if (RelationService.INSTANCE.shakeService().LIZ()) {
            this.n.setVisibility(0);
            String strLIZ = C0W6H.LIZ();
            if (!TextUtils.isEmpty(strLIZ)) {
                this.n.setLeftText(strLIZ);
                this.n.getIvwLeft().setImageDrawable(C831790WdK.LIZ(this, this.n.getResLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.TextPrimary)));
            }
            Integer numLIZIZ = C1465205hf.LIZLLL.LIZIZ(AccountProxyService.userService().getCurUser().getUid());
            if (numLIZIZ == null) {
                this.n.setRightUIMode(-1);
                AnonymousClass1164 anonymousClass1164 = AnonymousClass1164.LIZIZ;
                anonymousClass1164.LJIIJJI().LJI();
                anonymousClass1164.LJIIJJI().LJIILL("privacy_setting");
            } else if (numLIZIZ.intValue() == 1) {
                this.n.setRightUIMode(1);
                this.n.setChecked(false);
            } else {
                this.n.setRightUIMode(1);
                this.n.setChecked(true);
            }
        } else {
            this.n.setVisibility(8);
        }
        if (AccountProxyService.userService().getCurUser().isCardEditPageEnable == 1) {
            this.o.setVisibility(0);
            C564520LyJ.LIZ(this.o);
        } else {
            this.o.setVisibility(8);
        }
        this.p.setVisibility(8);
        if (IMOfflinePushShowDetailAb.a.LIZ()) {
            IMProxy.get().getExperimentService().LJIIJ();
        }
        this.q.setVisibility(8);
        INotificationManager iNotificationManagerLIZ = NotificationManager.LIZ();
        C0W6G c0w6g = C0W6G.LIZ;
        boolean z2 = iNotificationManagerLIZ.LJJIFFI() && iNotificationManagerLIZ.LIZLLL();
        CommonItemView commonItemView6 = this.q;
        c0w6g.getClass();
        C0W6G.LIZIZ(z2, commonItemView6);
        if (CommerceService.createICommerceServicebyMonsterPlugin(false).getProductCardService().LIZIZ()) {
            this.s.setVisibility(0);
        } else {
            this.s.setVisibility(8);
        }
        if (this.W.isMuteExperimentOpen()) {
            ALog.i("mute_open_douyin", "mute experiment open in setting page");
            this.u.setVisibility(0);
            this.u.setChecked(this.W.LJII());
        } else {
            ALog.i("mute_open_douyin", "mute experiment close in setting page");
            this.u.setVisibility(8);
        }
        if (ComplianceServiceProvider.businessService().isSelfInfoSettingEntranceTransfer()) {
            this.v.setVisibility(8);
        } else {
            String strPersonalRecommendSettingTitle = ComplianceServiceProvider.businessService().personalRecommendSettingTitle();
            if (!TextUtils.isEmpty(strPersonalRecommendSettingTitle)) {
                this.v.setLeftText(strPersonalRecommendSettingTitle);
                this.v.getIvwLeft().setImageDrawable(C831790WdK.LIZ(this, this.v.getResLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.TextPrimary)));
            }
            this.v.setVisibility(0);
            C564520LyJ.LIZ(this.v);
        }
        CopyOnWriteArrayList<C1080600e7L> copyOnWriteArrayList = SchoolServiceImpl.LIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISchoolService.class, false);
        if (serviceFromMap != null) {
            iSchoolServiceLJIL = (ISchoolService) serviceFromMap;
        } else {
            iSchoolServiceLJIL = SchoolServiceImpl.LJIL();
        }
        if (iSchoolServiceLJIL.LIZ()) {
            this.w.setVisibility(0);
            this.w.setChecked(C855730Xaq.LIZJ.LIZ(0, "school_daily_switch_on") == 0);
        } else {
            this.w.setVisibility(8);
        }
        if (SchoolService.INSTANCE.LJIILL()) {
            Drawable drawableLIZ = C831790WdK.LIZ(this, this.w.getResLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.TextPrimary));
            this.w.setLeftText("校园圈");
            this.w.getIvwLeft().setImageDrawable(drawableLIZ);
        }
        if (C194921117s.LIZIZ.isExperimentOn()) {
            IMProxy.get().getExperimentService().LJIIJ();
        }
        this.x.setVisibility(8);
        C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
        if (c855730Xaq.LIZ(0, "quick_teen_switch_open_show") == 1 && !AppContextManager.INSTANCE.isHotsoon()) {
            this.D.setVisibility(0);
            this.D.setChecked(c855730Xaq.LIZ(0, "quick_teen_switch_open") == 1);
        } else {
            this.D.setVisibility(8);
        }
        try {
            ((C1861750yRG) ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getImGlobalPlaneService()).getClass();
            z = !ABImGlobalPlaneExp.LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.set7", "inv", "java/lang/Exception", ProfileManager.VERSION);
            z = true;
        }
        if (C03AU.LIZ() && z) {
            this.E.setVisibility(0);
            this.E.setChecked(C855730Xaq.LIZJ.LIZ(1, "homepage_big_inbox") == 1);
        } else {
            this.E.setVisibility(8);
        }
        if (C01KL.LIZ()) {
            this.y.setVisibility(0);
            C564520LyJ.LIZ(this.y);
            CommonItemView commonItemView7 = this.y;
            ColorEffectManager.LIZ.getClass();
            C855780Xav.LIZ(commonItemView7, ColorEffectManager.LIZIZ());
        } else {
            this.y.setVisibility(8);
        }
        if (C01KM.LIZ()) {
            this.z.setVisibility(0);
            CommonItemView commonItemView8 = this.z;
            ColorEffectManager.LIZ.getClass();
            C855780Xav.LIZ(commonItemView8, ColorEffectManager.LIZJ());
            C564520LyJ.LIZ(this.z);
        } else {
            this.z.setVisibility(8);
        }
        CommonItemView commonItemView9 = (CommonItemView) findViewById(R.id.zn9);
        this.A = commonItemView9;
        commonItemView9.setVisibility(0);
        this.A.setChecked(C2397761Imx.LIZIZ.hasImageCommentSavedPermission());
        if (((Boolean) GuessSearchEntrySwitchExperiment.LIZ.getValue()).booleanValue()) {
            this.P.setVisibility(0);
            CommonItemView commonItemView10 = this.P;
            Lazy lazy = GuessSearchSwitchHelper.LIZ;
            String uid = AccountProxyService.userService().getCurUser().getUid();
            commonItemView10.setChecked(((Keva) GuessSearchSwitchHelper.LIZ.getValue()).getBoolean(uid != null ? uid : "", true));
            this.P.setLeftText(((C2252141Cyf) SearchSettingsDisplayNameSettings.LIZIZ.getValue()).LIZ());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from", "settings");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("recom_search_settings_show", jSONObject, "com.ss.android.ugc.aweme.search.helper.GuessSearchSwitchHelper", "com.ss.android.ugc.aweme.search.helper.GuessSearchSwitchHelper", "sendShowEvent", "()V", "0");
        } else {
            this.P.setVisibility(8);
        }
        if (!ScreenshotPanelWithUserExperiment.LIZ()) {
            this.f12305J.setVisibility(0);
            this.S.setVisibility(8);
            this.f12305J.setChecked(ScreenshotPanelRepository.Setting.LIZIZ("setting_page"));
        } else {
            this.f12305J.setVisibility(8);
            this.S.setVisibility(0);
            c4();
        }
        if (C2RecommendEntrySettingSwitch.LIZ() && C2RecommendFeedNewEntryExp.LJFF()) {
            ALog.i("FeedC2RecommendEntry", "showC2RecommendEntrySetting Visible");
            this.K.setVisibility(0);
            C564520LyJ.LIZ(this.K);
            if (C1516505pw.LIZ()) {
                this.K.setRightText(getString(R.string.__res_0x7f117f06));
            } else {
                this.K.setRightText(getString(R.string.__res_0x7f117f05));
            }
        } else {
            this.K.setVisibility(8);
        }
        if ((((Boolean) C2PreviewEntrySettingPageSwitchExp.LIZ.getValue()).booleanValue() || C2HomePageLongPressExp.LIZJ()) && C2FeedSwitchPreviewEntry.LIZIZ()) {
            ALog.i("C2PreviewEntry", "showC2PreviewEntrySetting Visible");
            this.L.setVisibility(0);
            C564520LyJ.LIZ(this.L);
        } else {
            this.L.setVisibility(8);
        }
        if (DetailPagePauseConfig.LIZ() && ((Boolean) DetailPagePauseEnableSetting.LIZ.getValue()).booleanValue()) {
            ALog.i("dppPauseEntry", "showDppPauseEntrySetting Visible");
            this.M.setVisibility(0);
            if (DppPauseSettingImpl.LIZIZ().isOpen()) {
                this.M.setRightText(getString(R.string.__res_0x7f117f06));
            } else {
                this.M.setRightText(getString(R.string.__res_0x7f117f05));
            }
            C564520LyJ.LIZ(this.M);
        } else {
            this.M.setVisibility(8);
        }
        C857320XdP.LIZ.getClass();
        C857350XdS c857350XdS = C857320XdP.LIZLLL;
        if (FeedPauseModeAB.LIZ() && c857350XdS != null) {
            this.N.setVisibility(0);
            this.N.setLeftIcon(c857350XdS.LIZLLL);
            this.N.setLeftText(c857350XdS.LIZ(this));
            if (C857320XdP.LIZIZ()) {
                this.N.setRightText(getString(R.string.__res_0x7f117f06));
            } else {
                this.N.setRightText(getString(R.string.__res_0x7f117f05));
            }
        } else {
            this.N.setVisibility(8);
        }
        boolean z3 = Keva.getRepo("network_keva").getBoolean("key_has_weak_net_happened_r", false);
        boolean z4 = Keva.getRepo("cloud_game_keva").getBoolean("KEY_CLOUD_GAME_OPEN_CELLULAR_ENHANCDMENT", false);
        if ((z3 || z4) && SwitchNetSetting.INSTANCE.isEnable()) {
            this.B.setVisibility(0);
            this.B.setChecked(C855730Xaq.LIZJ.LIZ(0, "key_switch_net_permission_r") == 1);
        } else if (SwitchNetSetting.INSTANCE.isEnable() && ABManager.getInstance().getBooleanValue(true, "switch_net_show_default_opt", ClientExpManager.switch_net_show_default_opt())) {
            this.B.setVisibility(0);
            this.B.setChecked(C855730Xaq.LIZJ.LIZ(0, "key_switch_net_permission_r") == 1);
        } else {
            this.B.setVisibility(8);
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull == null) {
            ALog.d("Tools-Client.album.ec", "[SettingCommonProtocolActivity] tools_plugin not load. Switch gone");
            this.C.setVisibility(8);
        } else {
            AwemePaasTargetUtilsKt.call(new AObjectS206S0200000_48(this, orNull, 3));
        }
        C19UD.LIZ.getClass();
        if (C19UD.LIZJ() || C1516605px.LIZ()) {
            this.F.setVisibility(0);
        } else {
            this.F.setVisibility(8);
        }
        this.G.setVisibility(0);
        C564520LyJ.LIZ(this.G);
        C855730Xaq c855730Xaq2 = C855730Xaq.LIZJ;
        if (c855730Xaq2.LIZ(1, "works_title_support_search") == 1) {
            this.G.setRightText(getString(R.string.__res_0x7f112b5a));
        } else {
            this.G.setRightText(getString(R.string.__res_0x7f1124b3));
        }
        CommonItemView commonItemView11 = this.I;
        if (commonItemView11 != null) {
            C564520LyJ.LIZ(commonItemView11);
        }
        boolean zIsStaggerLayoutSupported = C19512111Fk.LIZIZ.getPostCacheSerialType().isStaggerLayoutSupported();
        boolean zLIZ = JxPostTabLayoutStyleExp.LIZ();
        if (zIsStaggerLayoutSupported && !zLIZ) {
            this.b.setVisibility(0);
        } else {
            this.b.setVisibility(8);
        }
        if (C228100nc.LIZ) {
            this.f12306O.setVisibility(0);
            this.f12306O.setChecked(C1223340hpZ.LIZ(AccountProxyService.userService().getCurUser().getUid()));
        } else {
            this.f12306O.setVisibility(8);
        }
        if (this.f12307X.J()) {
            this.Q.setVisibility(0);
            this.Q.setChecked(this.f12307X.LLLFFI());
        } else {
            this.Q.setVisibility(8);
        }
        CommonItemView commonItemView12 = (CommonItemView) findViewById(R.id.zox);
        this.R = commonItemView12;
        commonItemView12.setChecked(Keva.getRepo("feed_cache_refresh_switch").getBoolean("switch", true));
        this.T = (CommonItemView) findViewById(R.id.zrf);
        View viewFindViewById = findViewById(R.id.oge);
        AwemePaasTargetUtilsKt.call(new AObjectS335S0100000_48(this, 9));
        this.U = (CommonItemView) findViewById(R.id.zn__res_0x7f0aa754);
        int iLIZ = c855730Xaq2.LIZ(0, "comment_translate");
        if (iLIZ != 0) {
            this.U.setVisibility(0);
            this.U.setChecked(iLIZ == 1);
        }
        this.V = (CommonItemView) findViewById(R.id.zre);
        this.C1 = new C18NZ() { // from class: X.0Xat
            @Override // X.C18NZ
            public final void LJJLL(boolean z5) {
                SettingCommonProtocolActivity settingCommonProtocolActivity = this.a;
                CommonItemView commonItemView13 = settingCommonProtocolActivity.V;
                if (commonItemView13 != null) {
                    if (!z5) {
                        commonItemView13.setVisibility(8);
                    } else {
                        commonItemView13.setVisibility(0);
                        settingCommonProtocolActivity.V.setLeftText(SearchMiddlePageSettings.getConfig().getSetGuessViewTitleText());
                    }
                    C855730Xaq.LIZJ.LIZLLL(z5 ? 1 : 0, "show_search_feed_config_entrance");
                }
            }
        };
        ComplianceBusinessServiceImpl.LIZ().addPersonalRecommendStatusListener(this.C1);
        int iLIZ2 = c855730Xaq2.LIZ(0, "show_search_feed_config_entrance");
        boolean zIsPersonalRecommendOn = ComplianceBusinessServiceImpl.LIZ().isPersonalRecommendOn();
        boolean enableShowSearchMiddlePageGuessViewSetting = SearchMiddlePageSettings.getConfig().getEnableShowSearchMiddlePageGuessViewSetting();
        if (iLIZ2 > 0 && zIsPersonalRecommendOn && enableShowSearchMiddlePageGuessViewSetting) {
            this.V.setVisibility(0);
        } else {
            this.V.setVisibility(8);
        }
        this.V.setRightUIMode(0);
        if (c855730Xaq2.LIZ(0, "show_search_feed") > 0) {
            this.V.setRightText(getString(R.string.__res_0x7f112b5a));
        } else {
            this.V.setRightText(getString(R.string.__res_0x7f1124b3));
        }
        List<String> imageList = SearchMiddlePageSettings.getImageList();
        if (Build.VERSION.SDK_INT >= 24) {
            final ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(Runtime.getRuntime().availableProcessors() * 2);
            final AtomicInteger atomicInteger = new AtomicInteger(0);
            new AtomicInteger(imageList.size());
            CompletableFuture.allOf((CompletableFuture[]) imageList.stream().map(new Function() { // from class: X.1CyX
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    SettingCommonProtocolActivity settingCommonProtocolActivity = this.LIZ;
                    AtomicInteger atomicInteger2 = atomicInteger;
                    ExecutorService executorService = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool;
                    settingCommonProtocolActivity.getClass();
                    return CompletableFuture.runAsync(new Runnable((String) obj, executorService, atomicInteger2) { // from class: X.0L78
                        public final /* synthetic */ String b;
                        public final /* synthetic */ ExecutorService c;

                        @Override // java.lang.Runnable
                        public final void run() {
                            SettingCommonProtocolActivity settingCommonProtocolActivity2 = this.a;
                            String str = this.b;
                            ExecutorService executorService2 = this.c;
                            settingCommonProtocolActivity2.getClass();
                            Fresco.getImagePipeline().prefetchToDiskCache(ImageRequest.fromUri(str), settingCommonProtocolActivity2).subscribe(new DataSubscriber<Void>() { // from class: X.0L77
                                @Override // com.facebook.datasource.DataSubscriber
                                public final void onProgressUpdate(DataSource<Void> dataSource) {
                                }

                                @Override // com.facebook.datasource.DataSubscriber
                                public final void onCancellation(DataSource<Void> dataSource) {
                                    dataSource.close();
                                }

                                @Override // com.facebook.datasource.DataSubscriber
                                public final void onFailure(DataSource<Void> dataSource) {
                                    dataSource.close();
                                }

                                @Override // com.facebook.datasource.DataSubscriber
                                public final void onNewResult(DataSource<Void> dataSource) {
                                    if (dataSource.isFinished()) {
                                        dataSource.close();
                                    }
                                }
                            }, executorService2);
                        }
                    }, executorService);
                }
            }).toArray(new IntFunction() { // from class: X.1Cyc
                @Override // java.util.function.IntFunction
                public final Object apply(int i) {
                    return new CompletableFuture[i];
                }
            })).whenComplete(new BiConsumer() { // from class: X.1Cye
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                }
            });
        }
        ALog.i("HighLightItemView", "highlightItemView called01");
        View viewLIZ = C2251411CxU.LIZ(viewFindViewById, getIntent());
        if (viewLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("highlightItemView called02 view=");
            sb.append(viewLIZ);
            ALog.i("HighLightItemView", StringBuilderCache.release(sb));
            if (viewLIZ instanceof CommonItemView) {
                C2251411CxU.LIZIZ((ScrollView) findViewById(R.id.ohc), (CommonItemView) viewLIZ, this);
            }
        }
        if (!FeedPinchService.INSTANCE.getPIPService().isPIPFeatEnable()) {
            this.I.setVisibility(8);
        } else {
            this.I.setLeftText("画中画播放视频");
            this.I.getIvwLeft().setImageDrawable(C831790WdK.LIZ(this, this.I.getResLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.TextPrimary)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.I, new ACListenerS84S0100000_48(this, 28));
        }
        CommonItemView commonItemView13 = this.I;
        if (commonItemView13 != null) {
            commonItemView13.setVisibility(8);
        }
        CommonItemView commonItemView14 = this.u;
        if (commonItemView14 != null) {
            commonItemView14.setVisibility(8);
        }
        this.a.setText(R.string.__res_0x7f117bb3);
        if (CommerceService.createICommerceServicebyMonsterPlugin(false).getProductCardService().LIZIZ()) {
            Single.create(new SingleOnSubscribe<StatusResponse>() { // from class: X.10ow
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<StatusResponse> singleEmitter) {
                    ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
                    if (iCommerceServiceCreateICommerceServicebyMonsterPlugin != null) {
                        StatusResponse statusResponseLIZ = iCommerceServiceCreateICommerceServicebyMonsterPlugin.getProductCardService().LIZ();
                        if (statusResponseLIZ != null && statusResponseLIZ.getStatusCode() == 0) {
                            singleEmitter.onSuccess(statusResponseLIZ);
                        } else {
                            singleEmitter.onError(new Throwable());
                        }
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<StatusResponse>() { // from class: X.1BMD
                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(StatusResponse statusResponse) {
                    StatusResponse statusResponse2 = statusResponse;
                    if (statusResponse2.getStatusCode() == 0 && statusResponse2.LIZ() != null) {
                        this.a.s.setChecked(statusResponse2.LIZ().getSubscription().booleanValue());
                    }
                }
            });
        }
        if (C8386039h.LIZIZ() != -1) {
            if (C8386039h.LIZIZ() != -1 && (commonItemView = this.f12310t) != null) {
                commonItemView.setChecked(C8386039h.LIZIZ() == 1);
            }
            Serializable serializableExtra = getIntent().getSerializableExtra("life_spu_card");
            if (serializableExtra instanceof LifeSpuCardStruct) {
                this.P0 = (LifeSpuCardStruct) serializableExtra;
            } else {
                try {
                    this.P0 = (LifeSpuCardStruct) new Gson().fromJson(serializableExtra.toString(), LifeSpuCardStruct.class);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.ui.set7", "ind", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("LifeSpuCard", e2.getMessage());
                }
            }
            this.V0 = getIntent().getStringExtra("enter_method");
            this.b1 = getIntent().getStringExtra("enter_from");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.k, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f12309m, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.n, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.o, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.p, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.q, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.r, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.s, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f12310t, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.u, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.v, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.w, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.x, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.y, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.z, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.B, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.C, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.D, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.E, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.F, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.G, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.H, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f12305J, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f12306O, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.P, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.S, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.Q, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.A, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.R, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.T, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.U, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.K, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.L, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.M, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.N, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.V, this);
        CommonItemView commonItemView15 = this.d;
        if (commonItemView15 != null) {
            C564520LyJ.LIZ(commonItemView15);
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (appContextManager.isPreinstall() || appContextManager.isDouyinOS() || HomePageSideBarShowUpdateDotAB.LIZ()) {
            this.d.setVisibility(8);
        }
        C2251331CxM.LJ(this, (ViewGroup) findViewById(R.id.ohc), getIntent());
        if (C2RecommendEntrySettingSwitch.LIZ() && C2RecommendFeedNewEntryExp.LJFF() && getIntent() != null && getIntent().getIntExtra("show_homepage_shortcut_dialog", 0) == 1) {
            ALog.i("C2RecommendEntry", "clickShowC2RecommendEntrySettingsSwitch");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AnonymousClass1(this, C1516505pw.LIZ()));
        }
        if ((((Boolean) C2PreviewEntrySettingPageSwitchExp.LIZ.getValue()).booleanValue() || C2HomePageLongPressExp.LIZJ()) && C2FeedSwitchPreviewEntry.LIZIZ() && getIntent() != null && getIntent().getIntExtra("show_homepage_tab_single_tap_dialog", 0) == 1) {
            Y3();
        }
        if (DetailPagePauseConfig.LIZ() && ((Boolean) DetailPagePauseEnableSetting.LIZ.getValue()).booleanValue() && getIntent() != null && getIntent().getIntExtra("show_recommend_panel_dialog", 0) == 1) {
            ALog.i("DppPauseEntry", "clickDppPauseEntrySettingsSwitch");
            DppPauseSettingImpl.LIZIZ().LIZ(this, new AObjectS310S0100000_19(this, 23));
        }
    }

    public final void LLLJL() {
        LoadingDialog loadingDialog = this.f12308Y;
        if (loadingDialog != null && loadingDialog.isShowing()) {
            this.f12308Y.dismiss();
        }
    }

    public final String a4() {
        String stringExtra;
        if (getIntent() != null && (stringExtra = getIntent().getStringExtra("trace_enter_from")) != null) {
            return stringExtra;
        }
        return "setting_page";
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        this.y1 = null;
        ComplianceBusinessServiceImpl.LIZ().removePersonalRecommendStatusListener(this.C1);
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    /* renamed from: com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity$1, reason: invalid class name */
    /* loaded from: classes42.dex */
    public class AnonymousClass1 extends ShowC2RecommendEntrySettingDialog {
        @Override // com.ss.android.ugc.aweme.setting.ui.ShowC2RecommendEntrySettingDialog
        public void switchClickCallBack() throws Throwable {
            SettingCommonProtocolActivity.this.showLoadingDialog();
            Single.create(new SingleOnSubscribe<BaseResponse>() { // from class: X.0GDs
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<BaseResponse> singleEmitter) {
                    singleEmitter.onSuccess(new BaseResponse());
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.1BM9
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th) {
                    SettingCommonProtocolActivity.this.LLLJL();
                    this.a.setEnableShowC2RecommendEntry(!r1.getEnableShowC2RecommendEntry());
                    DmtSettingSwitch switchView = this.a.getSwitchView();
                    if (switchView != null) {
                        switchView.setChecked(this.a.getEnableShowC2RecommendEntry());
                        this.a.setContentDescription(switchView);
                    }
                    DmtToast.makeNegativeToast(SettingCommonProtocolActivity.this, R.string.__res_0x7f116590).show();
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(BaseResponse baseResponse) {
                    String str;
                    Keva keva;
                    this.a.dismiss();
                    SettingCommonProtocolActivity.this.LLLJL();
                    if (this.a.getEnableShowC2RecommendEntry()) {
                        SettingCommonProtocolActivity settingCommonProtocolActivity = SettingCommonProtocolActivity.this;
                        settingCommonProtocolActivity.K.setRightText(settingCommonProtocolActivity.getString(R.string.__res_0x7f112b5a));
                        str = "on";
                    } else {
                        SettingCommonProtocolActivity settingCommonProtocolActivity2 = SettingCommonProtocolActivity.this;
                        settingCommonProtocolActivity2.K.setRightText(settingCommonProtocolActivity2.getString(R.string.__res_0x7f1124b3));
                        str = "off";
                    }
                    C1516505pw.LIZIZ(this.a.getEnableShowC2RecommendEntry());
                    EventBusWrapper.post(new C1BLU(this.a.getEnableShowC2RecommendEntry()));
                    ALog.i("FeedC2RecommendEntry", "clickShowC2RecommendEntrySettingsSwitch onSuccess:" + this.a.getEnableShowC2RecommendEntry());
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("to_status", str);
                    eventMapBuilderNewBuilder.appendParam("enter_method", SettingCommonProtocolActivity.this.a4());
                    if (C2EntryEasyQuitExp.LIZ() && (keva = C1BL6.LIZJ.LIZ) != null && keva.getBoolean("c2_show_easy_close", false)) {
                        eventMapBuilderNewBuilder.appendParam("if_newui_hide", 1);
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("square_interected_setting_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity$1$1", "onSuccess", "(Lcom/ss/android/ugc/aweme/base/api/BaseResponse;)V", "0");
                }
            });
        }

        public AnonymousClass1(Context context, boolean z) {
            super(context, z);
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity$32, reason: invalid class name */
    /* loaded from: classes23.dex */
    public class AnonymousClass32 extends SettingWorksTitleSupportSearchDialog {
        @Override // com.ss.android.ugc.aweme.setting.ui.SettingWorksTitleSupportSearchDialog
        public void switchClickCallBack() throws Throwable {
            SettingCommonProtocolActivity.this.showLoadingDialog();
            Single.create(new SingleOnSubscribe<BaseResponse>() { // from class: X.0GDu
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<BaseResponse> singleEmitter) {
                    singleEmitter.onSuccess(PushSettingsApiManager.LJII("works_title_support_search", this.LIZ.getEnableSettingWorksTitleSearch() ? 1 : 0));
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.05q3
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th) {
                    SettingCommonProtocolActivity.this.LLLJL();
                    this.a.setEnableSettingWorksTitleSearch(!r1.getEnableSettingWorksTitleSearch());
                    DmtSettingSwitch switchView = this.a.getSwitchView();
                    if (switchView != null) {
                        switchView.setChecked(this.a.getEnableSettingWorksTitleSearch());
                        this.a.setContentDescription(switchView);
                    }
                    DmtToast.makeNegativeToast(SettingCommonProtocolActivity.this, R.string.__res_0x7f116590).show();
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(BaseResponse baseResponse) {
                    this.a.dismiss();
                    SettingCommonProtocolActivity.this.LLLJL();
                    if (this.a.getEnableSettingWorksTitleSearch()) {
                        SettingCommonProtocolActivity settingCommonProtocolActivity = SettingCommonProtocolActivity.this;
                        settingCommonProtocolActivity.G.setRightText(settingCommonProtocolActivity.getString(R.string.__res_0x7f112b5a));
                    } else {
                        SettingCommonProtocolActivity settingCommonProtocolActivity2 = SettingCommonProtocolActivity.this;
                        settingCommonProtocolActivity2.G.setRightText(settingCommonProtocolActivity2.getString(R.string.__res_0x7f1124b3));
                    }
                    C855730Xaq.LIZJ.LIZLLL(this.a.getEnableSettingWorksTitleSearch() ? 1 : 0, "works_title_support_search");
                }
            });
        }

        public AnonymousClass32(Context context, boolean z) {
            super(context, z);
        }
    }

    public final void Y3() {
        ALog.i("C2PreviewEntry", "clickShowC2PreviewEntrySettingsSwitch");
        if (C2HomePageLongPressExp.LIZIZ()) {
            C2PreviewSettingImpl.LJ().LIZIZ(this, true, false, a4(), null);
        } else {
            C2PreviewSettingImpl.LJ().LIZLLL(this, false, new AObjectS311S0100000_20(this, 4));
        }
    }

    public final void c4() {
        int i;
        C564520LyJ.LIZ(this.S);
        this.S.setRightUIMode(0);
        CommonItemView commonItemView = this.S;
        if (ScreenshotPanelRepository.Setting.LIZIZ("setting_page")) {
            i = R.string.__res_0x7f112b5a;
        } else {
            i = R.string.__res_0x7f1124b3;
        }
        commonItemView.setRightText(getString(i));
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.set7", "com_ss_android_ugc_aweme_setting_ui_SettingCommonProtocolActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.set7", "com_ss_android_ugc_aweme_setting_ui_SettingCommonProtocolActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void showLoadingDialog() {
        LoadingDialog loadingDialog = this.f12308Y;
        if (loadingDialog == null) {
            LoadingDialog loadingDialogShow = LoadingDialog.show(this, "");
            this.f12308Y = loadingDialogShow;
            loadingDialogShow.setIndeterminate(false);
        } else {
            if (loadingDialog.isShowing()) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.f12308Y);
            this.f12308Y.showLoading();
        }
    }

    public void exit(View view) {
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Z3(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            Z3(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(int i) {
        super.setContentView(i);
        C1254810ieK.LIZ(this, getWindow().getDecorView());
        new SettingCommonProtocolActivity_ViewBinding(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
    }

    public final void X3(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.j.setRightText(getString(R.string.__res_0x7f11b74c));
                }
            } else {
                this.j.setRightText(getString(R.string.__res_0x7f11b74a));
            }
        } else {
            this.j.setRightText(getString(R.string.__res_0x7f11b756));
        }
        this.H0 = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v180, types: [X.0tkF] */
    public void com_ss_android_ugc_aweme_setting_ui_SettingCommonProtocolActivity__onClick$___twin___(View view) throws Throwable {
        final CommonItemView commonItemView;
        int id = view.getId();
        if (id == R.id.gqm) {
            InterfaceC2252091Cya interfaceC2252091Cya = this.y1;
            if (interfaceC2252091Cya != null) {
                interfaceC2252091Cya.LIZ(this.c);
                return;
            }
            return;
        }
        if (id == R.id.ud5) {
            TrackerAttributionWrapper.LIZLLL("homepage_layout_setting", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "clickPostTabStyle", "()V", "0");
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, new Intent(this, (Class<?>) PostTabStyleSwitchActivity.class));
            return;
        }
        boolean z = false;
        if (id == R.id._3vy_res_0x7f0ac1d2) {
            InAppUpdateServiceImpl.createIInAppUpdatesServicebyMonsterPlugin(false).checkNewVersion(this, this);
            return;
        }
        int i = 1;
        if (id == R.id.ufc) {
            showLoadingDialog();
            final boolean z2 = !this.e.LJIIIZ();
            Single.create(new SingleOnSubscribe<BaseResponse>() { // from class: X.0GDr
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<BaseResponse> singleEmitter) {
                    int i2;
                    try {
                        if (z2) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        singleEmitter.onSuccess(PushSettingsApiManager.LJII("enable_pre_upload", i2));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.SettingCommonProtocolActivity$21", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                        singleEmitter.tryOnError(e);
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0W5z
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th) {
                    this.b.LLLJL();
                    DmtToast.makeNegativeToast(this.b, R.string.__res_0x7f116590).show();
                    SettingCommonProtocolActivity settingCommonProtocolActivity = this.b;
                    boolean z3 = z2;
                    settingCommonProtocolActivity.getClass();
                    SettingCommonProtocolActivity.d4(false, z3);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(BaseResponse baseResponse) {
                    this.b.LLLJL();
                    this.b.e.setChecked(z2);
                    IExternalService.Companion.getOrDefault().configService().avsettingsConfig().setEnablePreUploadByUser(this.b.e.LJIIIZ());
                    SettingCommonProtocolActivity settingCommonProtocolActivity = this.b;
                    boolean z3 = z2;
                    settingCommonProtocolActivity.getClass();
                    SettingCommonProtocolActivity.d4(true, z3);
                }
            });
            return;
        }
        if (id == R.id.rsq) {
            BusinessComponentServiceUtils.getLabService().getClass();
            ((IMusicDislikeService) LocalTest.get().getInnerLabService(IMusicDislikeService.class)).LIZIZ();
            return;
        }
        if (id == R.id.x0s) {
            BusinessComponentServiceUtils.getLabService().getClass();
            ((IShakeSwitchVideoService) LocalTest.get().getInnerLabService(IShakeSwitchVideoService.class)).LIZ(this);
            return;
        }
        if (id == R.id.zrt) {
            Intent intent = new Intent(this, (Class<?>) SettingVideoQualityActivity.class);
            intent.putExtra("video_quality_type", this.H0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this, intent, this.Z);
            return;
        }
        if (id == R.id.zq2) {
            final boolean z3 = !this.k.LJIIIZ();
            Single.create(new SingleOnSubscribe<BaseResponse>() { // from class: X.0GDa
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<BaseResponse> singleEmitter) {
                    int i2;
                    try {
                        if (z3) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        singleEmitter.onSuccess(PushSettingsApiManager.LJII("enable_rec_emoticon", i2));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.SettingCommonProtocolActivity$23", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                        singleEmitter.tryOnError(e);
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0W57
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th) {
                    this.b.LLLJL();
                    DmtToast.makeNegativeToast(this.b, R.string.__res_0x7f116590).show();
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(BaseResponse baseResponse) {
                    this.b.LLLJL();
                    this.b.k.setChecked(z3);
                    IMProxy.get().getSpService().LJIJJ(this.b.k.LJIIIZ());
                    IMProxy.get().getSpService().LJIILIIL();
                    String str = "on";
                    if (!IMProxy.get().getExperimentService().LJJLIIIJJIZ()) {
                        SettingCommonProtocolActivity settingCommonProtocolActivity = this.b;
                        boolean z4 = z3;
                        settingCommonProtocolActivity.getClass();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        if (!z4) {
                            str = "off";
                        }
                        eventMapBuilderNewBuilder.appendParam("to_status", str);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("chat_emoji_recommend_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "mobRecEmoticon", "(Z)V", "0");
                        return;
                    }
                    SettingCommonProtocolActivity settingCommonProtocolActivity2 = this.b;
                    boolean z5 = z3;
                    settingCommonProtocolActivity2.getClass();
                    if (!z5) {
                        str = "off";
                    }
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("label", "chat_functions_recommend");
                    eventMapBuilderNewBuilder2.appendParam("to_status", str);
                    eventMapBuilderNewBuilder2.appendParam("enter_from", "general_setting");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_switch", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "mobNotificationSwitch", "(Ljava/lang/String;Ljava/lang/String;Z)V", "0");
                }
            });
            return;
        }
        if (id == R.id.zrd) {
            showLoadingDialog();
            final boolean z4 = !this.l.LJIIIZ();
            Single.create(new SingleOnSubscribe<BaseResponse>() { // from class: X.1Cc0
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<BaseResponse> singleEmitter) {
                    singleEmitter.onSuccess(PushSettingsApiManager.LJII(this.LIZIZ.L0, z4 ? 1 : 0));
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0W59
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th) {
                    this.b.LLLJL();
                    DmtToast.makeNegativeToast(this.b, R.string.__res_0x7f116590).show();
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(BaseResponse baseResponse) {
                    String str;
                    SettingCommonProtocolActivity settingCommonProtocolActivity = this.b;
                    boolean z5 = z4;
                    settingCommonProtocolActivity.getClass();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    if (z5) {
                        str = "on";
                    } else {
                        str = "off";
                    }
                    eventMapBuilderNewBuilder.appendParam("status", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("screenshot_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "mobScreenshotSwitch", "(Z)V", "0");
                    this.b.LLLJL();
                    this.b.l.setChecked(z4);
                    IMProxy.get().getSpService().LJII(this.b.l.LJIIIZ());
                }
            });
            return;
        }
        String str = "on";
        if (id == R.id.zo__res_0x7f0aa77f) {
            if (isFinishing()) {
                return;
            }
            if (C797102xC.LIZ == 0) {
                boolean zLJIIIZ = this.f12309m.LJIIIZ();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (zLJIIIZ) {
                    str = "off";
                }
                eventMapBuilderNewBuilder.appendParam("to_status", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_history_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "switchHistoryPlayRecord", "()V", "0");
                this.f12309m.setChecked(!r1.LJIIIZ());
                Single singleObserveOn = C19270310Kk.LIZIZ.LIZJ().LIZIZ(zLJIIIZ ? 1 : 0, "view_history_permission").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                final int i2 = zLJIIIZ ? 1 : 0;
                singleObserveOn.subscribe(new SingleObserver<BaseResponse>() { // from class: X.05q8
                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable disposable) {
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable th) {
                        this.b.f12309m.setChecked(C2397761Imx.LIZIZ.hasViewHistoryPermission());
                        DmtToast.makeNegativeToast(this.b, R.string.__res_0x7f117d7f).show();
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(BaseResponse baseResponse) {
                        C855730Xaq.LIZJ.LIZLLL(i2, "key_view_history_permission");
                        this.b.f12309m.setChecked(C2397761Imx.LIZIZ.hasViewHistoryPermission());
                    }
                });
                return;
            }
            SmartRouter.buildRoute(this, "aweme://setting/browsing_history").open(this.u1);
            return;
        }
        if (id == R.id.hg__res_0x7f0a3466) {
            SmartRouter.buildRoute(this, "//profile_edit_card_entry").open();
            return;
        }
        if (id == R.id.zow) {
            return;
        }
        if (id == R.id.x0j) {
            boolean z5 = !this.n.LJIIIZ();
            if (C1465205hf.LIZLLL.LIZIZ(AccountProxyService.userService().getCurUser().getUid()) == null) {
                DuxToastV2.INSTANCE.LJIIIIZZ(this, "网络失败，请稍后再试");
                AnonymousClass1164.LIZIZ.LJIIJJI().LIZJ("privacy_setting");
                return;
            } else {
                new C2238101Cc1(z5, new C2238121Cc3(this, z5));
                return;
            }
        }
        if (id == R.id.zpg) {
            if (isFinishing()) {
                return;
            }
            final boolean z6 = !this.q.LJIIIZ();
            this.q.setChecked(z6);
            C19270310Kk.LIZIZ.LIZJ().LIZIZ(!z6 ? 1 : 0, "im_push_hide_detail").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.0W6D
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    boolean z7 = z6;
                    IMOfflinePushShowDetailAb iMOfflinePushShowDetailAb = IMOfflinePushShowDetailAb.a;
                    IMOfflinePushShowDetailAb.LIZIZ(z7);
                    CrashlyticsWrapper.log("IMOfflinePushShowDetailAb", String.valueOf(obj));
                }
            }, new AConsumerS182S0000000_19(8));
            C0W6G.LIZ.getClass();
            C0W6G.LIZ("general_setting", z6);
            return;
        }
        if (id == R.id.zqw) {
            showLoadingDialog();
            final boolean z7 = !this.r.LJIIIZ();
            Single.create(new SingleOnSubscribe() { // from class: X.0Ga4
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter singleEmitter) {
                    int i3;
                    if (z7) {
                        i3 = 1;
                    } else {
                        i3 = 2;
                    }
                    singleEmitter.onSuccess(PushSettingsApiManager.LJII("enable_show_my_music_entry", i3));
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0W5c
                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th) {
                    this.b.LLLJL();
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(BaseResponse baseResponse) {
                    int i3;
                    this.b.LLLJL();
                    MusicPluginGlueService.LJ().LIZLLL();
                    C821560W4p c821560W4p = C821560W4p.LIZ;
                    if (z7) {
                        i3 = 1;
                    } else {
                        i3 = 2;
                    }
                    c821560W4p.LIZJ(i3);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                    this.b.r.setChecked(z7);
                    ProfileServiceImpl.LIZ().refreshUserProfile(null);
                    SettingCommonProtocolActivity settingCommonProtocolActivity = this.b;
                    boolean z8 = z7;
                    settingCommonProtocolActivity.getClass();
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("status", z8 ? 1 : 0);
                    eventMapBuilderNewBuilder2.appendParam("enter_from", "general_setting");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("set_show_my_music", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "mobProfileMusicEntrySwitch", "(Z)V", "0");
                }
            });
            return;
        }
        if (id == R.id.zoz) {
            showLoadingDialog();
            final boolean z8 = !this.s.LJIIIZ();
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", "general_settings");
            if (!z8) {
                str = "off";
            }
            eventMapBuilderNewBuilder2.appendParam("to_status", str);
            eventMapBuilderNewBuilder2.appendParam("author_id", "all");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("change_product_subscription", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "logClickProductCardEvent", "(Z)V", "0");
            Single.create(new SingleOnSubscribe<StatusResponse>() { // from class: X.10ox
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<StatusResponse> singleEmitter) {
                    ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
                    if (iCommerceServiceCreateICommerceServicebyMonsterPlugin != null) {
                        StatusResponse statusResponseLIZJ = iCommerceServiceCreateICommerceServicebyMonsterPlugin.getProductCardService().LIZJ(null, z8);
                        if (statusResponseLIZJ != null) {
                            singleEmitter.onSuccess(statusResponseLIZJ);
                        } else {
                            singleEmitter.onError(new Throwable());
                        }
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<StatusResponse>() { // from class: X.05q4
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th) {
                    this.b.LLLJL();
                    DmtToast.makeNegativeToast(this.b, R.string.__res_0x7f112c1b).show();
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(StatusResponse statusResponse) {
                    this.b.LLLJL();
                    if (statusResponse.getStatusCode() == 0) {
                        this.b.s.setChecked(z8);
                        if (!z8) {
                            EventBusWrapper.post(new C1503305no(null, null));
                            return;
                        }
                        return;
                    }
                    DmtToast.makeNegativeToast(this.b, R.string.__res_0x7f112c1b).show();
                }
            });
            return;
        }
        if (id == R.id.zo0) {
            CommonItemView commonItemView2 = this.f12310t;
            if (commonItemView2 == null) {
                return;
            }
            final boolean z9 = !commonItemView2.LJIIIZ();
            PoiRequestApiServiceImpl.LJIIL().LJIIIIZZ(this.f12310t.LJIIIZ(), new InterfaceC192390108j() { // from class: X.0tkF
                @Override // X.InterfaceC192390108j
                public final void onError() {
                    DmtToast.makeNegativeToast(this.LIZIZ, R.string.__res_0x7f112c1b).show();
                }

                @Override // X.InterfaceC192390108j
                public final void LIZ(BaseResponse baseResponse) {
                    String str2;
                    Object productMode;
                    Object cardType;
                    String poiId;
                    List<Long> arrayList;
                    SettingCommonProtocolActivity settingCommonProtocolActivity = this.LIZIZ;
                    boolean z10 = z9;
                    settingCommonProtocolActivity.getClass();
                    EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                    String str3 = settingCommonProtocolActivity.b1;
                    if (str3 == null) {
                        str3 = "settings";
                    }
                    eventMapBuilderNewBuilder3.appendParam("enter_from", str3);
                    if (z10) {
                        str2 = "on";
                    } else {
                        str2 = "off";
                    }
                    eventMapBuilderNewBuilder3.appendParam("to_status", str2);
                    eventMapBuilderNewBuilder3.appendParam("author_id", AccountProxyService.userService().getCurUser().getUid());
                    LifeSpuCardStruct lifeSpuCardStruct = settingCommonProtocolActivity.P0;
                    Object spuCardTag = "";
                    if (lifeSpuCardStruct == null) {
                        productMode = "";
                    } else {
                        productMode = lifeSpuCardStruct.getProductMode();
                    }
                    eventMapBuilderNewBuilder3.appendParam("product_mode", productMode);
                    LifeSpuCardStruct lifeSpuCardStruct2 = settingCommonProtocolActivity.P0;
                    if (lifeSpuCardStruct2 == null) {
                        cardType = "";
                    } else {
                        cardType = lifeSpuCardStruct2.getCardType();
                    }
                    eventMapBuilderNewBuilder3.appendParam("product_card_type", cardType);
                    LifeSpuCardStruct lifeSpuCardStruct3 = settingCommonProtocolActivity.P0;
                    if (lifeSpuCardStruct3 == null) {
                        poiId = "";
                    } else {
                        poiId = lifeSpuCardStruct3.getPoiId();
                    }
                    eventMapBuilderNewBuilder3.appendParam("poi_id", poiId);
                    LifeSpuCardStruct lifeSpuCardStruct4 = settingCommonProtocolActivity.P0;
                    if (lifeSpuCardStruct4 != null) {
                        spuCardTag = lifeSpuCardStruct4.getSpuCardTag();
                    }
                    eventMapBuilderNewBuilder3.appendParam("product_tag", spuCardTag);
                    eventMapBuilderNewBuilder3.appendParam("enter_method", settingCommonProtocolActivity.V0);
                    LifeSpuCardStruct lifeSpuCardStruct5 = settingCommonProtocolActivity.P0;
                    if (lifeSpuCardStruct5 != null) {
                        arrayList = lifeSpuCardStruct5.getProductIdList();
                    } else {
                        arrayList = new ArrayList<>();
                    }
                    eventMapBuilderNewBuilder3.appendParam("product_id_list", arrayList);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("life_change_product_recommend_subscription", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "logClickLifeFollowPoiCardEvent", "(Z)V", "0");
                    this.LIZIZ.f12310t.setChecked(z9);
                    C8386039h.LIZ().storeInt("life_follow_spu_card_switch_key", z9 ? 1 : 0);
                    if (!z9) {
                        EventBusWrapper.post(new C192382108b(null, 3));
                    }
                }
            });
            return;
        }
        if (id == R.id.zp1) {
            final boolean z10 = !this.u.LJIIIZ();
            Single.create(new SingleOnSubscribe() { // from class: X.0GDb
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter singleEmitter) {
                    int i3;
                    if (z10) {
                        i3 = 1;
                    } else {
                        i3 = 2;
                    }
                    try {
                        singleEmitter.onSuccess(PushSettingsApiManager.LJII("silence_mode_state", i3));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.set7", "lambda$clickMuteOpenDouyin$14", "java/lang/Exception", ProfileManager.VERSION);
                        singleEmitter.tryOnError(e);
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0Xas
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th) {
                    DmtToast.makeNeutralToast(this.b, R.string.__res_0x7f116590).show();
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(BaseResponse baseResponse) {
                    int i3;
                    if (z10) {
                        i3 = 1;
                    } else {
                        i3 = 2;
                    }
                    this.b.W.LJIIIZ(i3, Boolean.TRUE, "");
                    this.b.u.setChecked(z10);
                }
            });
            return;
        }
        if (id == R.id.s_v_res_0x7f0a7ef0) {
            if (NoDoubleClickUtils.isDoubleClick(view)) {
                return;
            }
            ComplianceServiceProvider.businessService().openPersonalRecommendSettingPage(this);
            return;
        }
        if (id == R.id.zrc) {
            final boolean z11 = !this.w.LJIIIZ();
            Single.create(new SingleOnSubscribe<BaseResponse>() { // from class: X.0GDd
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<BaseResponse> singleEmitter) {
                    int i3;
                    try {
                        if (z11) {
                            i3 = 0;
                        } else {
                            i3 = 1;
                        }
                        singleEmitter.onSuccess(PushSettingsApiManager.LJII("school_life_disabled", i3));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.SettingCommonProtocolActivity$30", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                        singleEmitter.tryOnError(e);
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0W5D
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th) {
                    DmtToast.makeNegativeToast(this.b, R.string.__res_0x7f116590).show();
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(BaseResponse baseResponse) {
                    String str2;
                    EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                    if (z11) {
                        str2 = "on";
                    } else {
                        str2 = "off";
                    }
                    eventMapBuilderNewBuilder3.appendParam("to_status", str2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("school_daily_setting", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity$29", "onSuccess", "(Lcom/ss/android/ugc/aweme/base/api/BaseResponse;)V", "0");
                    this.b.LLLJL();
                    C855730Xaq.LIZJ.LIZLLL(!z11 ? 1 : 0, "school_daily_switch_on");
                    EventBusWrapper.post(new C296270Bcc(z11));
                    this.b.w.setChecked(z11);
                }
            });
            return;
        }
        if (id == R.id.zod) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "//setting/color_correct");
            smartRouteBuildRoute.withParam("enter_from", "general_settings");
            smartRouteBuildRoute.open(this.g1, new OnActivityResultCallback() { // from class: X.1CyZ
                @Override // com.bytedance.router.OnActivityResultCallback
                public final void onActivityResult(int i3, int i4, Intent intent2) {
                    this.LIZ.onActivityResult(i3, i4, intent2);
                }
            });
            return;
        }
        if (id == R.id.zoe) {
            if (isFinishing()) {
                return;
            }
            ALog.i("CSREyeProtectAct", "click eye protection mode");
            SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(this, "//setting/eye_protect");
            smartRouteBuildRoute2.withParam("enter_from", "general_settings");
            smartRouteBuildRoute2.open(this.p1, new OnActivityResultCallback() { // from class: X.1CyZ
                @Override // com.bytedance.router.OnActivityResultCallback
                public final void onActivityResult(int i3, int i4, Intent intent2) {
                    this.LIZ.onActivityResult(i3, i4, intent2);
                }
            });
            return;
        }
        if (id == R.id.zp6) {
            if (isFinishing()) {
                return;
            }
            boolean z12 = !this.B.LJIIIZ();
            this.B.setChecked(z12);
            C855730Xaq.LIZJ.LIZLLL(z12 ? 1 : 0, "key_switch_net_permission_r");
            TTMultiNetwork.notifySwitchToMultiNetwork(z12);
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null) {
                if (z12) {
                    i = 2;
                }
                iLiveOuterServiceLLLLLLIL.LJIILJJIL(i);
            }
            EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
            if (!z12) {
                str = "off";
            }
            eventMapBuilderNewBuilder3.appendParam("switch_status", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("weak_network_switch_status_change", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "clickSwitchNetPermission", "()V", "0");
            return;
        }
        if (id == R.id.zqx) {
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi();
            asyncServiceAsyncSpi.withDialog(this);
            asyncServiceAsyncSpi.execute(new AObjectS335S0100000_48(this, 8));
            return;
        }
        if (id == R.id.wt3) {
            if (NetworkUtils.isNetworkAvailable(this)) {
                EventMapBuilder eventMapBuilderNewBuilder4 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder4.appendParam("enter_from", "settings_page");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_watermark_button_settings", eventMapBuilderNewBuilder4.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "clickWatermark", "()V", "0");
                showLoadingDialog();
                PrivacyPermissionService.LIZIZ.setWaterMarkChecked(!this.f.LJIIIZ(), new AObjectS335S0100000_48(this, 3));
                return;
            }
            DmtToast.makeNegativeToast(this, R.string.__res_0x7f117d7f).show();
            return;
        }
        if (id == R.id.zqy) {
            final boolean z13 = !this.D.LJIIIZ();
            Single.create(new SingleOnSubscribe<BaseResponse>() { // from class: X.0GDc
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<BaseResponse> singleEmitter) {
                    int i3;
                    try {
                        if (z13) {
                            i3 = 1;
                        } else {
                            i3 = 0;
                        }
                        singleEmitter.onSuccess(PushSettingsApiManager.LJII("teenmode_quick_switch", i3));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.SettingCommonProtocolActivity$8", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                        singleEmitter.tryOnError(e);
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0W5C
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th) {
                    DmtToast.makeNegativeToast(this.b, R.string.__res_0x7f117d93).show();
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(BaseResponse baseResponse) {
                    String str2;
                    this.b.LLLJL();
                    EventMapBuilder eventMapBuilderNewBuilder5 = EventMapBuilder.newBuilder();
                    if (z13) {
                        str2 = "on";
                    } else {
                        str2 = "off";
                    }
                    eventMapBuilderNewBuilder5.appendParam("to_status", str2);
                    eventMapBuilderNewBuilder5.appendParam("enter_from", "settings");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_fast_entrance_settings", eventMapBuilderNewBuilder5.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity$7", "onSuccess", "(Lcom/ss/android/ugc/aweme/base/api/BaseResponse;)V", "0");
                    C855730Xaq.LIZJ.LIZLLL(z13 ? 1 : 0, "quick_teen_switch_open");
                    ComplianceServiceProvider.teenModeService().setTeenModeQuickSwitchEnable(z13);
                    this.b.D.setChecked(z13);
                }
            });
            return;
        }
        if (id == R.id.zn9) {
            final boolean zLJIIIZ2 = this.A.LJIIIZ();
            Single.create(new SingleOnSubscribe<BaseResponse>() { // from class: X.0GDg
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<BaseResponse> singleEmitter) {
                    int i3;
                    try {
                        if (zLJIIIZ2) {
                            i3 = 1;
                        } else {
                            i3 = 0;
                        }
                        singleEmitter.onSuccess(PushSettingsApiManager.LJII("disable_image_comment_saved", i3));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.SettingCommonProtocolActivity$10", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                        singleEmitter.tryOnError(e);
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0W5B
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th) {
                    DmtToast.makeNegativeToast(this.b, R.string.__res_0x7f11622c).show();
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(BaseResponse baseResponse) {
                    String str2;
                    this.b.LLLJL();
                    EventMapBuilder eventMapBuilderNewBuilder5 = EventMapBuilder.newBuilder();
                    if (zLJIIIZ2) {
                        str2 = "off";
                    } else {
                        str2 = "on";
                    }
                    eventMapBuilderNewBuilder5.appendParam("status", str2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("save_image_comment_permission", eventMapBuilderNewBuilder5.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity$9", "onSuccess", "(Lcom/ss/android/ugc/aweme/base/api/BaseResponse;)V", "0");
                    C855730Xaq.LIZJ.LIZLLL(zLJIIIZ2 ? 1 : 0, "disable_image_comment_saved");
                    this.b.A.setChecked(!zLJIIIZ2);
                }
            });
            return;
        }
        if (id == R.id.zoy) {
            final boolean z14 = !this.E.LJIIIZ();
            final int i3 = z14 ? 1 : 0;
            Single singleObserveOn2 = Single.create(new SingleOnSubscribe() { // from class: X.0GDt
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter singleEmitter) {
                    try {
                        singleEmitter.onSuccess(PushSettingsApiManager.LJII("homepage_big_inbox", i3));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.set7", "lambda$clickSearchLongBarEntranceSwitch$11", "java/lang/Exception", ProfileManager.VERSION);
                        singleEmitter.tryOnError(e);
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            final int i4 = z14 ? 1 : 0;
            singleObserveOn2.subscribe(new SingleObserver<BaseResponse>() { // from class: X.0W5O
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th) {
                    DuxToast.showText(this.c, R.string.__res_0x7f11622c);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(BaseResponse baseResponse) {
                    C855730Xaq.LIZJ.LIZLLL(i4, "homepage_big_inbox");
                    this.c.E.setChecked(z14);
                    EventMapBuilder eventMapBuilderNewBuilder5 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder5.appendParam("activate", i4);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("search_box_func_activate", eventMapBuilderNewBuilder5.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity$11", "onSuccess", "(Lcom/ss/android/ugc/aweme/base/api/BaseResponse;)V", "0");
                }
            });
            return;
        }
        if (id == R.id.zn__res_0x7f0aa754) {
            final boolean zLJIIIZ3 = this.U.LJIIIZ();
            Single.create(new SingleOnSubscribe<BaseResponse>() { // from class: X.0GDf
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<BaseResponse> singleEmitter) {
                    int i5;
                    try {
                        if (zLJIIIZ3) {
                            i5 = 2;
                        } else {
                            i5 = 1;
                        }
                        singleEmitter.onSuccess(PushSettingsApiManager.LJII("comment_translate", i5));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.SettingCommonProtocolActivity$34", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                        singleEmitter.tryOnError(e);
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0W5A
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th) {
                    DmtToast.makeNegativeToast(this.b, R.string.__res_0x7f11622c).show();
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(BaseResponse baseResponse) {
                    String stringExtra;
                    String str2;
                    int i5;
                    SettingCommonProtocolActivity settingCommonProtocolActivity = this.b;
                    boolean z15 = zLJIIIZ3;
                    Intent intent2 = settingCommonProtocolActivity.getIntent();
                    if (intent2 != null) {
                        stringExtra = intent2.getStringExtra("enter_method");
                    } else {
                        stringExtra = null;
                    }
                    if (TextUtils.isEmpty(stringExtra)) {
                        stringExtra = "click_button";
                    }
                    EventMapBuilder eventMapBuilderNewBuilder5 = EventMapBuilder.newBuilder();
                    if (z15) {
                        str2 = "off";
                    } else {
                        str2 = "on";
                    }
                    eventMapBuilderNewBuilder5.appendParam("to_status", str2);
                    eventMapBuilderNewBuilder5.appendParam("enter_method", stringExtra);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("translate_comment_switch_click", eventMapBuilderNewBuilder5.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "mobTranslateSwitch", "(Z)V", "0");
                    this.b.LLLJL();
                    C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
                    if (zLJIIIZ3) {
                        i5 = 2;
                    } else {
                        i5 = 1;
                    }
                    c855730Xaq.LIZLLL(i5, "comment_translate");
                    this.b.U.setChecked(!zLJIIIZ3);
                }
            });
            return;
        }
        if (id == R.id.qg2) {
            SmartRouter.buildRoute(this, "//manage_video_chapter").open();
            TrackerAttributionWrapper.LIZLLL("ai_chapter_auto_application_click", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "clickManageVideoChapter", "()V", "0");
            return;
        }
        if (id == R.id.dxx) {
            final boolean z15 = !this.x.LJIIIZ();
            C194921117s.LIZIZ.LJFF("general_setting", new Function0<Unit>() { // from class: X.1CyY
                @Override // kotlin.jvm.functions.Function0
                public final Unit invoke() {
                    this.b.LLLJL();
                    this.b.x.setChecked(z15);
                    return null;
                }
            }, z15);
            return;
        }
        if (id == R.id._4_8_res_0x7f0acb01) {
            if (C855730Xaq.LIZJ.LIZ(1, "works_title_support_search") == 1) {
                z = true;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AnonymousClass32(this, z));
            return;
        }
        if (id == R.id.zpd) {
            if (IMProxy.get().getExperimentService().LJJLIIIIJ()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, new Intent(this, (Class<?>) IMDBRepairActivityV2.class));
                return;
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, new Intent(this, (Class<?>) IMDBRepairActivity.class));
                return;
            }
        }
        if (id == R.id.hpr) {
            if (NoDoubleClickUtils.isDoubleClick(view) || (commonItemView = this.f12305J) == null) {
                return;
            }
            final boolean zLJIIIZ4 = commonItemView.LJIIIZ();
            boolean z16 = !zLJIIIZ4;
            commonItemView.setChecked(z16);
            showLoadingDialog();
            ScreenshotPanelTracker.LJFF(z16);
            C19270310Kk.LIZIZ.LIZJ().LIZIZ(z16 ? 1 : 0, "screenshot_guide_pane").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.0W58
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    SettingCommonProtocolActivity settingCommonProtocolActivity = this.a;
                    boolean z17 = zLJIIIZ4;
                    settingCommonProtocolActivity.getClass();
                    ScreenshotPanelRepository.Setting.LIZ("setting_page", !z17);
                    settingCommonProtocolActivity.LLLJL();
                }
            }, new Consumer() { // from class: X.05q2
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    SettingCommonProtocolActivity settingCommonProtocolActivity = this.a;
                    boolean z17 = zLJIIIZ4;
                    CommonItemView commonItemView3 = commonItemView;
                    settingCommonProtocolActivity.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("change status 2 ");
                    sb.append(!z17);
                    sb.append(" err: ");
                    sb.append(obj);
                    ALog.e("SSPanelSetting", StringBuilderCache.release(sb));
                    DuxToast.showText(settingCommonProtocolActivity, R.string.__res_0x7f11622c);
                    settingCommonProtocolActivity.LLLJL();
                    ScreenshotPanelRepository.Setting.LIZ("setting_page", z17);
                    commonItemView3.setChecked(z17);
                }
            });
            return;
        }
        if (id == R.id.x_d_res_0x7f0a9ead) {
            if (NoDoubleClickUtils.isDoubleClick(view)) {
                return;
            }
            ALog.i("C2RecommendEntry", "clickShowC2RecommendEntrySettingsSwitch");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AnonymousClass1(this, C1516505pw.LIZ()));
            return;
        }
        if (id == R.id.x_c_res_0x7f0a9eac) {
            if (NoDoubleClickUtils.isDoubleClick(view)) {
                return;
            }
            Y3();
            return;
        }
        if (id == R.id.x_i_res_0x7f0a9eb2) {
            if (NoDoubleClickUtils.isDoubleClick(view)) {
                return;
            }
            ALog.i("DppPauseEntry", "clickDppPauseEntrySettingsSwitch");
            DppPauseSettingImpl.LIZIZ().LIZ(this, new AObjectS310S0100000_19(this, 23));
            return;
        }
        if (id == R.id.x_8_res_0x7f0a9ecc) {
            if (NoDoubleClickUtils.isDoubleClick(view)) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new SettingFeedPauseModeDialog(this, a4(), new AObjectS335S0100000_48(this, 10)));
            return;
        }
        if (id == R.id.znj) {
            String uid = AccountProxyService.userService().getCurUser().getUid();
            boolean zLIZ = C1223340hpZ.LIZ(uid);
            if (this.f12306O == null) {
                return;
            }
            Intrinsics.checkNotNullParameter(uid, "uid");
            C1223340hpZ.LIZ.storeBoolean(uid, !zLIZ);
            boolean zLIZ2 = C1223340hpZ.LIZ(uid);
            this.f12306O.setChecked(zLIZ2);
            EventBusWrapper.post(new C0US9(zLIZ2));
            EventMapBuilder eventMapBuilderNewBuilder5 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder5.appendParam("close_type", zLIZ2 ? 1 : 0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("tag_total_close_button", eventMapBuilderNewBuilder5.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "clickAutoScanWhenPaused", "()V", "0");
            return;
        }
        if (id == R.id._4xb_res_0x7f0ac856) {
            if (this.Q == null) {
                return;
            }
            this.f12307X.LLFII(!r0.LJIIIZ());
            boolean zLLLFFI = this.f12307X.LLLFFI();
            EventMapBuilder eventMapBuilderNewBuilder6 = EventMapBuilder.newBuilder();
            if (!zLLLFFI) {
                str = "off";
            }
            eventMapBuilderNewBuilder6.appendParam("to_status", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_album_guide_setting", eventMapBuilderNewBuilder6.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "clickVisualSearchImageGuideSwitch", "()V", "0");
            this.Q.setChecked(zLLLFFI);
            return;
        }
        if (id == R.id.zox) {
            boolean z17 = !this.R.LJIIIZ();
            this.R.setChecked(z17);
            Keva.getRepo("feed_cache_refresh_switch").storeBoolean("switch", z17);
            return;
        }
        if (id == R.id.zo6) {
            Lazy lazy = GuessSearchSwitchHelper.LIZ;
            CommonItemView view2 = this.P;
            Intrinsics.checkNotNullParameter(view2, "view");
            String uid2 = AccountProxyService.userService().getCurUser().getUid();
            if (uid2 == null) {
                uid2 = "";
            }
            Lazy lazy2 = GuessSearchSwitchHelper.LIZ;
            boolean z18 = true ^ ((Keva) lazy2.getValue()).getBoolean(uid2, true);
            view2.setChecked(z18);
            ((Keva) lazy2.getValue()).storeBoolean(uid2, z18);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from", "settings");
            if (!z18) {
                str = "off";
            }
            jSONObject.put("to_status", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("recom_search_settings_click", jSONObject, "com.ss.android.ugc.aweme.search.helper.GuessSearchSwitchHelper", "com.ss.android.ugc.aweme.search.helper.GuessSearchSwitchHelper", "sendClickEvent", "(Z)V", "0");
            return;
        }
        if (id == R.id.hpt) {
            SmartRouter.buildRoute(this, "//setting/screen_shot_settings").open(this.v1);
            return;
        }
        if (id == R.id.zrf) {
            CommonItemView commonItemView3 = this.T;
            if (commonItemView3 == null) {
                return;
            }
            if (commonItemView3.LJIIIZ()) {
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this);
                duxAlertDialogBuilder.message(((LabelConfig) SearchSuggestWordsSwitchSetting.LIZIZ.getValue()).getDialogLabel());
                duxAlertDialogBuilder.positiveButton("我知道了", new ACListenerS567S0100000_48(this, 13), null);
                duxAlertDialogBuilder.LJIIJ("暂不修改", new DialogInterface.OnClickListener() { // from class: X.1Cyb
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i5) {
                    }
                }, null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
                return;
            }
            this.T.setChecked(true);
            DefaultHubbleSearchServiceImpl.LJIIL().LJIIIZ();
            return;
        }
        if (id != R.id.zre) {
            return;
        }
        SmartRoute smartRouteBuildRoute3 = SmartRouter.buildRoute(this, "aweme://setting/search_middle_page");
        smartRouteBuildRoute3.withParam("enter_from", "setting_page");
        smartRouteBuildRoute3.withParam("enter_method", "setting_page");
        smartRouteBuildRoute3.open(this.x1);
    }

    public static void d4(boolean z, boolean z2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", z2 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("reaction", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("previous_page", "general_settings");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_pre_release", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "mobPreUploadSwitch", "(ZZ)V", "0");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void Z3(SettingCommonProtocolActivity settingCommonProtocolActivity, View view) throws Throwable {
        String simpleName;
        settingCommonProtocolActivity.com_ss_android_ugc_aweme_setting_ui_SettingCommonProtocolActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(settingCommonProtocolActivity.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.set7", "com_ss_android_ugc_aweme_setting_ui_SettingCommonProtocolActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        String string;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        if (i == this.Z && i2 == -1) {
            X3(intent.getIntExtra("mode_type", 1));
        } else if (i == this.g1 && i2 == -1) {
            CommonItemView commonItemView = this.y;
            C855780Xav.LIZ(commonItemView, intent.getBooleanExtra("mode_open_state", commonItemView.LJIIIZ()));
        } else if (i == this.p1 && i2 == -1) {
            CommonItemView commonItemView2 = this.z;
            C855780Xav.LIZ(commonItemView2, intent.getBooleanExtra("mode_open_state", commonItemView2.LJIIIZ()));
        } else if (i == this.u1) {
            CommonItemView commonItemView3 = this.f12309m;
            if (commonItemView3 != null) {
                C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
                if (!c2397761Imx.hasViewHistoryPermission() && !c2397761Imx.hasFrequentlyVisitedPermission()) {
                    string = getString(R.string.__res_0x7f1124b3);
                } else {
                    string = getString(R.string.__res_0x7f112b5a);
                }
                commonItemView3.setRightText(string);
            }
        } else if (i == this.v1) {
            c4();
        } else if (i == this.x1 && this.V != null) {
            if (C855730Xaq.LIZJ.LIZ(0, "show_search_feed") > 0) {
                this.V.setRightText(getString(R.string.__res_0x7f112b5a));
            } else {
                this.V.setRightText(getString(R.string.__res_0x7f1124b3));
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
