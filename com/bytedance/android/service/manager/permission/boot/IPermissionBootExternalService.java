package com.bytedance.android.service.manager.permission.boot;

import X.C452220HhZ;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.common.push.interfaze.RequestResultCallback;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public interface IPermissionBootExternalService {
    GoogleCustomSysAlertDialogStatus allowGoogleCustomSysAlertDialog(Context context);

    String allowHwCustomSysAlertDialog(Context context);

    void dismissCustomDialog();

    C452220HhZ getCustomSysDialogConfig(Context context);

    void initOnApplication();

    void onHwCustomSysDialogAbilityEvent(String str);

    void onNotificationPermissionDialogClickResult(String str, String str2, int i, int i2, boolean z, String str3, int i3, JSONObject jSONObject);

    void onNotificationPermissionDialogRequestResultEvent(String str, String str2, int i, int i2, boolean z, String str3);

    boolean openSysPushSettingsPage(String str, Activity activity, ISysPermissionPageCallback iSysPermissionPageCallback);

    boolean openSysPushSettingsPage(String str, Activity activity, LottieAnimatorModel lottieAnimatorModel, ISysPermissionPageCallback iSysPermissionPageCallback);

    void reportDefaultNotificationStatus();

    void requestNotificationPermissionByGoogleAlert(String str, View view, boolean z, boolean z2, boolean z3, RequestResultCallback requestResultCallback);

    boolean sdkNeedRequestSettings();

    boolean shouldOpenSysPushSettingsByPushSdk(Context context);

    boolean showCustomSysDialog(Activity activity, View view, boolean z, IOriginSysDialog iOriginSysDialog);

    PushPermissionBootShowResult tryShowPushPermissionBoot(PermissionBootRequestParam permissionBootRequestParam);
}
