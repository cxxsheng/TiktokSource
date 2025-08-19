package com.ss.android.ugc.aweme.framework.tab;

import X.InterfaceC897940Z4j;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes20.dex */
public class TabFeedModel implements Serializable {
    public InterfaceC897940Z4j buildFragmentConfig;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("feed_type")
    public Integer feedType;

    @SerializedName("is_default_landing")
    public Boolean isDefaultLanding;

    @SerializedName("position")
    public Integer position;

    @SerializedName("priority")
    public Integer priority = 0;

    @SerializedName("tab_name")
    public String tabName;

    @SerializedName("tab_type")
    public String tabType;

    public Integer getFeedType() {
        return this.feedType;
    }

    public String getTabName() {
        return this.tabName;
    }

    public String getTabType() {
        return this.tabType;
    }

    public TabFeedModel() {
    }

    public int hashCode() {
        return Objects.hash(this.tabType, this.tabName, this.feedType);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabFeedModel{tabType='");
        sb.append(this.tabType);
        sb.append('\'');
        sb.append(", tabName='");
        sb.append(this.tabName);
        sb.append('\'');
        sb.append(", feedType=");
        sb.append(this.feedType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setTabName(String str) {
        this.tabName = str;
    }

    public void setTabType(String str) {
        this.tabType = str;
    }

    public void setFeedType(int i) {
        this.feedType = Integer.valueOf(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TabFeedModel tabFeedModel = (TabFeedModel) obj;
        if (this.feedType == tabFeedModel.feedType && Objects.equals(this.tabType, tabFeedModel.tabType) && Objects.equals(this.tabName, tabFeedModel.tabName)) {
            return true;
        }
        return false;
    }

    public TabFeedModel(String str, String str2, int i) {
        this.tabType = str;
        this.tabName = str2;
        this.feedType = Integer.valueOf(i);
    }
}
