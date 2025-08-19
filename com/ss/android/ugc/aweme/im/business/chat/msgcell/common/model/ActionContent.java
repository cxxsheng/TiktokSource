package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;

/* loaded from: classes29.dex */
public final class ActionContent extends BaseContent {

    @SerializedName("event")
    public String event = "click";

    @SerializedName("menu_key")
    public String menuKey;

    public final String getEvent() {
        return this.event;
    }

    public final String getMenuKey() {
        return this.menuKey;
    }

    public final void setEvent(String str) {
        this.event = str;
    }

    public final void setMenuKey(String str) {
        this.menuKey = str;
    }
}
