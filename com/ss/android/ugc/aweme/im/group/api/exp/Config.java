package com.ss.android.ugc.aweme.im.group.api.exp;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class Config implements Serializable {

    @SerializedName("tag_setting_select_add_more")
    public String tagSettingSelectAddMore = "添加更多标签";

    @SerializedName("add_customized_tag_alert_title")
    public String addCustomizedTagAlertTitle = "是否添加新标签？";

    @SerializedName("add_customized_tag_alert_subtitle")
    public String addCustomizedTagAlertSubtitle = "本群将更新为%s标签";

    public final String getAddCustomizedTagAlertSubtitle() {
        return this.addCustomizedTagAlertSubtitle;
    }

    public final String getAddCustomizedTagAlertTitle() {
        return this.addCustomizedTagAlertTitle;
    }

    public final String getTagSettingSelectAddMore() {
        return this.tagSettingSelectAddMore;
    }

    public final void setAddCustomizedTagAlertSubtitle(String str) {
        this.addCustomizedTagAlertSubtitle = str;
    }

    public final void setAddCustomizedTagAlertTitle(String str) {
        this.addCustomizedTagAlertTitle = str;
    }

    public final void setTagSettingSelectAddMore(String str) {
        this.tagSettingSelectAddMore = str;
    }
}
