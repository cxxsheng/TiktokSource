package com.ss.android.ugc.aweme.comment.model;

import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;

/* loaded from: classes18.dex */
public final class PublishRiskCheckApiServerException extends ApiServerException {
    public RiskRemindInfo riskRemindInfo;

    public final RiskRemindInfo getRiskRemindInfo() {
        return this.riskRemindInfo;
    }

    public PublishRiskCheckApiServerException() {
        super(3002148);
    }

    public final PublishRiskCheckApiServerException setRiskRemindInfo(RiskRemindInfo riskRemindInfo) {
        this.riskRemindInfo = riskRemindInfo;
        return this;
    }
}
