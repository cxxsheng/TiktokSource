package com.bytedance.android.push.permission.boot.dialog;

import X.C451060Hfh;
import X.C451150Hfq;
import com.bytedance.android.push.permission.boot.model.DialogType;
import com.bytedance.android.push.permission.boot.model.SdkSupportType;
import com.bytedance.android.push.permission.boot.service.impl.PermissionBootEventServiceImpl;
import com.bytedance.android.service.manager.permission.boot.IPermissionBootDialog;
import com.bytedance.android.service.manager.permission.boot.PermissionBootRequestParam;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class PopUpPermissionDialog extends BasePermissionBootDialog {
    public static final C451150Hfq Companion = new Object() { // from class: X.0Hfq
    };
    public static IPermissionBootDialog hostDialog;

    @Override // com.bytedance.android.push.permission.boot.dialog.BasePermissionBootDialog
    public DialogType getDialogType() {
        return DialogType.POP_UP;
    }

    @Override // com.bytedance.android.push.permission.boot.dialog.BasePermissionBootDialog
    public SdkSupportType getSdkSupportType() {
        return SdkSupportType.SDK_PROTOCOL;
    }

    public PopUpPermissionDialog() {
        this(null);
    }

    @Override // com.bytedance.android.push.permission.boot.dialog.BasePermissionBootDialog
    public boolean isSupport() {
        if (hostDialog != null) {
            return true;
        }
        return false;
    }

    public PopUpPermissionDialog(PermissionBootRequestParam permissionBootRequestParam) {
        super(permissionBootRequestParam);
    }

    @Override // com.bytedance.android.push.permission.boot.dialog.BasePermissionBootDialog
    public boolean showDialog(C451060Hfh c451060Hfh) {
        JSONObject dialogFormData;
        super.showDialog(c451060Hfh);
        IPermissionBootDialog iPermissionBootDialog = hostDialog;
        if (iPermissionBootDialog != null) {
            PermissionBootRequestParam requestParams = getRequestParams();
            if (requestParams != null) {
                dialogFormData = requestParams.getDialogFormData();
            } else {
                dialogFormData = null;
            }
            return iPermissionBootDialog.showDialog(dialogFormData, this);
        }
        return false;
    }

    @Override // com.bytedance.android.push.permission.boot.dialog.BasePermissionBootDialog, com.bytedance.android.service.manager.permission.boot.IPermissionBootDialog.ClickListener
    public void onShowResult(boolean z, String str) throws JSONException {
        String scenes;
        PermissionBootEventServiceImpl permissionBootEventServiceImpl = PermissionBootEventServiceImpl.LIZ;
        PermissionBootRequestParam requestParams = getRequestParams();
        if (requestParams != null) {
            scenes = requestParams.getScenes();
        } else {
            scenes = null;
        }
        String strValueOf = String.valueOf(scenes);
        if (str == null) {
            Intrinsics.throwNpe();
        }
        permissionBootEventServiceImpl.LJ(0, 0, strValueOf, 0, "host", str, z);
        if (z) {
            super.onDialogShow();
        }
    }
}
