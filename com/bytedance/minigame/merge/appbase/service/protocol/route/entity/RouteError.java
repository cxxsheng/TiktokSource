package com.bytedance.minigame.merge.appbase.service.protocol.route.entity;

/* loaded from: classes50.dex */
public class RouteError {
    public String errorMessage;
    public int errorType;

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public int getErrorType() {
        return this.errorType;
    }

    public RouteError(int i, String str) {
        this.errorType = i;
        this.errorMessage = str;
    }
}
