package com.huawei.hms.support.api.entity.safetydetect.base;

import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.core.aidl.annotation.Packed;

/* loaded from: classes3.dex */
public class BaseResp {

    @Packed
    public String errorReason;

    @Packed
    public int rtnCode;

    public String getErrorReason() {
        return this.errorReason;
    }

    public int getRtnCode() {
        return this.rtnCode;
    }

    public void setErrorReason(String str) {
        this.errorReason = str;
    }

    public void setRtnCode(int i) {
        this.rtnCode = i;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rtnCode=");
        sb.append(getRtnCode());
        sb.append("|errorReason=");
        sb.append(getErrorReason());
        return StringBuilderCache.release(sb);
    }
}
