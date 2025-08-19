package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class NextShowTabConfig implements Serializable {

    @SerializedName("left_entrance")
    public List<String> leftEntrance;

    @SerializedName("right_entrance")
    public List<String> rightEntrance;

    @SerializedName("tab_list")
    public List<String> tabList;

    public final List<String> getLeftEntrance() {
        return this.leftEntrance;
    }

    public final List<String> getRightEntrance() {
        return this.rightEntrance;
    }

    public final List<String> getTabList() {
        return this.tabList;
    }

    public final void setLeftEntrance(List<String> list) {
        this.leftEntrance = list;
    }

    public final void setRightEntrance(List<String> list) {
        this.rightEntrance = list;
    }

    public final void setTabList(List<String> list) {
        this.tabList = list;
    }
}
