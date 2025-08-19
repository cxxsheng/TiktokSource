package com.ss.android.ugc.aweme.dsp.playerservice.playlist;

import X.C2188001AdP;
import X.C2189241AfP;
import X.C2194581Ao1;
import Y.AActionS604S0100000_46;
import Y.AConsumerS133S0100000_46;
import Y.AFunctionS477S0100000_46;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.PlayType;
import com.ss.android.ugc.aweme.dsp.common.api.RelatedApi;
import com.ss.android.ugc.aweme.dsp.playerservice.api.AbsLunaPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaPlayed;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public final class LunaSearchPlaylist extends AbsLunaPlaylist {
    public final String LJIIJJI;
    public int LJIIL;
    public PlayMode LJIILIIL;
    public final List<NetMedia> LJIILJJIL;
    public final AtomicInteger LJIILL;
    public long LJIILLIIL;
    public final C2189241AfP LJIIZILJ;
    public final DataLoader LJIJ;

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final DspDataLoader LJI() {
        return this.LJIJ;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final PlayMode LJIIIZ() {
        return this.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final C2189241AfP LJIIJJI() {
        return this.LJIIZILJ;
    }

    @Override // X.InterfaceC2195061Aon
    public final int getCurrentIndex() {
        return this.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist, X.InterfaceC2195061Aon
    public final String getId() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC2195061Aon
    public final void LIZ(int i) {
        this.LJIIL = i;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final void LJIILL(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "<set-?>");
        this.LJIILIIL = playMode;
    }

    public final class DataLoader extends DspDataLoader {
        public final AtomicBoolean LJ = new AtomicBoolean(false);

        public DataLoader() {
        }

        @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader
        public final Observable<List<C2194581Ao1>> LIZIZ(C2188001AdP param) {
            Intrinsics.checkNotNullParameter(param, "param");
            Observable map = LIZJ(param).map(new AFunctionS477S0100000_46(new ALambdaS930S0100000_46(LunaSearchPlaylist.this, 251), 11));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            return map;
        }

        @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader
        public final Observable<List<C2194581Ao1>> LIZJ(C2188001AdP param) {
            int iNextIndex;
            MDLunaDataSource mDLunaDataSource;
            IPlayable lunaOriginData;
            String id;
            Intrinsics.checkNotNullParameter(param, "param");
            if (LunaSearchPlaylist.this.LIZ && !this.LJ.get()) {
                int andIncrement = LunaSearchPlaylist.this.LJIILL.getAndIncrement();
                if (andIncrement == 1) {
                    LunaSearchPlaylist.this.LJIILLIIL = System.currentTimeMillis();
                }
                Lazy lazy = CommonRepo.LIZ;
                LunaSearchPlaylist lunaSearchPlaylist = LunaSearchPlaylist.this;
                List<NetMedia> list = lunaSearchPlaylist.LJIILJJIL;
                C2194581Ao1 c2194581Ao1 = (C2194581Ao1) CollectionsKt___CollectionsKt.getOrNull(lunaSearchPlaylist.LIZIZ(), lunaSearchPlaylist.LJIIL);
                List<C2194581Ao1> listLIZIZ = lunaSearchPlaylist.LIZIZ();
                ListIterator<C2194581Ao1> listIterator = listLIZIZ.listIterator(listLIZIZ.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        String id2 = listIterator.previous().getId();
                        if (c2194581Ao1 != null) {
                            id = c2194581Ao1.getId();
                        } else {
                            id = null;
                        }
                        if (Intrinsics.areEqual(id2, id)) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                    } else {
                        iNextIndex = -1;
                        break;
                    }
                }
                List<C2194581Ao1> listTake = CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.reversed(listLIZIZ), RangesKt___RangesKt.coerceAtLeast(listLIZIZ.size() - iNextIndex, lunaSearchPlaylist.LJIIJ));
                ArrayList arrayList = new ArrayList();
                for (C2194581Ao1 c2194581Ao12 : listTake) {
                    if ((c2194581Ao12 instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194581Ao12) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null) {
                        arrayList.add(lunaOriginData);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((IPlayable) next).getPlayType() == PlayType.AUDIO) {
                        arrayList2.add(next);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    IPlayable iPlayable = (IPlayable) it2.next();
                    arrayList3.add(new NetMediaPlayed(iPlayable.getPlayedTime(), iPlayable.getPlayId(), iPlayable.getNetMediaType().getServerValue(), iPlayable.getPlayDuration()));
                }
                RelatedApi.RelatedMediaParams relatedMediaParams = new RelatedApi.RelatedMediaParams(list, null, "search", arrayList3, andIncrement, LunaSearchPlaylist.this.LJIILLIIL);
                RelatedApi.LIZ.getClass();
                RelatedApi value = RelatedApi.Companion.LIZIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                Observable<List<C2194581Ao1>> map = RxExtKt.io2main(value.getRelatedFeedResponse(relatedMediaParams)).doOnSubscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 252), 49)).doFinally(new AActionS604S0100000_46(this, 5)).map(new AFunctionS477S0100000_46(new ALambdaS518S0200000_46(LunaSearchPlaylist.this, this, 60), 11));
                Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                return map;
            }
            LIZ().onNext(CollectionsKt__CollectionsKt.emptyList());
            Observable<List<C2194581Ao1>> observableJust = Observable.just(CollectionsKt__CollectionsKt.emptyList());
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final boolean LJIILJJIL(C2194581Ao1 dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if (this.LIZIZ.size() - LJIILIIL(dataSource) <= 3) {
            return true;
        }
        return false;
    }

    public LunaSearchPlaylist(List<MDLunaDataSource> dataSet) {
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        PlayMode playMode = PlayMode.LIST_LOOP;
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        this.LJIIJJI = "";
        this.LJIIL = 0;
        this.LJIILIIL = playMode;
        setMQueueType("search");
        this.LJIILL = new AtomicInteger(1);
        this.LJIILLIIL = System.currentTimeMillis();
        this.LJIIZILJ = C2189241AfP.LJIIJJI;
        this.LJIJ = new DataLoader();
        ArrayList arrayList = new ArrayList();
        for (MDLunaDataSource mDLunaDataSource : dataSet) {
            arrayList.add(new NetMedia(mDLunaDataSource.getId(), mDLunaDataSource.getLunaOriginData().getNetMediaType()));
        }
        this.LJIILJJIL = arrayList;
        for (MDLunaDataSource mDLunaDataSource2 : dataSet) {
            mDLunaDataSource2.getLunaOriginData().setSceneName("search_track_reco");
            mDLunaDataSource2.getLunaOriginData().setSubSceneName("search");
        }
        AbsLunaPlaylist.filterAndAddLunaSourceAt$default(this, CollectionsKt___CollectionsKt.toMutableList((Collection) dataSet), 0, 2, null);
    }
}
