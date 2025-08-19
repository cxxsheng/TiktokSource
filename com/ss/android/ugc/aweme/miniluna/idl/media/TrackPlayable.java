package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C20264114Aq;
import X.C2194531Anw;
import X.C2194621Ao5;
import X.C2194861AoT;
import X.C2198471AuI;
import X.C2370061HjN;
import Y.AFunctionS477S0100000_46;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.coremedia.iso.boxes.FreeBox;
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
public class TrackPlayable implements IPlayable {
    public boolean debug;
    public String feedSessionId;
    public long fetchedDate;
    public CommentParams insertCommentParams;
    public final MusicPreviewInfoStruct lunaPreviewInfoStruct;
    public Integer mDurationBeforeChange;
    public Quality mPreloadQuality;
    public boolean onlyHighlight;
    public String requestId;
    public String requestType;
    public String sceneName;
    public String subSceneName;
    public final Track track;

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

    public Integer getCurrentPlayableIndex() {
        return null;
    }

    public boolean getFromDeepLink() {
        return false;
    }

    public String getImageDominantColor() {
        return null;
    }

    public boolean getIsContinuePlayFromInnerFeed() {
        return false;
    }

    public float getLoudness() {
        return 0.0f;
    }

    public String getPlayBallCoverUrl() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public Integer getStartPlaybackTime() {
        return null;
    }

    public float getTargetLoudness() {
        return 0.0f;
    }

