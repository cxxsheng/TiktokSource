package com.ss.android.ugc.aweme.dsp.playlist.dispatch;

import X.C2195511ApW;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS126S1200000_46;
import kotlin.jvm.internal.ALambdaS170S1100000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS96S1000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicPlaylistChangeDispatcher {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(236));

    public static C2195511ApW LIZLLL() {
        return (C2195511ApW) LIZ.getValue();
    }

    public static void LIZJ(String playlistId) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        LIZLLL().LIZIZ(new ALambdaS96S1000000_46(playlistId, 12));
    }

    public static void LIZIZ(String playlistId, SongListInfo playlistHeadBean) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(playlistHeadBean, "playlistHeadBean");
        LIZLLL().LIZIZ(new ALambdaS170S1100000_46(playlistId, playlistHeadBean, 6));
    }

    public static void LIZ(String playlistId, SongListInfo songListInfo, PlaylistChangeActionEnum changeActionEnum) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
        Intrinsics.checkNotNullParameter(changeActionEnum, "changeActionEnum");
        if (Intrinsics.areEqual(playlistId, "kTempMusicPlaylistID")) {
            LIZLLL().LIZIZ(new ALambdaS518S0200000_46(songListInfo, changeActionEnum, 84));
        } else {
            LIZLLL().LIZIZ(new ALambdaS126S1200000_46(playlistId, songListInfo, changeActionEnum, 3));
        }
    }
}
