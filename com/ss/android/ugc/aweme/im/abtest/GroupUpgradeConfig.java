package com.ss.android.ugc.aweme.im.abtest;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class GroupUpgradeConfig implements Serializable {

    @SerializedName("manage_page_item")
    public int managePageItem;

    @SerializedName("upgrade_levels")
    public int upgradeLevels;

    @SerializedName("upgrade_page")
    public int upgradePage;

    public final int getManagePageItem() {
        return this.managePageItem;
    }

    public final int getUpgradeLevels() {
        return this.upgradeLevels;
    }

    public final int getUpgradePage() {
        return this.upgradePage;
    }

    public final void setManagePageItem(int i) {
        this.managePageItem = i;
    }

    public final void setUpgradeLevels(int i) {
        this.upgradeLevels = i;
    }

    public final void setUpgradePage(int i) {
        this.upgradePage = i;
    }
}
