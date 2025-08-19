package com.ss.android.ugc.aweme.collect.component;

import java.io.Serializable;

/* loaded from: classes12.dex */
public final class DitoEmptyStatusViewData implements Serializable {
    public final String actionEventName;
    public final String actionTitle;
    public final String mainTitle;
    public final String subTitle;

    public final String getActionEventName() {
        return this.actionEventName;
    }

    public final String getActionTitle() {
        return this.actionTitle;
    }

    public final String getMainTitle() {
        return this.mainTitle;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public DitoEmptyStatusViewData() {
        this(null, null, null, null);
    }

    public DitoEmptyStatusViewData(String str, String str2, String str3, String str4) {
        this.mainTitle = str;
        this.subTitle = str2;
        this.actionTitle = str3;
        this.actionEventName = str4;
    }
}
