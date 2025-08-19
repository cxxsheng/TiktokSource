package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.JvmStatic;

@SettingsKey("tools_edit_activity_notice_toast")
/* loaded from: classes10.dex */
public final class EditSceneCompaignNotice {
    public static final EditSceneCompaignNotice INSTANCE = new EditSceneCompaignNotice();

    /* renamed from: default, reason: not valid java name */
    @Group(isDefault = true, value = "空配置")
    public static final EditSceneCompaignNoticeInfo f59default = new EditSceneCompaignNoticeInfo(null, null, null);

    public static final class EditSceneCompaignNoticeInfo {

        @SerializedName("activity_video_type")
        public final List<Integer> activityVideoTypes;

        @SerializedName("enter_from")
        public final List<String> enerFroms;

        @SerializedName("notice")
        public final String notice;

        public final List<Integer> getActivityVideoTypes() {
            return this.activityVideoTypes;
        }

        public final List<String> getEnerFroms() {
            return this.enerFroms;
        }

        public final String getNotice() {
            return this.notice;
        }

        public EditSceneCompaignNoticeInfo() {
            this(null, null, null);
        }

        public EditSceneCompaignNoticeInfo(List<Integer> list, List<String> list2, String str) {
            this.activityVideoTypes = list;
            this.enerFroms = list2;
            this.notice = str;
        }
    }

    public final EditSceneCompaignNoticeInfo getDefault() {
        return f59default;
    }

    @JvmStatic
    public static final EditSceneCompaignNoticeInfo getConfig() {
        return (EditSceneCompaignNoticeInfo) SettingsManager.getInstance().getValueSafely("tools_edit_activity_notice_toast", EditSceneCompaignNoticeInfo.class, f59default);
    }
}
