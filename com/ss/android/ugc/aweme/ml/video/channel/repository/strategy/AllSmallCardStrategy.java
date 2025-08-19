package com.ss.android.ugc.aweme.ml.video.channel.repository.strategy;

import X.C19910412oV;
import X.C1B79;
import X.C1B7R;
import X.InterfaceC19910312oU;
import X.InterfaceC942300aWH;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker;
import com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class AllSmallCardStrategy implements PageLayoutStrategy {
    public static volatile AllSmallCardStrategy LJ;
    public InterfaceC19910312oU LIZ = C19910412oV.LIZ;
    public final int LIZIZ = 6;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(726));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(725));

    public static AllSmallCardStrategy LJIJJ() {
        if (LJ == null) {
            synchronized (AllSmallCardStrategy.class) {
                if (LJ == null) {
                    LJ = new AllSmallCardStrategy();
                }
            }
        }
        return LJ;
    }

    @Override // X.InterfaceC2202891B3k
    public final int LJI() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final int getStyle() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final InterfaceC19910312oU LIZLLL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2202891B3k
    public final void LJIJI() {
        C1B79.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final int getCacheSize() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final List<ElementPacker> LIZ() {
        return (List) this.LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final List<ICardTransformer> LIZJ() {
        return (List) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final List<C2Model> LJIIIIZZ() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            arrayList.add(new C1B7R(0.75f));
            i++;
        } while (i < 8);
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy, X.InterfaceC2202891B3k
    public final List<C2Model> LJ(List<? extends Aweme> list) {
        return C1B79.LJFF(this, list);
    }

    @Override // X.InterfaceC2202891B3k
    public final List<C2Model> LJIIJJI(List<? extends C2Model> list) {
        return C1B79.LJI(list);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final void LJIIZILJ(InterfaceC19910312oU interfaceC19910312oU) {
        Intrinsics.checkNotNullParameter(interfaceC19910312oU, "<set-?>");
        this.LIZ = interfaceC19910312oU;
    }

    @Override // X.InterfaceC2202891B3k
    public final boolean LJIJ(List<? extends C2Model> cards) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy, X.InterfaceC2202891B3k
    public final List<Aweme> LIZIZ(List<? extends Aweme> awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        for (ElementPacker elementPacker : LIZ()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : awemeList) {
                Boolean boolValueOf = Boolean.valueOf(elementPacker.LIZJ((Aweme) obj));
                Object arrayList = linkedHashMap.get(boolValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(boolValueOf, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            ConcurrentLinkedDeque<Aweme> list = elementPacker.getList();
            List listEmptyList = (List) linkedHashMap.get(Boolean.TRUE);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            list.addAll(listEmptyList);
            awemeList = (List) linkedHashMap.get(Boolean.FALSE);
            if (awemeList == null) {
                awemeList = CollectionsKt__CollectionsKt.emptyList();
            }
        }
        return C1B79.LIZLLL(this);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final List<InterfaceC942300aWH> LJIILLIIL(List<? extends C2Model> list, boolean z) {
        return C1B79.LIZJ(list);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final List<Aweme> LJIIIZ(List<? extends C2Model> cards, boolean z) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        return C1B79.LIZIZ(cards);
    }
}
