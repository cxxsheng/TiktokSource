package com.bytedance.im.core.model;

import java.io.Serializable;

/* loaded from: classes37.dex */
public class SenderInfo implements Serializable {
    public String basicExtInfo;
    public String senderNickName;
    public String senderPortrait;

    public String getBasicExtInfo() {
        return this.basicExtInfo;
    }

    public String getSenderNickName() {
        return this.senderNickName;
    }

    public String getSenderPortrait() {
        return this.senderPortrait;
    }

    public SenderInfo(String str, String str2, String str3) {
        this.senderPortrait = str;
        this.senderNickName = str2;
        this.basicExtInfo = str3;
    }
}
