package com.huawei.hms.support.api.entity.core;

import com.huawei.hms.core.aidl.annotation.Packed;

/* loaded from: classes3.dex */
public class JosGetNoticeReq extends JosBaseReq {

    @Packed
    public int noticeType;

    public static <T> T get(T t2) {
        return t2;
    }

    public int getNoticeType() {
        Integer numValueOf = Integer.valueOf(this.noticeType);
        get(numValueOf);
        return numValueOf.intValue();
    }

    public void setNoticeType(int i) {
        this.noticeType = i;
    }
}
