package com.ss.android.ugc.aweme.duet;

import java.io.Serializable;

/* loaded from: classes22.dex */
public final class DuetDetailListArguments implements Serializable {
    public String duetGroupId;
    public Integer duetVideoDuration;
    public String enterFrom;
    public String originAwemeId;
    public String originDuetResourceUri;

    public final String getDuetGroupId() {
        return this.duetGroupId;
    }

    public final Integer getDuetVideoDuration() {
        return this.duetVideoDuration;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getOriginAwemeId() {
        return this.originAwemeId;
    }

    public final String getOriginDuetResourceUri() {
        return this.originDuetResourceUri;
    }

    public final void setDuetGroupId(String str) {
        this.duetGroupId = str;
    }

    public final void setDuetVideoDuration(Integer num) {
        this.duetVideoDuration = num;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setOriginAwemeId(String str) {
        this.originAwemeId = str;
    }

    public final void setOriginDuetResourceUri(String str) {
        this.originDuetResourceUri = str;
    }

    public DuetDetailListArguments(String str, String str2, String str3, Integer num, String str4) {
        this.originAwemeId = str;
        this.enterFrom = str2;
        this.duetGroupId = str3;
        this.duetVideoDuration = num;
        this.originDuetResourceUri = str4;
    }
}
