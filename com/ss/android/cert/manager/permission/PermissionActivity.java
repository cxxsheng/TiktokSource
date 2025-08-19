package com.ss.android.cert.manager.permission;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.cert.manager.BytedCertSdkInitParam;
import com.ss.android.cert.manager.BytedCertSdkManager;
import com.ss.android.cert.manager.permission.PermissionHelper;
import com.ss.android.cert.manager.permission.widget.PermissionItemView;
import com.ss.android.cert.manager.utils.event.EventLogUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public class PermissionActivity extends Activity implements PermissionHelper.OnRequestPermissionsResultCallback {
    public static final Map<String, PermissionHelper.PermissionRequestCallback> callbackMap = new HashMap();
    public static final Map<String, PermissionHelper.OnPermissionEventListener> eventListeners = new HashMap();
    public PermissionHelper.PermissionRequestCallback callback;
    public PermissionHelper.OnPermissionEventListener eventListener;
    public boolean isAlwaysReject;
    public HashMap<String, String> localeStrings;
    public SharedPreferences permissionSp;
    public HashMap<String, PermissionEntity> requestPermissions;
    public boolean showCancel;
    public final HashMap<String, PermissionEntity> grantedPermissions = new HashMap<>();
    public final HashMap<String, PermissionEntity> handlingRequestPermissions = new HashMap<>();
    public final HashMap<String, PermissionEntity> groupPermissionMap = new HashMap<>();

    public boolean com_ss_android_cert_manager_permission_PermissionActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_ss_android_cert_manager_permission_PermissionActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_ss_android_cert_manager_permission_PermissionActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_ss_android_cert_manager_permission_PermissionActivity__onStop$___twin___() {
        super.onStop();
    }

    public void com_ss_android_cert_manager_permission_PermissionActivity_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        com_ss_android_cert_manager_permission_PermissionActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(this, i, i2, intent);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        com_ss_android_cert_manager_permission_PermissionActivity_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_ss_android_cert_manager_permission_PermissionActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity, com.ss.android.cert.manager.permission.PermissionHelper.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) throws JSONException {
        com_ss_android_cert_manager_permission_PermissionActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForActivity(this, i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_ss_android_cert_manager_permission_PermissionActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_ss_android_cert_manager_permission_PermissionActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // android.app.Activity
    public void onStop() {
        com_ss_android_cert_manager_permission_PermissionActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    private LinearLayout.LayoutParams getRowLinearLayoutParam() {
        return new LinearLayout.LayoutParams(-1, -2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRequestPermissionsResult$0() {
        PermissionHelper.openSettings(this, 124);
    }

    private boolean isFinished() {
        if (!isDestroyed() && !isFinishing()) {
            return false;
        }
        return true;
    }

    private void initUI() {
        String string;
        String str;
        BytedCertSdkInitParam.PermissionParam permissionParam = BytedCertSdkManager.getInstance().getPermissionParam();
        if (permissionParam == null || !permissionParam.isShowMask() || this.groupPermissionMap.isEmpty()) {
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0137);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.container);
        Map<String, String> defaultUsageMap = permissionParam.getDefaultUsageMap();
        for (PermissionEntity permissionEntity : this.groupPermissionMap.values()) {
            HashMap<String, String> map = this.localeStrings;
            if (map != null && map.containsKey("byted_permission_desc_title")) {
                string = String.format(this.localeStrings.get("byted_permission_desc_title"), permissionEntity.description);
                HashMap<String, String> map2 = this.localeStrings;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("byted_permission_usage_");
                sb.append(permissionEntity.group);
                str = map2.get(StringBuilderCache.release(sb));
            } else if (defaultUsageMap != null) {
                string = getString(R.string.__res_0x7f110f1a, permissionEntity.description);
                str = defaultUsageMap.get(permissionEntity.group);
            } else {
                return;
            }
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(str)) {
                PermissionItemView permissionItemView = new PermissionItemView(this);
                permissionItemView.setContent(string, str);
                viewGroup.addView(permissionItemView, getRowLinearLayoutParam());
            }
        }
    }

    private void callback(final String str) {
        final boolean zIsFulfill = PermissionHelper.isFulfill(this.requestPermissions, this.grantedPermissions);
        TimonTransmit.android_app_Activity_runOnUiThread(this, new Runnable() { // from class: X.0wNQ
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$callback$3(zIsFulfill, str);
            }
        });
    }

    public static void com_ss_android_cert_manager_permission_PermissionActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(PermissionActivity permissionActivity) {
        com_ss_android_cert_manager_permission_PermissionActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(permissionActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(permissionActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.cer.man.per.per26", "com_ss_android_cert_manager_permission_PermissionActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_ss_android_cert_manager_permission_PermissionActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(PermissionActivity permissionActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(permissionActivity);
        permissionActivity.com_ss_android_cert_manager_permission_PermissionActivity__onResume$___twin___();
    }

    public static void com_ss_android_cert_manager_permission_PermissionActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(PermissionActivity permissionActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(permissionActivity);
        permissionActivity.com_ss_android_cert_manager_permission_PermissionActivity__onStart$___twin___();
    }

    public static void com_ss_android_cert_manager_permission_PermissionActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(PermissionActivity permissionActivity) {
        permissionActivity.com_ss_android_cert_manager_permission_PermissionActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(permissionActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.cer.man.per.per26", "com_ss_android_cert_manager_permission_PermissionActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    private void checkPermissions(String str) {
        HashMap<String, PermissionEntity> map = this.requestPermissions;
        if (map != null && !map.isEmpty()) {
            this.handlingRequestPermissions.clear();
            for (PermissionEntity permissionEntity : this.requestPermissions.values()) {
                if (!this.grantedPermissions.containsKey(permissionEntity.permission)) {
                    if (PermissionHelper.checkSelfPermission(this, permissionEntity.permission)) {
                        this.grantedPermissions.put(permissionEntity.permission, permissionEntity);
                    } else {
                        if (!PermissionHelper.shouldShowRequestPermissionRationale(this, permissionEntity.permission)) {
                            this.isAlwaysReject = true;
                        }
                        this.handlingRequestPermissions.put(permissionEntity.permission, permissionEntity);
                    }
                }
            }
            if (this.handlingRequestPermissions.isEmpty()) {
                callback(str);
                return;
            } else {
                PermissionHelper.requestPermissions(this, (String[]) this.handlingRequestPermissions.keySet().toArray(new String[0]), 123);
                return;
            }
        }
        callback(str);
    }

    private String makeDescriptionString(Collection<PermissionEntity> collection) {
        if (collection != null && !collection.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            HashSet hashSet = new HashSet();
            Iterator<PermissionEntity> it = collection.iterator();
            int i = 0;
            while (it.hasNext()) {
                String str = it.next().description;
                if (!TextUtils.isEmpty(str) && !hashSet.contains(str)) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(str);
                    hashSet.add(str);
                    i++;
                }
            }
            return sb.toString();
        }
        return "";
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        INVOKESPECIAL_com_ss_android_cert_manager_permission_PermissionActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        this.permissionSp = KevaSpAopHook.getSharedPreferences(this, "permissions", 0);
        Intent intent = getIntent();
        if (bundle == null && intent != null) {
            this.localeStrings = (HashMap) intent.getSerializableExtra("locale_strings");
            HashMap<String, PermissionEntity> map = (HashMap) intent.getSerializableExtra("request_permissions");
            this.requestPermissions = map;
            if (map == null) {
                this.requestPermissions = new HashMap<>();
            }
            for (PermissionEntity permissionEntity : this.requestPermissions.values()) {
                if (!PermissionHelper.checkSelfPermission(this, permissionEntity.permission)) {
                    this.groupPermissionMap.put(permissionEntity.group, permissionEntity);
                }
            }
            this.showCancel = intent.getBooleanExtra("show_cancel", true);
            String stringExtra = intent.getStringExtra("tag");
            this.callback = callbackMap.remove(stringExtra);
            this.eventListener = eventListeners.remove(stringExtra);
            initUI();
            checkPermissions("none");
            return;
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$callback$3(boolean z, String str) {
        PermissionHelper.PermissionRequestCallback permissionRequestCallback = this.callback;
        if (permissionRequestCallback != null) {
            permissionRequestCallback.onRequest(false, z, this.grantedPermissions, str);
        }
        finish();
    }

    private void onEvent(String str, JSONObject jSONObject) {
        PermissionHelper.OnPermissionEventListener onPermissionEventListener = this.eventListener;
        if (onPermissionEventListener == null) {
            EventLogUtils.onEvent(str, jSONObject);
        } else {
            onPermissionEventListener.onPermissionEvent(str, jSONObject);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_cert_manager_permission_PermissionActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
        super.onCreate(bundle);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, activity.getResources().getConfiguration());
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.cer.man.per.per26", "INVOKESPECIAL_com_ss_android_cert_manager_permission_PermissionActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    private void showPermissionDialog(final String str, final Runnable runnable) throws JSONException {
        final String string;
        final String string2;
        if (isFinished()) {
            return;
        }
        AlertDialog.Builder cancelable = new AlertDialog.Builder(this).setMessage(str).setCancelable(false);
        StringBuilder sb = new StringBuilder();
        if (this.showCancel) {
            HashMap<String, String> map = this.localeStrings;
            if (map == null) {
                string2 = getString(R.string.__res_0x7f110f18);
            } else {
                string2 = map.get("byted_permission_cancel");
            }
            cancelable.setNegativeButton(string2, new DialogInterface.OnClickListener() { // from class: X.0wNO
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
                    this.a.lambda$showPermissionDialog$1(str, string2, dialogInterface, i);
                }
            });
            sb.append(string2);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        HashMap<String, String> map2 = this.localeStrings;
        if (map2 == null) {
            string = getString(R.string.__res_0x7f110f1b);
        } else {
            string = map2.get("byted_permission_goto_settings");
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(cancelable.setPositiveButton(string, new DialogInterface.OnClickListener() { // from class: X.0wNN
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
                this.a.lambda$showPermissionDialog$2(runnable, str, string, dialogInterface, i);
            }
        }));
        sb.append(string);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("prompt", str);
            jSONObject.put("button_list", sb.toString());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.cer.man.per.per26", "showPermissionDialog", "java/lang/Exception", ProfileManager.VERSION);
        }
        onEvent("auth_notify_dialog", jSONObject);
    }

    public void com_ss_android_cert_manager_permission_PermissionActivity__onActivityResult$___twin___(int i, int i2, Intent intent) {
        if (i == 124) {
            checkPermissions("settings");
        }
    }

    public static boolean com_ss_android_cert_manager_permission_PermissionActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(PermissionActivity permissionActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), permissionActivity.getClass().getName(), null);
        }
        return permissionActivity.com_ss_android_cert_manager_permission_PermissionActivity__onKeyDown$___twin___(i, keyEvent);
    }

    public void com_ss_android_cert_manager_permission_PermissionActivity__onRequestPermissionsResult$___twin___(int i, String[] strArr, int[] iArr) throws JSONException {
        String string;
        if (i == 123) {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            boolean z = false;
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    if (PermissionHelper.checkSelfPermission(this, str)) {
                        PermissionEntity permissionEntity = this.handlingRequestPermissions.get(str);
                        if (permissionEntity != null) {
                            this.grantedPermissions.put(permissionEntity.permission, permissionEntity);
                        }
                    } else {
                        PermissionEntity permissionEntity2 = this.handlingRequestPermissions.get(str);
                        if (PermissionHelper.shouldShowRequestPermissionRationale(this, str)) {
                            if (permissionEntity2 != null && permissionEntity2.necessary) {
                                map.put(permissionEntity2.permission, permissionEntity2);
                            }
                        } else if (permissionEntity2 != null && permissionEntity2.necessary) {
                            map2.put(permissionEntity2.permission, permissionEntity2);
                        }
                    }
                }
            }
            if (map2.size() > 0 && (this.permissionSp.getBoolean("is_rejected", false) || this.isAlwaysReject)) {
                HashMap<String, String> map3 = this.localeStrings;
                if (map3 != null && map3.containsKey("byted_permission_deny")) {
                    string = String.format(this.localeStrings.get("byted_permission_deny"), makeDescriptionString(map2.values()));
                } else {
                    string = getString(R.string.__res_0x7f110f19, makeDescriptionString(map2.values()));
                }
                showPermissionDialog(string, new Runnable() { // from class: X.0wNP
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onRequestPermissionsResult$0();
                    }
                });
            } else {
                callback("system_popup");
            }
            SharedPreferences.Editor editorEdit = this.permissionSp.edit();
            if (map2.size() > 0) {
                z = true;
            }
            editorEdit.putBoolean("is_rejected", z).apply();
        }
    }

    public static void com_ss_android_cert_manager_permission_PermissionActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForActivity(PermissionActivity permissionActivity, int i, String[] strArr, int[] iArr) throws JSONException {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        permissionActivity.com_ss_android_cert_manager_permission_PermissionActivity__onRequestPermissionsResult$___twin___(i, strArr, iArr);
    }

    public static void com_ss_android_cert_manager_permission_PermissionActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(PermissionActivity permissionActivity, int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(permissionActivity.getClass().getSimpleName());
        }
        permissionActivity.com_ss_android_cert_manager_permission_PermissionActivity__onActivityResult$___twin___(i, i2, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPermissionDialog$1(String str, String str2, DialogInterface dialogInterface, int i) throws JSONException {
        callback("settings");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("prompt", str);
            jSONObject.put("button_name", str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.cer.man.per.per26", "lambda$showPermissionDialog$1", "java/lang/Exception", ProfileManager.VERSION);
        }
        onEvent("auth_notify_dialog_click", jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPermissionDialog$2(Runnable runnable, String str, String str2, DialogInterface dialogInterface, int i) throws JSONException {
        runnable.run();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("prompt", str);
            jSONObject.put("button_name", str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.cer.man.per.per26", "lambda$showPermissionDialog$2", "java/lang/Exception", ProfileManager.VERSION);
        }
        onEvent("auth_notify_dialog_click", jSONObject);
    }

    public static void launch(Context context, HashMap<String, PermissionEntity> map, boolean z, HashMap<String, String> map2, PermissionHelper.PermissionRequestCallback permissionRequestCallback, PermissionHelper.OnPermissionEventListener onPermissionEventListener) {
        Map<String, PermissionHelper.PermissionRequestCallback> map3;
        Intent intent = new Intent(context, (Class<?>) PermissionActivity.class);
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        intent.putExtra("request_permissions", map);
        intent.putExtra("show_cancel", z);
        intent.putExtra("locale_strings", map2);
        String string = UUID.randomUUID().toString();
        while (true) {
            map3 = callbackMap;
            if (!map3.containsKey(string)) {
                break;
            } else {
                string = UUID.randomUUID().toString();
            }
        }
        map3.put(string, permissionRequestCallback);
        if (onPermissionEventListener != null) {
            eventListeners.put(string, onPermissionEventListener);
        }
        intent.putExtra("tag", string);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.cer.man.per.per26", "lau", "java/lang/Throwable", ProfileManager.VERSION);
            callbackMap.remove(string);
            eventListeners.remove(string);
        }
    }
}
