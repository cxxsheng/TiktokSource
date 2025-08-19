package com.bytedance.android.ug.expore;

import X.C439140H3t;
import X.C463120Hz9;
import X.C463140HzB;
import X.C463200HzH;
import X.C463210HzI;
import X.C463220HzJ;
import X.InterfaceC455950Hna;
import X.InterfaceC457220Hpd;
import X.InterfaceC463320HzT;
import android.content.Context;
import bolts.Task;
import com.bytedance.android.ug.Log;
import com.bytedance.android.ug.expore.UserEngagementManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.log.PushLog;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class UserEngagementManager {
    public static final /* synthetic */ int LIZ = 0;

    static {
        if (ToolUtils.LJJIIZ(ApplicationHolder.getApplication())) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.exp1.UserEngagementOptimSettings", "isena", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (SettingsManager.getInstance().getBooleanValue("user_engagement_optim", true)) {
                Task.callInBackground(new Callable() { // from class: X.0HzP
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        UserEngagementManager.LIZ();
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
        }
        LIZ();
    }

    public static void LIZ() {
        C463200HzH c463200HzH = C463200HzH.LIZ;
        if (!C463200HzH.LJ.get()) {
            C463120Hz9 c463120Hz9 = new C463120Hz9();
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            c463120Hz9.LIZ = appContextManager.getAppId();
            c463120Hz9.LJFF = appContextManager.getAppName();
            c463120Hz9.LJ(appContextManager.getChannel());
            c463120Hz9.LJFF((int) appContextManager.getUpdateVersionCode());
            c463120Hz9.LJI((int) appContextManager.getVersionCode());
            c463120Hz9.LJII(appContextManager.getVersionName());
            C463220HzJ c463220HzJ = new C463220HzJ(appContextManager.getApplicationContext(), c463120Hz9, new InterfaceC463320HzT() { // from class: X.0HzL
                @Override // X.InterfaceC463320HzT
                public final void LIZ(String eventName, JSONObject params) throws JSONException {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Intrinsics.checkNotNullParameter(params, "params");
                    C463150HzC.LIZIZ("UserEngagementEventAbility", "report event:" + eventName + " params:" + params);
                    AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                    if (ToolUtils.LJJIIZ(appContextManager2.getApplicationContext())) {
                        PushLog.onEventV3(appContextManager2.getApplicationContext(), eventName, params);
                    } else {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, params, "com.bytedance.android.ug.expore.UserEngagementManager", "com.bytedance.android.ug.expore.UserEngagementManager$buildConfiguration$1", "eventV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                    }
                }
            }, new InterfaceC455950Hna() { // from class: X.0HzN
                @Override // X.InterfaceC455950Hna
                public final Map<String, String> LIZ() {
                    return C0VZG.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                }
            }, new InterfaceC457220Hpd() { // from class: X.0HzR
                @Override // X.InterfaceC457220Hpd
                public final boolean isUserAgreePrivacyPolicy() {
                    return PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
                }
            });
            Context context = c463220HzJ.LIZ;
            C463120Hz9 c463120Hz92 = c463220HzJ.LIZIZ;
            boolean z = c463220HzJ.LJ;
            String str = c463220HzJ.LIZJ;
            InterfaceC463320HzT interfaceC463320HzT = c463220HzJ.LJFF;
            c463200HzH.LIZLLL(new C463210HzI(context, c463220HzJ.LJI, interfaceC463320HzT, c463220HzJ.LJIIIIZZ, c463220HzJ.LJII, c463120Hz92, str, false, z));
        }
    }

    public static void LIZIZ() {
        try {
            if (!RomUtils.isHuaweiRom()) {
                C439140H3t.LIZ(AFLambdaS306S0000000_10.get$arr$(25));
                return;
            }
            boolean zIsTeenModeOn = TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn();
            boolean zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
            boolean zIsUserAgreePrivacyPolicy = PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isTeenMode:");
            sb.append(zIsTeenModeOn);
            sb.append("\t isGuestMode:");
            sb.append(zIsGuestMode);
            sb.append(" \t isAgreePrivacy:");
            sb.append(zIsUserAgreePrivacyPolicy);
            Log.d("UserEngagementManager", StringBuilderCache.release(sb));
            if (!zIsGuestMode && !zIsTeenModeOn && zIsUserAgreePrivacyPolicy) {
                DeviceidManager deviceidManager = DeviceidManager.INSTANCE;
                String strTryGetDeviceId = deviceidManager.tryGetDeviceId();
                String str = "";
                if (strTryGetDeviceId == null) {
                    strTryGetDeviceId = "";
                }
                String strTryGetClientId = deviceidManager.tryGetClientId();
                if (strTryGetClientId == null) {
                    strTryGetClientId = "";
                }
                String strTryGetInstallId = deviceidManager.tryGetInstallId();
                if (strTryGetInstallId != null) {
                    str = strTryGetInstallId;
                }
                C463140HzB c463140HzB = new C463140HzB(strTryGetDeviceId, strTryGetClientId, str);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("deviceInfo：");
                sb2.append(c463140HzB);
                Log.d("UserEngagementManager", StringBuilderCache.release(sb2));
                C463200HzH.LIZ.LIZIZ().startSuggestion(c463140HzB, false);
                return;
            }
            MainServiceImpl.createIMainServicebyMonsterPlugin(false).addUserAgreePrivacyListener(AFLambdaS306S0000000_10.get$arr$(26));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.use22", "rea1stsug2", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("deviceInfo：");
            sb3.append(e.getStackTrace());
            Log.e("UserEngagementManager", StringBuilderCache.release(sb3));
        }
    }
}
