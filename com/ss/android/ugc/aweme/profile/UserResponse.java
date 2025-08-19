package com.ss.android.ugc.aweme.profile;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.DialogStruct;
import com.ss.android.ugc.aweme.profile.model.ToastBackInfo;
import com.ss.android.ugc.aweme.profile.model.User;

/* loaded from: classes13.dex */
public class UserResponse extends BaseResponse {

    @SerializedName("toast_back")
    public int action;

    @SerializedName("dialog")
    public DialogStruct dialogStruct;

    @SerializedName("second_verify_type")
    public String secondVerifyType;

    @SerializedName("toast_back_info")
    public ToastBackInfo toastBackInfo;
    public User user;

    public int getAction() {
        return this.action;
    }

    public DialogStruct getDialogStruct() {
        return this.dialogStruct;
    }

    public String getSecondVerifyType() {
        return this.secondVerifyType;
    }

    public ToastBackInfo getToastBackInfo() {
        return this.toastBackInfo;
    }

    public User getUser() {
        return this.user;
    }

    public void setAction(int i) {
        this.action = i;
    }

    public void setSecondVerifyType(String str) {
        this.secondVerifyType = str;
    }

    public void setToastBackInfo(ToastBackInfo toastBackInfo) {
        this.toastBackInfo = toastBackInfo;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
