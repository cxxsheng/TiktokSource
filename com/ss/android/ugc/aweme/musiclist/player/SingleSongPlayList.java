package com.ss.android.ugc.aweme.musiclist.player;

import X.C2188101AdZ;
import X.C2189241AfP;
import X.C2194581Ao1;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import io.reactivex.Observable;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SingleSongPlayList extends DspPlaylist {
    public final C2194581Ao1 LJIIJ;
    public final C2188101AdZ LJIIJJI;
    public boolean LJIIL;
    public PlayMode LJIILIIL;
    public C2189241AfP LJIILJJIL;
    public final Lazy LJIILL;
    public int LJIILLIIL;

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final DspDataLoader LJI() {
        return this.LJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final PlayMode LJIIIZ() {
        return this.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final C2189241AfP LJIIJJI() {
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC2195061Aon
    public final int getCurrentIndex() {
        return this.LJIILLIIL;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist, X.InterfaceC2195061Aon
    public final boolean getHasMore() {
        return this.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist, X.InterfaceC2195061Aon
    public final String getId() {
        return this.LJIIJ.getId();
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final CopyOnWriteArrayList<C2194581Ao1> LJII() {
        return (CopyOnWriteArrayList) this.LJIILL.getValue();
    }

    @Override // X.InterfaceC2195061Aon
    public final void LIZ(int i) {
        this.LJIILLIIL = i;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist, X.InterfaceC2195061Aon
    public final void setHasMore(boolean z) {
        this.LJIIL = z;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final void LJIILL(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "<set-?>");
        this.LJIILIIL = playMode;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1AdZ] */
    public SingleSongPlayList(C2194581Ao1 mDataSource) {
        Intrinsics.checkNotNullParameter(mDataSource, "mDataSource");
        this.LJIIJ = mDataSource;
        this.LJIIJJI = new DspDataLoader() { // from class: X.1AdZ
            @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader
            public final Observable<List<C2194581Ao1>> LIZIZ(C2188001AdP param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Observable<List<C2194581Ao1>> observableJust = Observable.just(this.LJ.LJII());
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }

            @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader
            public final Observable<List<C2194581Ao1>> LIZJ(C2188001AdP param) {
                Intrinsics.checkNotNullParameter(param, "param");
                LIZ().onNext(CollectionsKt__CollectionsKt.emptyList());
                Observable<List<C2194581Ao1>> observableJust = Observable.just(CollectionsKt__CollectionsKt.emptyList());
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        };
        this.LJIILIIL = PlayMode.SINGLE_LOOP;
        this.LJIILJJIL = C2189241AfP.LJIIIIZZ;
        this.LJIILL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS877S0100000_46(this, 933));
    }
}
