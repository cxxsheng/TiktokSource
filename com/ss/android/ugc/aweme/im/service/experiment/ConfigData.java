package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ConfigData {

    @SerializedName("privacy_order")
    public final List<Integer> list;

    @SerializedName("close_friend_edit_panel_subtitle")
    public final String subTitle;

    @SerializedName("close_friend_edit_panel_title")
    public final String title;

    public final ConfigData copy(List<Integer> list, String str, String str2) {
        return new ConfigData(list, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigData)) {
            return false;
        }
        ConfigData configData = (ConfigData) obj;
        return Intrinsics.areEqual(this.list, configData.list) && Intrinsics.areEqual(this.title, configData.title) && Intrinsics.areEqual(this.subTitle, configData.subTitle);
    }

    public int hashCode() {
        List<Integer> list = this.list;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subTitle;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfigData(list=");
        sb.append(this.list);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> getList() {
        return this.list;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public ConfigData() {
        this(null, "", "");
    }

    public ConfigData(List<Integer> list, String str, String str2) {
        this.list = list;
        this.title = str;
        this.subTitle = str2;
    }
}
