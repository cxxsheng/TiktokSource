package com.ss.android.ugc.aweme.dsp.playlist.detail;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaResource;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class MusicPlaylistDetailResponse extends LunaBaseResponse {

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("has_more")
    public Boolean hasMore;

    @SerializedName("media_list")
    public List<MDMediaStruct> mediaList;
    public List<NetMediaResource> mediaResources;

    @SerializedName("playlist_extra")
    public String playListExtra = "";

    @SerializedName("playlist_info")
    public SongListInfo playlistInfo;

    public final long getCursor() {
        return this.cursor;
    }

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final List<MDMediaStruct> getMediaList() {
        return this.mediaList;
    }

    public final List<NetMediaResource> getMediaResources() {
        return this.mediaResources;
    }

    public final String getPlayListExtra() {
        return this.playListExtra;
    }

    public final SongListInfo getPlaylistInfo() {
        return this.playlistInfo;
    }

    public final Long getUserPlaylistNum() {
        try {
            return Long.valueOf(JSONObjectProtectorUtils.getLong(new JSONObject(this.playListExtra), "user_playlist_total_count"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.de.mus49", "guspla5num1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final boolean isShowCreatePlaylistVideoEntrance() {
        try {
            if (JSONObjectProtectorUtils.getInt(new JSONObject(this.playListExtra), "can_show_create_entrance") != 1) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.de.mus49", "isscpla5vient", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setHasMore(Boolean bool) {
        this.hasMore = bool;
    }

    public final void setMediaList(List<MDMediaStruct> list) {
        this.mediaList = list;
    }

    public final void setMediaResources(List<NetMediaResource> list) {
        this.mediaResources = list;
    }

    public final void setPlaylistInfo(SongListInfo songListInfo) {
        this.playlistInfo = songListInfo;
    }

    public final void setPlayListExtra(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.playListExtra = str;
    }
}
