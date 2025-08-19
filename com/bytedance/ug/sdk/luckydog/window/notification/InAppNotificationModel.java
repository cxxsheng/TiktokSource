package com.bytedance.ug.sdk.luckydog.window.notification;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes37.dex */
public class InAppNotificationModel implements Serializable {

    @SerializedName("android_allow_list")
    public ArrayList<String> allowList;

    @SerializedName("android_block_list")
    public ArrayList<String> blockList;

    @SerializedName("block_urls")
    public ArrayList<String> blockUrls;

    @SerializedName("button_bg")
    public String buttonBg;

    @SerializedName("button_text")
    public String buttonText;

    @SerializedName("duration")
    public int duration;

    @SerializedName("ts_expire_ms")
    public long expireTimeMs;

    @SerializedName("forbid_landscape")
    public boolean forbidLandscape;

    @SerializedName("pic_url")
    public String iconUrl;

    @SerializedName("letter_id")
    public long notificationId;

    @SerializedName("position")
    public int position;

    @SerializedName("letter_key")
    public String pushKey;

    @SerializedName("schema")
    public String schema;

    @SerializedName("ts_show_ms")
    public long showTimeMs;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InAppNotificationModel{title='");
        sb.append(this.title);
        sb.append('\'');
        sb.append(", content='");
        sb.append(this.subTitle);
        sb.append('\'');
        sb.append(", iconUrl='");
        sb.append(this.iconUrl);
        sb.append('\'');
        sb.append(", schema='");
        sb.append(this.schema);
        sb.append('\'');
        sb.append(", notificationId=");
        sb.append(this.notificationId);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
