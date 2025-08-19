package com.ss.android.ugc.awemepushlib.interaction;

import X.C0HAY;
import X.C0HDD;
import X.C0HKM;
import X.C0HRG;
import X.C0HTH;
import X.C0HTR;
import X.C0HWX;
import X.C0HZ3;
import X.C0HZA;
import X.C0VQN;
import X.C1114390ezq;
import X.C15EX;
import X.C15G0;
import X.C15GI;
import X.C15GR;
import X.C441520HCx;
import X.C443700HLh;
import X.C446560HWh;
import X.C446590HWk;
import X.C446690HWu;
import X.C447300HZd;
import X.C447420HZp;
import X.C447430HZq;
import X.C447700HaH;
import X.C447790HaQ;
import X.C447970Hai;
import X.C449040HcR;
import X.C449200Hch;
import X.C451910Hh4;
import X.C453900HkH;
import X.C453910HkI;
import X.C453930HkK;
import X.C453940HkL;
import X.C453970HkO;
import X.C454000HkR;
import X.C454010HkS;
import X.C454030HkU;
import X.C454350Hl0;
import X.InterfaceC1252720iax;
import X.InterfaceC20525015Cz;
import X.InterfaceC20532515Fw;
import X.InterfaceC447470HZu;
import X.InterfaceC449270Hco;
import X.InterfaceC449990Hdy;
import X.InterfaceC450140HeD;
import X.InterfaceC452190HhW;
import X.InterfaceC453980HkP;
import X.InterfaceC453990HkQ;
import X.InterfaceC547490LSm;
import Y.ACallableS397S0100000_10;
import Y.AObjectS154S0300000_10;
import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.alliance.utils.Utils;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.permission.boot.ISysPermissionPageCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.push.interfaze.RequestResultCallback;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.push.PushBody;
import com.bytedance.push.PushImpl;
import com.bytedance.push.event.sync.UserExitsReason;
import com.bytedance.push.notification.PushActivity;
import com.bytedance.push.third.PushChannelHelper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.experiment.PushGuideMigrateExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import com.ss.android.ugc.awemepushapi.FailedType;
import com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.awemepushapi.PullNoticeEvent;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.ss.android.ugc.awemepushapi.RedBadgeScene;
import com.ss.android.ugc.awemepushapi.UserQuitReason;
import com.ss.android.ugc.awemepushapi.settings.PushLegalityCheckExperiment;
import com.ss.android.ugc.awemepushlib.experiments.PushUidOptExperiment;
import com.ss.android.ugc.awemepushlib.manager.MessageShowHandler;
import com.ss.android.ugc.awemepushlib.manager.PushCustomActionManager;
import com.ss.android.ugc.awemepushlib.mediaguide.MediaGuidePlayerService;
import com.ss.android.ugc.awemepushlib.model.PushMsg;
import com.ss.android.ugc.awemepushlib.notice_bar.PushPermissionNoticeHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment;
import com.ss.android.ugc.push.permission_dialog.PushPermissionDialogManager;
import com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller;
import com.ss.android.ugc.push.permission_dialog.PushPermissionGuideResponse;
import com.ss.android.ugc.push.permission_dialog.popupnotice.PushPermissionFollowTabComponent;
import com.ss.android.ugc.push.permission_dialog.systemview.MultiSystemDialogFragment;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.NotificationClickedActivity;
import com.xm.MiPushAdapter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PushService implements IPushApi {
    public static volatile PushService singletonServiceImplInstanceOfSPI;
    public String oldSecUid;
    public IPushPermissionRequestCallback pushPermissionRequestCallback;
    public static final C454030HkU PUSH_DISLIKE_BAR_PARAMS = new C454030HkU(false);
    public static final C454000HkR LAST_PUSH_DATA = new Object() { // from class: X.0HkR
    };
    public final Keva pushDislikeBarKeva = Keva.getRepo("push_dislike_bar_data_repo");
    public final Map<String, InterfaceC449990Hdy> signalBizExtraInfoProvider = new ConcurrentHashMap();
    public String lastPushBodyStr = "";
    public C447970Hai pushClickCallback = new C447970Hai();
    public final InterfaceC450140HeD userExitsValidityChecker = new InterfaceC450140HeD() { // from class: X.0HhV
        public static void LIZIZ(UserExitsReason userExitsReason, C450150HeE c450150HeE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getUserExitsValidityInfo() called with: userExitsReason = [");
            sb.append(userExitsReason);
            sb.append("], signalValidityInfo = [");
            sb.append(c450150HeE.LIZ);
            sb.append("], mLastPage = [");
            sb.append("");
            sb.append("]");
            CrashlyticsWrapper.log(4, "PushService", StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC450140HeD
        public final C450150HeE LIZ(Activity activity, UserExitsReason userExitsReason) {
            UserQuitReason userQuitReason;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getHostUserExitsSignalInfo() called with: curActivity = [");
            sb.append(activity);
            sb.append("], userExitsReason = [");
            sb.append(userExitsReason);
            sb.append("]");
            CrashlyticsWrapper.log(4, "PushService", StringBuilderCache.release(sb));
            if (userExitsReason == UserExitsReason.HOME) {
                C450150HeE c450150HeE = new C450150HeE(true);
                LIZIZ(userExitsReason, c450150HeE);
                return c450150HeE;
            }
            synchronized (this.LIZ.userQuitActionCheckerList) {
                for (InterfaceC452190HhW interfaceC452190HhW : this.LIZ.userQuitActionCheckerList) {
                    if (userExitsReason == UserExitsReason.BACK) {
                        userQuitReason = UserQuitReason.BACK;
                    } else {
                        userQuitReason = UserQuitReason.HOME;
                    }
                    C452200HhX c452200HhXLIZ = interfaceC452190HhW.LIZ(userQuitReason);
                    if (c452200HhXLIZ != null) {
                        C450150HeE c450150HeE2 = new C450150HeE(c452200HhXLIZ.LIZ);
                        LIZIZ(userExitsReason, c450150HeE2);
                        return c450150HeE2;
                    }
                }
                Activity[] activityStack = ActivityStack.getActivityStack();
                if (activityStack != null && activityStack.length > 1) {
                    C450150HeE c450150HeE3 = new C450150HeE(false);
                    LIZIZ(userExitsReason, c450150HeE3);
                    return c450150HeE3;
                }
                C450150HeE c450150HeE4 = new C450150HeE(true);
                LIZIZ(userExitsReason, c450150HeE4);
                return c450150HeE4;
            }
        }
    };
    public final List<InterfaceC452190HhW> userQuitActionCheckerList = new ArrayList();

    public static PushService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (PushService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new PushService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void callbackPushClickForColdBoot(boolean z, Context context) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void initPushAccountService(boolean z) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public boolean isSswoAct(Activity activity) {
        return false;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void notifyOnLocationChanged(Context context, String str) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void startPushProcess(Context context) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public String getLatestPushBody() {
        return this.lastPushBodyStr;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public InterfaceC1252720iax getPushBizLaunchModeInfoGetter() {
        return new InterfaceC1252720iax() { // from class: X.0fE7
            @Override // X.InterfaceC1252720iax
            public final String getName() {
                return "PushBizLaunchModeInfoGetter";
            }

            public static C1148920ftX LJ(C1251120iYN c1251120iYN) {
                if (c1251120iYN.LJFF()) {
                    return new C1148920ftX("push");
                }
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZ(Activity launchedActivity, C1251120iYN launchInfo, List launchComponentList) {
                Intrinsics.checkNotNullParameter(launchComponentList, "launchComponentList");
                Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
                Intrinsics.checkNotNullParameter(launchedActivity, "launchedActivity");
                return LJ(launchInfo);
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZIZ(Activity launchedActivity, C1251120iYN launchInfo, List launchComponentList) {
                Intrinsics.checkNotNullParameter(launchComponentList, "launchComponentList");
                Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
                Intrinsics.checkNotNullParameter(launchedActivity, "launchedActivity");
                return LJ(launchInfo);
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZJ(Activity launchedActivity, C1251120iYN launchInfo, List launchComponentList) {
                Intrinsics.checkNotNullParameter(launchComponentList, "launchComponentList");
                Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
                Intrinsics.checkNotNullParameter(launchedActivity, "launchedActivity");
                return LJ(launchInfo);
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZLLL(Activity launchedActivity, C1251120iYN launchInfo, List launchComponentList) {
                Intrinsics.checkNotNullParameter(launchComponentList, "launchComponentList");
                Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
                Intrinsics.checkNotNullParameter(launchedActivity, "launchedActivity");
                return LJ(launchInfo);
            }
        };
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void initMessageDepend() {
        PushInitializer.LIZJ();
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void clearPushCache() {
        this.pushDislikeBarKeva.clear();
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public Activity getValidTopActivity() {
        return ActivityStack.getValidTopActivity();
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void removePushDislikeBarData() {
        PUSH_DISLIKE_BAR_PARAMS.LIZ = false;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public C454030HkU getDislikeBarData() {
        C454030HkU c454030HkU = PUSH_DISLIKE_BAR_PARAMS;
        c454030HkU.getClass();
        return new C454030HkU(c454030HkU.LIZ);
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public List<Class<? extends XCoreBridgeMethod>> registerUgPushXBridge() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C15EX.class);
        return arrayList;
    }

    private boolean isNightNow() {
        int i = Calendar.getInstance().get(11);
        if (i >= 8 && i < 23) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public long getLastEnterForegroundTimestamp() {
        C454010HkS.LIZ.LIZ();
        Keva keva = C454010HkS.LIZIZ;
        if (keva == null) {
            return 0L;
        }
        return keva.getLong("KEY_LAST_ENTER_FOREGROUND_TIMESTAMP", 0L);
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public List<String> getPushActivityClassNameList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PushActivity.class.getName());
        arrayList.add(NotificationClickedActivity.class.getName());
        return arrayList;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public boolean isPitayaReady() {
        ExecutorService executorService = PushPermissionDialogManager.LIZ;
        return PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).isReady();
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void initOnApplicationDelay() {
        if (PushInitializer.LIZIZ) {
            PushImpl pushImpl = C447300HZd.LIZ;
            if (pushImpl.LIZIZ().LJJIZ) {
                pushImpl.LIZLLL();
            }
            C446560HWh c446560HWhLIZIZ = C446560HWh.LIZIZ();
            c446560HWhLIZIZ.getClass();
            if (C447790HaQ.LJJJJIZL.LJJJ) {
                C446560HWh.LIZJ();
            }
            if (C447790HaQ.LJJJJIZL.LJJJI) {
                C446560HWh.LJ();
            }
            if (C447790HaQ.LJJJJIZL.LJJJIL) {
                c446560HWhLIZIZ.LJFF();
            }
        }
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void initNotificationChannel() {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (!PushGuideMigrateExperiment.LIZ() && Build.VERSION.SDK_INT >= 26 && applicationContext != null) {
            NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService("notification");
            NotificationChannelManager.LIZ(4, notificationManager, applicationContext, "com.ss.android.ugc.aweme.server");
            NotificationChannelManager.LIZ(2, notificationManager, applicationContext, "com.ss.android.ugc.aweme.server.important.low");
            Iterator it = ((HashMap) NotificationChannelManager.LIZ).entrySet().iterator();
            while (it.hasNext()) {
                String str = (String) ((Map.Entry) it.next()).getKey();
                if (Build.VERSION.SDK_INT >= 26 && notificationManager != null && notificationManager.getNotificationChannel(str) != null) {
                    notificationManager.deleteNotificationChannel(str);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void setAutoDisappear(int i) {
        PushInitializer.LJFF = i;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void sendFollowPageEvent(String str) {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void initAliveMonitor(Context context) {
        C441520HCx.LIZ(ToolUtils.isMainProcess(context), context);
    }

    public static IPushApi createIPushApibyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPushApi.class, z);
        if (serviceFromMap != null) {
            return (IPushApi) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void removeRedBadge(Context context) {
        C451910Hh4 c451910Hh4 = C451910Hh4.c;
        c451910Hh4.getClass();
        if (PushInitializer.LJFF == 0) {
            c451910Hh4.a.removeCount(context);
        }
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void startMediaPushGuide(Activity activity) {
        activity.startService(new Intent(activity, (Class<?>) MediaGuidePlayerService.class));
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void triggerPushByWidgetUpdate(Context context) {
        Task.callInBackground(new ACallableS397S0100000_10(context, 20));
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void unregisterSignalBizExtraInfoProvider(InterfaceC453980HkP interfaceC453980HkP) {
        this.signalBizExtraInfoProvider.remove(interfaceC453980HkP.getBizName());
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void unregisterUserExitsValidityChecker(InterfaceC452190HhW interfaceC452190HhW) {
        synchronized (this.userQuitActionCheckerList) {
            this.userQuitActionCheckerList.remove(interfaceC452190HhW);
        }
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void addAutoSyncAccount(Context context) {
        long j;
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (C447700HaH.LIZLLL().LJI) {
            j = 900;
        } else {
            j = 0;
        }
        iAccountServiceLIZLLL.addAutoSyncAccount(context, j);
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public int getBadgeNumberWhenAppLaunch(Context context) {
        C451910Hh4.c.getClass();
        return PushServiceManager.get().getIRedBadgeExternalService().getBadgeNumberWhenAppLaunch(context);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onAccountSwitchEvent(C0VQN c0vqn) {
        String secUid = ((InterfaceC449270Hco) C0HKM.LIZ(InterfaceC449270Hco.class)).getSecUid();
        this.oldSecUid = secUid;
        C449200Hch.LIZ().LIZJ(secUid);
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void registerSignalBizExtraInfoProvider(InterfaceC453980HkP interfaceC453980HkP) {
        if (interfaceC453980HkP == null) {
            return;
        }
        String bizName = interfaceC453980HkP.getBizName();
        InterfaceC449990Hdy interfaceC449990Hdy = new InterfaceC449990Hdy() { // from class: X.0HkN
            @Override // X.InterfaceC449990Hdy
            public final String LIZ(String str) {
                throw null;
            }
        };
        this.signalBizExtraInfoProvider.put(bizName, interfaceC449990Hdy);
        C447300HZd.LIZ.getClass();
        C0HZ3.LJIJJLI.LJIILL().setBusinessExtraInfoProvider(bizName, interfaceC449990Hdy);
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void registerUserQuitActionChecker(InterfaceC452190HhW interfaceC452190HhW) {
        if (interfaceC452190HhW == null) {
            return;
        }
        synchronized (this.userQuitActionCheckerList) {
            if (this.userQuitActionCheckerList.contains(interfaceC452190HhW)) {
                return;
            }
            this.userQuitActionCheckerList.add(interfaceC452190HhW);
        }
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void unRegisterPushCustomActionListener(String msgType) {
        HashMap<String, LinkedList<InterfaceC547490LSm>> map = PushCustomActionManager.LIZ;
        Intrinsics.checkNotNullParameter(msgType, "msgType");
        if (msgType.length() != 0) {
            PushCustomActionManager.LIZ.remove(msgType);
        }
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene permissionScene) {
        ExecutorService executorService = PushPermissionDialogManager.LIZ;
        Intrinsics.checkNotNullParameter(permissionScene, "permissionScene");
        PushPermissionDialogManager.LIZJ.remove(permissionScene.getScene());
    }

    private void fillPushReportData(JSONObject jSONObject) {
        C454000HkR c454000HkR = LAST_PUSH_DATA;
        String strOptString = jSONObject.optString("rule_id", "");
        c454000HkR.getClass();
        Intrinsics.checkNotNullParameter(strOptString, "<set-?>");
        Intrinsics.checkNotNullParameter(jSONObject.optString("group_id", ""), "<set-?>");
        Intrinsics.checkNotNullParameter(jSONObject.optString("ttpush_event_extra", ""), "<set-?>");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v3, types: [long] */
    /* JADX WARN: Type inference failed for: r3v6, types: [long] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private long parseMsgId(android.content.Intent r7) throws java.lang.NumberFormatException {
        /*
            r6 = this;
            android.os.Bundle r0 = r7.getExtras()
            java.lang.String r5 = "msg_id"
            if (r0 == 0) goto L39
            java.lang.Object r1 = r0.get(r5)
            if (r1 == 0) goto L39
            boolean r0 = r1 instanceof java.lang.String
            java.lang.String r4 = "1"
            java.lang.String r3 = "glonex"
            java.lang.String r2 = "c.s.a.pus.sma8"
            if (r0 == 0) goto L1f
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.NumberFormatException -> L33
            long r3 = java.lang.Long.parseLong(r1)     // Catch: java.lang.NumberFormatException -> L33
            goto L25
        L1f:
            java.lang.Long r1 = (java.lang.Long) r1     // Catch: java.lang.ClassCastException -> L2c
            long r3 = r1.longValue()     // Catch: java.lang.ClassCastException -> L2c
        L25:
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L3f
            goto L39
        L2c:
            r1 = move-exception
            java.lang.String r0 = "java/lang/ClassCastException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            goto L39
        L33:
            r1 = move-exception
            java.lang.String r0 = "java/lang/NumberFormatException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
        L39:
            r0 = -1
            int r0 = X.C0HTR.LIZIZ(r7, r5, r0)
            long r3 = (long) r0
        L3f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.awemepushlib.interaction.PushService.parseMsgId(android.content.Intent):long");
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void enterHomePageTab(boolean z) {
        final PushPermissionFollowTabComponent pushPermissionFollowTabComponent = C453970HkO.LIZ;
        if (pushPermissionFollowTabComponent != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterHomePageTab = ");
            sb.append(z);
            CrashlyticsWrapper.log(4, "PushPermissionFollow", StringBuilderCache.release(sb));
            pushPermissionFollowTabComponent.k = z;
            if (z) {
                pushPermissionFollowTabComponent.k = true;
                pushPermissionFollowTabComponent.l.postDelayed(new Runnable() { // from class: X.0HkM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PushPermissionFollowTabComponent.LJJZ(pushPermissionFollowTabComponent);
                    }
                }, 30000L);
            } else {
                pushPermissionFollowTabComponent.k = false;
                QmiHandler.removeCallbacksAndMessages2(pushPermissionFollowTabComponent.l, null);
            }
        }
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void initOnApplication(Context context) throws JSONException {
        PushInitializer.LIZ(context, ToolUtils.isMainProcess(context));
        if (((Boolean) PushUidOptExperiment.LIZ.getValue()).booleanValue()) {
            InterfaceC449270Hco interfaceC449270Hco = (InterfaceC449270Hco) C0HKM.LIZ(InterfaceC449270Hco.class);
            if (interfaceC449270Hco != null) {
                this.oldSecUid = interfaceC449270Hco.getSecUid();
            }
            EventBusWrapper.register(this);
        }
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void saveLatestPushBody(Intent intent) throws JSONException {
        String stringExtra = intent.getStringExtra("push_body");
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(stringExtra);
            jSONObject.put("click_time", System.currentTimeMillis());
            this.lastPushBodyStr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.pus2", "salatpusbo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void addAppLogCustomHeader(Intent intent) {
        String strValueOf;
        HashMap map = (HashMap) intent.getSerializableExtra("log_data_extra_to_adsapp");
        if (map != null) {
            strValueOf = (String) map.get("rule_id64");
        } else {
            String stringExtra = intent.getStringExtra("push_body");
            strValueOf = null;
            if (!TextUtils.isEmpty(stringExtra)) {
                try {
                    long jOptLong = new JSONObject(stringExtra).optLong("rid64", 0L);
                    if (jOptLong != 0) {
                        strValueOf = String.valueOf(jOptLong);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.pus2", "aapplcushea", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        if (!TextUtils.isEmpty(strValueOf)) {
            Bundle bundle = new Bundle();
            bundle.putString("rule_id64", strValueOf);
            AppLog.setCustomerHeader(bundle);
        }
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void trySupplyIntentData(Intent intent) throws JSONException {
        Uri data = intent.getData();
        if (data != null && !TextUtils.isEmpty(data.toString()) && !data.isOpaque()) {
            String stringExtra = intent.getStringExtra("push_body");
            if (TextUtils.isEmpty(stringExtra)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(stringExtra);
                String strOptString = jSONObject.optString("open_url", "");
                if (!TextUtils.isEmpty(strOptString) && strOptString.contains("need_supply_url_params")) {
                    jSONObject.put("open_url", data.toString());
                    intent.putExtra("push_body", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.pus2", "trsup7int2d", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static Object lambda$triggerPushByWidgetUpdate$3(Context context) {
        Uri uri;
        try {
            uri = Uri.parse(String.format("content://%s.alliance.provider1", context.getPackageName()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.awe.int1.pus2", "lambda$triggerPushByWidgetUpdate$3", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZJ("PushService", "wakeupComponent getType parse uri failed", th);
            uri = null;
        }
        C0HWX c0hwx = C443700HLh.LIZ;
        String strLJIIJ = Utils.LJIIJ(((C446590HWk) c0hwx.LIZLLL()).LIZJ(), ((C446590HWk) c0hwx.LIZLLL()).LIZIZ());
        C446690HWu c446690HWu = new C446690HWu();
        Map<String, String> passData = getPassData(context, c446690HWu, strLJIIJ);
        String str = c446690HWu.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C446590HWk) c0hwx.LIZLLL()).LIZLLL());
        sb.append("-widget");
        passData.put(str, StringBuilderCache.release(sb));
        Uri uriAppendUriParams = appendUriParams(uri, passData);
        if (uriAppendUriParams == null) {
            return null;
        }
        try {
            context.getContentResolver().getType(uriAppendUriParams);
            return null;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.awe.int1.pus2", "lambda$triggerPushByWidgetUpdate$3", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZJ("PushService", "onProcessAlive getType error", th2);
            return null;
        }
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public boolean openSystemNotificationSettingsByPushSdk(String str) {
        C447430HZq c447430HZq = (C447430HZq) ABManager.getInstance().getValueSafely(true, "push_gif_permission_page_config", 31744, C447430HZq.class, C447420HZp.LIZ);
        if (c447430HZq != null) {
            if (c447430HZq.LIZIZ().contains(str)) {
                Activity topActivity = ActivityLifecycleObserver.getIns().getTopActivity();
                if (topActivity != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("scene is ");
                    sb.append(str);
                    C0HZA.LJIIIZ("openSystemNotificationSettingsByPushSdk", StringBuilderCache.release(sb));
                    PushImpl pushImpl = C447300HZd.LIZ;
                    pushImpl.getClass();
                    if (PushServiceManager.get().getIPermissionBootExternalService().shouldOpenSysPushSettingsByPushSdk(topActivity)) {
                        ISysPermissionPageCallback iSysPermissionPageCallback = new ISysPermissionPageCallback() { // from class: com.ss.android.ugc.awemepushlib.interaction.PushService.6
                            @Override // com.bytedance.android.service.manager.permission.boot.ISysPermissionPageCallback
                            public void onUserDenied() {
                                C0HZA.LJI("openSystemNotificationSettingsByPushSdk", "[onUserDenied]");
                            }

                            @Override // com.bytedance.android.service.manager.permission.boot.ISysPermissionPageCallback
                            public void onUserGranted() {
                                C0HZA.LJI("openSystemNotificationSettingsByPushSdk", "[onUserGranted]");
                            }
                        };
                        pushImpl.getClass();
                        return PushServiceManager.get().getIPermissionBootExternalService().openSysPushSettingsPage(str, topActivity, iSysPermissionPageCallback);
                    }
                    return false;
                }
                C0HZA.LJIIIZ("openSystemNotificationSettingsByPushSdk", "topActivity is null");
                return false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ReplaceSceneList not contains ");
            sb2.append(str);
            C0HZA.LJIIIZ("openSystemNotificationSettingsByPushSdk", StringBuilderCache.release(sb2));
            return false;
        }
        C0HZA.LJIIIZ("openSystemNotificationSettingsByPushSdk", "pushGifPermissionPageConfig is null");
        return false;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void openSystemNotificationSettings(String str, IPushPermissionRequestCallback iPushPermissionRequestCallback) {
        C15GI.LJ(str, iPushPermissionRequestCallback);
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public DialogFragment makeDefaultPushPermissionGuideDialog(IPushPermissionGuideData iPushPermissionGuideData, C15GR c15gr) {
        ExecutorService executorService = PushPermissionDialogManager.LIZ;
        return PushPermissionDialogManager.LIZIZ(iPushPermissionGuideData, c15gr);
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void mockSendNotification(Context context, String str) {
        MessageShowHandler.handleMessage(context, str, 6, null);
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void registerPitayaPushPermissionGuideTriggerListener(PermissionScene permissionScene, IBasePushPermissionLoadStrategy<IPushPermissionGuideData> iBasePushPermissionLoadStrategy) {
        ExecutorService executorService = PushPermissionDialogManager.LIZ;
        PushPermissionDialogManager.LIZJ(permissionScene, iBasePushPermissionLoadStrategy);
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void tryLoadSubscribeGuideDialog(C15G0 c15g0, InterfaceC20532515Fw interfaceC20532515Fw) {
        ExecutorService executorService = PushPermissionDialogManager.LIZ;
        PushPermissionDialogManager.LJFF(c15g0, interfaceC20532515Fw);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$requestPushPermissionV2$0(Activity activity, IPushPermissionRequestCallback iPushPermissionRequestCallback) {
        return Boolean.valueOf(requestPushPermissionBySdk(activity, iPushPermissionRequestCallback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$requestPushPermissionV2$1(Activity activity, IPushPermissionRequestCallback iPushPermissionRequestCallback) {
        return Boolean.valueOf(requestPushPermission(activity, iPushPermissionRequestCallback));
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void clearMiPushNotification(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        MiPushClient.clearNotification(context, i);
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void initImmediately(Context context, InterfaceC447470HZu interfaceC447470HZu) throws JSONException {
        boolean zIsMainProcess = ToolUtils.isMainProcess(context);
        PushInitializer.LJII(context, zIsMainProcess, interfaceC447470HZu, true);
        C441520HCx.LIZ(zIsMainProcess, context);
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public boolean requestPushPermissionV2(final Activity activity, final IPushPermissionRequestCallback iPushPermissionRequestCallback) {
        return ((Boolean) AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.0HkJ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.a.lambda$requestPushPermissionV2$2(activity, iPushPermissionRequestCallback, (CallScope) obj);
            }
        })).booleanValue();
    }

    private String getParameterString(Uri uri, String str) {
        try {
            return uri.getQueryParameter(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.pus2", "gpar1str", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public DialogFragment makeDefaultPushPermissionGuideDialog(String str, PushGuideMessage pushGuideMessage) {
        IPushPermissionGuideData iPushPermissionGuideData = (IPushPermissionGuideData) GsonProtectorUtils.fromJson(GsonUtil.getGson(), str, PushPermissionGuideResponse.class);
        ExecutorService executorService = PushPermissionDialogManager.LIZ;
        return PushPermissionDialogManager.LIZIZ(iPushPermissionGuideData, null);
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public DialogFragment makeSystemLikeGuideDialog(IPushPermissionGuideData pushPermissionGuideData, C15GR c15gr) {
        ExecutorService executorService = PushPermissionDialogManager.LIZ;
        Intrinsics.checkNotNullParameter(pushPermissionGuideData, "pushPermissionGuideData");
        MultiSystemDialogFragment multiSystemDialogFragment = new MultiSystemDialogFragment();
        BasePermissionDialogFragment.setDialogParams$default(multiSystemDialogFragment, pushPermissionGuideData, c15gr, null, 4, null);
        return multiSystemDialogFragment;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public boolean requestPushPermission(Activity activity, IPushPermissionRequestCallback iPushPermissionRequestCallback) {
        if (ContextCompat.checkSelfPermission(activity, "android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        this.pushPermissionRequestCallback = iPushPermissionRequestCallback;
        ActivityCompat.requestPermissions(activity, new String[]{"android.permission.POST_NOTIFICATIONS"}, 61519);
        return true;
    }

    public boolean requestPushPermissionBySdk(final Activity activity, final IPushPermissionRequestCallback iPushPermissionRequestCallback) {
        if (ContextCompat.checkSelfPermission(activity, "android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "PushService_requestPushPermissionBySdk");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0HkX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (TextUtils.isEmpty(TeaAgent.getServerDeviceId())) {
                    this.c.requestPushPermissionBySdk(activity, iPushPermissionRequestCallback);
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("enable_skip_permission_fc", ProfileManager.VERSION);
                    jSONObject.put("string_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.PushService$3", "ru", "org/json/JSONException", ProfileManager.VERSION);
                }
                ExecutorService executorService = PushPermissionDialogManager.LIZ;
                PushPermissionDialogManager.LIZLLL(PermissionScene.SCENE_NEW_DEVICE_COLD_LAUNCH, PermissionType.PERMISSION_TYPE_CUSTOMIZED, new C0I0U(activity, iPushPermissionRequestCallback), jSONObject);
            }
        }, 1000L);
        return true;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void init(Context context, InterfaceC447470HZu interfaceC447470HZu) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init() called with: context = [");
        sb.append(context);
        sb.append("], pushDependApi = [");
        sb.append(interfaceC447470HZu);
        sb.append("]");
        CrashlyticsWrapper.log(4, "PushService", StringBuilderCache.release(sb));
        PushInitializer.LJII(context, ToolUtils.isMainProcess(context), interfaceC447470HZu, false);
        C447300HZd.LIZ.getClass();
        C0HZ3.LJIJJLI.LJIILL().setUserExitsSignalInfoProvider(this.userExitsValidityChecker);
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void registerPushCustomActionListener(String msgType, InterfaceC547490LSm listener) {
        HashMap<String, LinkedList<InterfaceC547490LSm>> map = PushCustomActionManager.LIZ;
        Intrinsics.checkNotNullParameter(msgType, "msgType");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (msgType.length() != 0) {
            HashMap<String, LinkedList<InterfaceC547490LSm>> map2 = PushCustomActionManager.LIZ;
            LinkedList<InterfaceC547490LSm> linkedList = map2.get(msgType);
            if (linkedList == null) {
                linkedList = new LinkedList<>();
            }
            linkedList.offer(listener);
            map2.put(msgType, linkedList);
        }
    }

    public static Uri appendUriParams(Uri uri, Map<String, String> map) {
        if (uri == null) {
            return null;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null && !TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
                }
            }
        }
        return builderBuildUpon.build();
    }

    private boolean frequencyControl(String str, C453930HkK c453930HkK) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_send_time_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("send_count_");
        sb2.append(str);
        String strRelease2 = StringBuilderCache.release(sb2);
        long j = this.pushDislikeBarKeva.getLong(strRelease, 0L);
        int i = 0;
        int i2 = this.pushDislikeBarKeva.getInt(strRelease2, 0);
        if (System.currentTimeMillis() - j < c453930HkK.LIZJ() * 1000) {
            return false;
        }
        if (System.currentTimeMillis() - j < 86400000) {
            if (i2 >= c453930HkK.LIZIZ()) {
                return false;
            }
            i = i2;
        }
        this.pushDislikeBarKeva.storeLong(strRelease, System.currentTimeMillis());
        this.pushDislikeBarKeva.storeInt(strRelease2, i + 1);
        return true;
    }

    private void reportOpenUrlParams(String str, Map<String, String> map) {
        if (str == null) {
            return;
        }
        try {
            String[] strArrSplit = str.split("\\?");
            if (strArrSplit.length < 2) {
                return;
            }
            for (String str2 : strArrSplit[1].split("&")) {
                String[] strArrSplit2 = str2.split("=");
                if (strArrSplit2.length >= 2) {
                    map.put(strArrSplit2[0], strArrSplit2[1]);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.pus2", "ropurp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void tryShowSystemGuide(final InterfaceC453990HkQ interfaceC453990HkQ, final IPushPermissionGuideData iPushPermissionGuideData) {
        if (RomUtils.isOppoRom()) {
            Keva repo = Keva.getRepo("mark_oppo_guide");
            if (!repo.getBoolean("is_showed_mcs_guide", false) && Build.VERSION.SDK_INT < 32) {
                boolean zLJIIIIZZ = C447300HZd.LIZ.LJIIIIZZ();
                repo.storeBoolean("is_showed_mcs_guide", true);
                interfaceC453990HkQ.showResult(zLJIIIIZZ);
                return;
            }
        }
        if (!RomUtils.isHuaweiRom() && !RomUtils.isVivoRom()) {
            interfaceC453990HkQ.showResult(false);
            return;
        }
        PushImpl pushImpl = C447300HZd.LIZ;
        String enterFrom = iPushPermissionGuideData.getEnterFrom();
        RequestResultCallback requestResultCallback = new RequestResultCallback() { // from class: X.0HkW
            public boolean LIZ;

            @Override // com.bytedance.common.push.interfaze.RequestResultCallback
            public final void onUserReject() {
                if (this.LIZ) {
                    C15GE.LIZ(iPushPermissionGuideData.getEnterFrom(), "modal_view", "close", "default", C15GI.LIZJ(iPushPermissionGuideData, null));
                }
            }

            @Override // com.bytedance.common.push.interfaze.RequestResultCallback
            public final void onUserAgree(boolean z) {
                if (this.LIZ) {
                    C15GE.LIZ(iPushPermissionGuideData.getEnterFrom(), "modal_view", "open", "default", C15GI.LIZJ(iPushPermissionGuideData, null));
                }
            }

            @Override // com.bytedance.common.push.interfaze.RequestResultCallback
            public final void onRequestResult(boolean z, String str) {
                interfaceC453990HkQ.showResult(z);
                this.LIZ = z;
                if (z) {
                    C15GE.LIZ(iPushPermissionGuideData.getEnterFrom(), "modal_view", "show", "default", C15GI.LIZJ(iPushPermissionGuideData, null));
                }
            }
        };
        pushImpl.getClass();
        PushChannelHelper.LJIIJJI(C0HAY.LIZ).LJIIL(enterFrom, null, true, requestResultCallback);
    }

    private void reportIllegalNotification(Uri uri, Map<String, Object> map) throws JSONException {
        boolean z;
        CrashlyticsWrapper.log("PushServiceNotification", "illegal notification");
        if (!ComplianceServiceProvider.businessService().isGuestMode() && !TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn()) {
            z = true;
        } else {
            z = false;
        }
        if (((C453900HkH) PushLegalityCheckExperiment.LIZIZ.getValue()).LIZLLL() && z) {
            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11726b);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject(map);
            jSONObject.put("page", "launch");
            jSONObject.put("target", "pushsign");
            jSONObject.put("user_touch", "user_touch");
            jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject2);
            jSONObject.put("open_url", uri.toString());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("user_touch_click", jSONObject, "com.ss.android.ugc.awemepushlib.interaction.PushAppLogApi", "com.ss.android.ugc.awemepushlib.interaction.PushAppLogApi", "sendIllegalPushEvent", "(Landroid/net/Uri;Ljava/util/Map;)V", ProfileManager.VERSION);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.pus4", "senilpuse", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.log("PushAppLogApi", "sendIllegalPushEvent: JSONException");
        }
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void sendEventToPushServer(List<PullNoticeEvent> list, Map<String, String> map) {
        C453930HkK c453930HkKLIZ;
        if (!C0HDD.LIZJ(AppContextManager.INSTANCE.getApplicationContext()) || isNightNow()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (PullNoticeEvent pullNoticeEvent : list) {
            String eventName = pullNoticeEvent.getEventName();
            C453940HkL c453940HkL = C453910HkI.LIZ;
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            C453940HkL c453940HkL2 = (C453940HkL) SettingsManager.getInstance().getValueSafely("send_push_event_config", C453940HkL.class, C453910HkI.LIZ);
            if (Intrinsics.areEqual(eventName, PullNoticeEvent.SCREEN_ON.getEventName()) && c453940HkL2 != null && (c453930HkKLIZ = c453940HkL2.LIZ()) != null && c453930HkKLIZ.LIZ() && frequencyControl(eventName, c453930HkKLIZ)) {
                arrayList.add(pullNoticeEvent.getEventName());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        C447300HZd.LIZ.getClass();
        C0HZ3.LJIJJLI.LJIILL().syncEventToPushServer(arrayList, map);
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void reportDialogShowFailedEvent(String str, IPushPermissionGuideData iPushPermissionGuideData, String str2) {
        C15GI.LJII(str, iPushPermissionGuideData, str2);
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public boolean applyRedBadgeCount(Context context, int i, RedBadgeScene redBadgeScene) {
        C451910Hh4.c.getClass();
        C451910Hh4.LIZ(context, i, redBadgeScene);
        return true;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public DuxPopupNotice makeDefaultPushBottomNotice(FragmentActivity fragmentActivity, IPushPermissionGuideData iPushPermissionGuideData, C15GR c15gr) {
        C1114390ezq.LIZ.getClass();
        return C1114390ezq.LIZ(fragmentActivity, iPushPermissionGuideData);
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void tryOpenNotificationPermission(String str, Map<String, Object> map, IPushPermissionRequestCallback iPushPermissionRequestCallback) {
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        C15GI.LIZ.LJIILIIL(iPushPermissionRequestCallback, str, map2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ CallResult lambda$requestPushPermissionV2$2(Activity activity, IPushPermissionRequestCallback iPushPermissionRequestCallback, CallScope callScope) {
        callScope.on(1, new AObjectS154S0300000_10(this, activity, iPushPermissionRequestCallback, 0));
        return callScope.onDefault(new AObjectS154S0300000_10(this, activity, iPushPermissionRequestCallback, 1));
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public Uri getPushUrlMI(Context context, Intent intent, boolean z) {
        if (z) {
            intent = (Intent) intent.getParcelableExtra("mipush_serviceIntent");
        }
        if (intent != null) {
            Intent intent2 = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
            intent2.setPackage(ApplicationHolder.getApplication().getPackageName());
            intent2.putExtras(intent);
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void onRequestPermissionResult(int i, String[] strArr, int[] iArr) {
        if (i == 61519 && strArr.length > 0 && TextUtils.equals(strArr[0], "android.permission.POST_NOTIFICATIONS")) {
            if (iArr.length > 0 && iArr[0] == 0) {
                IPushPermissionRequestCallback iPushPermissionRequestCallback = this.pushPermissionRequestCallback;
                if (iPushPermissionRequestCallback != null) {
                    iPushPermissionRequestCallback.onPermissionGranted();
                    return;
                }
                return;
            }
            IPushPermissionRequestCallback iPushPermissionRequestCallback2 = this.pushPermissionRequestCallback;
            if (iPushPermissionRequestCallback2 == null) {
                return;
            }
            iPushPermissionRequestCallback2.onPermissionDenied();
        }
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public Uri getPushUrlVIVO(Context context, Intent intent, boolean z) {
        boolean z2;
        if (z && intent != null && C0HTR.LIZ(intent)) {
            String stringExtra = intent.getStringExtra("push_body");
            if (!TextUtils.isEmpty(stringExtra)) {
                boolean z3 = false;
                int iLIZIZ = C0HTR.LIZIZ(intent, "message_from", 0);
                if (iLIZIZ != 10 && iLIZIZ != 16 && iLIZIZ != 7 && iLIZIZ != 11 && iLIZIZ != 20 && iLIZIZ != 22) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                try {
                    if (Boolean.valueOf(z2).booleanValue()) {
                        if (iLIZIZ == 11) {
                            z3 = true;
                        }
                        if (z3) {
                            stringExtra = C449040HcR.LIZ(Base64.decode(stringExtra, 8));
                        }
                        return Uri.parse((String) new JSONObject(stringExtra).get("open_url"));
                    }
                    return null;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.pus5", "int2pavivo", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void tryUnzipPushBody(boolean z, Intent intent, Context context) {
        if (z && intent.hasExtra("push_body")) {
            String stringExtra = intent.getStringExtra("push_body");
            int iLIZIZ = C0HTR.LIZIZ(intent, "message_from", -1);
            try {
                PushChannelHelper.LJIIJJI(context.getApplicationContext()).getClass();
                if (iLIZIZ == 11) {
                    intent.putExtra("push_body", C449040HcR.LIZ(Base64.decode(stringExtra, 8)));
                    CrashlyticsWrapper.log("MessageClickOpt", "unzip for vivo");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.pus2", "trunzpusbo", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static Map<String, String> getPassData(Context context, C446690HWu c446690HWu, String str) {
        HashMap map = new HashMap();
        String strMd5Hex = DigestUtils.md5Hex("com.bytedance.push.alliance");
        if (!TextUtils.isEmpty(strMd5Hex)) {
            map.put("md5", strMd5Hex);
        }
        C0HWX c0hwx = C443700HLh.LIZ;
        if (!TextUtils.isEmpty(((C446590HWk) c0hwx.LIZLLL()).LIZIZ())) {
            map.put("wakeup_device_id", ((C446590HWk) c0hwx.LIZLLL()).LIZIZ());
        }
        if (!TextUtils.isEmpty(str)) {
            map.put("session_id", str);
        }
        if (!TextUtils.isEmpty(((C446590HWk) c0hwx.LIZLLL()).LIZJ())) {
            map.put("wakeup_aid", ((C446590HWk) c0hwx.LIZLLL()).LIZJ());
        }
        map.put(c446690HWu.LIZIZ, context.getPackageName());
        map.put(c446690HWu.LIZJ, ((C446590HWk) c0hwx.LIZLLL()).LIZLLL());
        map.put("alliance_sdk_version_name", "1.0.0-empty-push");
        map.put("alliance_sdk_version_code", String.valueOf(10000));
        if (c446690HWu.LJIILJJIL == 1) {
            map.put("use_compose_data", ProfileManager.VERSION);
            if (!TextUtils.isEmpty(c446690HWu.LJIILIIL)) {
                map.put("compose_data", c446690HWu.LJIILIIL);
            }
            if (!TextUtils.isEmpty(c446690HWu.LJIIL)) {
                map.put("compose_data_sign", c446690HWu.LJIIL);
            }
        }
        if (!TextUtils.isEmpty(c446690HWu.LJIILLIIL)) {
            map.put("passthrough_data", c446690HWu.LJIILLIIL);
        }
        return map;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public boolean pushLegalityCheckResult(boolean z, Intent intent, Uri uri) throws JSONException {
        Lazy lazy = PushLegalityCheckExperiment.LIZIZ;
        if (!((C453900HkH) lazy.getValue()).LIZIZ()) {
            return true;
        }
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER");
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = intent.getStringExtra("push.legality.check.referrer");
        }
        if (!TextUtils.isEmpty(stringExtra) && uri != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("com.huawei.android.pushagent");
            arrayList.add("com.heytap.mcs");
            arrayList.add("com.vivo.pushservice");
            arrayList.add("com.xiaomi.xmsf");
            arrayList.add("com.hihonor.android.pushagent");
            arrayList.add("com.example.myapplication");
            List<String> listLIZJ = ((C453900HkH) lazy.getValue()).LIZJ();
            if (listLIZJ != null && !listLIZJ.isEmpty()) {
                arrayList.addAll(listLIZJ);
            }
            if (!arrayList.contains(stringExtra)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("referrer is:");
                sb.append(stringExtra);
                CrashlyticsWrapper.log("PushServiceNotification", StringBuilderCache.release(sb));
                return true;
            }
            List<String> listLIZ = ((C453900HkH) lazy.getValue()).LIZ();
            if (listLIZ != null && listLIZ.contains(uri.getHost())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("host in white list, it's : ");
                sb2.append(uri.getHost());
                CrashlyticsWrapper.log("PushServiceNotification", StringBuilderCache.release(sb2));
                return true;
            }
            HashMap map = new HashMap();
            map.put("fromNotification", Boolean.valueOf(z));
            String stringExtra2 = intent.getStringExtra("push_body");
            if (StringUtils.isEmpty(stringExtra2)) {
                map.put(MiPushCommandMessage.KEY_REASON, "empty push body");
                reportIllegalNotification(uri, map);
                return false;
            }
            PushMsg pushMsgFrom = PushMsg.from(stringExtra2);
            if (pushMsgFrom == null) {
                map.put(MiPushCommandMessage.KEY_REASON, "illegal push body");
                map.put("push_body", stringExtra2);
                reportIllegalNotification(uri, map);
                return false;
            }
            if (!C0HRG.LIZ(String.valueOf(pushMsgFrom.id), pushMsgFrom.signature).LIZ) {
                map.put(MiPushCommandMessage.KEY_REASON, "illegal signature");
                map.put("signature", pushMsgFrom.signature);
                map.put("open_url", pushMsgFrom.openUrl);
                map.put("id", String.valueOf(pushMsgFrom.id));
                reportIllegalNotification(uri, map);
                return false;
            }
            CrashlyticsWrapper.log("PushServiceNotification", "legal notification");
            return true;
        }
        CrashlyticsWrapper.log("PushServiceNotification", "empty referrer");
        return true;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void tryLoadPushPermissionGuideData(PermissionScene permissionScene, PermissionType permissionType, IBasePushPermissionLoadStrategy<IPushPermissionGuideData> iBasePushPermissionLoadStrategy, JSONObject jSONObject) {
        ExecutorService executorService = PushPermissionDialogManager.LIZ;
        PushPermissionDialogManager.LIZLLL(permissionScene, permissionType, iBasePushPermissionLoadStrategy, jSONObject);
    }

    private void trackClickPush(Context context, PushBody pushBody, boolean z, JSONObject jSONObject) {
        fillPushReportData(jSONObject);
        ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(new C454350Hl0(jSONObject, pushBody, z, context));
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void tryLoadPushPermissionGuideDialog(final PermissionScene permissionScene, final PermissionType permissionType, final InterfaceC20525015Cz guideDialogStrategy, final JSONObject jSONObject) {
        ExecutorService executorService = PushPermissionDialogManager.LIZ;
        Intrinsics.checkNotNullParameter(permissionScene, "permissionScene");
        Intrinsics.checkNotNullParameter(permissionType, "permissionType");
        Intrinsics.checkNotNullParameter(guideDialogStrategy, "guideDialogStrategy");
        PushPermissionDialogManager.LIZ.execute(new Runnable() { // from class: X.15Dn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PushPermissionDialogPuller.PushPermissionInterface pushPermissionInterface = PushPermissionDialogPuller.LIZ;
                String scene = permissionScene.getScene();
                PermissionType permissionType2 = permissionType;
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                PushPermissionGuideResponse pushPermissionGuideResponseLIZLLL = PushPermissionDialogPuller.LIZLLL(scene, permissionType2, jSONObject2);
                if (pushPermissionGuideResponseLIZLLL != null) {
                    PermissionScene permissionScene2 = permissionScene;
                    Intrinsics.checkNotNullParameter(permissionScene2, "permissionScene");
                    pushPermissionGuideResponseLIZLLL.g = permissionScene2;
                }
                C15DR c15dr = (C15DR) guideDialogStrategy;
                c15dr.getClass();
                final C15DQ c15dq = new C15DQ(c15dr);
                if (pushPermissionGuideResponseLIZLLL == null) {
                    PushPermissionDialogManager.LIZIZ.post(new Runnable() { // from class: X.15Dj
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IPushPermissionUIGuideLoadListener<DialogFragment> iPushPermissionUIGuideLoadListener = c15dq;
                            if (iPushPermissionUIGuideLoadListener != null) {
                                iPushPermissionUIGuideLoadListener.onLoadFailed(FailedType.EMPTY_DATA);
                            }
                        }
                    });
                } else {
                    if (pushPermissionGuideResponseLIZLLL.status_code == 0) {
                        ExecutorService executorService2 = PushPermissionDialogManager.LIZ;
                        final DialogFragment dialogFragmentLIZIZ = PushPermissionDialogManager.LIZIZ(pushPermissionGuideResponseLIZLLL, guideDialogStrategy);
                        PushPermissionDialogManager.LIZIZ.post(new Runnable() { // from class: X.15Dg
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                IPushPermissionUIGuideLoadListener<DialogFragment> iPushPermissionUIGuideLoadListener = c15dq;
                                if (iPushPermissionUIGuideLoadListener != null) {
                                    iPushPermissionUIGuideLoadListener.onLoadSucceed(dialogFragmentLIZIZ);
                                }
                            }
                        });
                        return;
                    }
                    PushPermissionDialogManager.LIZIZ.post(new Runnable() { // from class: X.15Dl
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IPushPermissionUIGuideLoadListener<DialogFragment> iPushPermissionUIGuideLoadListener = c15dq;
                            if (iPushPermissionUIGuideLoadListener != null) {
                                iPushPermissionUIGuideLoadListener.onLoadFailed(FailedType.TIMES_CONTROL);
                            }
                        }
                    });
                }
            }
        });
    }

    /* JADX WARN: Can't wrap try/catch for region: R(25:6|73|7|(1:9)(21:(1:32)|11|(1:13)|14|(1:16)|17|(1:19)|20|(3:24|(1:26)|27)|28|(2:30|33)(1:34)|35|76|36|(5:38|(1:42)|43|74|44)|47|51|(1:57)(1:55)|56|58|(2:60|(2:62|(2:64|65)(1:79))(1:78))(2:66|(2:68|69)(1:80)))|10|11|(0)|14|(0)|17|(0)|20|(4:22|24|(0)|27)|28|(0)(0)|35|76|36|(0)|47|51|(2:53|57)(0)|56|58|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x011f, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0120, code lost:
    
        r11 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005d A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:7:0x0027, B:9:0x0040, B:10:0x004e, B:11:0x0055, B:13:0x005d, B:14:0x0069, B:16:0x007f, B:17:0x0082, B:19:0x0092, B:20:0x0097, B:22:0x00a3, B:24:0x00af, B:26:0x00b5, B:27:0x00be, B:28:0x00c3, B:35:0x00dc, B:50:0x0121, B:51:0x0127, B:53:0x0145, B:55:0x014d, B:56:0x0156, B:62:0x016f, B:64:0x017c, B:66:0x0186, B:68:0x0193, B:57:0x0161), top: B:73:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007f A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:7:0x0027, B:9:0x0040, B:10:0x004e, B:11:0x0055, B:13:0x005d, B:14:0x0069, B:16:0x007f, B:17:0x0082, B:19:0x0092, B:20:0x0097, B:22:0x00a3, B:24:0x00af, B:26:0x00b5, B:27:0x00be, B:28:0x00c3, B:35:0x00dc, B:50:0x0121, B:51:0x0127, B:53:0x0145, B:55:0x014d, B:56:0x0156, B:62:0x016f, B:64:0x017c, B:66:0x0186, B:68:0x0193, B:57:0x0161), top: B:73:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0092 A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:7:0x0027, B:9:0x0040, B:10:0x004e, B:11:0x0055, B:13:0x005d, B:14:0x0069, B:16:0x007f, B:17:0x0082, B:19:0x0092, B:20:0x0097, B:22:0x00a3, B:24:0x00af, B:26:0x00b5, B:27:0x00be, B:28:0x00c3, B:35:0x00dc, B:50:0x0121, B:51:0x0127, B:53:0x0145, B:55:0x014d, B:56:0x0156, B:62:0x016f, B:64:0x017c, B:66:0x0186, B:68:0x0193, B:57:0x0161), top: B:73:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b5 A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:7:0x0027, B:9:0x0040, B:10:0x004e, B:11:0x0055, B:13:0x005d, B:14:0x0069, B:16:0x007f, B:17:0x0082, B:19:0x0092, B:20:0x0097, B:22:0x00a3, B:24:0x00af, B:26:0x00b5, B:27:0x00be, B:28:0x00c3, B:35:0x00dc, B:50:0x0121, B:51:0x0127, B:53:0x0145, B:55:0x014d, B:56:0x0156, B:62:0x016f, B:64:0x017c, B:66:0x0186, B:68:0x0193, B:57:0x0161), top: B:73:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ed A[Catch: all -> 0x011f, TryCatch #2 {all -> 0x011f, blocks: (B:36:0x00e0, B:38:0x00ed, B:40:0x00f3, B:42:0x00f9, B:43:0x00fd, B:47:0x010d), top: B:76:0x00e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0145 A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:7:0x0027, B:9:0x0040, B:10:0x004e, B:11:0x0055, B:13:0x005d, B:14:0x0069, B:16:0x007f, B:17:0x0082, B:19:0x0092, B:20:0x0097, B:22:0x00a3, B:24:0x00af, B:26:0x00b5, B:27:0x00be, B:28:0x00c3, B:35:0x00dc, B:50:0x0121, B:51:0x0127, B:53:0x0145, B:55:0x014d, B:56:0x0156, B:62:0x016f, B:64:0x017c, B:66:0x0186, B:68:0x0193, B:57:0x0161), top: B:73:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0161 A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:7:0x0027, B:9:0x0040, B:10:0x004e, B:11:0x0055, B:13:0x005d, B:14:0x0069, B:16:0x007f, B:17:0x0082, B:19:0x0092, B:20:0x0097, B:22:0x00a3, B:24:0x00af, B:26:0x00b5, B:27:0x00be, B:28:0x00c3, B:35:0x00dc, B:50:0x0121, B:51:0x0127, B:53:0x0145, B:55:0x014d, B:56:0x0156, B:62:0x016f, B:64:0x017c, B:66:0x0186, B:68:0x0193, B:57:0x0161), top: B:73:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0186 A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:7:0x0027, B:9:0x0040, B:10:0x004e, B:11:0x0055, B:13:0x005d, B:14:0x0069, B:16:0x007f, B:17:0x0082, B:19:0x0092, B:20:0x0097, B:22:0x00a3, B:24:0x00af, B:26:0x00b5, B:27:0x00be, B:28:0x00c3, B:35:0x00dc, B:50:0x0121, B:51:0x0127, B:53:0x0145, B:55:0x014d, B:56:0x0156, B:62:0x016f, B:64:0x017c, B:66:0x0186, B:68:0x0193, B:57:0x0161), top: B:73:0x0027 }] */
    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void notifyOnDeeplink(boolean r21, android.content.Context r22, android.content.Intent r23, android.net.Uri r24) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.awemepushlib.interaction.PushService.notifyOnDeeplink(boolean, android.content.Context, android.content.Intent, android.net.Uri):void");
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void tryOpenNotificationPermission(String str, String str2, String str3, HashMap<String, Object> map, IPushPermissionRequestCallback iPushPermissionRequestCallback) {
        tryOpenNotificationPermission((IPushPermissionGuideData) GsonProtectorUtils.fromJson(GsonUtil.getGson(), str, PushPermissionGuideResponse.class), str2, str3, map, iPushPermissionRequestCallback);
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void tryOpenNotificationPermission(IPushPermissionGuideData iPushPermissionGuideData, String str, String str2, HashMap<String, Object> map, IPushPermissionRequestCallback iPushPermissionRequestCallback) {
        if (map == null) {
            map = new HashMap<>();
        }
        C15GI.LJIIL(iPushPermissionGuideData, str, str2, map, iPushPermissionRequestCallback);
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public void reportVoipClickTrack(Context context, Long l, String str, String str2, Long l2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("rule_id64", l);
            jSONObject.put("sender", MiPushAdapter.getMiPush());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("template_id", l2.toString());
            jSONObject.put("ttpush_event_extra", jSONObject2);
            C447300HZd.LIZ.LJIIJJI(l.longValue(), context, str, str2, jSONObject, true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.pus2", "rvoi1cltra", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushApi
    public boolean tryShowPushPermissionNoticeBar(Activity activity, String str, String str2, long j, Runnable runnable, Function1<? super Boolean, Unit> function1) {
        return PushPermissionNoticeHelper.LIZ(activity, str, str2, j, runnable, function1);
    }
}
