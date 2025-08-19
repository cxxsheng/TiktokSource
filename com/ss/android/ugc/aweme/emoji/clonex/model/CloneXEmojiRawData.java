package com.ss.android.ugc.aweme.emoji.clonex.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.CloneXEmoji;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class CloneXEmojiRawData implements Serializable {
    public transient CloneXDataState a;

    @SerializedName("emojis")
    public final List<CloneXEmoji> allXEmojis;

    @SerializedName("avatar_version")
    public final Long avatarVersion;

    @SerializedName("eTag")
    public final String eTag;

    @SerializedName("icon_url")
    public final UrlModel iconUrl;

    @SerializedName("total_count")
    public final Integer totalCount;

    public final List<CloneXEmoji> getAllXEmojis() {
        return this.allXEmojis;
    }

    public final Long getAvatarVersion() {
        return this.avatarVersion;
    }

    public final String getETag() {
        return this.eTag;
    }

    public final UrlModel getIconUrl() {
        return this.iconUrl;
    }

    public final CloneXDataState getState() {
        return this.a;
    }

    public final Integer getTotalCount() {
        return this.totalCount;
    }

    public CloneXEmojiRawData() {
        this(null, null, null, 0, null);
    }

    public final void setState(CloneXDataState cloneXDataState) {
        Intrinsics.checkNotNullParameter(cloneXDataState, "<set-?>");
        this.a = cloneXDataState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CloneXEmojiRawData(List<? extends CloneXEmoji> list, String str, UrlModel urlModel, Integer num, Long l) {
        this.allXEmojis = list;
        this.eTag = str;
        this.iconUrl = urlModel;
        this.totalCount = num;
        this.avatarVersion = l;
        this.a = CloneXDataState.LOADING;
    }
}
