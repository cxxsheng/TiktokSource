package com.bytedance.android.push.permission.boot.dialog;

import X.C0HAY;
import X.C451060Hfh;
import X.C451180Hft;
import com.bytedance.android.push.permission.boot.model.DialogType;
import com.bytedance.android.push.permission.boot.model.SdkSupportType;
import com.bytedance.android.push.permission.boot.service.impl.PermissionBootStorageServiceImpl;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.permission.boot.PermissionBootRequestParam;
import com.bytedance.android.service.manager.push.PushExternalService;
import kotlin.jvm.internal.ALambdaS894S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class SysPermissionDialog extends BasePermissionBootDialog {
    public final String TAG;

    @Override // com.bytedance.android.push.permission.boot.dialog.BasePermissionBootDialog
    public DialogType getDialogType() {
        return DialogType.SYSTEM_PUSH_DIALOG;
    }

    @Override // com.bytedance.android.push.permission.boot.dialog.BasePermissionBootDialog
    public SdkSupportType getSdkSupportType() {
        return SdkSupportType.SDK_CONTROL;
    }

    public SysPermissionDialog() {
        this(null);
    }

    @Override // com.bytedance.android.push.permission.boot.dialog.BasePermissionBootDialog, X.InterfaceC451210Hfw
    public void onDialogDismiss() {
        super.onDialogDismiss();
        loopDetectInstallResult(0L, new ALambdaS894S0100000_10(this, 7));
    }

    @Override // com.bytedance.android.push.permission.boot.dialog.BasePermissionBootDialog
    public boolean isSupport() {
        PushServiceManager pushServiceManager = PushServiceManager.get();
        Intrinsics.checkExpressionValueIsNotNull(pushServiceManager, "PushServiceManager.get()");
        return pushServiceManager.getPushExternalService().isSupportSystemPushPermissionDialog(C0HAY.LIZ);
    }

    public SysPermissionDialog(PermissionBootRequestParam permissionBootRequestParam) {
        super(permissionBootRequestParam);
        this.TAG = "SysPermissionDialog";
    }

    @Override // com.bytedance.android.push.permission.boot.dialog.BasePermissionBootDialog
    public boolean showDialog(C451060Hfh c451060Hfh) {
        super.showDialog(c451060Hfh);
        C451180Hft c451180Hft = new C451180Hft(this);
        PermissionBootStorageServiceImpl.LJ.LIZIZ().getClass();
        c451180Hft.LIZ();
        PushServiceManager pushServiceManager = PushServiceManager.get();
        Intrinsics.checkExpressionValueIsNotNull(pushServiceManager, "PushServiceManager.get()");
        PushExternalService pushExternalService = pushServiceManager.getPushExternalService();
        PermissionBootRequestParam requestParams = getRequestParams();
        if (requestParams == null) {
            Intrinsics.throwNpe();
        }
        return pushExternalService.requestNotificationPermissionBySysDialog(requestParams.getScenes(), null);
    }
}
