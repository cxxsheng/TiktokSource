package com.bytedance.android.ug.expore.widget;

import X.C1115810f28;
import X.C1115820f29;
import X.C1117260f4T;
import X.C1117270f4U;
import X.C428801et;
import X.C464620I3t;
import X.C500380Jd3;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.PublishGuideWidgetManager;
import com.bytedance.android.ug.expore.widget.action.PublishGuideWidgetAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.example.ug.explore.api.widget.utils.RomStatusUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.event.GuestModeChangeEvent;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.ComposerApi;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes19.dex */
public final class PublishGuideWidgetManager {
    public static final PublishGuideWidgetManager LIZ = new PublishGuideWidgetManager();
    public static final TransmitHandler LIZIZ;
    public static final C1117260f4T LIZJ;
    public static final C1117270f4U LIZLLL;

    public static void LJ() {
        Lego.Transaction transaction = new Lego.Transaction(null);
        transaction.add(new LegoTask() { // from class: com.bytedance.android.ug.expore.widget.PublishGuideWidgetManager$manualUpdate$1
            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
            public final /* synthetic */ Worker.Result doWork() {
                return LegoTask.CC.$default$doWork(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ Condition getCondition() {
                return LegoTask.CC.$default$getCondition(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ int getPriority() {
                return LegoTask.CC.$default$getPriority(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ ResourceType getResourceType() {
                return LegoTask.CC.$default$getResourceType(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ ScheduleType getScheduleType() {
                return LegoTask.CC.$default$getScheduleType(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final /* synthetic */ int getState() {
                return LegoTask.CC.$default$getState(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ Worker getWorker() {
                LegoComponent.CC.$default$getWorker(this);
                return this;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ String key() {
                return getClass().getSimpleName();
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final /* synthetic */ ProcessType process() {
                return ProcessType.MAIN;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final /* synthetic */ boolean serialExecute() {
                return LegoTask.CC.$default$serialExecute(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
            public final /* synthetic */ int targetProcess() {
                return LegoComponent.CC.$default$targetProcess(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
            public final /* synthetic */ TriggerType triggerType() {
                return TriggerType.TASK_BOOT_FINISH;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final WorkType type() {
                return WorkType.BACKGROUND;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
            public final void run(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                PublishGuideWidgetManager publishGuideWidgetManager = PublishGuideWidgetManager.LIZ;
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                PublishGuideWidgetAction.f.getClass();
                C464620I3t.LIZJ(applicationContext, null, PublishGuideWidgetAction.g);
            }
        });
        transaction.commit();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0f4T] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0f4U] */
    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PublishGuideWidgetManager_<clinit>_handler");
        LIZIZ = transmitHandler;
        LIZJ = new IAccountUserService.IAccountUserChangeListener() { // from class: X.0f4T
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "PublishGuideWidgetManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                ALog.d("PublishGuideWidget", "onUserLogin");
                PublishGuideWidgetManager publishGuideWidgetManager = PublishGuideWidgetManager.LIZ;
                PublishGuideWidgetManager.LJ();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                ALog.d("PublishGuideWidget", "onUserLogout");
                PublishGuideWidgetManager publishGuideWidgetManager = PublishGuideWidgetManager.LIZ;
                PublishGuideWidgetManager.LJ();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                ALog.d("PublishGuideWidget", "onUserSwitched");
                PublishGuideWidgetManager publishGuideWidgetManager = PublishGuideWidgetManager.LIZ;
                PublishGuideWidgetManager.LJ();
            }
        };
        LIZLLL = new TeenModeStatusListener() { // from class: X.0f4U
            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onReceiveServerStatus(boolean z) {
                if (z) {
                    ALog.d("PublishGuideWidget", "onReceiveServerStatus, manualUpdate");
                    PublishGuideWidgetManager publishGuideWidgetManager = PublishGuideWidgetManager.LIZ;
                    PublishGuideWidgetManager.LJ();
                }
            }

            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onTeenModeStatusChange(boolean z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceiveServerStatus teenModeOn");
                sb.append(z);
                ALog.d("PublishGuideWidget", StringBuilderCache.release(sb));
                PublishGuideWidgetManager publishGuideWidgetManager = PublishGuideWidgetManager.LIZ;
                PublishGuideWidgetManager.LJ();
            }
        };
    }

    public final void LIZLLL() {
        try {
            ALog.d("PublishGuideWidget", "initObservers");
            AccountProxyService.userService().addUserChangeListener(LIZJ);
            ITeenModeService.DefaultImpls.addTeenModeStatusListener$default(ComplianceServiceProvider.teenModeService(), LIZLLL, false, 2, null);
            EventBusWrapper.register(this);
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().cameraService().observeQuitRecordPage().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(189), 5), new AConsumerS112S0100000_25((Function1) AFLambdaS356S0000000_4.get$arr$(124), 5));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.w.pub15", "inobs2", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static Effect LIZJ() throws Resources.NotFoundException {
        Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        String string = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f1171f7);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        effect.setName(string);
        effect.setEffectId("113303");
        return effect;
    }

    public static boolean LJII() {
        boolean z;
        int iLJ;
        int iLIZLLL;
        C1115810f28.LIZ.getClass();
        C1115820f29 c1115820f29 = C1115810f28.LIZIZ;
        if (c1115820f29.LIZ() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ALog.d("PublishGuideWidget", "shouldShowGuideDialog experiment disable");
            return false;
        }
        AppWidgetUtils appWidgetUtils = AppWidgetUtils.LIZ;
        appWidgetUtils.getClass();
        InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
        AppWidgetKey appWidgetKey = AppWidgetKey.PUBLISH_GUIDE_WIDGET;
        installStatusUtilLIZIZ.getClass();
        if (InstallStatusUtil.LJIIIIZZ(appWidgetKey)) {
            ALog.d("PublishGuideWidget", "shouldShowGuideDialog widget install");
            return false;
        }
        Keva keva = C428801et.LIZ;
        Object objLIZIZ = C428801et.LIZIZ(0, "publish_guide_widget_show_count", true);
        Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objLIZIZ).intValue();
        if (c1115820f29.LJ() <= 0) {
            iLJ = 3;
        } else {
            iLJ = c1115820f29.LJ();
        }
        if (iIntValue >= iLJ) {
            ALog.d("PublishGuideWidget", "shouldShowGuideDialog widget show max count");
            return false;
        }
        Object objLIZIZ2 = C428801et.LIZIZ(0L, "publish_guide_widget_show_last_time", true);
        Intrinsics.checkNotNull(objLIZIZ2, "null cannot be cast to non-null type kotlin.Long");
        long jLongValue = ((Long) objLIZIZ2).longValue();
        if (jLongValue != 0) {
            long days = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - jLongValue);
            if (c1115820f29.LIZLLL() <= 0) {
                iLIZLLL = 14;
            } else {
                iLIZLLL = c1115820f29.LIZLLL();
            }
            if (days < iLIZLLL) {
                ALog.d("PublishGuideWidget", "shouldShowGuideDialog widget show time internal ");
                return false;
            }
        }
        if (TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn()) {
            ALog.d("PublishGuideWidget", "shouldShowGuideDialog widget teen mode");
            return false;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            ALog.d("PublishGuideWidget", "shouldShowGuideDialog widget guest mode");
            return false;
        }
        appWidgetUtils.getRomStatus().getClass();
        if (RomStatusUtil.LJI()) {
            return true;
        }
        ALog.d("PublishGuideWidget", "shouldShowGuideDialog widget not support device");
        return false;
    }

    @Subscribe
    public final void onGuestModeChange(GuestModeChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJ();
    }

    public static void LJIIIIZZ(final int i) {
        final Effect effect = null;
        Lego.Transaction transaction = new Lego.Transaction(null);
        transaction.add(new LegoTask() { // from class: com.bytedance.android.ug.expore.widget.PublishGuideWidgetManager$updateWidgetsUI$1
            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
            public final /* synthetic */ Worker.Result doWork() {
                return LegoTask.CC.$default$doWork(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ Condition getCondition() {
                return LegoTask.CC.$default$getCondition(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ int getPriority() {
                return LegoTask.CC.$default$getPriority(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ ResourceType getResourceType() {
                return LegoTask.CC.$default$getResourceType(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ ScheduleType getScheduleType() {
                return LegoTask.CC.$default$getScheduleType(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final /* synthetic */ int getState() {
                return LegoTask.CC.$default$getState(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ Worker getWorker() {
                LegoComponent.CC.$default$getWorker(this);
                return this;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ String key() {
                return getClass().getSimpleName();
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final /* synthetic */ ProcessType process() {
                return ProcessType.MAIN;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final /* synthetic */ boolean serialExecute() {
                return LegoTask.CC.$default$serialExecute(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
            public final /* synthetic */ int targetProcess() {
                return LegoComponent.CC.$default$targetProcess(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
            public final /* synthetic */ TriggerType triggerType() {
                return TriggerType.TASK_BOOT_FINISH;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final WorkType type() {
                return WorkType.BACKGROUND;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
            public final void run(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                PublishGuideWidgetManager publishGuideWidgetManager = PublishGuideWidgetManager.LIZ;
                PublishGuideWidgetManager.LIZIZ(i, effect);
            }
        });
        transaction.commit();
    }

    public static void LJI(final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestEffectInfoFromServer needRefreshUI: ");
        sb.append(z);
        ALog.d("PublishGuideWidget", StringBuilderCache.release(sb));
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).getEffectFetchService().fetchCategoryEffect("default", "hot", 0, 0, 0, "", null, new IFetchCategoryEffectListener() { // from class: X.0f2C
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
            public final void onFail(ExceptionResult exceptionResult) {
                if (z) {
                    PublishGuideWidgetManager publishGuideWidgetManager = PublishGuideWidgetManager.LIZ;
                    PublishGuideWidgetManager.LIZIZ(5, PublishGuideWidgetManager.LIZJ());
                }
                PublishGuideWidgetManager publishGuideWidgetManager2 = PublishGuideWidgetManager.LIZ;
                PublishGuideWidgetManager.LJFF(0, exceptionResult);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(CategoryPageModel categoryPageModel) throws Resources.NotFoundException {
                CategoryEffectModel categoryEffects;
                List<Effect> effects;
                Effect effectLIZJ;
                CategoryPageModel categoryPageModel2 = categoryPageModel;
                if (z && categoryPageModel2 != null && (categoryEffects = categoryPageModel2.getCategoryEffects()) != null && (effects = categoryEffects.getEffects()) != null) {
                    PublishGuideWidgetManager publishGuideWidgetManager = PublishGuideWidgetManager.LIZ;
                    if (effects.isEmpty()) {
                        effectLIZJ = PublishGuideWidgetManager.LIZJ();
                    } else {
                        int iNextInt = Random.Default.nextInt(effects.size());
                        if (iNextInt < 0 || iNextInt >= effects.size()) {
                            iNextInt = 0;
                        }
                        if (effects.get(iNextInt).getName() != null && effects.get(iNextInt).getIconUrl() != null && (effects.get(iNextInt).getIconUrl().getUri() != null || C1748690vUu.LIZIZ(effects.get(iNextInt).getIconUrl().getUrl_list()))) {
                            effectLIZJ = effects.get(iNextInt);
                        } else {
                            effectLIZJ = PublishGuideWidgetManager.LIZJ();
                        }
                    }
                    PublishGuideWidgetManager.LIZIZ(3, effectLIZJ);
                }
                PublishGuideWidgetManager publishGuideWidgetManager2 = PublishGuideWidgetManager.LIZ;
                Keva keva = C428801et.LIZ;
                C428801et.LIZJ(Long.valueOf(System.currentTimeMillis()), "widget_request_update_time", false);
                PublishGuideWidgetManager.LJFF(1, null);
            }
        });
    }

    public static String LIZ(Effect effect) {
        String effectId;
        String effectId2 = null;
        ComposerApi composerApi = new ComposerApi(null, null, null, null, null, null, null, null, null, null);
        composerApi.setBizData(new BizData("props_post_widget", "props_post_widget", new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, C500380Jd3.LIZ(), null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, "props_post_widget", null, null, null, null, null, null, null, null, null, null, null));
        if (effect != null) {
            effectId2 = effect.getEffectId();
        }
        composerApi.setCamera(new CameraComposer(null, new com.ss.ugc.aweme.creation.camera.Effect(effectId2, null, Boolean.TRUE, null, null, null, null, null, null, new ArrayList(), null, null, null), null, null, null, null, null, null));
        if (effect == null || (effectId = effect.getEffectId()) == null) {
            effectId = "";
        }
        C428801et.LIZJ(effectId, "widget_prop_id", false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://studio/composer?config=");
        sb.append(GsonProtectorUtils.toJson(GsonUtil.getGson(), composerApi));
        return StringBuilderCache.release(sb);
    }

    public static void LJFF(int i, ExceptionResult exceptionResult) {
        Integer numValueOf;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        String msg = null;
        if (exceptionResult != null) {
            numValueOf = Integer.valueOf(exceptionResult.getErrorCode());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("error_code", numValueOf);
        if (exceptionResult != null) {
            msg = exceptionResult.getMsg();
        }
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, msg);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hts_request_effect_list", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.PublishGuideWidgetManager", "com.bytedance.android.ug.expore.widget.PublishGuideWidgetManager", "mobRequestEffectResult", "(ILcom/ss/android/ugc/effectmanager/common/task/ExceptionResult;)V", "0");
    }

    public static void LIZIZ(int i, Effect effect) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doUpdateWidgetsUI type");
        sb.append(i);
        ALog.d("PublishGuideWidget", StringBuilderCache.release(sb));
        PublishGuideWidgetAction publishGuideWidgetAction = PublishGuideWidgetAction.f;
        int i2 = 0;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5 && effect != null) {
                            String strLIZ = LIZ(effect);
                            publishGuideWidgetAction.getClass();
                            PublishGuideWidgetAction.LJJIJL(effect, strLIZ);
                            return;
                        }
                        return;
                    }
                    C428801et.LIZJ("", "widget_prop_id", false);
                    String string = Uri.parse("aweme://login").buildUpon().build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    publishGuideWidgetAction.getClass();
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    AppWidgetUtils.LIZ.getClass();
                    InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
                    AppWidgetKey appWidgetKey = PublishGuideWidgetAction.g;
                    installStatusUtilLIZIZ.getClass();
                    int[] iArrLJ = InstallStatusUtil.LJ(applicationContext, appWidgetKey);
                    int length = iArrLJ.length;
                    while (i2 < length) {
                        int i3 = iArrLJ[i2];
                        RemoteViews remoteViews = new RemoteViews(applicationContext.getPackageName(), R.layout.__res_0x7f0d005b);
                        remoteViews.setOnClickPendingIntent(R.id.container, PublishGuideWidgetAction.f.LJIILLIIL(i3, applicationContext, PublishGuideWidgetAction.g, string, String.valueOf(R.id.container), "widget", PublishGuideWidgetAction.i.invoke(), null));
                        C464620I3t.LJ(i3, remoteViews, null);
                        i2++;
                    }
                    return;
                }
                if (effect == null) {
                    return;
                }
                String strLIZ2 = LIZ(effect);
                publishGuideWidgetAction.getClass();
                PublishGuideWidgetAction.LJJIJL(effect, strLIZ2);
                return;
            }
            C428801et.LIZJ("", "widget_prop_id", false);
            String string2 = Uri.parse("aweme://main").buildUpon().build().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            publishGuideWidgetAction.getClass();
            Context applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
            AppWidgetUtils.LIZ.getClass();
            InstallStatusUtil installStatusUtilLIZIZ2 = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKey2 = PublishGuideWidgetAction.g;
            installStatusUtilLIZIZ2.getClass();
            int[] iArrLJ2 = InstallStatusUtil.LJ(applicationContext2, appWidgetKey2);
            int length2 = iArrLJ2.length;
            while (i2 < length2) {
                int i4 = iArrLJ2[i2];
                RemoteViews remoteViews2 = new RemoteViews(applicationContext2.getPackageName(), R.layout.__res_0x7f0d0058);
                remoteViews2.setOnClickPendingIntent(R.id.container, PublishGuideWidgetAction.f.LJIILLIIL(i4, applicationContext2, PublishGuideWidgetAction.g, string2, String.valueOf(R.id.container), "widget", PublishGuideWidgetAction.i.invoke(), null));
                C464620I3t.LJ(i4, remoteViews2, null);
                i2++;
            }
            return;
        }
        C428801et.LIZJ("", "widget_prop_id", false);
        String string3 = Uri.parse("aweme://teen_mode_only/main").buildUpon().build().toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        publishGuideWidgetAction.getClass();
        Context applicationContext3 = AppContextManager.INSTANCE.getApplicationContext();
        AppWidgetUtils.LIZ.getClass();
        InstallStatusUtil installStatusUtilLIZIZ3 = AppWidgetUtils.LIZIZ();
        AppWidgetKey appWidgetKey3 = PublishGuideWidgetAction.g;
        installStatusUtilLIZIZ3.getClass();
        int[] iArrLJ3 = InstallStatusUtil.LJ(applicationContext3, appWidgetKey3);
        int length3 = iArrLJ3.length;
        while (i2 < length3) {
            int i5 = iArrLJ3[i2];
            RemoteViews remoteViews3 = new RemoteViews(applicationContext3.getPackageName(), R.layout.__res_0x7f0d005a);
            remoteViews3.setOnClickPendingIntent(R.id.container, PublishGuideWidgetAction.f.LJIILLIIL(i5, applicationContext3, PublishGuideWidgetAction.g, string3, String.valueOf(R.id.container), "widget", PublishGuideWidgetAction.i.invoke(), null));
            C464620I3t.LJ(i5, remoteViews3, null);
            i2++;
        }
    }
}
