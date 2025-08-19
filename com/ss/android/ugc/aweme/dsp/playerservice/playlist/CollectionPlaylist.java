package com.ss.android.ugc.aweme.dsp.playerservice.playlist;

import X.C2188001AdP;
import X.C2188401Ae3;
import X.C2189241AfP;
import X.C2194581Ao1;
import X.C2194861AoT;
import X.C807740Vfd;
import Y.AConsumerS133S0100000_46;
import Y.AFunctionS477S0100000_46;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.miniluna.repo.LunaRepository;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes42.dex */
public class CollectionPlaylist extends DspPlaylist {
    public final String LJIIJ;
    public int LJIIJJI;
    public PlayMode LJIIL;
    public final C2189241AfP LJIILIIL;
    public final CollectionDataLoader LJIILJJIL;

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final DspDataLoader LJI() {
        return this.LJIILJJIL;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public PlayMode LJIIIZ() {
        return this.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public C2189241AfP LJIIJJI() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC2195061Aon
    public int getCurrentIndex() {
        return this.LJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist, X.InterfaceC2195061Aon
    public String getId() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC2195061Aon
    public void LIZ(int i) {
        this.LJIIJJI = i;
    }

    public final class CollectionDataLoader extends DspDataLoader {
        public CollectionDataLoader() {
        }

        @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader
        public final Observable<List<C2194581Ao1>> LIZIZ(C2188001AdP param) {
            Intrinsics.checkNotNullParameter(param, "param");
            Observable<List<C2194581Ao1>> observableJust = Observable.just(CollectionPlaylist.this.LIZIZ);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }

        @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader
        public final Observable<List<C2194581Ao1>> LIZJ(C2188001AdP param) {
            int iIntValue;
            Observable observableLJIIIIZZ;
            long jLongValue;
            Intrinsics.checkNotNullParameter(param, "param");
            CollectionPlaylist collectionPlaylist = CollectionPlaylist.this;
            if (!collectionPlaylist.LIZ) {
                LIZ().onNext(CollectionsKt__CollectionsKt.emptyList());
                Observable<List<C2194581Ao1>> observableJust = Observable.just(CollectionsKt__CollectionsKt.emptyList());
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
            if (collectionPlaylist.LJIIL()) {
                C2194861AoT c2194861AoT = LunaRepository.LIZ;
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(this.LIZIZ.LIZ);
                if (longOrNull != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                observableLJIIIIZZ = LunaRepository.LIZLLL(C807740Vfd.LIZ().LJIILLIIL(), jLongValue, param.LIZLLL);
            } else {
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(this.LIZIZ.LIZ);
                if (intOrNull != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = 0;
                }
                observableLJIIIIZZ = DspRepository.LJIIIIZZ(iIntValue, C2188401Ae3.LIZ(), param.LIZLLL, false, 0, 24);
            }
            Observable<List<C2194581Ao1>> map = observableLJIIIIZZ.subscribeOn(Schedulers.io()).doOnNext(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(CollectionPlaylist.this, this, 53), 47)).map(new AFunctionS477S0100000_46(new ALambdaS518S0200000_46(CollectionPlaylist.this, param, 54), 8)).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS477S0100000_46(new ALambdaS518S0200000_46(CollectionPlaylist.this, this, 55), 8));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            return map;
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public void LJIILL(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "<set-?>");
        this.LJIIL = playMode;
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

    public CollectionPlaylist(int i, PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        this.LJIIJ = "";
        this.LJIIJJI = i;
        this.LJIIL = playMode;
        this.LJIILIIL = C2189241AfP.LIZLLL;
        this.LJIILJJIL = new CollectionDataLoader();
    }
}
