package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.strategy;

import X.C2384171IEq;
import X.C2384201IEt;
import X.InterfaceC2384161IEp;
import X.InterfaceC2384181IEr;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker;
import com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class PadHistoryPageLayoutStrategy implements InterfaceC2384181IEr {
    public final MLVideoChannelType LIZ;
    public boolean LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public InterfaceC2384161IEp LJ;

    @Override // X.InterfaceC2202891B3k
    public final int LJI() {
        return 1;
    }

    @Override // X.InterfaceC2384181IEr
    public final InterfaceC2384161IEp LIZLLL() {
        return this.LJ;
    }

    @Override // X.InterfaceC2384181IEr
    public final boolean LJIILJJIL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2384181IEr
    public final MLVideoChannelType getType() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2384181IEr
    public final List<Aweme> LJIIJ() {
        return C2384171IEq.LJ(this);
    }

    @Override // X.InterfaceC2384181IEr
    public final List<PadElementPacker> LIZ() {
        return (List) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC2384181IEr
    public final List<ICardTransformer> LIZJ() {
        return (List) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC2202891B3k
    public final void LJIJI() {
        Iterator<T> it = LIZ().iterator();
        while (it.hasNext()) {
            ((PadElementPacker) it.next()).clear();
        }
        C2384201IEt c2384201IEt = C2384201IEt.LIZ;
        Intrinsics.checkNotNullParameter(c2384201IEt, "<set-?>");
        this.LJ = c2384201IEt;
    }

    @Override // X.InterfaceC2384181IEr
    public final void LJII(ArrayList<Aweme> arrayList) {
        C2384171IEq.LIZJ(this, arrayList);
    }

    @Override // X.InterfaceC2384181IEr
    public final void LJIIL(boolean z) {
        this.LIZIZ = z;
    }

    @Override // X.InterfaceC2384181IEr
    public final void LJIILIIL(ArrayList<Aweme> arrayList) {
        C2384171IEq.LIZLLL(this, arrayList);
    }

    @Override // X.InterfaceC2202891B3k
    public final List<C2Model> LJ(List<? extends Aweme> list) {
        return C2384171IEq.LJI(this, list);
    }

    @Override // X.InterfaceC2202891B3k
    public final List<C2Model> LJIIJJI(List<? extends C2Model> list) {
        return C2384171IEq.LJII(list);
    }

    @Override // X.InterfaceC2384181IEr
    public final void LJIILL(InterfaceC2384161IEp interfaceC2384161IEp) {
        Intrinsics.checkNotNullParameter(interfaceC2384161IEp, "<set-?>");
        this.LJ = interfaceC2384161IEp;
    }

    @Override // X.InterfaceC2202891B3k
    public final boolean LJIJ(List<? extends C2Model> cards) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        return true;
    }

    public PadHistoryPageLayoutStrategy(MLVideoChannelType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = true;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(718));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(659));
        this.LJ = C2384201IEt.LIZ;
    }

    @Override // X.InterfaceC2202891B3k
    public final List<Aweme> LIZIZ(List<? extends Aweme> awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        List<Aweme> listLIZ = C2384171IEq.LIZ(this, awemeList);
        Iterator<Aweme> it = listLIZ.iterator();
        while (it.hasNext()) {
            ChanFeedVideoStruct chanFeedVideoStruct = it.next().chanFeedVideo;
            if (chanFeedVideoStruct == null) {
                chanFeedVideoStruct = new ChanFeedVideoStruct();
            }
            chanFeedVideoStruct.type = "mediumvideo_history_watch_page";
        }
        return listLIZ;
    }

    @Override // X.InterfaceC2384181IEr
    public final void LJFF(InterfaceC2384161IEp interfaceC2384161IEp, ArrayList<Aweme> arrayList, List<? extends PadElementPacker> list) {
        C2384171IEq.LJFF(this, interfaceC2384161IEp, arrayList, list);
    }
}
