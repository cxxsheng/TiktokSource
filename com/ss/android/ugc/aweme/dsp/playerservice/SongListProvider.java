package com.ss.android.ugc.aweme.dsp.playerservice;

import X.C2188001AdP;
import X.C2189281AfT;
import X.C2194581Ao1;
import X.C2201091AyW;
import Y.AFunctionS477S0100000_46;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.SearchSongListPlayList$dataLoader$1;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.SongListPlaylist;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistWrapper;
import com.ss.android.ugc.aweme.musiclist.ISongListProvider;
import io.reactivex.Observable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SongListProvider implements ISongListProvider {
    public static SongListProvider LIZ() {
        return new SongListProvider();
    }

    @Override // com.ss.android.ugc.aweme.musiclist.ISongListProvider
    public final DspPlaylist createLunaSongListPlaylist(String playListId) {
        Intrinsics.checkNotNullParameter(playListId, "playListId");
        SongListPlaylist songListPlaylist = new SongListPlaylist() { // from class: X.1AfT
            public final SearchSongListPlayList$dataLoader$1 LJIJJ = new DspDataLoader() { // from class: com.ss.android.ugc.aweme.dsp.playerservice.playlist.SearchSongListPlayList$dataLoader$1
                @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader
                public final Observable<List<C2194581Ao1>> LIZIZ(C2188001AdP param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Observable map = LIZJ(param).map(new AFunctionS477S0100000_46(new ALambdaS930S0100000_46(this.LJ, 253), 14));
                    Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                    return map;
                }

                @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader
                public final Observable<List<C2194581Ao1>> LIZJ(C2188001AdP param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (!this.LJ.LIZ) {
                        LIZ().onNext(CollectionsKt__CollectionsKt.emptyList());
                        Observable<List<C2194581Ao1>> observableJust = Observable.just(CollectionsKt__CollectionsKt.emptyList());
                        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                        return observableJust;
                    }
                    C2201091AyW c2201091AyW = new C2201091AyW(3);
                    List<MusicPlaylistWrapper> list = MusicPlaylistDetailDataSource.LIZ;
                    C2189281AfT c2189281AfT = this.LJ;
                    String str = c2189281AfT.LJIILIIL;
                    Integer numValueOf = Integer.valueOf(c2189281AfT.LJIILJJIL);
                    C2189281AfT c2189281AfT2 = this.LJ;
                    String str2 = c2189281AfT2.LJIILLIIL;
                    Observable<List<C2194581Ao1>> map = RxExtKt.io2main(MusicPlaylistDetailDataSource.LIZLLL(c2189281AfT2.LJIJ, c2189281AfT2.LJIIZILJ, str, numValueOf, str2, param.LJI)).map(new AFunctionS477S0100000_46(new ALambdaS930S0100000_46(this.LJ, 254), 14)).retryWhen(c2201091AyW).map(new AFunctionS477S0100000_46(new ALambdaS518S0200000_46(this.LJ, this, 61), 14));
                    Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                    return map;
                }
            };

            @Override // com.ss.android.ugc.aweme.dsp.playerservice.playlist.SongListPlaylist, com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
            public final DspDataLoader LJI() {
                return this.LJIJJ;
            }
        };
        songListPlaylist.LJIILIIL = playListId;
        return songListPlaylist;
    }
}
