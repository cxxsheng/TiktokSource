package com.ss.android.ugc.aweme.follow;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes16.dex */
public class FollowFeedUpdateReminder {

    @SerializedName("top_author_avatar_168x168")
    public UrlModel avatar168;

    @SerializedName("top_author_avatar_thumb")
    public UrlModel avatarThumb;

    @SerializedName("top_author_name")
    public String name;

    @SerializedName("reminder_text")
    public String reminderText;

    public UrlModel getAvatar168() {
        return this.avatar168;
    }

    public UrlModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public String getName() {
        return this.name;
    }

    public String getReminderText() {
        return this.reminderText;
    }
}
