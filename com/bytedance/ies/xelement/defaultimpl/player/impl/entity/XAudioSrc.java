package com.bytedance.ies.xelement.defaultimpl.player.impl.entity;

import X.InterfaceC2200501AxZ;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.common.PlayModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes42.dex */
public final class XAudioSrc implements InterfaceC2200501AxZ {

    @SerializedName("album_title")
    public final String mAlbumName;

    @SerializedName("artist")
    public final String mArtistName;

    @SerializedName("can_background_play")
    public final Boolean mCanBackgroundPlay;

    @SerializedName("artwork_url")
    public final String mCoverUrl;

    @SerializedName("playback_duration")
    public final Long mDuration;

    @SerializedName("event_data")
    public final Map<String, String> mEventData;

    @SerializedName("local_path")
    public final String mLocalPath;

    @SerializedName("play_model")
    public final PlayModel mPlayModel;

    @SerializedName("play_url")
    public final String mPlayUrl;

    @SerializedName("id")
    public final String mSongId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String mSongName;

    public final String getMAlbumName() {
        return this.mAlbumName;
    }

    public final String getMArtistName() {
        return this.mArtistName;
    }

    public final Boolean getMCanBackgroundPlay() {
        return this.mCanBackgroundPlay;
    }

    public final String getMCoverUrl() {
        return this.mCoverUrl;
    }

    public final Long getMDuration() {
        return this.mDuration;
    }

    public final Map<String, String> getMEventData() {
        return this.mEventData;
    }

    public final String getMLocalPath() {
        return this.mLocalPath;
    }

    public final PlayModel getMPlayModel() {
        return this.mPlayModel;
    }

    public final String getMPlayUrl() {
        return this.mPlayUrl;
    }

    public final String getMSongId() {
        return this.mSongId;
    }

    public final String getMSongName() {
        return this.mSongName;
    }

    @Override // X.InterfaceC2200501AxZ
    public String getAlbumName() {
        String str = this.mAlbumName;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC2200501AxZ
    public String getArtistName() {
        String str = this.mArtistName;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC2200501AxZ
    public String getCoverUrl() {
        String str = this.mCoverUrl;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC2200501AxZ
    public String getId() {
        String str = this.mSongId;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC2200501AxZ
    public String getLocalPath() {
        String str = this.mLocalPath;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC2200501AxZ
    public String getPlayUrl() {
        String str = this.mPlayUrl;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC2200501AxZ
    public String getSongName() {
        String str = this.mSongName;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC2200501AxZ
    public long getDuration() {
        Long l = this.mDuration;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // X.InterfaceC2200501AxZ
    public Map<String, String> getExtras() {
        Map<String, String> map = this.mEventData;
        if (map == null) {
            return new HashMap();
        }
        return map;
    }

    @Override // X.InterfaceC2200501AxZ
    public PlayModel getPlayModel() {
        PlayModel playModel = this.mPlayModel;
        if (playModel == null) {
            return new PlayModel("", "", null);
        }
        return playModel;
    }

    public XAudioSrc() {
        this("", "", "", "", "", "", "", 0L, Boolean.FALSE, null, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XAudioDataSource(mSongId=");
        sb.append(this.mSongId);
        sb.append(", mSongName=");
        sb.append(this.mSongName);
        sb.append(", mCoverUrl=");
        sb.append(this.mCoverUrl);
        sb.append(", mArtistName=");
        sb.append(this.mArtistName);
        sb.append(", mPlayUrl=");
        sb.append(this.mPlayUrl);
        sb.append(", mCoverUrl=");
        sb.append(this.mCoverUrl);
        sb.append(", mAlbumName=");
        sb.append(this.mAlbumName);
        sb.append(", mDuration=");
        sb.append(this.mDuration);
        sb.append(", mCanBackgroundPlay=");
        sb.append(this.mCanBackgroundPlay);
        sb.append(", mEventData=");
        sb.append(this.mEventData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public XAudioSrc(String str, String str2, String str3, String str4, String str5, String str6, String str7, Long l, Boolean bool, Map<String, String> map, PlayModel playModel) {
        this.mSongId = str;
        this.mSongName = str2;
        this.mCoverUrl = str3;
        this.mArtistName = str4;
        this.mPlayUrl = str5;
        this.mLocalPath = str6;
        this.mAlbumName = str7;
        this.mDuration = l;
        this.mCanBackgroundPlay = bool;
        this.mEventData = map;
        this.mPlayModel = playModel;
    }
}
