package com.ss.android.ugc.aweme.im.creama;

import java.io.Serializable;

/* loaded from: classes29.dex */
public final class PineappleTaskParams implements Serializable {
    public final String pineappleControlId;
    public final String pineappleTaskEnterFrom;
    public final String pineappleTaskId;
    public final String pineappleTaskToken;
    public Long timeStamp;

    public final String getPineappleControlId() {
        return this.pineappleControlId;
    }

    public final String getPineappleTaskEnterFrom() {
        return this.pineappleTaskEnterFrom;
    }

    public final String getPineappleTaskId() {
        return this.pineappleTaskId;
    }

    public final String getPineappleTaskToken() {
        return this.pineappleTaskToken;
    }

    public final Long getTimeStamp() {
        return this.timeStamp;
    }

    public PineappleTaskParams() {
        this(null, null, null, null, 0L);
    }

    public final void setTimeStamp(Long l) {
        this.timeStamp = l;
    }

    public PineappleTaskParams(String str, String str2, String str3, String str4, Long l) {
        this.pineappleControlId = str;
        this.pineappleTaskEnterFrom = str2;
        this.pineappleTaskToken = str3;
        this.pineappleTaskId = str4;
        this.timeStamp = l;
    }
}
