package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C20264114Aq;
import X.C2194531Anw;
import X.C2194861AoT;
import X.C2370041HjL;
import Y.AFunctionS474S0100000_42;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.PlayType;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality;
import com.ss.android.ugc.aweme.external.CommentParams;
import com.ss.android.ugc.aweme.miniluna.idl.artist.NetArtistLink;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import com.ss.android.ugc.aweme.miniluna.idl.user.UserBrief;
import com.ss.android.ugc.aweme.miniluna.repo.LunaRepository;
import com.ss.android.ugc.aweme.music.model.MusicPreviewInfoStruct;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoModel;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class VideoPlayable implements IPlayable {
    public boolean debug;
    public String feedSessionId;
    public long fetchedDate;
    public CommentParams insertCommentParams;
    public final MusicPreviewInfoStruct lunaPreviewInfoStruct;
    public Integer mDurationBeforeChange;
    public transient boolean mNeedRefreshQueue;
    public Quality mPreloadQuality;
    public Integer mStartPlaybackTime;
    public String requestId;
    public String requestType;
    public String sceneName;
    public String subSceneName;
    public final Video video;

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public Track MaybeGetTrack() {
        return null;
    }

    public boolean canAddToPlayQueue() {
        return true;
    }

    public boolean canPlay() {
        return true;
    }

    public boolean enablePlaybackSpeed() {
        return false;
    }

    public boolean enableVolumeBalance() {
        return false;
    }

    public void etFromDeepLink(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public Long getChorusStartTime() {
        return null;
    }

    public Integer getCurrentPlayableIndex() {
        return null;
    }

    public boolean getFromDeepLink() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public String getGroupDownloadLevel() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public String getGroupPaymentLevel() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public String getGroupPlayableLevel() {
        return null;
    }

    public String getHashTagId() {
        return null;
    }

    public String getImageDominantColor() {
        return null;
    }

    public boolean getIsContinuePlayFromInnerFeed() {
        return false;
    }

    public String getPlayBallCoverUrl() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public int getPlayedTime() {
        return -1;
    }

    public String getPreviewVid() {
        return null;
    }

    public String getRecCommentId() {
        return null;
    }

    public Integer getRecCommentShowReason() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public Integer getStartPlaybackTime() {
        return null;
    }

    public float getTargetLoudness() {
        return 0.0f;
    }

    public boolean hasLyrics() {
        return false;
    }

    public boolean isAllFieldValid() {
        return false;
    }

    public boolean needPreload() {
        return false;
    }

    public boolean needReportPlayEvent() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public void onNewDurationReported(long j) {
    }

    public void setCurrentPlayableIndex(Integer num) {
    }

    public void setIsContinuePlayFromInnerFeed(boolean z) {
    }

    public boolean setPlayType(PlayType playType) {
        Intrinsics.checkNotNullParameter(playType, "playType");
        return false;
    }

    public boolean shouldRemoveNotification() {
        return false;
    }

    public boolean getDebug() {
        return this.debug;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public Integer getDurationBeforeChange() {
        return this.mDurationBeforeChange;
    }

    public String getFeedSessionId() {
        return this.feedSessionId;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public long getFetchedDate() {
        return this.fetchedDate;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public CommentParams getInsertCommentParams() {
        return this.insertCommentParams;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public MusicPreviewInfoStruct getLunaPreviewInfoStruct() {
        return this.lunaPreviewInfoStruct;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public PlayType getPlayType() {
        return PlayType.VIDEO;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public Quality getPreloadQuality() {
        return this.mPreloadQuality;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public String getRequestId() {
        return this.requestId;
    }

    public String getRequestType() {
        return this.requestType;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public String getSceneName() {
        return this.sceneName;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public String getSubSceneName() {
        return this.subSceneName;
    }

    public final Video getVideo() {
        return this.video;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public List<String> getArtistIds() {
        return this.video.getAuthorIdList();
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public boolean getIsPreviewDelegate() {
        return C2194531Anw.LJIJJ(this);
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public int getPlayDuration() {
        return (int) this.video.getDuration();
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public String getPlayId() {
        return this.video.getVideoId();
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public String getPlayableId() {
        return this.video.getVideoId();
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public Long getPlayerInfoExpireTimeDelegate() {
        return C2194531Anw.LJIIL(this);
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public boolean getPlayerInfoIsExpiredDelegate() {
        return C2194531Anw.LJIILIIL(this);
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public VideoModel getPlayerInfoVideoModelDelegate() {
        return C2194531Anw.LJIILJJIL(this);
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public String getSourceQueue() {
        return this.video.getSourceQueue();
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public long getStatus() {
        return this.video.getStatus();
    }

    public String getVid() {
        return this.video.getVid();
    }

    public int hashCode() {
        return this.video.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public boolean isInPlaylist() {
        return this.video.isInPlayable();
    }

    public String toString() {
        return this.video.toString();
    }

    public float getLoudness() {
        return this.video.getVolumeInfo().getLoudness();
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public NetMediaType getNetMediaType() {
        NetMediaType type = this.video.getType();
        if (type == null) {
            return NetMediaType.UGC_VIDEO;
        }
        return type;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public Resolution getPlayResolutionDelegate() {
        return C20264114Aq.LIZ(C2194531Anw.LJIIIZ(this).LIZ);
    }

    public float getVolPeak() {
        return this.video.getVolumeInfo().getPeak();
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public String getOriginalID() {
        String id;
        NetMedia originalMedia = this.video.getOriginalMedia();
        if (originalMedia != null && (id = originalMedia.getId()) != null && id.length() > 0) {
            return id;
        }
        return this.video.getVideoId();
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public Pair<String, String> getVidAndUrlPlayerInfoDelegate() {
        PlayerInfo playerInfoLJIIJJI = C2194531Anw.LJIIJJI(this);
        if (playerInfoLJIIJJI != null) {
            return TuplesKt.to(playerInfoLJIIJJI.getMediaId(), playerInfoLJIIJJI.getUrlPlayerInfo());
        }
        return null;
    }

    public VideoPlayable copy() {
        VideoPlayable videoPlayable = new VideoPlayable(this.video.clone(), -1L);
        videoPlayable.setDebug(getDebug());
        videoPlayable.setRequestId(getRequestId());
        videoPlayable.setRequestType(getRequestType());
        videoPlayable.setFeedSessionId(getFeedSessionId());
        videoPlayable.mStartPlaybackTime = this.mStartPlaybackTime;
        videoPlayable.mNeedRefreshQueue = this.mNeedRefreshQueue;
        return videoPlayable;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public List<String> getArtistUserIds() {
        String id;
        ArrayList<NetArtistLink> artists = this.video.getArtists();
        ArrayList arrayList = new ArrayList();
        Iterator<NetArtistLink> it = artists.iterator();
        while (it.hasNext()) {
            UserBrief userInfo = it.next().getUserInfo();
            if (userInfo != null && (id = userInfo.getId()) != null) {
                arrayList.add(id);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public Observable<VideoModel> getPlayInfoRequestDelegate() {
        C2194861AoT c2194861AoT = LunaRepository.LIZ;
        Observable<VideoModel> map = LunaRepository.LJIIIZ(this.video).map(new AFunctionS474S0100000_42(AFLambdaS405S0000000_46.get$arr$(193), 26));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public void setDebug(boolean z) {
        this.debug = z;
    }

    public void setDurationBeforeChange(Integer num) {
        this.mDurationBeforeChange = num;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public void setFeedSessionId(String str) {
        this.feedSessionId = str;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public void setFetchedDate(long j) {
        this.fetchedDate = j;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public void setInsertCommentParams(CommentParams commentParams) {
        this.insertCommentParams = commentParams;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public void setPreloadQuality(Quality quality) {
        this.mPreloadQuality = quality;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public void setRequestId(String str) {
        this.requestId = str;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public void setRequestType(String str) {
        this.requestType = str;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public void setSceneName(String str) {
        this.sceneName = str;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public void setSubSceneName(String str) {
        this.subSceneName = str;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public void setInPlaylist(boolean z) {
        this.video.setInPlayable(z);
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public void setSourceQueue(String str) {
        this.video.setSourceQueue(str);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof VideoPlayable)) {
            return false;
        }
        return Intrinsics.areEqual(this.video, ((VideoPlayable) obj).video);
    }

    public VideoPlayable(Video video, long j) {
        Intrinsics.checkNotNullParameter(video, "video");
        this.video = video;
        this.fetchedDate = j;
        this.lunaPreviewInfoStruct = new MusicPreviewInfoStruct();
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public String fetchCoverUrl(Integer num, Integer num2) {
        int width;
        int height;
        UrlInfo coverUrl = this.video.getCoverUrl();
        if (num != null) {
            width = num.intValue();
        } else {
            width = this.video.getWidth();
        }
        if (num2 != null) {
            height = num2.intValue();
        } else {
            height = this.video.getHeight();
        }
        return coverUrl.getFormatUri(new C2370041HjL(width, height));
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public IPlayable fillRequestInfo(String str, String str2, String str3) {
        setRequestId(str);
        setRequestType(str2);
        setFeedSessionId(str3);
        return this;
    }
}
