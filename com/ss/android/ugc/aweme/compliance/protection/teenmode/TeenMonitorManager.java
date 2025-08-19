package com.ss.android.ugc.aweme.compliance.protection.teenmode;

import O.O;
import X.AbstractC1630210sPo;
import X.C0I4O;
import X.C0V37;
import X.C1315970kEy;
import X.C335401Bt;
import X.C781580UeX;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenMonitorManager;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.DidTeen;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.MinorStatus;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class TeenMonitorManager {
    public static boolean LIZ;
    public static boolean LIZJ;
    public static C1315970kEy LJ;
    public static C0V37 LJI;
    public static int LJII;
    public static int LJIIIIZZ;
    public static boolean LJIIIZ;
    public static long LJIIJ;
    public static boolean LJIIJJI;
    public static volatile boolean LJIIL;
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf("AntiAddictionTipActivity", "TeenagerModeAppealActivity", "TeenagerProtectionToolsActivity", "TeenagerSettingsActivity", "TeenagerSettingsCommonActivity", "SetTimeLockActivity", "TimeUnlockActivity", "TeenTimeLockActivity", "U14ForceGuardianAuthActivity", "U14RestForTimeLockOrNightLimitActivity", "MainActivity", "CrossPlatformActivity", "BulletContainerActivity", "EditProfileActivityV3", "DYLoginActivity", "DeepLinkHandlerActivity", "TransDeepLinkHandlerActivity", "AssistantActivity", "LiveDummyActivity", "FaceLoadingActivity", "ToygerPortActivity", "MvChoosePhotoActivity", "DiskManagerActivity", "AboutActivity", "WXEntryActivity", "AssistActivity", "TTWebAuthorizeActivity", "DouYinEntryActivity", "AwemeAuthorizedActivity", "ImageChooseUploadActivity", "HeaderDetailActivity", "SystemShareActivity", "TtEntryActivity", "DYBindMobileActivity", "BannedDialogActivity", "LogoutDialogActivity", "DouYinWebAuthorizeActivity", "CropActivity", "ProfileCoverPreviewActivity", "PluginDialogBlankActivity");
    public static final List<String> LIZLLL = CollectionsKt__CollectionsKt.mutableListOf("DetailActivity", "DraftBoxActivity");
    public static final ConcurrentHashMap<String, JSONObject> LJFF = new ConcurrentHashMap<>();

    public static boolean LIZ() {
        if (TimeLockRuler.isTeenModeON() && C335401Bt.LIZ().LIZIZ()) {
            return true;
        }
        return false;
    }

    public static JSONObject LJ() throws JSONException {
        boolean z;
        String serverDeviceId = TeaAgent.getServerDeviceId();
        JSONObject jSONObject = new JSONObject();
        if (serverDeviceId != null && serverDeviceId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        jSONObject.put("did_empty", z);
        jSONObject.put("current_teen_mode_status", TimeLockRuler.isTeenModeON());
        jSONObject.put("retry_count", LJII);
        if (LJII >= 5) {
            jSONObject.put("retry_overflow", true);
            return jSONObject;
        }
        jSONObject.put("retry_overflow", false);
        return jSONObject;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0kEy] */
    public static void LJIIJ() {
        Application application;
        try {
            if (LJ == null) {
                LJ = new Application.ActivityLifecycleCallbacks() { // from class: X.0kEy
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityPaused(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityResumed(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Intrinsics.checkNotNullParameter(outState, "outState");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStarted(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStopped(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityDestroyed(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        if (TeenMonitorManager.LJIIJJI && Intrinsics.areEqual(activity.getClass().getSimpleName(), "TeenTimeLockActivity")) {
                            TeenMonitorManager.LJIIJJI = false;
                        }
                    }

                    /* JADX WARN: Type inference failed for: r8v0, types: [T, org.json.JSONObject] */
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityCreated(Activity activity, Bundle bundle) throws JSONException {
                        List<String> listLJ;
                        List<String> listLJFF;
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        boolean z = TeenMonitorManager.LIZ;
                        boolean z2 = false;
                        boolean z3 = true;
                        if (TeenMonitorManager.LIZ() && (listLJFF = C335401Bt.LIZ().LJFF()) != null && !listLJFF.isEmpty()) {
                            try {
                                String simpleName = activity.getClass().getSimpleName();
                                if (!TeenMonitorManager.LIZ) {
                                    TeenMonitorManager.LJI();
                                }
                                if (Intrinsics.areEqual(simpleName, "TeenTimeLockActivity")) {
                                    TeenMonitorManager.LJIIJJI = true;
                                }
                                if (!TeenMonitorManager.LJFF(activity) && !TeenMonitorManager.LJIIJJI) {
                                    ALog.i("TeenMonitorManager", "monitor teen illegal activity created ".concat(simpleName));
                                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                    Intent intent = activity.getIntent();
                                    if (intent != null) {
                                        ?? jSONObject = new JSONObject();
                                        jSONObject.put("action", intent.getAction());
                                        jSONObject.put("categories", intent.getCategories());
                                        jSONObject.put("data", intent.getDataString());
                                        jSONObject.put("scheme", intent.getScheme());
                                        jSONObject.put("component", intent.getComponent());
                                        jSONObject.put("extras", intent.getExtras());
                                        objectRef.element = jSONObject;
                                    }
                                    Intrinsics.checkNotNull(simpleName);
                                    TeenMonitorManager.LJII(simpleName, "activity_created", String.valueOf(objectRef.element));
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.tee1", "moaccr", "java/lang/Exception", ProfileManager.VERSION);
                                ALog.i("TeenMonitorManager", O.C("monitorActivityCreated fail, message: ", e.getMessage()));
                            }
                        }
                        boolean z4 = TeenMonitorManager.LIZ;
                        if (TimeLockRuler.isTeenModeON() && C335401Bt.LIZ().LIZJ()) {
                            try {
                                String simpleName2 = activity.getClass().getSimpleName();
                                if (!TeenMonitorManager.LIZJ && (listLJ = C335401Bt.LIZ().LJ()) != null && !listLJ.isEmpty()) {
                                    List<String> listLJ2 = C335401Bt.LIZ().LJ();
                                    if (listLJ2 != null) {
                                        List<String> list = TeenMonitorManager.LIZLLL;
                                        list.clear();
                                        list.addAll(listLJ2);
                                    }
                                    TeenMonitorManager.LIZJ = true;
                                }
                                if (TimeLockRuler.isTeenModeON() && C335401Bt.LIZ().LIZLLL() && !TeenMonitorManager.LIZIZ.contains(simpleName2)) {
                                    z2 = true;
                                }
                                if (!TeenMonitorManager.LIZLLL.contains(simpleName2)) {
                                    z3 = z2;
                                }
                                if (z3) {
                                    if (!activity.isFinishing()) {
                                        activity.finish();
                                    }
                                    ALog.i("TeenMonitorManager", "monitor teen illegal activity killed ".concat(simpleName2));
                                    Intrinsics.checkNotNull(simpleName2);
                                    TeenMonitorManager.LJII(simpleName2, "activity_killed", null);
                                    return;
                                }
                                if (!TeenMonitorManager.LJFF(activity)) {
                                    Intrinsics.checkNotNull(simpleName2);
                                    TeenMonitorManager.LJII(simpleName2, "activity_exempt", null);
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com6.pro1.tee.tee1", "chandkilac", "java/lang/Exception", ProfileManager.VERSION);
                                ALog.i("TeenMonitorManager", O.C("checkAndKillActivity fail, message: ", e2.getMessage()));
                            }
                        }
                    }
                };
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                    application.registerActivityLifecycleCallbacks(LJ);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.tee1", "moaclif1", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i("TeenMonitorManager", O.C("monitorActivityLifecycle fail, message: ", e.getMessage()));
        }
    }

    public static void LJIILL() {
        if (C781580UeX.LIZ().LJ() && LJII > 0) {
            JSONObject jSONObjectLJ = LJ();
            jSONObjectLJ.put("last_server_status_code", LJIIIIZZ);
            if (TimeLockRuler.isTeenModeON()) {
                if (LJIIIZ) {
                    jSONObjectLJ.put("escape_type", "teen_mode");
                } else {
                    jSONObjectLJ.put("escape_type", "normal_mode");
                }
            } else {
                jSONObjectLJ.put("escape_type", "none");
            }
            ApmAgent.monitorEvent("teen_status_escape", jSONObjectLJ, null, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJI() {
        for (Object obj : C335401Bt.LIZ().LJFF()) {
            List<String> list = LIZIZ;
            if (!list.contains(obj)) {
                list.add(obj);
            }
        }
        for (Object obj2 : C335401Bt.LIZ().LIZ()) {
            List<String> list2 = LIZIZ;
            if (list2.contains(obj2)) {
                list2.remove(obj2);
            }
        }
        LIZ = true;
    }

    public static void LJIIIIZZ() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_login", AccountProxyService.userService().isLogin());
        Lazy lazy = TeenageEERefactorExp.LIZ;
        jSONObject.put("teen_type", ((Number) TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(191), AFLambdaS326S0000000_28.get$arr$(192))).intValue());
        JSONArray jSONArray = new JSONArray();
        Activity[] activityStack = ActivityStack.getActivityStack();
        Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
        for (Activity activity : activityStack) {
            jSONArray.put(activity.getClass().getName());
        }
        jSONObject.put("activity_list", jSONArray);
        ApmAgent.monitorEvent("teen_illegal_main_activity", jSONObject, null, null);
    }

    public static void LIZIZ() throws JSONException {
        try {
            boolean zIsTeenModeON = TimeLockRuler.isTeenModeON();
            for (Map.Entry<String, JSONObject> entry : LJFF.entrySet()) {
                JSONObject value = entry.getValue();
                int i = 1;
                if (value.has("restart_times")) {
                    i = 1 + JSONObjectProtectorUtils.getInt(value, "restart_times");
                }
                if (!value.has("restart_app_from")) {
                    value.put("restart_app_from", "user");
                }
                value.put("restart_times", i);
                value.put("restart_status", zIsTeenModeON);
                ALog.i("TeenMonitorManager", "cacheRestartStatus, teen status: " + zIsTeenModeON + ", restart time: " + i + ",  logId: " + entry.getKey());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.tee1", "cares12sta", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i("TeenMonitorManager", "cacheRestartStatus fail, message: " + e.getMessage());
        }
    }

    public static void LJIIL() {
        Object obj;
        final boolean z;
        if (LJIIL) {
            return;
        }
        LJIIL = true;
        final C0I4O c0i4o = new C0I4O();
        if (c0i4o.LIZ.getBoolean("has_check_did", false)) {
            return;
        }
        if (c0i4o.LIZ.getBoolean("is_new_user", false)) {
            ALog.i("TeenDidCheckHelper", "TeenDidCheckHelper record new user");
            z = true;
        } else {
            JSONObject deviceInfoJson = DeviceidManager.INSTANCE.getDeviceInfoJson();
            JSONObject jSONObject = null;
            if (deviceInfoJson == null) {
                obj = null;
            } else {
                try {
                    obj = deviceInfoJson.get("custom");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.ut.tee7", "chneus", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.i("TeenDidCheckHelper", "get device info fail: " + e.getMessage());
                }
            }
            if (obj instanceof JSONObject) {
                jSONObject = (JSONObject) obj;
            }
            ALog.i("TeenDidCheckHelper", "TeenDidCheckHelper get device info: " + jSONObject);
            if (jSONObject != null) {
                z = JSONObjectProtectorUtils.getBoolean(jSONObject, "is_new_user");
            } else {
                z = false;
            }
            ALog.i("TeenDidCheckHelper", "TeenDidCheckHelper is new user: " + z);
            c0i4o.LIZ.storeBoolean("is_new_user", z);
        }
        if (Build.VERSION.SDK_INT < 30) {
            try {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                int i = applicationContext.getApplicationInfo().targetSdkVersion;
                boolean zIsAllGranted = EzPermission.isAllGranted(applicationContext, "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE");
                ALog.i("TeenDidCheckHelper", "TeenDidCheckHelper hasPermission: " + zIsAllGranted);
                if (zIsAllGranted) {
                    try {
                        Task.callInBackground(new Callable() { // from class: X.0I4M
                            @Override // java.util.concurrent.Callable
                            public final Object call() throws JSONException {
                                JSONArray jSONArray;
                                File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath(), ".awemeteen.dat");
                                String serverDeviceId = TeaAgent.getServerDeviceId();
                                HashMap map = new HashMap();
                                map.put(serverDeviceId, 1);
                                if (z) {
                                    c0i4o.getClass();
                                    jSONArray = new JSONArray();
                                    try {
                                        File file2 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath(), ".awemeteen.dat");
                                        if (file2.exists() && !file2.isDirectory()) {
                                            String text$default = FilesKt__FileReadWriteKt.readText$default(file2, null, 1, null);
                                            ALog.i("TeenDidCheckHelper", "readTeenFile: " + text$default);
                                            byte[] bArrDecode = Base64.decode(text$default, 0);
                                            Intrinsics.checkNotNull(bArrDecode);
                                            String str = new String(bArrDecode, Charsets.UTF_8);
                                            ALog.i("TeenDidCheckHelper", "readTeenFile decrypt: ".concat(str));
                                            jSONArray = new JSONArray(str);
                                        }
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com6.pro1.tee.ut.tee7", "reaffi", "java/lang/Exception", ProfileManager.VERSION);
                                        ALog.i("TeenDidCheckHelper", "read file fail: " + e2.getMessage());
                                    }
                                    int length = jSONArray.length();
                                    boolean z2 = true;
                                    for (int i2 = 0; i2 < length; i2++) {
                                        JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i2);
                                        Intrinsics.checkNotNullExpressionValue(jSONObject2, "this.getJSONObject(i)");
                                        String string = JSONObjectProtectorUtils.getString(jSONObject2, "did");
                                        if (Intrinsics.areEqual(string, serverDeviceId)) {
                                            z2 = false;
                                        }
                                        map.put(string, 1);
                                    }
                                    if (z2) {
                                        C0I4O c0i4o2 = c0i4o;
                                        int size = map.size();
                                        c0i4o2.getClass();
                                        if (jSONArray.length() > 0) {
                                            JSONObject jSONObject3 = new JSONObject();
                                            jSONObject3.put("did_changed", true);
                                            jSONObject3.put("change_times", size);
                                            JSONObject jSONObject4 = new JSONObject();
                                            jSONObject4.put("data", jSONArray);
                                            ApmAgent.monitorEvent("teen_did_change_event", jSONObject3, null, jSONObject4);
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("monitorDidChange category: ");
                                            sb.append(jSONObject3);
                                            sb.append(", extra: ");
                                            sb.append(jSONObject4);
                                            ALog.i("TeenDidCheckHelper", StringBuilderCache.release(sb));
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                                jSONArray = new JSONArray();
                                int length2 = jSONArray.length() - 5;
                                if (length2 >= 0) {
                                    int i3 = 0;
                                    while (true) {
                                        jSONArray.remove(0);
                                        if (i3 == length2) {
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                JSONObject jSONObject5 = new JSONObject();
                                jSONObject5.put("did", serverDeviceId);
                                jSONObject5.put("time", System.currentTimeMillis());
                                jSONArray.put(jSONObject5);
                                String string2 = jSONArray.toString();
                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                byte[] bytes = string2.getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                String strEncodeToString = Base64.encodeToString(bytes, 0);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("save content: ");
                                sb2.append(jSONArray);
                                sb2.append(", encrypt: ");
                                sb2.append(strEncodeToString);
                                ALog.i("TeenDidCheckHelper", StringBuilderCache.release(sb2));
                                Intrinsics.checkNotNull(strEncodeToString);
                                FilesKt__FileReadWriteKt.writeText$default(file, strEncodeToString, null, 2, null);
                                return Unit.INSTANCE;
                            }
                        });
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com6.pro1.tee.ut.tee7", "wrtfi", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.i("TeenDidCheckHelper", "save file fail: " + e2.getMessage());
                    }
                    c0i4o.LIZ.storeBoolean("has_check_did", true);
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com6.pro1.tee.ut.tee7", "hape", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void LJIILJJIL(String str) {
        try {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new TeenMonitorManager$monitorStatusDelay$1(str, null), 2, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.tee1", "mostadel1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("monitor teen status fail, ");
            sb.append(e.getMessage());
            ALog.i("TeenMonitorManager", StringBuilderCache.release(sb));
        }
    }

    public static boolean LJFF(Activity activity) {
        String simpleName = activity.getClass().getSimpleName();
        List<String> list = LIZIZ;
        if (!list.contains(simpleName)) {
            String name = activity.getClass().getName();
            Intrinsics.checkNotNull(name);
            if (!StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "com.ss.android.ugc.aweme.teen", false, 2, (Object) null)) {
                return false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add local teen activity: ");
            sb.append(name);
            ALog.i("TeenMonitorManager", StringBuilderCache.release(sb));
            Intrinsics.checkNotNull(simpleName);
            list.add(simpleName);
        }
        return true;
    }

    public static void LJIIIZ(ComplianceSetting settings) {
        boolean minorMode;
        String imprId;
        Intrinsics.checkNotNullParameter(settings, "settings");
        MinorStatus minorStatus = settings.getMinorStatus();
        boolean zIsTeenage = false;
        if (minorStatus == null || !(minorMode = minorStatus.getMinorMode())) {
            DidTeen didTeen = settings.getDidTeen();
            if (didTeen != null) {
                zIsTeenage = didTeen.isTeenage();
            }
            minorMode = zIsTeenage;
        }
        boolean zIsTeenModeON = TimeLockRuler.isTeenModeON();
        if (minorMode != zIsTeenModeON) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("expected_status", Boolean.valueOf(minorMode));
            eventMapBuilderNewBuilder.appendParam("actual_status", Boolean.valueOf(zIsTeenModeON));
            LogPbBean logPb = settings.getLogPb();
            if (logPb != null) {
                imprId = logPb.getImprId();
            } else {
                imprId = null;
            }
            eventMapBuilderNewBuilder.appendParam("log_id", imprId);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_teen_status_process_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenMonitorManager", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenMonitorManager", "mobTeenStatusProcessError", "(Lcom/ss/android/ugc/aweme/compliance_protection_common_api/common/ComplianceSetting;)V", "0");
        }
    }

    public static void LJIILIIL(int i) {
        try {
            ALog.i("TeenMonitorManager", "monitorDidEmptyEvent, error code: " + i + (char) 65292 + TeaAgent.getServerDeviceId());
            LJIIIZ = TimeLockRuler.isTeenModeON();
            if (C781580UeX.LIZ().LJ() && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                if (LJII < 5) {
                    DeviceidManager.INSTANCE.getDiviceIdChangedOb().subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AbstractC1630210sPo<String>() { // from class: X.0kEz
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable t2) throws JSONException {
                            Intrinsics.checkNotNullParameter(t2, "t");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("TeenMonitorManager monitorDidEmptyEvent onError observe get did error, error=");
                            sb.append(t2.getMessage());
                            C020P.LIZ(StringBuilderCache.release(sb));
                            boolean z = TeenMonitorManager.LIZ;
                            JSONObject jSONObjectLJ = TeenMonitorManager.LJ();
                            jSONObjectLJ.put("error", t2.getMessage());
                            ApmAgent.monitorEvent("teen_status_escape", jSONObjectLJ, null, null);
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(Object obj) {
                            String did = (String) obj;
                            Intrinsics.checkNotNullParameter(did, "did");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("TeenMonitorManager monitorDidEmptyEvent onNext observe did changed did=");
                            sb.append(did);
                            C020P.LIZ(StringBuilderCache.release(sb));
                            if (TeenMonitorManager.LJII < 5 && did.length() > 0) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("eenMonitorManager monitorDidEmptyEvent onNext retry getComplianceSetting after did changed retryLimit=");
                                sb2.append(TeenMonitorManager.LJII);
                                C020P.LIZ(StringBuilderCache.release(sb2));
                                TeenMonitorManager.LJII++;
                                ComplianceManager complianceManager = ComplianceManager.LIZ;
                                ComplianceManager.LIZ(new C858660XfZ(TokenEnum.DID_EMPTY_CHANGED_AND_RETRY).LIZJ(), new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenMonitorManager$monitorDidEmptyEvent$1$onNext$1
                                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                                    public final int triggerType() {
                                        return 0;
                                    }
                                });
                            }
                        }
                    });
                } else {
                    JSONObject jSONObjectLJ = LJ();
                    if (!LJIIIZ) {
                        jSONObjectLJ.put("escape_type", "normal_mode_unknown");
                    } else {
                        jSONObjectLJ.put("escape_type", "teen_mode_unknown");
                    }
                    jSONObjectLJ.put("server_status_code", i);
                    ApmAgent.monitorEvent("teen_status_escape", jSONObjectLJ, null, null);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.tee1", "modidempe", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i("TeenMonitorManager", "monitorDidEmptyEvent fail, message: " + e.getMessage());
            JSONObject jSONObjectLJ2 = LJ();
            jSONObjectLJ2.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.getMessage());
            ApmAgent.monitorEvent("teen_status_escape", jSONObjectLJ2, null, null);
        }
        LJIIIIZZ = i;
    }

    public static void LJII(String str, String str2, String str3) {
        JSONArray jSONArray = new JSONArray();
        Activity[] activityStack = ActivityStack.getActivityStack();
        Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
        for (Activity activity : activityStack) {
            jSONArray.put(activity.getClass().getName());
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", str2);
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, str3);
        eventMapBuilderNewBuilder.appendParam("activity_list", jSONArray.toString());
        eventMapBuilderNewBuilder.appendParam("activity", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_illegal_activity", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenMonitorManager", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenMonitorManager", "mobIllegalActivity", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(Object obj, String str, boolean z, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str == null || !C781580UeX.LIZ().LIZIZ()) {
            return;
        }
        try {
            ConcurrentHashMap<String, JSONObject> concurrentHashMap = LJFF;
            JSONObject jSONObject = concurrentHashMap.get(str);
            if (jSONObject == null) {
                boolean zIsTeenModeON = TimeLockRuler.isTeenModeON();
                boolean zIsLogin = AccountProxyService.userService().isLogin();
                ALog.i("TeenMonitorManager", "create categoryJson, current teen mode: " + zIsTeenModeON + ", is login:" + zIsLogin + ", logId: " + str);
                jSONObject = new JSONObject();
                jSONObject.put("current_teen_mode_on", zIsTeenModeON);
                jSONObject.put("is_login", zIsLogin);
                concurrentHashMap.put(str, jSONObject);
                if (LJI == null) {
                    C0V37 c0v37 = new C0V37();
                    Lazy lazy = TeenageEERefactorExp.LIZ;
                    TeenageEERefactorExp.LIZ(new ALambdaS859S0100000_28(c0v37, 176), new ALambdaS859S0100000_28(c0v37, 177));
                    LJI = c0v37;
                }
                LJIILJJIL(str);
            }
            if (!z || jSONObject.has(key)) {
                jSONObject.put(key, obj);
            }
            ALog.i("TeenMonitorManager", "cacheTeenProcessStatus, key: " + key + " value: " + obj + ", logId: " + str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.tee1", "cateeprsta", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i("TeenMonitorManager", "cacheTeenProcessStatus fail, message: " + e.getMessage());
        }
    }

    public static void LJIIJJI(String path, int i, Map map, Map map2) {
        Intrinsics.checkNotNullParameter(path, "path");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        jSONObject.put("code", i);
        if (map != null) {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(jSONObject.put((String) entry.getKey(), entry.getValue()));
            }
        }
        if (map2 != null) {
            ArrayList arrayList2 = new ArrayList(map2.size());
            JSONObject jSONObject2 = null;
            for (Map.Entry entry2 : map2.entrySet()) {
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                arrayList2.add(jSONObject2.put((String) entry2.getKey(), entry2.getValue()));
            }
        }
        ApmAgent.monitorEvent("teen_api_result", jSONObject, null, null);
    }

    public static void LIZLLL(int i, int i2, int i3, String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        eventMapBuilderNewBuilder.appendParam("error_msg", str);
        eventMapBuilderNewBuilder.appendParam("status", i2);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("minor_mode", i3);
        eventMapBuilderNewBuilder.appendParam("access", NetworkStateManager.getInstance().getNetworkType().toString());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_teen_mode_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenMonitorManager", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenMonitorManager", "eventChangeTeenMode", "(ILjava/lang/String;ILjava/lang/String;I)V", "0");
    }
}
