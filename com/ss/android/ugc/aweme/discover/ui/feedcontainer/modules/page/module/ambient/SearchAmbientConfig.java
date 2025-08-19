package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ambient;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SearchAmbientConfig implements Serializable {

    @SerializedName("always_show_when_scroll")
    public final boolean isAlwaysShowWhenScroll;

    @SerializedName("is_show_on_top_when_no_item")
    public final boolean isShowOnTopWhenNoItem;

    @SerializedName("reset_background_on_load_start")
    public final boolean resetBackgroundOnLoadStart = true;

    @SerializedName("update_list_padding_top_ui_quality_upgrade")
    public boolean updateListPaddingTopUiQualityUpgrade;

    public final boolean getResetBackgroundOnLoadStart() {
        return this.resetBackgroundOnLoadStart;
    }

    public final boolean getUpdateListPaddingTopUiQualityUpgrade() {
        return this.updateListPaddingTopUiQualityUpgrade;
    }

    public final boolean isAlwaysShowWhenScroll() {
        return this.isAlwaysShowWhenScroll;
    }

    public final boolean isShowOnTopWhenNoItem() {
        return this.isShowOnTopWhenNoItem;
    }

    public final void setUpdateListPaddingTopUiQualityUpgrade(boolean z) {
        this.updateListPaddingTopUiQualityUpgrade = z;
    }
}
