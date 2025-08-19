package com.ss.android.ugc.aweme.apibean.miniluna.idl;

import com.ss.android.ugc.aweme.external.CommentParams;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.music.model.MusicPreviewInfoStruct;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoModel;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Pair;

/* loaded from: classes42.dex */
public interface IPlayable {
    Track MaybeGetTrack();

    String fetchCoverUrl(Integer num, Integer num2);

    IPlayable fillRequestInfo(String str, String str2, String str3);

    List<String> getArtistIds();

    List<String> getArtistUserIds();

    Long getChorusStartTime();

    Integer getDurationBeforeChange();

    long getFetchedDate();

    String getGroupDownloadLevel();

    String getGroupPaymentLevel();

    String getGroupPlayableLevel();

    CommentParams getInsertCommentParams();

    boolean getIsPreviewDelegate();

    MusicPreviewInfoStruct getLunaPreviewInfoStruct();

    NetMediaType getNetMediaType();

    String getOriginalID();

    int getPlayDuration();

    String getPlayId();

    Observable<VideoModel> getPlayInfoRequestDelegate();

    Resolution getPlayResolutionDelegate();

    PlayType getPlayType();

    String getPlayableId();

    int getPlayedTime();

    Long getPlayerInfoExpireTimeDelegate();

    boolean getPlayerInfoIsExpiredDelegate();

    VideoModel getPlayerInfoVideoModelDelegate();

    Quality getPreloadQuality();

    String getRequestId();

    String getSceneName();

    String getSourceQueue();

    Integer getStartPlaybackTime();

    long getStatus();

    String getSubSceneName();

    Pair<String, String> getVidAndUrlPlayerInfoDelegate();

    boolean isInPlaylist();

    void onNewDurationReported(long j);

    void setFeedSessionId(String str);

    void setFetchedDate(long j);

    void setInPlaylist(boolean z);

    void setInsertCommentParams(CommentParams commentParams);

    void setPreloadQuality(Quality quality);

    void setRequestId(String str);

    void setRequestType(String str);

    void setSceneName(String str);

    void setSourceQueue(String str);

    void setSubSceneName(String str);
}
