package com.ss.android.ugc.aweme.web.jsbridge.musicaction.entity;

import X.C2194581Ao1;
import X.C2194651Ao8;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicBridgeDataSource extends C2194581Ao1 {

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

    @SerializedName("play_url")
    public final String mPlayUrl;

    @SerializedName("id")
    public final String mSongId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String mSongName;

    public final MusicBridgeDataSource copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, Long l, Boolean bool, Map<String, String> map) {
        return new MusicBridgeDataSource(str, str2, str3, str4, str5, str6, str7, l, bool, map);
    }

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

    public final String getMPlayUrl() {
        return this.mPlayUrl;
    }

    public final String getMSongId() {
        return this.mSongId;
    }

    public final String getMSongName() {
        return this.mSongName;
    }

    @Override // X.C2194581Ao1
    public String getAlbumName() {
        String str = this.mAlbumName;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.C2194581Ao1
    public String getArtistName() {
        String str = this.mArtistName;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.C2194581Ao1
    public String getCoverUrl() {
        String str = this.mCoverUrl;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.C2194581Ao1
    public String getId() {
        String str = this.mSongId;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.C2194581Ao1
    public String getSongName() {
        String str = this.mSongName;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.C2194581Ao1
    public long getDuration() {
        Long l = this.mDuration;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // X.C2194581Ao1
    public Map<String, String> getExtras() {
        Map<String, String> map = this.mEventData;
        if (map == null) {
            return new HashMap();
        }
        return map;
    }

    public MusicBridgeDataSource() {
        this("", "", "", "", "", "", "", 0L, Boolean.TRUE, null);
    }

    public int hashCode() {
        return (getId().hashCode() * 31) + getPlayUri().hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicDataSource(mSongId=");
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

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(MusicBridgeDataSource.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.musiclist.player.base.MusicDataSource");
        C2194651Ao8 c2194651Ao8 = (C2194651Ao8) obj;
        if (Intrinsics.areEqual(getId(), c2194651Ao8.LIZ) && Intrinsics.areEqual(getPlayUri(), c2194651Ao8.LIZIZ)) {
            return true;
        }
        return false;
    }

    public MusicBridgeDataSource(String str, String str2, String str3, String str4, String str5, String str6, String str7, Long l, Boolean bool, Map<String, String> map) {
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
        if (str5 != null) {
            setPlayUri(str5);
            setPlayUrl(CollectionsKt__CollectionsKt.mutableListOf(str5));
        }
    }
}
