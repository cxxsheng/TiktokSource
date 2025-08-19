package com.ss.android.ugc.aweme.imgtemplate;

import java.io.Serializable;

/* loaded from: classes11.dex */
public final class ExtraData implements Serializable {
    public String contentSource;
    public String contentType;
    public String creationId;
    public String enterFrom;
    public Integer isMultiContent;
    public String shootWay;

    public final String getContentSource() {
        return this.contentSource;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final Integer isMultiContent() {
        return this.isMultiContent;
    }

    public ExtraData() {
        this(null, null, null, null, null, null);
    }

    public final void setContentSource(String str) {
        this.contentSource = str;
    }

    public final void setContentType(String str) {
        this.contentType = str;
    }

    public final void setCreationId(String str) {
        this.creationId = str;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setMultiContent(Integer num) {
        this.isMultiContent = num;
    }

    public final void setShootWay(String str) {
        this.shootWay = str;
    }

    public ExtraData(String str, String str2, String str3, Integer num, String str4, String str5) {
        this.shootWay = str;
        this.creationId = str2;
        this.contentSource = str3;
        this.isMultiContent = num;
        this.contentType = str4;
        this.enterFrom = str5;
    }
}
