package com.ss.android.ugc.aweme.dsp.playerservice.playlist;

import X.C2188001AdP;
import X.C2189241AfP;
import X.C2194581Ao1;
import Y.AFunctionS477S0100000_46;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RecommendPlaylist extends DspPlaylist {
    public final String LJIIJ;
    public int LJIIJJI;
    public PlayMode LJIIL;
    public C2189241AfP LJIILIIL;
    public final RecommendDataLoader LJIILJJIL;

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final DspDataLoader LJI() {
        return this.LJIILJJIL;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final PlayMode LJIIIZ() {
        return this.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final C2189241AfP LJIIJJI() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC2195061Aon
    public final int getCurrentIndex() {
        return this.LJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist, X.InterfaceC2195061Aon
    public final String getId() {
        return this.LJIIJ;
    }

    public RecommendPlaylist() {
        PlayMode playMode = PlayMode.LIST_LOOP;
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        this.LJIIJ = "";
        this.LJIIJJI = 0;
        this.LJIIL = playMode;
        this.LJIILIIL = C2189241AfP.LIZJ;
        this.LJIILJJIL = new RecommendDataLoader();
    }

    @Override // X.InterfaceC2195061Aon
    public final void LIZ(int i) {
        this.LJIIJJI = i;
    }

    public final class RecommendDataLoader extends DspDataLoader {
        public RecommendDataLoader() {
        }

        @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader
        public final Observable<List<C2194581Ao1>> LIZIZ(C2188001AdP param) {
            Intrinsics.checkNotNullParameter(param, "param");
            int size = RecommendPlaylist.this.LIZIZ.size();
            int i = param.LIZ;
            if (size >= i) {
                Observable<List<C2194581Ao1>> observableJust = Observable.just(RecommendPlaylist.this.LIZIZ);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
            Lazy lazy = CommonRepo.LIZ;
            Integer numValueOf = Integer.valueOf(i);
            DspScene dspScene = param.LIZIZ;
            if (dspScene == null) {
                dspScene = DspScene.UNKNOWN;
            }
            Observable<List<C2194581Ao1>> map = CommonRepo.LIZ(numValueOf, dspScene, RecommendPlaylist.this.LJIILIIL, "", param.LJ, param.LJFF, param.LJI).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS477S0100000_46(new ALambdaS268S0300000_46(RecommendPlaylist.this, this, param, 6), 12));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            return map;
        }

        @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader
        public final Observable<List<C2194581Ao1>> LIZJ(C2188001AdP param) {
            Intrinsics.checkNotNullParameter(param, "param");
            if (!RecommendPlaylist.this.LIZ) {
                LIZ().onNext(CollectionsKt__CollectionsKt.emptyList());
                Observable<List<C2194581Ao1>> observableJust = Observable.just(new ArrayList());
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
            Lazy lazy = CommonRepo.LIZ;
            Integer numValueOf = Integer.valueOf(param.LIZ);
            DspScene dspScene = param.LIZIZ;
            if (dspScene == null) {
                dspScene = DspScene.UNKNOWN;
            }
            Observable<List<C2194581Ao1>> map = CommonRepo.LIZ(numValueOf, dspScene, RecommendPlaylist.this.LJIILIIL, param.LIZJ, param.LJ, param.LJFF, param.LJI).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS477S0100000_46(new ALambdaS268S0300000_46(RecommendPlaylist.this, param, this, 7), 12));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            return map;
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final void LJIILL(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "<set-?>");
        this.LJIIL = playMode;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final boolean LJIILJJIL(C2194581Ao1 dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if (this.LIZIZ.size() - LJIILIIL(dataSource) <= 3) {
            return true;
        }
        return false;
    }
}
