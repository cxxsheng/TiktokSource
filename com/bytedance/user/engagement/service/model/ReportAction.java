package com.bytedance.user.engagement.service.model;

/* loaded from: classes3.dex */
public enum ReportAction {
    SHOW("user_engagement_suggestion_show"),
    CLICK("user_engagement_suggestion_click"),
    DONATION("user_engagement_suggestion_donation_result"),
    REQUEST_DATA("user_engagement_request_suggestion_result");

    public final String action;

    public final String getAction() {
        return this.action;
    }

    public final String getActionValue() {
        return this.action;
    }

    ReportAction(String str) {
        this.action = str;
    }
}
