package com.ss.android.ugc.aweme.dsp.playerservice.playlist;

import X.C2188001AdP;
import X.C2189241AfP;
import X.C2189431Afi;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.InterfaceC2188581AeL;
import Y.AFunctionS477S0100000_46;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistWrapper;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class SongListPlaylist extends DspPlaylist {
    public int LJIIJ;
    public final C2189241AfP LJIIJJI;
    public PlayMode LJIIL;
    public String LJIILIIL;
    public int LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public long LJIIZILJ;
    public final int LJIJ;
    public final SongListPlaylist$dataLoader$1 LJIJI;

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public DspDataLoader LJI() {
        return this.LJIJI;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final PlayMode LJIIIZ() {
        return this.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final C2189241AfP LJIIJJI() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC2195061Aon
    public final int getCurrentIndex() {
        return this.LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist, X.InterfaceC2195061Aon
    public final String getId() {
        return this.LJIILIIL;
    }

    public SongListPlaylist() {
        this(0);
    }

    @Override // X.InterfaceC2195061Aon
    public final void LIZ(int i) {
        this.LJIIJ = i;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final void LJIILL(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "<set-?>");
        this.LJIIL = playMode;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.dsp.playerservice.playlist.SongListPlaylist$dataLoader$1] */
    public SongListPlaylist(int i) {
        this.LJIIJ = i;
        this.LJIIJJI = C2189241AfP.LJI;
        this.LJIIL = PlayMode.LIST_LOOP;
        this.LJIILIIL = "";
        this.LJIILLIIL = "";
        this.LJIJ = 202;
        this.LJIJI = new DspDataLoader() { // from class: com.ss.android.ugc.aweme.dsp.playerservice.playlist.SongListPlaylist$dataLoader$1
            @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader
            public final Observable<List<C2194581Ao1>> LIZIZ(C2188001AdP param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Observable<List<C2194581Ao1>> observableJust = Observable.just(this.LJ.LIZIZ);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }

            @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader
            public final Observable<List<C2194581Ao1>> LIZJ(C2188001AdP param) {
                Intrinsics.checkNotNullParameter(param, "param");
                SongListPlaylist songListPlaylist = this.LJ;
                if (!songListPlaylist.LIZ) {
                    LIZ().onNext(CollectionsKt__CollectionsKt.emptyList());
                    Observable<List<C2194581Ao1>> observableJust = Observable.just(CollectionsKt__CollectionsKt.emptyList());
                    Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                    return observableJust;
                }
                List<MusicPlaylistWrapper> list = MusicPlaylistDetailDataSource.LIZ;
                String str = songListPlaylist.LJIILIIL;
                Integer numValueOf = Integer.valueOf(songListPlaylist.LJIILJJIL);
                SongListPlaylist songListPlaylist2 = this.LJ;
                String str2 = songListPlaylist2.LJIILLIIL;
                Observable<List<C2194581Ao1>> map = MusicPlaylistDetailDataSource.LIZLLL(songListPlaylist2.LJIJ, songListPlaylist2.LJIIZILJ, str, numValueOf, str2, param.LJI).subscribeOn(Schedulers.io()).map(new AFunctionS477S0100000_46(new ALambdaS930S0100000_46(this.LJ, 255), 13)).map(new AFunctionS477S0100000_46(new ALambdaS518S0200000_46(this.LJ, this, 62), 13)).map(new AFunctionS477S0100000_46(new ALambdaS518S0200000_46(this.LJ, this, 63), 13));
                Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                return map;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final int LJIILIIL(C2194581Ao1 dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Iterator<C2194581Ao1> it = LIZIZ().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!Intrinsics.areEqual(dataSource.getId(), it.next().getId())) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final boolean LJIILJJIL(C2194581Ao1 dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if (!this.LIZ) {
            return false;
        }
        Iterator<C2194581Ao1> it = this.LIZIZ.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(dataSource.getId(), it.next().getId())) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (this.LIZIZ.size() - i > 3) {
            return false;
        }
        return true;
    }

    public final void LJIIZILJ(String playlistId, boolean z, long j, List dataList) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        if (Intrinsics.areEqual(this.LJIILIIL, playlistId) && !dataList.isEmpty()) {
            setHasMore(z);
            int i = this.LJIILJJIL;
            ArrayList arrayList = new ArrayList();
            for (Object obj : dataList) {
                if (((MusicPlaylistWrapper) obj).getData() instanceof C2194521Anv) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object data = ((MusicPlaylistWrapper) it.next()).getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDDataSource");
                arrayList2.add(data);
            }
            C2189431Afi.LIZIZ(this, i, arrayList2, true);
            InterfaceC2188581AeL interfaceC2188581AeL = this.LJIIIZ;
            if (interfaceC2188581AeL != null) {
                interfaceC2188581AeL.LIZ(this.LIZ);
            }
            this.LJIIZILJ = j;
        }
    }
}
