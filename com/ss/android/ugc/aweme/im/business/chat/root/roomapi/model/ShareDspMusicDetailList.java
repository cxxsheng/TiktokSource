package com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes13.dex */
public final class ShareDspMusicDetailList extends BaseResponse {

    @SerializedName("musics")
    public List<Music> shareDspList;

    public static final class Music {

        @SerializedName("dsp_status")
        public Long dspStatus;

        @SerializedName("id")
        public String id;

        @SerializedName("permission")
        public MusicPermission permission;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public String title = "";

        public final Long getDspStatus() {
            return this.dspStatus;
        }

        public final String getId() {
            return this.id;
        }

        public final MusicPermission getPermission() {
            return this.permission;
        }

        public final String getTitle() {
            return this.title;
        }

        public final boolean dspPlayEnable() {
            Long l = this.dspStatus;
            if (l == null) {
                return true;
            }
            long jLongValue = l.longValue();
            if (jLongValue == 0 || jLongValue == 5) {
                return true;
            }
            return false;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Music(id=");
            sb.append(this.id);
            sb.append(", permission=");
            sb.append(this.permission);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final void setDspStatus(Long l) {
            this.dspStatus = l;
        }

        public final void setId(String str) {
            this.id = str;
        }

        public final void setPermission(MusicPermission musicPermission) {
            this.permission = musicPermission;
        }

        public final void setTitle(String str) {
            this.title = str;
        }
    }

    public static final class MusicPermission {

        @SerializedName("share_enable")
        public Boolean shareEnable;

        @SerializedName("story_share")
        public Boolean storyEnable;

        public final Boolean getShareEnable() {
            return this.shareEnable;
        }

        public final Boolean getStoryEnable() {
            return this.storyEnable;
        }

        public MusicPermission() {
            Boolean bool = Boolean.FALSE;
            this.shareEnable = bool;
            this.storyEnable = bool;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MusicPermission(shareEnable=");
            sb.append(this.shareEnable);
            sb.append(", storyEnable=");
            sb.append(this.storyEnable);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final void setShareEnable(Boolean bool) {
            this.shareEnable = bool;
        }

        public final void setStoryEnable(Boolean bool) {
            this.storyEnable = bool;
        }
    }

    public final List<Music> getShareDspList() {
        return this.shareDspList;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareDspStateDetailList(shareDspList=");
        sb.append(this.shareDspList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setShareDspList(List<Music> list) {
        this.shareDspList = list;
    }
}