    public float getVolPeak() {
        return 0.0f;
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

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public Track MaybeGetTrack() {
        return this.track;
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

    public final boolean getOnlyHighlight() {
        return this.onlyHighlight;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public PlayType getPlayType() {
        return PlayType.AUDIO;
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

    public final Track getTrack() {
        return this.track;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public List<String> getArtistIds() {
        return this.track.getAuthorIdList();
    }

    public String getHashTagId() {
        return this.track.getRecCommentHashTagId();
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public boolean getIsPreviewDelegate() {
        return C2194531Anw.LJIJJ(this);
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public String getOriginalID() {
        return this.track.getId();
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public int getPlayDuration() {
        return (int) this.track.getDuration();
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public String getPlayId() {
        return this.track.getId();
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public String getPlayableId() {
        return this.track.getId();
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public int getPlayedTime() {
        return this.track.getPlayedMills();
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

    public String getRecCommentId() {
        return this.track.getRecCommentId();
    }

    public Integer getRecCommentShowReason() {
        return this.track.getRecCommentShowReason();
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public String getSourceQueue() {
        return this.track.getSourceQueue();
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public long getStatus() {
        return this.track.getStatus();
    }

    public String getVid() {
        return this.track.getVid();
    }

    public int hashCode() {
        return this.track.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public boolean isInPlaylist() {
        return this.track.isInPlayable();
    }

    public String toString() {
        return this.track.toString();
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public NetMediaType getNetMediaType() {
        NetMediaType mediaType = this.track.getMediaType();
        if (mediaType == null) {
            return NetMediaType.TRACK;
        }
        return mediaType;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public Resolution getPlayResolutionDelegate() {
        return C20264114Aq.LIZ(C2194621Ao5.LIZ(this).LIZ);
    }

    public String getPreviewVid() {
        return this.track.getPreview().getVid();
    }

    public final boolean isHighlightOnly() {
        if (this.onlyHighlight && this.track.getHighlight() != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public Long getChorusStartTime() {
        C2198471AuI c2198471AuILIZJ;
        if (!C2194531Anw.LJIJ(this) || (c2198471AuILIZJ = C2194531Anw.LIZJ(this)) == null) {
            return null;
        }
        return Long.valueOf(c2198471AuILIZJ.LIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public String getGroupDownloadLevel() {
        Track track = this.track;
        Intrinsics.checkNotNullParameter(track, "<this>");
        if (track.getOnlyVipDownload()) {
            return "pay";
        }
        return FreeBox.TYPE;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public String getGroupPlayableLevel() {
        Track track = this.track;
        Intrinsics.checkNotNullParameter(track, "<this>");
        if (track.getOnlyVipPlayable()) {
            return "pay";
        }
        return FreeBox.TYPE;
    }

    public final long getHighLightEndTime() {
        NetTrackHighlight highlight;
        if (!this.onlyHighlight || (highlight = this.track.getHighlight()) == null) {
            return 0L;
        }
        return highlight.getEnd();
    }

    public final long getHighLightStartTime() {
        NetTrackHighlight highlight;
        if (!this.onlyHighlight || (highlight = this.track.getHighlight()) == null) {
            return 0L;
        }
        return highlight.getStart();
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public Pair<String, String> getVidAndUrlPlayerInfoDelegate() {
        PlayerInfo playerInfoLJIIJJI = C2194531Anw.LJIIJJI(this);
        if (playerInfoLJIIJJI != null) {
            return TuplesKt.to(playerInfoLJIIJJI.getMediaId(), playerInfoLJIIJJI.getUrlPlayerInfo());
        }
        return null;
    }

    public boolean hasLyrics() {
        TrackLyric trackLyric;
        String lyric;
        if (this.track.getInstrumental() || (trackLyric = this.track.getTrackLyric()) == null || (lyric = trackLyric.getLyric()) == null || lyric.length() == 0) {
            return false;
        }
        return true;
    }

    public TrackPlayable copy() {
        TrackPlayable trackPlayable = new TrackPlayable(this.track.clone(), -1L);
        trackPlayable.setDebug(getDebug());
        trackPlayable.setRequestId(getRequestId());
        trackPlayable.setRequestType(getRequestType());
        trackPlayable.setFeedSessionId(getFeedSessionId());
        trackPlayable.onlyHighlight = this.onlyHighlight;
        trackPlayable.setSceneName(getSceneName());
        trackPlayable.setSubSceneName(getSubSceneName());
        return trackPlayable;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public List<String> getArtistUserIds() {
        String id;
        ArrayList<NetArtistLink> artists = this.track.getArtists();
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
    public String getGroupPaymentLevel() {
        Track track = this.track;
        if (track != null) {
            if (track.getDigitalTrackInfo() != null) {
                return "4.0";
            }
            if (track.getOnlyVipPlayable()) {
                return UPnP.VERSION;
            }
            if (track.getOnlyVipDownload()) {
                return "2.0";
            }
            return "1.0";
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public Observable<VideoModel> getPlayInfoRequestDelegate() {
        C2194861AoT c2194861AoT = LunaRepository.LIZ;
        Observable<VideoModel> map = LunaRepository.LJIIIIZZ(this.track, null, "guide_use_default").map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(192), 23));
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

    public final void setOnlyHighlight(boolean z) {
        this.onlyHighlight = z;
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
        this.track.setInPlayable(z);
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public void setSourceQueue(String str) {
        this.track.setSourceQueue(str);
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public void onNewDurationReported(long j) {
        Track track = this.track;
        track.setPlayedMills(track.getPlayedMills() + ((int) j));
    }

    public final boolean setHighlightOnly(boolean z) {
        if (this.track.getHighlight() == null) {
            return false;
        }
        this.onlyHighlight = z;
        return true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TrackPlayable)) {
            return false;
        }
        return Intrinsics.areEqual(this.track, ((TrackPlayable) obj).track);
    }

    public TrackPlayable(Track track, long j) {
        Intrinsics.checkNotNullParameter(track, "track");
        this.track = track;
        this.fetchedDate = j;
        this.lunaPreviewInfoStruct = new MusicPreviewInfoStruct();
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public String fetchCoverUrl(Integer num, Integer num2) {
        String formatUri;
        UrlInfo urlCover = this.track.getAlbum().getUrlCover();
        if (urlCover == null || (formatUri = urlCover.getFormatUri(new C2370061HjN())) == null) {
            return "";
        }
        return formatUri;
    }

    @Override // com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable
    public IPlayable fillRequestInfo(String str, String str2, String str3) {
        setRequestId(str);
        setRequestType(str2);
        setFeedSessionId(str3);
        return this;
    }
}
