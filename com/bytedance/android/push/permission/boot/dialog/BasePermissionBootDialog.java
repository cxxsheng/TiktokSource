package com.bytedance.android.push.permission.boot.dialog;

import O.O;
import X.C0HAY;
import X.C0HBG;
import X.C0HCQ;
import X.C0HCS;
import X.C0HW1;
import X.C0HZA;
import X.C2033907rC;
import X.C439860H6n;
import X.C440770HAa;
import X.C450990Hfa;
import X.C451060Hfh;
import X.C451110Hfm;
import X.InterfaceC451210Hfw;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.bytedance.android.push.permission.boot.model.DialogClickType;
import com.bytedance.android.push.permission.boot.model.DialogType;
import com.bytedance.android.push.permission.boot.model.SdkSupportType;
import com.bytedance.android.push.permission.boot.service.impl.PermissionBootEventServiceImpl;
import com.bytedance.android.push.permission.boot.service.impl.PermissionBootServiceImpl;
import com.bytedance.android.push.permission.boot.service.impl.PermissionBootStorageServiceImpl;
import com.bytedance.android.service.manager.permission.boot.IPermissionBootDialog;
import com.bytedance.android.service.manager.permission.boot.PermissionBootRequestParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.IPushCommonSupport;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.support.service.IPushConfigurationService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Observable;
import java.util.Observer;
import kotlin.Lazy;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS894S0100000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class BasePermissionBootDialog implements IPermissionBootDialog.ClickListener, InterfaceC451210Hfw, Observer {
    public final String TAG = "BasePermissionBootDialog";
    public C451060Hfh eventCommonParam;
    public boolean hasCallbackEd;
    public boolean isInSettingsPage;
    public final PermissionBootRequestParam requestParams;

    public abstract DialogType getDialogType();

    public abstract SdkSupportType getSdkSupportType();

    public abstract boolean isSupport();

    public DialogClickType getDialogClickType() {
        return DialogClickType.OUT_APP;
    }

    public final C451060Hfh getEventCommonParam() {
        return this.eventCommonParam;
    }

    public final PermissionBootRequestParam getRequestParams() {
        return this.requestParams;
    }

    @Override // X.InterfaceC451210Hfw
    public void onDialogDismiss() {
        C0HZA.LIZIZ(this.TAG, "onDialogDismiss");
    }

    public final void release() {
        C0HZA.LIZIZ(this.TAG, "[release]");
        PermissionBootServiceImpl.INSTANCE.release();
    }

    private final JSONObject buildContextFeature() throws JSONException {
        PermissionBootStorageServiceImpl.LJ.getClass();
        String strLIZIZ = C0HW1.LIZIZ(PermissionBootStorageServiceImpl.LIZJ());
        if (strLIZIZ == null) {
            Intrinsics.throwNpe();
        }
        JSONObject jSONObject = new JSONObject(strLIZIZ);
        C451060Hfh c451060Hfh = this.eventCommonParam;
        if (c451060Hfh == null) {
            Intrinsics.throwNpe();
        }
        jSONObject.put("session_subsist_second", c451060Hfh.LJ);
        return jSONObject;
    }

    @Override // com.bytedance.android.service.manager.permission.boot.IPermissionBootDialog.ClickListener
    public void onReject() {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onReject]hasCallbackEd:");
        sb.append(this.hasCallbackEd);
        C0HZA.LIZIZ(str, StringBuilderCache.release(sb));
        if (!this.hasCallbackEd) {
            this.hasCallbackEd = true;
            PermissionBootEventServiceImpl permissionBootEventServiceImpl = PermissionBootEventServiceImpl.LIZ;
            C451060Hfh c451060Hfh = this.eventCommonParam;
            if (c451060Hfh == null) {
                Intrinsics.throwNpe();
            }
            permissionBootEventServiceImpl.onAuthClickEvent(c451060Hfh, getDialogType(), DialogClickType.CANCEL);
            PermissionBootRequestParam permissionBootRequestParam = this.requestParams;
            if (permissionBootRequestParam == null) {
                Intrinsics.throwNpe();
            }
            String scenes = permissionBootRequestParam.getScenes();
            Intrinsics.checkExpressionValueIsNotNull(scenes, "requestParams!!.scenes");
            PermissionBootEventServiceImpl.LIZLLL(scenes, "host", 0, 0, false, "user click reject", ToolUtils.LIZLLL(C0HAY.LIZ), null);
            release();
        }
    }

    private final void openNotificationBySysSettings() {
        C0HZA.LIZIZ(this.TAG, "[fromBackgroundToForeground]openNotificationBySysSettings");
        C0HBG.LIZ().addObserver(this);
        this.isInSettingsPage = false;
        PermissionBootRequestParam permissionBootRequestParam = this.requestParams;
        if (permissionBootRequestParam == null) {
            Intrinsics.throwNpe();
        }
        Activity curActivity = permissionBootRequestParam.getCurActivity();
        if (curActivity != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                try {
                    Intent intent = new Intent();
                    intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                    intent.putExtra("android.provider.extra.APP_PACKAGE", curActivity.getPackageName());
                    if (C439860H6n.LIZ(curActivity, intent)) {
                        C439860H6n.LIZIZ(curActivity, intent);
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.pus.per.boo2.ut.NotificationsUtils", "tryOpenNotificationSettingForResult", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            try {
                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse(O.C("package:", curActivity.getPackageName())));
                intent2.addFlags(268435456);
                if (C439860H6n.LIZ(curActivity, intent2)) {
                    C439860H6n.LIZIZ(curActivity, intent2);
                    return;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.pus.per.boo2.ut.NotificationsUtils", "tryOpenAppInfoForResult", "java/lang/Exception", ProfileManager.VERSION);
            }
            try {
                Intent intent3 = new Intent("android.settings.APPLICATION_SETTINGS");
                intent3.addFlags(268435456);
                if (C439860H6n.LIZ(curActivity, intent3)) {
                    C439860H6n.LIZIZ(curActivity, intent3);
                    return;
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.pus.per.boo2.ut.NotificationsUtils", "tryOpenSettingForResult", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C0HZA.LJ(this.TAG, "[openNotificationBySysSettings]failed open system permission settings page");
    }

    @Override // X.InterfaceC451210Hfw
    public void onDialogShow() throws JSONException {
        int iIntValue;
        int iIntValue2;
        C0HZA.LIZIZ(this.TAG, "onDialogShow");
        PermissionBootEventServiceImpl permissionBootEventServiceImpl = PermissionBootEventServiceImpl.LIZ;
        PermissionBootRequestParam permissionBootRequestParam = this.requestParams;
        if (permissionBootRequestParam == null) {
            Intrinsics.throwNpe();
        }
        DialogType dialogType = getDialogType();
        C451060Hfh c451060Hfh = this.eventCommonParam;
        if (c451060Hfh == null) {
            Intrinsics.throwNpe();
        }
        permissionBootEventServiceImpl.onAuthShowEvent(permissionBootRequestParam, dialogType, c451060Hfh, getSdkSupportType(), buildContextFeature());
        PermissionBootStorageServiceImpl permissionBootStorageServiceImpl = PermissionBootStorageServiceImpl.LJ;
        String scenes = this.requestParams.getScenes();
        Intrinsics.checkExpressionValueIsNotNull(scenes, "requestParams.scenes");
        this.requestParams.getSceneCategory();
        DialogType dialogType2 = getDialogType();
        permissionBootStorageServiceImpl.getClass();
        C2033907rC c2033907rCLIZJ = PermissionBootStorageServiceImpl.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onDialogShow]old permissionBootHistory is ");
        sb.append(c2033907rCLIZJ);
        C0HZA.LIZIZ("PermissionBootStorageServiceImpl", StringBuilderCache.release(sb));
        IPushCommonSupport pushCommonSupport = PushCommonSupport.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(pushCommonSupport, "PushCommonSupport.getInstance()");
        IPushConfigurationService pushConfigurationService = pushCommonSupport.getPushConfigurationService();
        Intrinsics.checkExpressionValueIsNotNull(pushConfigurationService, "PushCommonSupport.getIns….pushConfigurationService");
        int i = pushConfigurationService.getPushCommonConfiguration().mAid;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        c2033907rCLIZJ.LIZIZ().put(scenes, Long.valueOf(jCurrentTimeMillis));
        c2033907rCLIZJ.LIZIZ().put(String.valueOf(i), Long.valueOf(jCurrentTimeMillis));
        c2033907rCLIZJ.LIZIZ().put(dialogType2.getTypeName(), Long.valueOf(jCurrentTimeMillis));
        Integer num = c2033907rCLIZJ.LIZ().get(scenes);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Integer num2 = c2033907rCLIZJ.LIZ().get(String.valueOf(i));
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        c2033907rCLIZJ.LIZ().put(scenes, Integer.valueOf(iIntValue + 1));
        c2033907rCLIZJ.LIZ().put(String.valueOf(i), Integer.valueOf(iIntValue2 + 1));
        String strLIZIZ = C0HW1.LIZIZ(c2033907rCLIZJ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[onDialogShow]update storage data to ");
        sb2.append(strLIZIZ);
        C0HZA.LIZIZ("PermissionBootStorageServiceImpl", StringBuilderCache.release(sb2));
        if (strLIZIZ == null) {
            Intrinsics.throwNpe();
        }
        Lazy lazy = PermissionBootStorageServiceImpl.LIZIZ;
        KProperty[] kPropertyArr = PermissionBootStorageServiceImpl.LIZ;
        C0HCQ c0hcqEdit = ((C0HCS) lazy.getValue()).edit();
        c0hcqEdit.putString("permission_boot_push_strategy_history", strLIZIZ);
        c0hcqEdit.apply();
    }

    public final void setEventCommonParam(C451060Hfh c451060Hfh) {
        this.eventCommonParam = c451060Hfh;
    }

    public boolean showDialog(C451060Hfh c451060Hfh) {
        this.eventCommonParam = c451060Hfh;
        return false;
    }

    public BasePermissionBootDialog(PermissionBootRequestParam permissionBootRequestParam) {
        this.requestParams = permissionBootRequestParam;
    }

    @Override // X.InterfaceC451210Hfw
    public void onDialogShowFailed(String str) {
        C0HZA.LIZIZ(this.TAG, "onDialogShowTimeout");
        release();
    }

    @Override // com.bytedance.android.service.manager.permission.boot.IPermissionBootDialog.ClickListener
    public void onAgree(boolean z) {
        if (!this.hasCallbackEd) {
            this.hasCallbackEd = true;
            PermissionBootEventServiceImpl permissionBootEventServiceImpl = PermissionBootEventServiceImpl.LIZ;
            C451060Hfh c451060Hfh = this.eventCommonParam;
            if (c451060Hfh == null) {
                Intrinsics.throwNpe();
            }
            permissionBootEventServiceImpl.onAuthClickEvent(c451060Hfh, getDialogType(), getDialogClickType());
            PermissionBootRequestParam permissionBootRequestParam = this.requestParams;
            if (permissionBootRequestParam == null) {
                Intrinsics.throwNpe();
            }
            String scenes = permissionBootRequestParam.getScenes();
            Intrinsics.checkExpressionValueIsNotNull(scenes, "requestParams!!.scenes");
            PermissionBootEventServiceImpl.LIZLLL(scenes, "host", 0, 0, true, "", ToolUtils.LIZLLL(C0HAY.LIZ), null);
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onAgree]autoOpenSysNotificationSettingsPage:");
            sb.append(z);
            C0HZA.LIZIZ(str, StringBuilderCache.release(sb));
            if (z) {
                openNotificationBySysSettings();
            }
            release();
        }
    }

    @Override // com.bytedance.android.service.manager.permission.boot.IPermissionBootDialog.ClickListener
    public void onShowResult(boolean z, String str) {
        String str2 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onShowResult]result:");
        sb.append(z);
        sb.append(" msg:");
        sb.append(str);
        C0HZA.LIZIZ(str2, StringBuilderCache.release(sb));
    }

    public final void loopDetectInstallResult(final long j, final Function1<? super Boolean, Unit> function1) {
        final C451110Hfm c451110HfmLIZIZ = PermissionBootStorageServiceImpl.LJ.LIZIZ();
        boolean z = false;
        if (c451110HfmLIZIZ.LIZJ() + j < c451110HfmLIZIZ.LIZLLL()) {
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[loopDetectInstallResult]loopTimeCost:");
            sb.append(j);
            sb.append(",checkIsPermissionOpen after ");
            sb.append(c451110HfmLIZIZ.LIZJ());
            C0HZA.LIZIZ(str, StringBuilderCache.release(sb));
            if (ToolUtils.LIZLLL(C0HAY.LIZ) == 1) {
                C0HZA.LIZIZ(this.TAG, "[loopDetectInstallResult]checkIsPermissionOpen is true,callback now");
                function1.invoke(Boolean.TRUE);
                return;
            } else {
                C0HZA.LIZIZ("TAG", "[loopDetectInstallResult]checkIsPermissionOpen is false,try start next detect");
                C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0Hfn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.loopDetectInstallResult(j + c451110HfmLIZIZ.LIZJ(), function1);
                    }
                }, c451110HfmLIZIZ.LIZJ());
                return;
            }
        }
        String str2 = this.TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[loopDetectInstallResult]loopTimeCost:");
        sb2.append(j);
        sb2.append(",finished loop");
        C0HZA.LIZIZ(str2, StringBuilderCache.release(sb2));
        if (ToolUtils.LIZLLL(C0HAY.LIZ) == 1) {
            z = true;
        }
        function1.invoke(Boolean.valueOf(z));
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        if (obj != null) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[fromBackgroundToForeground]isInBackGround:");
            sb.append(zBooleanValue);
            C0HZA.LIZIZ(str, StringBuilderCache.release(sb));
            if (zBooleanValue) {
                this.isInSettingsPage = true;
                PermissionBootStorageServiceImpl permissionBootStorageServiceImpl = PermissionBootStorageServiceImpl.LJ;
                C451060Hfh c451060Hfh = this.eventCommonParam;
                if (c451060Hfh == null) {
                    Intrinsics.throwNpe();
                }
                permissionBootStorageServiceImpl.getClass();
                String strLIZIZ = C0HW1.LIZIZ(new C450990Hfa(c451060Hfh.LIZIZ, c451060Hfh.LIZJ, c451060Hfh.LIZ, System.currentTimeMillis(), c451060Hfh.LJFF));
                Intrinsics.checkExpressionValueIsNotNull(strLIZIZ, "GsonUtils.toJson(leaveAppHistory)");
                Lazy lazy = PermissionBootStorageServiceImpl.LIZIZ;
                KProperty[] kPropertyArr = PermissionBootStorageServiceImpl.LIZ;
                C0HCQ c0hcqEdit = ((C0HCS) lazy.getValue()).edit();
                c0hcqEdit.putString("leave_app_history", strLIZIZ);
                c0hcqEdit.apply();
                return;
            }
            PermissionBootStorageServiceImpl.LJ.getClass();
            Lazy lazy2 = PermissionBootStorageServiceImpl.LIZIZ;
            KProperty[] kPropertyArr2 = PermissionBootStorageServiceImpl.LIZ;
            C0HCQ c0hcqEdit2 = ((C0HCS) lazy2.getValue()).edit();
            c0hcqEdit2.putString("leave_app_history", "");
            c0hcqEdit2.apply();
            if (!this.isInSettingsPage) {
                return;
            }
            this.isInSettingsPage = false;
            C0HZA.LIZIZ(this.TAG, "[fromBackgroundToForeground]check notification permission");
            loopDetectInstallResult(0L, new ALambdaS894S0100000_10(this, 6));
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
