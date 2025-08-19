package com.ss.android.ugc.aweme.emoji.clonex.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.CloneXEmoji;
import java.util.List;

/* loaded from: classes29.dex */
public final class CloneXMultiEmojiRawData extends CloneXEmojiRawData {

    @SerializedName("other_avatar_version")
    public final Long otherAvatarVersion;

    public final Long getOtherAvatarVersion() {
        return this.otherAvatarVersion;
    }

    public CloneXMultiEmojiRawData() {
        this(null, null, null, 0, null, null);
    }

    public CloneXMultiEmojiRawData(List<? extends CloneXEmoji> list, String str, UrlModel urlModel, Integer num, Long l, Long l2) {
        super(list, str, urlModel, num, l);
        this.otherAvatarVersion = l2;
    }
}
