package com.ss.android.ugc.aweme.luckycat;

import O.O;
import X.C1142960fjv;
import X.C1146860fqD;
import X.C968170bC0;
import X.InterfaceC1150150fvW;
import X.InterfaceC968180bC1;
import Y.AConsumerS112S0100000_25;
import Y.AConsumerS179S0000000_12;
import Y.AConsumerS182S0000000_19;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.lucky.service.timertask.ITimerSceneService;
import com.bytedance.ug.sdk.route.LuckyRoute;
import com.bytedance.ug.sdk.route.LuckyRouteInterceptor;
import com.bytedance.ug.sdk.route.LuckyRouteRequest;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.app.AdsUriJumperServiceImpl;
import com.ss.android.ugc.aweme.app.IAdsUriJumperService;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogServiceProviderImpl;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeShortCutServiceImpl;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.goldbooster_api.IShortCutService;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyCatProxy implements InterfaceC968180bC1 {
    public volatile boolean LIZIZ;
    public LegoTask LIZJ;
    public volatile boolean LIZ = true;
    public volatile String LIZLLL = "";

    public class RequestUploadInviteCodeTask implements LegoTask {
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
            return WorkType.BOOT_FINISH;
        }

        public RequestUploadInviteCodeTask() {
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            final LuckyCatProxy luckyCatProxy = LuckyCatProxy.this;
            if (luckyCatProxy.LIZIZ && AccountProxyService.userService().isLogin()) {
                C1146860fqD.LIZ.LIZIZ(new InterfaceC1150150fvW() { // from class: X.0fkj
                    @Override // X.InterfaceC1150150fvW
                    public final void onFailed() {
                        luckyCatProxy.LIZ = true;
                    }

                    @Override // X.InterfaceC1150150fvW
                    public final void onSuccess() {
                        luckyCatProxy.LIZIZ = false;
                        luckyCatProxy.LIZ = true;
                    }
                }, true);
            } else {
                luckyCatProxy.LIZ = true;
            }
        }
    }

    @Override // X.InterfaceC968180bC1
    public final List getSettings() {
        return new ArrayList();
    }

    public final void LIZIZ() {
        LIZJ("luckyCatProxy_init", "");
        LuckyRoute.registerInterceptor(new LuckyRouteInterceptor() { // from class: com.ss.android.ugc.aweme.luckycat.LuckyCatProxy.2
            @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
            public boolean canIntercept(LuckyRouteRequest luckyRouteRequest) {
                return true;
            }

            @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
            public int getInterceptorType() {
                return 0;
            }

            @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
            public boolean isMustBeAwakened() {
                return true;
            }

            @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
            public boolean intercept(LuckyRouteRequest luckyRouteRequest) {
                String url;
                String str;
                if (luckyRouteRequest == null) {
                    url = "";
                    str = "";
                } else {
                    url = luckyRouteRequest.getUrl();
                    str = luckyRouteRequest.originUrl;
                }
                ALog.i("LuckyCatProxy", O.C("intercept() called; url = ", url, ", oriUrl = ", str));
                if (luckyRouteRequest != null && luckyRouteRequest.getUrl().contains("router/proxy")) {
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    if (C1142960fjv.LIZ(appContextManager.getApplicationContext(), url, "LuckyCatProxy_route")) {
                        return true;
                    }
                    ALog.i("LuckyCatProxy", "openSchema() 否则，走deeplinkService方式");
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity == null) {
                        ALog.i("LuckyCatProxy", "openSchema() currentActivity 为null; 取topActivity");
                        currentActivity = ActivityStack.getTopActivity();
                        if (currentActivity == null) {
                            ALog.i("LuckyCatProxy", "openSchema() 走deepLink方式错误，currentActivity为空了. 走startAdsAppActivity");
                            IAdsUriJumperService iAdsUriJumperServiceLIZ = AdsUriJumperServiceImpl.LIZ();
                            if (iAdsUriJumperServiceLIZ != null && iAdsUriJumperServiceLIZ.startAdsAppActivity(appContextManager.getApplicationContext(), url, "")) {
                                ALog.i("LuckyCatProxy", "openSchema() 走startAdsAppActivity 成功，返回true");
                            }
                            return true;
                        }
                    }
                    Intent intent = new Intent();
                    try {
                        intent.setData(Uri.parse(url));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lu.LuckyCatProxy$2", "int", "java/lang/Throwable", ProfileManager.VERSION);
                        ALog.i("LuckyCatProxy", th.getLocalizedMessage());
                    }
                    ALog.i("LuckyCatProxy", "openSchema() 走deepLink方式; return true");
                    DeepLinkServiceImpl.LIZ().deeplink(currentActivity, intent, DeepLinkEnv$FromScene.DEEPLINK);
                    return true;
                }
                ALog.i("LuckyCatProxy", "intercept() called;");
                return false;
            }
        });
        C968170bC0.LIZ(this);
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        appMonitor.getAppEnterBackgroundOb().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25(this, 88), new AConsumerS182S0000000_19(7));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerActivityLifecycle() 初始化判断前后台状态：isAppBackground = ");
        sb.append(appMonitor.isAppBackground());
        ALog.i("LuckyCatProxy", StringBuilderCache.release(sb));
        if (appMonitor.isAppBackground()) {
            ((ITimerSceneService) ServiceManager.get().getService(ITimerSceneService.class)).pauseCountingForScene("scene_app_lifecycle");
        } else {
            ((ITimerSceneService) ServiceManager.get().getService(ITimerSceneService.class)).startCountingForScene("scene_app_lifecycle");
        }
        appMonitor.getActivityResumedOb().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS179S0000000_12(7), new AConsumerS182S0000000_19(7));
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL != null) {
            iAccountServiceLIZLLL.addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.03tH
                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final /* synthetic */ AccountListenerParam getListenerParam() {
                    return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final String getListenerTag() {
                    return "LuckyCatProxy";
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final void onAccountResult(int i, boolean z, int i2, User user) {
                    IShortCutService iShortCutServiceLIZIZ;
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    if (appContextManager.getApplicationContext() != null) {
                        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IShortCutService.class, false);
                        if (serviceFromMap != null) {
                            iShortCutServiceLIZIZ = (IShortCutService) serviceFromMap;
                        } else {
                            iShortCutServiceLIZIZ = DowngradeShortCutServiceImpl.LIZIZ();
                        }
                        iShortCutServiceLIZIZ.LIZ(appContextManager.getApplicationContext());
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC968180bC1
    public final void LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            this.LIZIZ = false;
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("new_user_upload_invite_code");
            if (jSONObjectOptJSONObject != null) {
                String strOptString = new JSONObject(jSONObjectOptJSONObject.optString("value")).optString("can_show");
                if (!TextUtils.isEmpty(strOptString) && strOptString.equals("true")) {
                    this.LIZIZ = true;
                } else {
                    this.LIZIZ = false;
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lu.luc71", "osetu", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            this.LIZIZ = false;
        }
        if (this.LIZIZ) {
            this.LIZ = false;
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            if (this.LIZJ == null) {
                this.LIZJ = new RequestUploadInviteCodeTask();
            }
            transaction.add(this.LIZJ);
            transaction.commit();
        }
    }

    public static void LIZJ(String str, String str2) {
        ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL();
        Application application = (Application) AppContextManager.INSTANCE.getApplicationContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        iLuckyDogServiceProviderLJIILJJIL.LJIILIIL(application, null, StringBuilderCache.release(sb));
    }
}
