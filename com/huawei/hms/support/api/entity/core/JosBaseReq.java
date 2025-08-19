package com.huawei.hms.support.api.entity.core;

import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;

/* loaded from: classes3.dex */
public class JosBaseReq implements IMessageEntity {

    @Packed
    public String channelId;

    @Packed
    public String cpId;

    @Packed
    public String hmsSdkVersionName;

    public static <T> T get(T t2) {
        return t2;
    }

    public String getChannelId() {
        String str = this.channelId;
        get(str);
        return str;
    }

    public String getCpID() {
        String str = this.cpId;
        get(str);
        return str;
    }

    public String getHmsSdkVersionName() {
        String str = this.hmsSdkVersionName;
        get(str);
        return str;
    }

    public void setChannelId(String str) {
        this.channelId = str;
    }

    public void setCpID(String str) {
        this.cpId = str;
    }

    public void setHmsSdkVersionName(String str) {
        this.hmsSdkVersionName = str;
    }
}
