package com.ss.android.ugc.aweme.base.api.exceptions.server;

/* loaded from: classes18.dex */
public class TwiceVerifyApiServerException extends ApiServerException {
    public String mDecisionConfig;

    public String getDecisionConfig() {
        return this.mDecisionConfig;
    }

    public TwiceVerifyApiServerException(int i) {
        super(i);
    }

    public ApiServerException setDecisionConfig(String str) {
        this.mDecisionConfig = str;
        return this;
    }
}
