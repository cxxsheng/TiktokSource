package com.ss.android.ugc.aweme.im.service.model;

import java.io.Serializable;

/* loaded from: classes29.dex */
public class IMAdLog implements Serializable {
    public String creativeId;
    public String logExtra;

    public String getCreativeId() {
        return this.creativeId;
    }

    public String getLogExtra() {
        return this.logExtra;
    }

    public void setCreativeId(String str) {
        this.creativeId = str;
    }

    public void setLogExtra(String str) {
        this.logExtra = str;
    }

    public IMAdLog(String str, String str2) {
        this.logExtra = str;
        this.creativeId = str2;
    }
}
