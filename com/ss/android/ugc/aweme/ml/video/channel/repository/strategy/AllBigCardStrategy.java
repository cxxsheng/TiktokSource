package com.ss.android.ugc.aweme.ml.video.channel.repository.strategy;

import X.C19910412oV;
import X.C1B79;
import X.C1B7R;
import X.InterfaceC19910312oU;
import X.InterfaceC942300aWH;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLFirstVideoCardPreloadExperiments;
import com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker;
import com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class AllBigCardStrategy implements PageLayoutStrategy {
    public static volatile AllBigCardStrategy LJFF;
    public InterfaceC19910312oU LIZ = C19910412oV.LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(724));
    public final List<ElementPacker> LIZJ = CollectionsKt__CollectionsKt.emptyList();
    public final int LIZLLL = 2;
    public final int LJ = 4;

    public static AllBigCardStrategy LJIJJ() {
        if (LJFF == null) {
            synchronized (AllBigCardStrategy.class) {
                if (LJFF == null) {
                    LJFF = new AllBigCardStrategy();
                }
            }
        }
        return LJFF;
    }

    @Override // X.InterfaceC2202891B3k
    public final int LJI() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final List<ElementPacker> LIZ() {
        return this.LIZJ;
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
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final int getStyle() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final List<ICardTransformer> LIZJ() {
        return (List) this.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final List<C2Model> LJIIIIZZ() {
        int screenWidth = UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            C1B7R c1b7r = new C1B7R(0.5625f);
            c1b7r.b = Integer.valueOf(screenWidth);
            arrayList.add(c1b7r);
            i++;
        } while (i < 4);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy, X.InterfaceC2202891B3k
    public final List<Aweme> LIZIZ(List<? extends Aweme> awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        return awemeList;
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

    public final List<Aweme> LJIJJLI(List<? extends C2Model> cards) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        List<Aweme> listLIZIZ = C1B79.LIZIZ(cards);
        if (MLFirstVideoCardPreloadExperiments.LIZ()) {
            Iterator it = ((ArrayList) listLIZIZ).iterator();
            while (it.hasNext()) {
                CardUIUtilsKt.LJII((Aweme) it.next());
            }
        }
        return listLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final List<InterfaceC942300aWH> LJIILLIIL(List<? extends C2Model> list, boolean z) {
        return C1B79.LIZJ(list);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final List<Aweme> LJIIIZ(List<? extends C2Model> cards, boolean z) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        return LJIJJLI(cards);
    }
}
