package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C102S;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.album.NetAlbumLink;
import com.ss.android.ugc.aweme.miniluna.idl.artist.NetArtistLink;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import com.ss.android.ugc.aweme.miniluna.idl.user.UserBrief;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public final class Video {
    public int countCollected;
    public int countComment;
    public int countShared;
    public String debugInfo;
    public long duration;
    public volatile transient Long expireAt;
    public int height;
    public boolean isCollected;

    @SerializedName("is_in_playlist")
    public boolean isInPlayable;
    public Boolean isPostCommentInLessComments;
    public NetMedia originalMedia;
    public volatile transient PlayerInfo playerInfo;
    public volatile transient String preMcheckLogId;
    public String sourceQueue;
    public int status;
    public NetMediaType type;
    public List<NetVideoTag> videoTags;
    public int width;
    public String videoId = "";
    public ArrayList<NetArtistLink> artists = new ArrayList<>();
    public String description = "";
    public UrlInfo imageUrl = new UrlInfo();
    public UrlInfo coverUrl = new UrlInfo();
    public String vid = "";
    public NetAlbumLink album = new NetAlbumLink("", "", new UrlInfo(), new UrlInfo(), 0);
    public String title = "";
    public UrlInfo backgroundUrl = new UrlInfo();
    public VolumeInfo volumeInfo = new VolumeInfo();
    public VideoLabelInfo labelInfo = new VideoLabelInfo();
    public volatile transient int preRiskResult = -1;

    public final NetAlbumLink getAlbum() {
        return this.album;
    }

    public final ArrayList<NetArtistLink> getArtists() {
        return this.artists;
    }

    public final UrlInfo getBackgroundUrl() {
        return this.backgroundUrl;
    }

    public final int getCountCollected() {
        return this.countCollected;
    }

    public final int getCountComment() {
        return this.countComment;
    }

    public final int getCountShared() {
        return this.countShared;
    }

    public final UrlInfo getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDebugInfo() {
        return this.debugInfo;
    }

    public final String getDescription() {
        return this.description;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final Long getExpireAt() {
        return this.expireAt;
    }

    public final int getHeight() {
        return this.height;
    }

    public final UrlInfo getImageUrl() {
        return this.imageUrl;
    }

    public final VideoLabelInfo getLabelInfo() {
        return this.labelInfo;
    }

    public final NetMedia getOriginalMedia() {
        return this.originalMedia;
    }

    public final PlayerInfo getPlayerInfo() {
        return this.playerInfo;
    }

    public final String getPreMcheckLogId() {
        return this.preMcheckLogId;
    }

    public final int getPreRiskResult() {
        return this.preRiskResult;
    }

    public final String getSourceQueue() {
        return this.sourceQueue;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getTitle() {
        return this.title;
    }

    public final NetMediaType getType() {
        return this.type;
    }

    public final String getVid() {
        return this.vid;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final List<NetVideoTag> getVideoTags() {
        return this.videoTags;
    }

    public final VolumeInfo getVolumeInfo() {
        return this.volumeInfo;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isCollected() {
        return this.isCollected;
    }

    public final boolean isInPlayable() {
        return this.isInPlayable;
    }

    public final Boolean isPostCommentInLessComments() {
        return this.isPostCommentInLessComments;
    }

    public int hashCode() {
        return this.videoId.hashCode();
    }

    public final Video clone() {
        Video video = new Video();
        video.update(this);
        video.debugInfo = this.debugInfo;
        return video;
    }

    public final boolean isExpired() {
        long jLIZIZ = C102S.LIZIZ();
        Long l = this.expireAt;
        if (l == null || jLIZIZ >= l.longValue()) {
            return true;
        }
        return false;
    }

    public final List<String> getAuthorIdList() {
        ArrayList<NetArtistLink> arrayList = this.artists;
        ArrayList arrayList2 = new ArrayList();
        Iterator<NetArtistLink> it = arrayList.iterator();
        while (it.hasNext()) {
            NetArtistLink next = it.next();
            String id = next.getId();
            if (StringsKt__StringsKt.isBlank(id)) {
                UserBrief userInfo = next.getUserInfo();
                if (userInfo != null) {
                    id = userInfo.getId();
                }
            }
            if (id != null) {
                arrayList2.add(id);
            }
        }
        return arrayList2;
    }

    public final List<String> getAuthorUserIdList() {
        String id;
        ArrayList<NetArtistLink> arrayList = this.artists;
        ArrayList arrayList2 = new ArrayList();
        Iterator<NetArtistLink> it = arrayList.iterator();
        while (it.hasNext()) {
            UserBrief userInfo = it.next().getUserInfo();
            if (userInfo != null && (id = userInfo.getId()) != null) {
                arrayList2.add(id);
            }
        }
        return arrayList2;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video: ");
        sb.append(this.videoId);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", description=");
        sb.append(this.description);
        sb.append(", vid: ");
        sb.append(this.vid);
        return StringBuilderCache.release(sb);
    }

    public final void setCollected(boolean z) {
        this.isCollected = z;
    }

    public final void setCountCollected(int i) {
        this.countCollected = i;
    }

    public final void setCountComment(int i) {
        this.countComment = i;
    }

    public final void setCountShared(int i) {
        this.countShared = i;
    }

    public final void setDebugInfo(String str) {
        this.debugInfo = str;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setExpireAt(Long l) {
        this.expireAt = l;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setInPlayable(boolean z) {
        this.isInPlayable = z;
    }

    public final void setOriginalMedia(NetMedia netMedia) {
        this.originalMedia = netMedia;
    }

    public final void setPlayerInfo(PlayerInfo playerInfo) {
        this.playerInfo = playerInfo;
    }

    public final void setPostCommentInLessComments(Boolean bool) {
        this.isPostCommentInLessComments = bool;
    }

    public final void setPreMcheckLogId(String str) {
        this.preMcheckLogId = str;
    }

    public final void setPreRiskResult(int i) {
        this.preRiskResult = i;
    }

    public final void setSourceQueue(String str) {
        this.sourceQueue = str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setType(NetMediaType netMediaType) {
        this.type = netMediaType;
    }

    public final void setVideoTags(List<NetVideoTag> list) {
        this.videoTags = list;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setAlbum(NetAlbumLink netAlbumLink) {
        Intrinsics.checkNotNullParameter(netAlbumLink, "<set-?>");
        this.album = netAlbumLink;
    }

    public final void setArtists(ArrayList<NetArtistLink> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.artists = arrayList;
    }

    public final void setBackgroundUrl(UrlInfo urlInfo) {
        Intrinsics.checkNotNullParameter(urlInfo, "<set-?>");
        this.backgroundUrl = urlInfo;
    }

    public final void setCoverUrl(UrlInfo urlInfo) {
        Intrinsics.checkNotNullParameter(urlInfo, "<set-?>");
        this.coverUrl = urlInfo;
    }

    public final void setDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.description = str;
    }

    public final void setImageUrl(UrlInfo urlInfo) {
        Intrinsics.checkNotNullParameter(urlInfo, "<set-?>");
        this.imageUrl = urlInfo;
    }

    public final void setLabelInfo(VideoLabelInfo videoLabelInfo) {
        Intrinsics.checkNotNullParameter(videoLabelInfo, "<set-?>");
        this.labelInfo = videoLabelInfo;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setVid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vid = str;
    }

    public final void setVideoId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoId = str;
    }

    public final void setVolumeInfo(VolumeInfo volumeInfo) {
        Intrinsics.checkNotNullParameter(volumeInfo, "<set-?>");
        this.volumeInfo = volumeInfo;
    }

    public boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof Video)) {
            return false;
        }
        if (this.videoId.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (Intrinsics.areEqual(obj, Boolean.valueOf(z))) {
            if (this != obj) {
                return false;
            }
        } else if (this != obj && !Intrinsics.areEqual(this.videoId, ((Video) obj).videoId)) {
            return false;
        }
        return true;
    }

    public final Video update(Video video) {
        if (video == null) {
            return this;
        }
        this.videoId = video.videoId;
        this.artists = video.artists;
        this.description = video.description;
        this.imageUrl = video.imageUrl;
        this.coverUrl = video.coverUrl;
        this.duration = video.duration;
        this.vid = video.vid;
        this.status = video.status;
        this.debugInfo = video.debugInfo;
        this.playerInfo = video.playerInfo;
        this.width = video.width;
        this.height = video.height;
        this.type = video.type;
        this.album = video.album;
        this.title = video.title;
        this.countShared = video.countShared;
        this.countComment = video.countComment;
        this.countCollected = video.countCollected;
        this.isCollected = video.isCollected;
        this.videoTags = video.videoTags;
        this.backgroundUrl = video.backgroundUrl;
        this.volumeInfo = video.volumeInfo;
        this.labelInfo = video.labelInfo;
        this.preRiskResult = video.preRiskResult;
        this.preMcheckLogId = video.preMcheckLogId;
        this.expireAt = video.expireAt;
        return this;
    }

    public final void updateMediaStats(NetMediaStats stats, Boolean bool) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        this.countComment = stats.getCountComment();
        this.countCollected = stats.getCountCollected();
        this.countShared = stats.getCountShared();
        this.isPostCommentInLessComments = bool;
    }
}
