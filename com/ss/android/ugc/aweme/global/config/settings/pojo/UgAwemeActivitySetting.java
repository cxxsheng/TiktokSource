package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes47.dex */
public class UgAwemeActivitySetting {

    @SerializedName("activity_end_time")
    public Long activityEndTime;

    @SerializedName("activity_id")
    public String activityId;

    @SerializedName("activity_start_time")
    public Long activityStartTime;

    @SerializedName("activity_tasks")
    public List<UgActivityTasks> activityTasks = new ArrayList();

    @SerializedName("channel_popup")
    public UgChannelPopup channelPopup;

    @SerializedName("end_time")
    public Long endTime;

    @SerializedName("high_priority_show")
    public boolean highPriority;

    @SerializedName("is_flower")
    public Boolean isFlower;

    @SerializedName("is_new_user")
    public Boolean isNewUser;

    @SerializedName("pendant_crash_drill")
    public Boolean isPendantCrashDrill;

    @SerializedName("login_banner")
    public UgLoginBanner loginBanner;

    @SerializedName("new_feed_pendant")
    public UgNewFeedPendant newFeedPendant;

    @SerializedName("online_version")
    public long onlineVersion;

    @SerializedName("overall_switch")
    public Boolean overallSwitch;

    @SerializedName("profile_activity_button")
    public UgProfileActivityButton profileActivityButton;

    @SerializedName("profile_tab_guide")
    public UgProfileTabGuide profileTabGuide;

    @SerializedName("resource_id")
    public Long resourceId;

    @SerializedName("shortcut_info")
    public UgShortcutInfo shortcutInfo;

    @SerializedName("start_time")
    public Long startTime;

    @SerializedName("token")
    public String token;

    public List<UgActivityTasks> getActivityTasks() {
        return this.activityTasks;
    }

    public Long getResourceId() {
        return this.resourceId;
    }

    public String getToken() {
        return this.token;
    }

    public boolean isHighPriority() {
        return this.highPriority;
    }

    public Long getOnlineVersion() {
        return Long.valueOf(this.onlineVersion);
    }

    public String getActivityId() {
        String str = this.activityId;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public Long getEndTime() throws NullValueException {
        Long l = this.endTime;
        if (l != null) {
            return l;
        }
        throw new NullValueException();
    }

    public Boolean getIsFlower() throws NullValueException {
        Boolean bool = this.isFlower;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Boolean getIsNewUser() throws NullValueException {
        Boolean bool = this.isNewUser;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public UgNewFeedPendant getNewFeedPendant() throws NullValueException {
        UgNewFeedPendant ugNewFeedPendant = this.newFeedPendant;
        if (ugNewFeedPendant != null) {
            return ugNewFeedPendant;
        }
        throw new NullValueException();
    }

    public Boolean getOverallSwitch() throws NullValueException {
        Boolean bool = this.overallSwitch;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public UgProfileActivityButton getProfileActivityButton() throws NullValueException {
        UgProfileActivityButton ugProfileActivityButton = this.profileActivityButton;
        if (ugProfileActivityButton != null) {
            return ugProfileActivityButton;
        }
        throw new NullValueException();
    }

    public UgProfileTabGuide getProfileTabGuide() throws NullValueException {
        UgProfileTabGuide ugProfileTabGuide = this.profileTabGuide;
        if (ugProfileTabGuide != null) {
            return ugProfileTabGuide;
        }
        throw new NullValueException();
    }

    public Long getStartTime() throws NullValueException {
        Long l = this.startTime;
        if (l != null) {
            return l;
        }
        throw new NullValueException();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UgAwemeActivitySetting{activityId='");
        sb.append(this.activityId);
        sb.append('\'');
        sb.append(", activityStartTime=");
        sb.append(this.activityStartTime);
        sb.append(", activityEndTime=");
        sb.append(this.activityEndTime);
        sb.append(", overallSwitch=");
        sb.append(this.overallSwitch);
        sb.append(", isNewUser=");
        sb.append(this.isNewUser);
        sb.append(", newFeedPendant=");
        sb.append(this.newFeedPendant);
        sb.append(", channelPopup=");
        sb.append(this.channelPopup);
        sb.append(", loginBanner=");
        sb.append(this.loginBanner);
        sb.append(", profileTabGuide=");
        sb.append(this.profileTabGuide);
        sb.append(", shortcutInfo=");
        sb.append(this.shortcutInfo);
        sb.append(", activityTasks=");
        sb.append(this.activityTasks);
        sb.append(", profileActivityButton=");
        sb.append(this.profileActivityButton);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", highPriority=");
        sb.append(this.highPriority);
        sb.append(", isFlower=");
        sb.append(this.isFlower);
        sb.append(", isPendantCrashDrill=");
        sb.append(this.isPendantCrashDrill);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
