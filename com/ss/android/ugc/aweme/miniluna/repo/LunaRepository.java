package com.ss.android.ugc.aweme.miniluna.repo;

import X.AbstractC2195321ApD;
import X.C2190561AhX;
import X.C2190801Ahv;
import X.C2194861AoT;
import X.C2194961Aod;
import X.C2198121Atj;
import X.C2198151Atm;
import Y.AFunctionS477S0100000_46;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniluna.api.IMusicLunaApi;
import com.ss.android.ugc.aweme.miniluna.api.TrackAndVideoApi;
import com.ss.android.ugc.aweme.miniluna.idl.base.StatusInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.GetTrackResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetLyricsLanguage;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetPlayerInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrackAnchor;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrackLyric;
import com.ss.android.ugc.aweme.miniluna.idl.media.PlayerInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackLyric;
import com.ss.android.ugc.aweme.miniluna.idl.media.Video;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.GetCreatedPlaylistsResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.GetMixCollectionResponse;
import com.ss.android.ugc.aweme.miniluna.playlist.PlayListDetailScene;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.functions.BiFunction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.AFLambdaS460S0000000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LunaRepository {
    public static final C2194861AoT LIZ = new AbstractC2195321ApD() { // from class: X.1AoT
        public final List<AbstractC2195321ApD> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC2195321ApD[]{new AbstractC2195321ApD() { // from class: X.1Aob
            @Override // X.AbstractC2195321ApD
            public final void LIZ(Track track, GetTrackResponse serverData) {
                PlayerInfo playerInfoLIZ;
                Intrinsics.checkNotNullParameter(track, "track");
                Intrinsics.checkNotNullParameter(serverData, "serverData");
                NetPlayerInfo netPlayerInfoLJJLJLI = serverData.LJJLJLI();
                if (netPlayerInfoLJJLJLI != null) {
                    playerInfoLIZ = C2199761AwN.LIZ(netPlayerInfoLJJLJLI);
                } else {
                    playerInfoLIZ = null;
                }
                track.setPlayerInfo(playerInfoLIZ);
            }
        }, new AbstractC2195321ApD() { // from class: X.1Aty
            @Override // X.AbstractC2195321ApD
            public final void LIZ(Track track, GetTrackResponse serverData) {
                Intrinsics.checkNotNullParameter(track, "track");
                Intrinsics.checkNotNullParameter(serverData, "serverData");
                NetTrackLyric netTrackLyricLJJLIIIJLLLLLLLZ = serverData.LJJLIIIJLLLLLLLZ();
                if (netTrackLyricLJJLIIIJLLLLLLLZ != null) {
                    track.setTrackLyric(LIZIZ(netTrackLyricLJJLIIIJLLLLLLLZ, track.getId()));
                    return;
                }
                TrackLyric trackLyric = new TrackLyric();
                trackLyric.setLyric("");
                trackLyric.setLangTranslations(new ArrayMap());
                track.setTrackLyric(trackLyric);
                new IllegalStateException("no lyric in response as expected");
            }

            public static TrackLyric LIZIZ(NetTrackLyric netTrackLyric, String str) {
                TrackLyric trackLyric = new TrackLyric();
                trackLyric.setTrackId(str);
                trackLyric.setTime(System.currentTimeMillis());
                trackLyric.setId(netTrackLyric.getId());
                trackLyric.setOriginalLyricLang(netTrackLyric.getLang());
                trackLyric.setType(netTrackLyric.getType());
                String content = netTrackLyric.getContent();
                if (content == null) {
                    content = "";
                }
                trackLyric.setLyric(content);
                trackLyric.setLyricContributor(netTrackLyric.getLyricContributor());
                ArrayMap arrayMap = new ArrayMap();
                Map<String, NetTrackLyric> langTranslations = netTrackLyric.getLangTranslations();
                if (langTranslations != null) {
                    for (Map.Entry<String, NetTrackLyric> entry : langTranslations.entrySet()) {
                        C2198291Au0 c2198291Au0 = NetLyricsLanguage.Companion;
                        String key = entry.getKey();
                        c2198291Au0.getClass();
                        NetLyricsLanguage[] netLyricsLanguageArrValues = NetLyricsLanguage.values();
                        int length = netLyricsLanguageArrValues.length;
                        int i = 0;
                        while (true) {
                            if (i < length) {
                                NetLyricsLanguage netLyricsLanguage = netLyricsLanguageArrValues[i];
                                if (Intrinsics.areEqual(netLyricsLanguage.getValue(), key)) {
                                    NetTrackLyric value = entry.getValue();
                                    if (value != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(arrayMap, netLyricsLanguage, LIZIZ(value, str));
                                    }
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                }
                trackLyric.setLangTranslations(arrayMap);
                return trackLyric;
            }
        }, new AbstractC2195321ApD() { // from class: X.1Aoa
            @Override // X.AbstractC2195321ApD
            public final void LIZ(Track track, GetTrackResponse serverData) {
                int iIntValue;
                String logId;
                Intrinsics.checkNotNullParameter(track, "track");
                Intrinsics.checkNotNullParameter(serverData, "serverData");
                Integer numLJJLIIJ = serverData.LJJLIIJ();
                if (numLJJLIIJ != null) {
                    iIntValue = numLJJLIIJ.intValue();
                } else {
                    iIntValue = -1;
                }
                track.setPreRiskResult(iIntValue);
                StatusInfo statusInfo = serverData.getStatusInfo();
                if (statusInfo != null) {
                    logId = statusInfo.getLogId();
                } else {
                    logId = null;
                }
                track.setPreMcheckLogId(logId);
            }
        }, new AbstractC2195321ApD() { // from class: X.1Aog
            @Override // X.AbstractC2195321ApD
            public final void LIZ(Track track, GetTrackResponse serverData) {
                Intrinsics.checkNotNullParameter(track, "track");
                Intrinsics.checkNotNullParameter(serverData, "serverData");
                track.setExpireAt(serverData.LJJLIIIJLJLI());
            }
        }});

        @Override // X.AbstractC2195321ApD
        public final void LIZ(Track track, GetTrackResponse serverData) {
            NetTrackAnchor netTrackAnchorLIZIZ;
            Intrinsics.checkNotNullParameter(track, "track");
            Intrinsics.checkNotNullParameter(serverData, "serverData");
            NetTrack netTrackLJJLJ = serverData.LJJLJ();
            if (netTrackLJJLJ != null) {
                NetTrackAnchor miniLunaAnchor = track.getMiniLunaAnchor();
                C2195151Aow miniLunaFeature = netTrackLJJLJ.getMiniLunaFeature();
                if (miniLunaFeature != null) {
                    netTrackAnchorLIZIZ = miniLunaFeature.LIZIZ();
                } else {
                    netTrackAnchorLIZIZ = null;
                }
                boolean z = !Intrinsics.areEqual(miniLunaAnchor, netTrackAnchorLIZIZ);
                C2194561Anz.LIZ(netTrackLJJLJ, track, null);
                if (z) {
                    EventBusWrapper.post(new C2193611AmS(track));
                }
            }
            Iterator<T> it = this.LIZ.iterator();
            while (it.hasNext()) {
                ((AbstractC2195321ApD) it.next()).LIZ(track, serverData);
            }
        }
    };
    public static final C2194961Aod LIZIZ = new C2194961Aod();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PlaylistFetchType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PlaylistFetchType[] $VALUES;
        public static final PlaylistFetchType AI;
        public static final PlaylistFetchType MY_COLLECT;
        public static final PlaylistFetchType MY_CREATED;
        public static final PlaylistFetchType OTHER_COLLECT;
        public static final PlaylistFetchType OTHER_CREATED;

        public static EnumEntries<PlaylistFetchType> getEntries() {
            return $ENTRIES;
        }

        public static PlaylistFetchType[] values() {
            return (PlaylistFetchType[]) $VALUES.clone();
        }

        static {
            PlaylistFetchType playlistFetchType = new PlaylistFetchType("MY_CREATED", 0);
            MY_CREATED = playlistFetchType;
            PlaylistFetchType playlistFetchType2 = new PlaylistFetchType("MY_COLLECT", 1);
            MY_COLLECT = playlistFetchType2;
            PlaylistFetchType playlistFetchType3 = new PlaylistFetchType("OTHER_CREATED", 2);
            OTHER_CREATED = playlistFetchType3;
            PlaylistFetchType playlistFetchType4 = new PlaylistFetchType("OTHER_COLLECT", 3);
            OTHER_COLLECT = playlistFetchType4;
            PlaylistFetchType playlistFetchType5 = new PlaylistFetchType("AI", 4);
            AI = playlistFetchType5;
            PlaylistFetchType[] playlistFetchTypeArr = {playlistFetchType, playlistFetchType2, playlistFetchType3, playlistFetchType4, playlistFetchType5};
            $VALUES = playlistFetchTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(playlistFetchTypeArr);
        }

        public static PlaylistFetchType valueOf(String str) {
            return (PlaylistFetchType) Enum.valueOf(PlaylistFetchType.class, str);
        }

        public PlaylistFetchType(String str, int i) {
        }
    }

    public static Observable LIZ(String secUID) {
        Intrinsics.checkNotNullParameter(secUID, "secUID");
        C2190801Ahv.LIZ("客态歌单列表预览", true);
        IMusicLunaApi iMusicLunaApi = C2198121Atj.LIZ;
        Observable<GetCreatedPlaylistsResponse> userCreatedPlaylists = iMusicLunaApi.getUserCreatedPlaylists(secUID, "0", 10);
        Observable<GetMixCollectionResponse> userMixedCollections = iMusicLunaApi.getUserMixedCollections(secUID, "0", 10);
        final AFLambdaS460S0000000_46 aFLambdaS460S0000000_46 = AFLambdaS460S0000000_46.get$arr$(6);
        Observable observableZip = Observable.zip(userCreatedPlaylists, userMixedCollections, new BiFunction(aFLambdaS460S0000000_46) { // from class: X.1Ahn
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS460S0000000_46, "function");
                this.LIZ = aFLambdaS460S0000000_46;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableZip, "zip(...)");
        return observableZip;
    }

    public static Observable LIZJ(String str) {
        C2190801Ahv.LIZ("主态创建歌单列表", true);
        Observable<R> map = C2198121Atj.LIZ.getMyCreatedPlaylists(str, 10).map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(199), 24));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static Observable LJII(String playlistId) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Observable<R> map = C2198121Atj.LIZ.getPlaylistDetail(new IMusicLunaApi.GetPlaylistDetailRequest(playlistId, "0", 1000, true, null, null, false, null, 0, null)).map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(203), 24));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static Observable LJIIIZ(Video video) {
        Intrinsics.checkNotNullParameter(video, "video");
        String videoId = video.getVideoId();
        NetMediaType netMediaType = NetMediaType.UGC_VIDEO;
        Intrinsics.checkNotNullParameter(netMediaType, "default");
        NetMediaType type = video.getType();
        if (type != null) {
            netMediaType = type;
        }
        Observable<R> map = C2198151Atm.LIZ.getVideoResponse(new TrackAndVideoApi.GetVideosParam(videoId, netMediaType.getServerValue())).map(new AFunctionS477S0100000_46(new ALambdaS930S0100000_46(video, 554), 24));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static Observable LIZLLL(int i, long j, String str) {
        C2190801Ahv.LIZ("客态收藏歌曲列表", true);
        Observable<R> map = C2198121Atj.LIZ.getPlaylistDetail(new IMusicLunaApi.GetPlaylistDetailRequest(null, String.valueOf(j), Integer.valueOf(i), false, str, 4, false, null, 0, null)).map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(CameraPositionSearchWaitTime.DEFAULT), 24));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static Observable LJIIIIZZ(Track cachedTrack, String str, String showCoverLunaAnchorScene) {
        Intrinsics.checkNotNullParameter(cachedTrack, "cachedTrack");
        Intrinsics.checkNotNullParameter(showCoverLunaAnchorScene, "showCoverLunaAnchorScene");
        String showCoverLunaAnchorScene2 = cachedTrack.getShowCoverLunaAnchorScene();
        if (showCoverLunaAnchorScene2 != null && showCoverLunaAnchorScene2.length() > 0) {
            showCoverLunaAnchorScene = showCoverLunaAnchorScene2;
        }
        String id = cachedTrack.getId();
        NetMediaType mediaType = cachedTrack.getMediaType();
        if (mediaType == null) {
            mediaType = NetMediaType.TRACK;
        }
        String serverValue = mediaType.getServerValue();
        if (str == null) {
            str = "";
        }
        Observable<R> map = C2198151Atm.LIZ.getTrackResponse(new TrackAndVideoApi.GetTracksParam(id, serverValue, str, showCoverLunaAnchorScene)).map(new AFunctionS477S0100000_46(new ALambdaS930S0100000_46(cachedTrack, 553), 24));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static Observable LJ(Integer num, String playlistId, String secUid, List list) {
        int iIntValue;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        IMusicLunaApi iMusicLunaApi = C2198121Atj.LIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new NetMedia((String) it.next(), NetMediaType.TRACK));
            }
        } else {
            arrayList = null;
        }
        Observable<R> map = iMusicLunaApi.getPlaylistDetail(new IMusicLunaApi.GetPlaylistDetailRequest(playlistId, "0", numValueOf, false, secUid, null, false, null, 0, arrayList)).map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(201), 24));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static Observable LIZIZ(PlaylistFetchType fetchType, String secUID, String str, int i) {
        Intrinsics.checkNotNullParameter(fetchType, "fetchType");
        Intrinsics.checkNotNullParameter(secUID, "secUID");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("歌单列表-");
        sb.append(fetchType);
        C2190801Ahv.LIZ(StringBuilderCache.release(sb), true);
        int i2 = C2190561AhX.LIZ[fetchType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            Observable<R> map = C2198121Atj.LIZ.getRecommendPlayList().map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(198), 24));
                            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                            return map;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    Observable<R> map2 = C2198121Atj.LIZ.getUserMixedCollections(secUID, str, i).map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(197), 24));
                    Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
                    return map2;
                }
                Observable<R> map3 = C2198121Atj.LIZ.getUserCreatedPlaylists(secUID, str, i).map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(196), 24));
                Intrinsics.checkNotNullExpressionValue(map3, "map(...)");
                return map3;
            }
            Observable<R> map4 = C2198121Atj.LIZ.getMyMixedCollections(str, i).map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(195), 24));
            Intrinsics.checkNotNullExpressionValue(map4, "map(...)");
            return map4;
        }
        Observable<R> map5 = C2198121Atj.LIZ.getMyCreatedPlaylists(str, i).map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(194), 24));
        Intrinsics.checkNotNullExpressionValue(map5, "map(...)");
        return map5;
    }

    public static Observable LJFF(String str, int i, boolean z, long j, int i2, String secUserId, List list, PlayListDetailScene scene, List list2) {
        IMusicLunaApi.FeedPlaylistTrigger feedPlaylistTrigger;
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        IMusicLunaApi iMusicLunaApi = C2198121Atj.LIZ;
        String strValueOf = String.valueOf(j);
        Integer numValueOf = Integer.valueOf(i2);
        Integer numValueOf2 = Integer.valueOf(i);
        if (list != null) {
            feedPlaylistTrigger = new IMusicLunaApi.FeedPlaylistTrigger(list);
        } else {
            feedPlaylistTrigger = null;
        }
        Observable<R> map = iMusicLunaApi.getPlaylistDetail(new IMusicLunaApi.GetPlaylistDetailRequest(str, strValueOf, numValueOf, z, secUserId, numValueOf2, false, feedPlaylistTrigger, scene.getValue(), list2)).map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(202), 24));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
