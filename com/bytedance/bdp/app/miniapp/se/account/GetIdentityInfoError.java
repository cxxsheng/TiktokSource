package com.bytedance.bdp.app.miniapp.se.account;

import com.bytedance.bdp.appbase.chain.NotThrowException;

/* loaded from: classes4.dex */
public abstract class GetIdentityInfoError extends NotThrowException {
    public final String errorMsg;

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public GetIdentityInfoError(String str) {
        super(str);
        this.errorMsg = str;
    }
}
