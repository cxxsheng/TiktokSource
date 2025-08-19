package com.ss.android.ugc.aweme.duet;

import java.io.Serializable;

/* loaded from: classes22.dex */
public final class DuetDetailArguments implements Serializable {
    public final String anchorIdReal;
    public final Integer anchorTypeReal;
    public String awemeId;
    public String duetEnterType;
    public String duetGroupId;
    public String duetOriginalGroupId;
    public Integer duration;
    public String enterFrom;
    public String enterMethod;
    public String originAwemeId;
    public String originDuetResourceUri;

    public final String getAnchorIdReal() {
        return this.anchorIdReal;
    }

    public final Integer getAnchorTypeReal() {
        return this.anchorTypeReal;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getDuetEnterType() {
        return this.duetEnterType;
    }

    public final String getDuetGroupId() {
        return this.duetGroupId;
    }

    public final String getDuetOriginalGroupId() {
        return this.duetOriginalGroupId;
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getOriginAwemeId() {
        return this.originAwemeId;
    }

    public final String getOriginDuetResourceUri() {
        return this.originDuetResourceUri;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setDuetEnterType(String str) {
        this.duetEnterType = str;
    }

    public final void setDuetGroupId(String str) {
        this.duetGroupId = str;
    }

    public final void setDuetOriginalGroupId(String str) {
        this.duetOriginalGroupId = str;
    }

    public final void setDuration(Integer num) {
        this.duration = num;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setOriginAwemeId(String str) {
        this.originAwemeId = str;
    }

    public final void setOriginDuetResourceUri(String str) {
        this.originDuetResourceUri = str;
    }

    public DuetDetailArguments(String str, String str2, String str3, String str4, Integer num, String str5, String str6, String str7, String str8, Integer num2, String str9) {
        this.awemeId = str;
        this.originAwemeId = str2;
        this.duetOriginalGroupId = str3;
        this.duetGroupId = str4;
        this.duration = num;
        this.enterFrom = str5;
        this.enterMethod = str6;
        this.originDuetResourceUri = str7;
        this.duetEnterType = str8;
        this.anchorTypeReal = num2;
        this.anchorIdReal = str9;
    }
}
