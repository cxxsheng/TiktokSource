package com.ss.android.ugc.aweme.feedliveshare.api.model;

import java.io.Serializable;

/* loaded from: classes36.dex */
public final class FeedShareRoomParams implements Serializable {
    public String actionType;
    public String enterFrom;
    public String enterFromMerge;
    public String enterMethod;
    public String eventType;
    public String functionType;
    public boolean isHost;
    public Boolean isInFeedPreviewMode = Boolean.FALSE;
    public boolean isLive;

    public final String getActionType() {
        return this.actionType;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final String getFunctionType() {
        return this.functionType;
    }

    public final boolean isHost() {
        return this.isHost;
    }

    public final Boolean isInFeedPreviewMode() {
        return this.isInFeedPreviewMode;
    }

    public final boolean isLive() {
        return this.isLive;
    }

    public final void setActionType(String str) {
        this.actionType = str;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterFromMerge(String str) {
        this.enterFromMerge = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setEventType(String str) {
        this.eventType = str;
    }

    public final void setFunctionType(String str) {
        this.functionType = str;
    }

    public final void setHost(boolean z) {
        this.isHost = z;
    }

    public final void setInFeedPreviewMode(Boolean bool) {
        this.isInFeedPreviewMode = bool;
    }

    public final void setLive(boolean z) {
        this.isLive = z;
    }
}
