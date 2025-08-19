package com.bytedance.ott.cast.entity.play;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.cast.entity.play.live.ILiveSDKProxyCacheEquals;
import com.bytedance.ott.cast.entity.play.live.LiveInfo;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class PlayInfo implements ILiveSDKProxyCacheEquals {
    public static final Companion LJIJJ = new Companion(0);

    @SerializedName("from")
    public int LIZJ;

    @SerializedName("url_expire")
    public int LJI;

    @SerializedName("cover_info")
    public CoverInfo LJIIIZ;
    public int LJIIJJI;
    public boolean LJIIL;
    public long LJIILIIL;
    public boolean LJIILLIIL;
    public int longVideoFocusMode;

    @SerializedName("video_type")
    public int videoType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ = "";

    @SerializedName("video_id")
    public String LIZIZ = "";

    @SerializedName("start_position")
    public Long LIZLLL = 0L;

    @SerializedName("play_config")
    public PlayConfig LJ = new PlayConfig();

    @SerializedName("resolution_info_list")
    public final List<ResolutionInfo> LJFF = new ArrayList();

    @SerializedName("target_resolution")
    public String targetResolution = "";
    public String LJII = "";

    @SerializedName("live_info")
    public LiveInfo LJIIIIZZ = new LiveInfo();
    public String LJIIJ = "";
    public final List<String> LJIILJJIL = new ArrayList();
    public JSONObject LJIILL = new JSONObject();
    public String LJIIZILJ = "";
    public String LJIJ = "";
    public long seekTsMsec = -1;
    public long seekTsEndMsec = -1;
    public PlayMediaInfo mediaInfo = new PlayMediaInfo();

    @Expose(deserialize = false, serialize = false)
    public HashMap<String, Object> LJIJI = new HashMap<>();

    public final String getAlbumId() {
        return this.LJIIJ;
    }

    public final boolean getAutoPlay() {
        return this.LJIILLIIL;
    }

    public final CoverInfo getCoverInfo() {
        return this.LJIIIZ;
    }

    public final long getDuration() {
        return this.LJIILIIL;
    }

    public final String getEpisodeId() {
        return this.LJIIZILJ;
    }

    public final HashMap<String, Object> getExtras() {
        return this.LJIJI;
    }

    public final int getFrom() {
        return this.LIZJ;
    }

    public final String getGroupSource() {
        return this.LJIJ;
    }

    public final LiveInfo getLiveInfo() {
        return this.LJIIIIZZ;
    }

    public final JSONObject getLogExtra() {
        return this.LJIILL;
    }

    public final int getLongVideoFocusMode() {
        return this.longVideoFocusMode;
    }

    public final PlayMediaInfo getMediaInfo() {
        return this.mediaInfo;
    }

    public final boolean getOnlySupportXsg() {
        return this.LJIIL;
    }

    public final PlayConfig getPlayConfig() {
        return this.LJ;
    }

    public final List<ResolutionInfo> getResolutionInfoList() {
        return this.LJFF;
    }

    public final int getSceneId() {
        return this.LJIIJJI;
    }

    public final long getSeekTsEndMsec() {
        return this.seekTsEndMsec;
    }

    public final long getSeekTsMsec() {
        return this.seekTsMsec;
    }

    public final Long getStartPosition() {
        return this.LIZLLL;
    }

    public final String getTargetResolution() {
        return this.targetResolution;
    }

    public final String getTargetResolutionText() {
        return this.LJII;
    }

    public final String getTitle() {
        return this.LIZ;
    }

    public final int getUrlExpire() {
        return this.LJI;
    }

    public final String getVideoId() {
        return this.LIZIZ;
    }

    public final int getVideoType() {
        return this.videoType;
    }

    public final List<String> getXsgOnlyResolutionInfoList() {
        return this.LJIILJJIL;
    }

    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(int i) {
            this();
        }

        public static PlayInfo LIZ(Companion companion, String str, String str2, String str3, int i) {
            String str4;
            if ((i & 2) != 0) {
                str4 = "";
            } else {
                str4 = null;
            }
            if ((i & 8) != 0) {
                str2 = "默认";
            }
            if ((i & 16) != 0) {
                str3 = "默认";
            }
            companion.getClass();
            PlayInfo playInfo = new PlayInfo();
            playInfo.setTargetResolution(str2);
            playInfo.setTitle(str4);
            playInfo.setStartPosition(0L);
            ResolutionInfo resolutionInfo = new ResolutionInfo();
            resolutionInfo.setUrl(str);
            resolutionInfo.setResolution(str2);
            resolutionInfo.setShowResolution(str3);
            playInfo.addResolutionInfo(resolutionInfo);
            return playInfo;
        }
    }

    public int hashCode() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(this.LIZIZ);
        sb.append(getUrlByResolution(this.targetResolution));
        return StringBuilderCache.release(sb).hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{");
        sb.append("videoId: ");
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append("title: ");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append("startPosition: ");
        sb.append(this.LIZLLL);
        sb.append(", ");
        sb.append("playConfig: ");
        sb.append(this.LJ);
        sb.append(", ");
        sb.append("targetResolution: ");
        sb.append(this.targetResolution);
        sb.append(", ");
        sb.append("resolutionInfoList: ");
        sb.append(this.LJFF);
        sb.append(", ");
        sb.append("videoType: ");
        sb.append(this.videoType);
        sb.append(", ");
        sb.append("liveInfo: ");
        sb.append(this.LJIIIIZZ);
        sb.append(", ");
        sb.append("extras: ");
        sb.append(this.LJIJI);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public final void setAlbumId(String str) {
        this.LJIIJ = str;
    }

    public final void setAutoPlay(boolean z) {
        this.LJIILLIIL = z;
    }

    public final void setCoverInfo(CoverInfo coverInfo) {
        this.LJIIIZ = coverInfo;
    }

    public final void setDuration(long j) {
        this.LJIILIIL = j;
    }

    public final void setEpisodeId(String str) {
        this.LJIIZILJ = str;
    }

    public final void setExtras(HashMap<String, Object> map) {
        this.LJIJI = map;
    }

    public final void setFrom(int i) {
        this.LIZJ = i;
    }

    public final void setGroupSource(String str) {
        this.LJIJ = str;
    }

    public final void setLiveInfo(LiveInfo liveInfo) {
        this.LJIIIIZZ = liveInfo;
    }

    public final void setLogExtra(JSONObject jSONObject) {
        this.LJIILL = jSONObject;
    }

    public final void setLongVideoFocusMode(int i) {
        this.longVideoFocusMode = i;
    }

    public final void setMediaInfo(PlayMediaInfo playMediaInfo) {
        this.mediaInfo = playMediaInfo;
    }

    public final void setOnlySupportXsg(boolean z) {
        this.LJIIL = z;
    }

    public final void setPlayConfig(PlayConfig playConfig) {
        this.LJ = playConfig;
    }

    public final void setSceneId(int i) {
        this.LJIIJJI = i;
    }

    public final void setSeekTsEndMsec(long j) {
        this.seekTsEndMsec = j;
    }

    public final void setSeekTsMsec(long j) {
        this.seekTsMsec = j;
    }

    public final void setStartPosition(Long l) {
        this.LIZLLL = l;
    }

    public final void setTargetResolution(String str) {
        this.targetResolution = str;
    }

    public final void setTargetResolutionText(String str) {
        this.LJII = str;
    }

    public final void setTitle(String str) {
        this.LIZ = str;
    }

    public final void setUrlExpire(int i) {
        this.LJI = i;
    }

    public final void setVideoId(String str) {
        this.LIZIZ = str;
    }

    public final void setVideoType(int i) {
        this.videoType = i;
    }

    public final PlayInfo addResolutionInfo(ResolutionInfo resolutionInfo) {
        this.LJFF.add(resolutionInfo);
        return this;
    }

    public final String getUrlByResolution(String str) {
        if (str == null) {
            str = this.targetResolution;
        }
        ResolutionInfo resolutionInfoTargetResolutionInfo = targetResolutionInfo(str);
        if (resolutionInfoTargetResolutionInfo != null) {
            return resolutionInfoTargetResolutionInfo.getUrl();
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PlayInfo)) {
            return false;
        }
        PlayInfo playInfo = (PlayInfo) obj;
        if (!Intrinsics.areEqual(this.LIZ, playInfo.LIZ) || !Intrinsics.areEqual(this.LIZIZ, playInfo.LIZIZ) || !Intrinsics.areEqual(getUrlByResolution(this.targetResolution), playInfo.getUrlByResolution(playInfo.targetResolution))) {
            return false;
        }
        return true;
    }

    public final ResolutionInfo targetResolutionInfo(String str) {
        Object next;
        Iterator<T> it = getResolutionInfoList().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((ResolutionInfo) next).getResolution(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (ResolutionInfo) next;
    }

    @Override // com.bytedance.ott.cast.entity.play.live.ILiveSDKProxyCacheEquals
    public boolean liveProxyCacheEquals(Object obj) {
        if (!(obj instanceof PlayInfo)) {
            return false;
        }
        PlayInfo playInfo = (PlayInfo) obj;
        if (!Intrinsics.areEqual(this.LIZ, playInfo.LIZ) || !Intrinsics.areEqual(this.LIZIZ, playInfo.LIZIZ) || this.LIZJ != playInfo.LIZJ || !Intrinsics.areEqual(this.LIZLLL, playInfo.LIZLLL) || !Intrinsics.areEqual(this.LJ, playInfo.LJ) || !Intrinsics.areEqual(this.LJFF, playInfo.LJFF) || !Intrinsics.areEqual(this.targetResolution, playInfo.targetResolution) || this.LJI != playInfo.LJI || !Intrinsics.areEqual(this.LJII, playInfo.LJII) || this.videoType != playInfo.videoType || !Intrinsics.areEqual(this.LJIIJ, playInfo.LJIIJ) || this.LJIIJJI != playInfo.LJIIJJI || this.LJIIL != playInfo.LJIIL || this.LJIILIIL != playInfo.LJIILIIL || !Intrinsics.areEqual(this.LJIJI, playInfo.LJIJI)) {
            return false;
        }
        return true;
    }
}
