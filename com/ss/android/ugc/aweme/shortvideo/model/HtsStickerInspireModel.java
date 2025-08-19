package com.ss.android.ugc.aweme.shortvideo.model;

import java.io.Serializable;

/* loaded from: classes22.dex */
public final class HtsStickerInspireModel implements Serializable {
    public String buttonIcon;
    public String buttonText;
    public Integer landingStrategy = 0;
    public String taskName;
    public String token;

    public final String getButtonIcon() {
        return this.buttonIcon;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final Integer getLandingStrategy() {
        return this.landingStrategy;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    public final String getToken() {
        return this.token;
    }

    public final void setButtonIcon(String str) {
        this.buttonIcon = str;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setLandingStrategy(Integer num) {
        this.landingStrategy = num;
    }

    public final void setTaskName(String str) {
        this.taskName = str;
    }

    public final void setToken(String str) {
        this.token = str;
    }
}
