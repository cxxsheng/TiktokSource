package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class AIDoubleBotInfo implements Serializable {

    @SerializedName("avatar")
    public final UrlModel avatarSmall;

    @SerializedName("bot_id")
    public final Long botId;

    @SerializedName("signature")
    public final String botSignature;

    @SerializedName("ascription_sec_uid")
    public final String creatorSecUid;

    @SerializedName("ascription_uid")
    public final String creatorUid;

    @SerializedName("ascription_nickname")
    public final String displayName;

    @SerializedName("nickname")
    public final String nickname;

    public final UrlModel getAvatarSmall() {
        return this.avatarSmall;
    }

    public final Long getBotId() {
        return this.botId;
    }

    public final String getBotSignature() {
        return this.botSignature;
    }

    public final String getCreatorSecUid() {
        return this.creatorSecUid;
    }

    public final String getCreatorUid() {
        return this.creatorUid;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getNickname() {
        return this.nickname;
    }
}
