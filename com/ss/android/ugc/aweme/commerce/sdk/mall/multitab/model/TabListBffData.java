package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class TabListBffData implements Serializable {

    @SerializedName("lynx_data")
    public TabList lynxData;

    @SerializedName("lynx_schema")
    public String lynxSchema = "";

    public final TabList getLynxData() {
        return this.lynxData;
    }

    public final String getLynxSchema() {
        return this.lynxSchema;
    }

    public final TabListBffData copy() {
        TabListBffData tabListBffData = new TabListBffData();
        tabListBffData.lynxSchema = this.lynxSchema;
        tabListBffData.lynxData = this.lynxData;
        return tabListBffData;
    }

    public final void setLynxData(TabList tabList) {
        this.lynxData = tabList;
    }

    public final void setLynxSchema(String str) {
        this.lynxSchema = str;
    }
}
