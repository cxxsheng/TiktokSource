package com.ss.android.ugc.aweme.ml.video.channel.repository.strategy;

import X.C1700680uFT;
import X.C19910412oV;
import X.C1B79;
import X.C1B7Q;
import X.C1B7R;
import X.InterfaceC19910312oU;
import X.InterfaceC942300aWH;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker;
import com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ComplexCardStrategy implements PageLayoutStrategy {
    public static volatile ComplexCardStrategy LJFF;
    public InterfaceC19910312oU LIZ = C19910412oV.LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(728));
    public final int LIZJ = 5;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(727));
    public final int LJ = -1;

    public static ComplexCardStrategy LJIJJ() {
        if (LJFF == null) {
            synchronized (ComplexCardStrategy.class) {
                if (LJFF == null) {
                    LJFF = new ComplexCardStrategy();
                }
            }
        }
        return LJFF;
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
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final int getStyle() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final List<ElementPacker> LIZ() {
        return (List) this.LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final List<ICardTransformer> LIZJ() {
        return (List) this.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final List<C2Model> LJIIIIZZ() {
        int screenWidth = UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
        ArrayList arrayList = new ArrayList();
        C1B7Q c1b7q = new C1B7Q();
        c1b7q.b = Integer.valueOf(screenWidth);
        arrayList.add(c1b7q);
        int i = 0;
        do {
            arrayList.add(new C1B7R(0.75f));
            i++;
        } while (i < 6);
        return arrayList;
    }

    @Override // X.InterfaceC2202891B3k
    public final int LJI() {
        Object next;
        int size;
        int iLJ;
        ConcurrentLinkedDeque<Aweme> list;
        Iterator<T> it = LIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((ElementPacker) next).getKey(), "double_horizontal")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ElementPacker elementPacker = (ElementPacker) next;
        if (elementPacker != null && (list = elementPacker.getList()) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (PageLayoutSetting.LIZLLL().LJ() <= 0) {
            iLJ = 1;
        } else {
            iLJ = PageLayoutSetting.LIZLLL().LJ();
        }
        return (size / iLJ) + 1;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy, X.InterfaceC2202891B3k
    public final List<C2Model> LJ(List<? extends Aweme> list) {
        return C1B79.LJFF(this, list);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final void LJIIZILJ(InterfaceC19910312oU interfaceC19910312oU) {
        Intrinsics.checkNotNullParameter(interfaceC19910312oU, "<set-?>");
        this.LIZ = interfaceC19910312oU;
    }

    @Override // X.InterfaceC2202891B3k
    public final boolean LJIJ(List<? extends C2Model> cards) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        return C1700680uFT.LIZ(cards);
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

    @Override // X.InterfaceC2202891B3k
    public final List<C2Model> LJIIJJI(List<? extends C2Model> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        List listLJI = C1B79.LJI(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLJI).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof InterfaceC942300aWH) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Aweme aweme = ((InterfaceC942300aWH) it2.next()).getAweme();
            if (aweme != null) {
                arrayList2.add(aweme);
            }
        }
        return C1B79.LJFF(this, LIZIZ(arrayList2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        r2 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0066, code lost:
    
        if (r2.hasNext() == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        r6 = r2.next();
        r1 = (X.InterfaceC942300aWH) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0077, code lost:
    
        if (com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt.LIZLLL(r1.getAweme()) == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0079, code lost:
    
        r0 = r1.getAweme();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007d, code lost:
    
        if (r0 == null) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
    
        r0 = r0.chanFeedVideo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0081, code lost:
    
        if (r0 == null) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
    
        if (r0.bigCardUrl == null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ab, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> LJIJJLI(java.util.List<? extends com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model> r10) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.ComplexCardStrategy.LJIJJLI(java.util.List):java.util.List");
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
