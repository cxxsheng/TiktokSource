package com.bytedance.iesgurd.model;

import com.bytedance.iesgurd.settings.SettingsExtra;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes26.dex */
public final class ApiResponse<T> {

    @SerializedName("data")
    public T data;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public SettingsExtra extra;

    @SerializedName("message")
    public String msg;

    @SerializedName("status")
    public int status;

    public final T getData() {
        return this.data;
    }

    public final SettingsExtra getExtra() {
        return this.extra;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setData(T t2) {
        this.data = t2;
    }

    public final void setExtra(SettingsExtra settingsExtra) {
        this.extra = settingsExtra;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }
}
