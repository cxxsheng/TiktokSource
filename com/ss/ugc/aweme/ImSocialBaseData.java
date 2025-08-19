package com.ss.ugc.aweme;

import java.io.Serializable;

/* loaded from: classes17.dex */
public class ImSocialBaseData implements Serializable {
    public String errorMsg;
    public boolean isSuc;

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final boolean isSuc() {
        return this.isSuc;
    }

    public final void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public final void setSuc(boolean z) {
        this.isSuc = z;
    }
}
