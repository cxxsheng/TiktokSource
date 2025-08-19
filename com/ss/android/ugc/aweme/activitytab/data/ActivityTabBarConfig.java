package com.ss.android.ugc.aweme.activitytab.data;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes47.dex */
public final class ActivityTabBarConfig implements Serializable {

    @SerializedName("images")
    public List<ActivityTabBarUiRes> tabBarUiRes;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    public static final class ActivityTabBarUiRes extends TimeRes {
    }

    public final List<ActivityTabBarUiRes> getTabBarUiRes() {
        return this.tabBarUiRes;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTabBarUiRes(List<ActivityTabBarUiRes> list) {
        this.tabBarUiRes = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
