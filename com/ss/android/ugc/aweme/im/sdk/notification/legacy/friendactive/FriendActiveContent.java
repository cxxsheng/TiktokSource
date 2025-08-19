package com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive;

import X.C2245481Cnv;
import X.C2245491Cnw;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;

/* loaded from: classes44.dex */
public final class FriendActiveContent extends BannerInfo {
    public static final C2245481Cnv Companion = new C2245481Cnv();

    @SerializedName("ext")
    public C2245491Cnw extParams;
    public InnerPushMessage innerPushMessage;

    @SerializedName("sec_uid")
    public String fromSecUid = "";

    @SerializedName("timestamp")
    public String timestamp = "0";

    @SerializedName("launch_remind_type")
    public Integer launchRemindType = 0;

    @SerializedName("click_other_field_type")
    public Integer clickOtherFieldType = 0;

    @SerializedName("launch_remind_action_text")
    public String remindActionText = "";

    @SerializedName("image_url")
    public String imageUrl = "";
    public String title = "";
    public String content = "";

    public final Integer getClickOtherFieldType() {
        return this.clickOtherFieldType;
    }

    public final String getContent() {
        return this.content;
    }

    public final C2245491Cnw getExtParams() {
        return this.extParams;
    }

    public final String getFromSecUid() {
        return this.fromSecUid;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final InnerPushMessage getInnerPushMessage() {
        return this.innerPushMessage;
    }

    public final Integer getLaunchRemindType() {
        return this.launchRemindType;
    }

    public final String getRemindActionText() {
        return this.remindActionText;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getLastCallTime() {
        C2245491Cnw c2245491Cnw = this.extParams;
        if (c2245491Cnw != null) {
            return c2245491Cnw.LIZJ();
        }
        return 0L;
    }

    public final long getRoomId() {
        C2245491Cnw c2245491Cnw = this.extParams;
        if (c2245491Cnw != null) {
            return c2245491Cnw.LIZLLL();
        }
        return 0L;
    }

    public final boolean isCallRemindType() {
        Integer num = this.launchRemindType;
        if (num != null && num.intValue() == 2) {
            return true;
        }
        return false;
    }

    public final boolean isFeedLiveRemindType() {
        Integer num = this.launchRemindType;
        if (num != null && num.intValue() == 3) {
            return true;
        }
        return false;
    }

    public final boolean isMissCallRemind() {
        Integer num = this.launchRemindType;
        if (num != null && num.intValue() == 6) {
            return true;
        }
        return false;
    }

    public final boolean isSayHelloRemindType() {
        Integer num = this.launchRemindType;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final boolean isMissCallAudioRemind() {
        C2245491Cnw c2245491Cnw;
        C2245491Cnw c2245491Cnw2;
        if (!isMissCallRemind() || (c2245491Cnw = this.extParams) == null || c2245491Cnw.LIZ() != 0 || (c2245491Cnw2 = this.extParams) == null || c2245491Cnw2.LIZIZ() != 1) {
            return false;
        }
        return true;
    }

    public final boolean isMissCallFeedRemind() {
        C2245491Cnw c2245491Cnw;
        if (!isMissCallRemind() || (c2245491Cnw = this.extParams) == null || c2245491Cnw.LIZ() != 1) {
            return false;
        }
        return true;
    }

    public final boolean isMissCallGameRemind() {
        C2245491Cnw c2245491Cnw;
        if (!isMissCallRemind() || (c2245491Cnw = this.extParams) == null || c2245491Cnw.LIZ() != 2) {
            return false;
        }
        return true;
    }

    public final boolean isMissCallVideoRemind() {
        C2245491Cnw c2245491Cnw;
        C2245491Cnw c2245491Cnw2;
        if (!isMissCallRemind() || (c2245491Cnw = this.extParams) == null || c2245491Cnw.LIZ() != 0 || (c2245491Cnw2 = this.extParams) == null || c2245491Cnw2.LIZIZ() != 2) {
            return false;
        }
        return true;
    }

    public final void setClickOtherFieldType(Integer num) {
        this.clickOtherFieldType = num;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setExtParams(C2245491Cnw c2245491Cnw) {
        this.extParams = c2245491Cnw;
    }

    public final void setFromSecUid(String str) {
        this.fromSecUid = str;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setInnerPushMessage(InnerPushMessage innerPushMessage) {
        this.innerPushMessage = innerPushMessage;
    }

    public final void setLaunchRemindType(Integer num) {
        this.launchRemindType = num;
    }

    public final void setRemindActionText(String str) {
        this.remindActionText = str;
    }

    public final void setTimestamp(String str) {
        this.timestamp = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
