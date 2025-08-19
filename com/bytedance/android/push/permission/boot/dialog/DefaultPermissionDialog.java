package com.bytedance.android.push.permission.boot.dialog;

import X.C0HZA;
import android.text.TextUtils;
import com.bytedance.android.push.permission.boot.model.DialogType;
import com.bytedance.android.push.permission.boot.model.SdkSupportType;
import com.bytedance.android.service.manager.permission.boot.PermissionBootRequestParam;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class DefaultPermissionDialog extends BasePermissionBootDialog {
    public final String TAG;

    @Override // com.bytedance.android.push.permission.boot.dialog.BasePermissionBootDialog
    public boolean isSupport() {
        return true;
    }

    @Override // com.bytedance.android.push.permission.boot.dialog.BasePermissionBootDialog
    public DialogType getDialogType() {
        return DialogType.DEFAULT;
    }

    @Override // com.bytedance.android.push.permission.boot.dialog.BasePermissionBootDialog
    public SdkSupportType getSdkSupportType() {
        return SdkSupportType.SDK_CONTROL;
    }

    public DefaultPermissionDialog() {
        this(null);
    }

    public DefaultPermissionDialog(PermissionBootRequestParam permissionBootRequestParam) {
        super(permissionBootRequestParam);
        this.TAG = "DefaultPermissionDialog";
    }

    private final boolean checkDialogForm(JSONObject jSONObject) {
        if (TextUtils.isEmpty(jSONObject.optString(MiPushMessage.KEY_TITLE))) {
            C0HZA.LJIIIZ(this.TAG, "[checkDialogForm]formData is invalid because title is empty");
            return false;
        }
        if (TextUtils.isEmpty(jSONObject.optString("negative_btn_text"))) {
            C0HZA.LJIIIZ(this.TAG, "[checkDialogForm]formData is invalid because negative_btn_text is empty");
            return false;
        }
        if (TextUtils.isEmpty(jSONObject.optString("positive_btn_text"))) {
            C0HZA.LJIIIZ(this.TAG, "[checkDialogForm]formData is invalid because positive_btn_text is empty");
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0121  */
    @Override // com.bytedance.android.push.permission.boot.dialog.BasePermissionBootDialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean showDialog(X.C451060Hfh r15) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.push.permission.boot.dialog.DefaultPermissionDialog.showDialog(X.0Hfh):boolean");
    }
}
