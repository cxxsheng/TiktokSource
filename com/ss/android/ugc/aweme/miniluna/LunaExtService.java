package com.ss.android.ugc.aweme.miniluna;

import X.C2189241AfP;
import X.C2191071AiM;
import X.C2191691AjM;
import X.C2194531Anw;
import X.C2194561Anz;
import X.C2370051HjM;
import android.content.Context;
import android.util.AttributeSet;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.dsp.ILunaExtService;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarView;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetFeedItem;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.wsservice.MiniLunaWsService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LunaExtService implements ILunaExtService {
    public static LunaExtService LJ() {
        return new LunaExtService();
    }

    @Override // com.ss.android.ugc.aweme.dsp.ILunaExtService
    public final void initLunaWsService() {
        MiniLunaWsService.a.getClass();
        C2191691AjM.LIZ();
    }

    public static ILunaExtService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILunaExtService.class, false);
        if (serviceFromMap != null) {
            return (ILunaExtService) serviceFromMap;
        }
        return new LunaExtService();
    }

    @Override // com.ss.android.ugc.aweme.dsp.ILunaExtService
    public final String LIZIZ(Track track) {
        String formatUri;
        Intrinsics.checkNotNullParameter(track, "track");
        UrlInfo urlCover = track.getAlbum().getUrlCover();
        if (urlCover == null || (formatUri = urlCover.getFormatUri(new C2370051HjM())) == null) {
            return "";
        }
        return formatUri;
    }

    @Override // com.ss.android.ugc.aweme.dsp.ILunaExtService
    public final MDLunaDataSource getMDLunaDataSource(Track track) {
        Intrinsics.checkNotNullParameter(track, "track");
        TrackPlayable trackPlayable = new TrackPlayable(track, -1L);
        trackPlayable.setHighlightOnly(true);
        trackPlayable.setRequestId(track.getRequestId());
        trackPlayable.setSceneName(track.getSceneName());
        C2189241AfP c2189241AfP = C2189241AfP.LIZJ;
        return C2194531Anw.LIZIZ(trackPlayable, C2189241AfP.LJII, null);
    }

    @Override // com.ss.android.ugc.aweme.dsp.ILunaExtService
    public final Track getTrack(NetTrack netTrack, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(netTrack, "netTrack");
        Track track = new Track();
        C2194561Anz.LIZ(netTrack, track, map);
        return track;
    }

    @Override // com.ss.android.ugc.aweme.dsp.ILunaExtService
    public final MDLunaDataSource LIZJ(NetFeedItem feedItem, String requestId, C2189241AfP playlistType) {
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(playlistType, "playlistType");
        TrackPlayable trackPlayableLIZ = C2191071AiM.LIZ(feedItem, requestId);
        if (trackPlayableLIZ == null) {
            return null;
        }
        return C2194531Anw.LIZIZ(trackPlayableLIZ, playlistType, null);
    }

    @Override // com.ss.android.ugc.aweme.dsp.ILunaExtService
    public final MinibarView LIZ(Context context, AttributeSet attributeSet, int i, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        MinibarView minibarView = new MinibarView(context, attributeSet, i);
        if (num != null) {
            minibarView.setBackGroundColor(num.intValue());
        }
        return minibarView;
    }
}
