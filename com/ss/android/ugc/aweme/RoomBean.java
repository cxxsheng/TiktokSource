package com.ss.android.ugc.aweme;

import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes22.dex */
public class RoomBean {

    @SerializedName("episode_extra")
    public EpisodeExtraInfo episodeExtra;

    @SerializedName("id")
    public long id;

    @SerializedName("owner_user_id")
    public long ownerUserId;

    @SerializedName("cover")
    public UrlModel roomCover;

    @SerializedName("sec_owner_user_id")
    public String secOwnerUserId;

    @SerializedName("status")
    public int status;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("user_count")
    public int user_count;

    public boolean isLiving() {
        int i = this.status;
        if (i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public boolean isPremiere() {
        EpisodeExtraInfo episodeExtraInfo = this.episodeExtra;
        if (episodeExtraInfo == null || episodeExtraInfo.mod.episodeStage != 2) {
            return false;
        }
        return true;
    }
}
