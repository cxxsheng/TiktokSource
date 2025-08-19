package com.ss.android.ugc.aweme.ml.video.channel.repository.strategy;

import X.C1700680uFT;
import X.C19910412oV;
import X.C1B0L;
import X.C1B79;
import X.C1B7Q;
import X.C1B7R;
import X.InterfaceC19910312oU;
import X.InterfaceC942300aWH;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker;
import com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FirstBigCardStrategy implements PageLayoutStrategy {
    public static volatile FirstBigCardStrategy LJIIIIZZ;
    public InterfaceC19910312oU LIZ = C19910412oV.LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(729));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(731));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(730));
    public final int LJ = 1;
    public final int LJFF = 5;
    public volatile boolean LJI = true;
    public Aweme LJII;

    public static FirstBigCardStrategy LJIJJ() {
        if (LJIIIIZZ == null) {
            synchronized (FirstBigCardStrategy.class) {
                if (LJIIIIZZ == null) {
                    LJIIIIZZ = new FirstBigCardStrategy();
                }
            }
        }
        return LJIIIIZZ;
    }

    @Override // X.InterfaceC2202891B3k
    public final int LJI() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final InterfaceC19910312oU LIZLLL() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final int getCacheSize() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final int getStyle() {
        return this.LJ;
    }

    @Override // X.InterfaceC2202891B3k
    public final void LJIJI() {
        C1B79.LIZ(this);
        this.LJI = true;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Iterable] */
    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy, X.InterfaceC2202891B3k
    public final List<Aweme> LIZIZ(List<? extends Aweme> awemeList) {
        String aid;
        Object next;
        String str;
        ChanFeedVideoStruct chanFeedVideoStruct;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        if (this.LJI) {
            Iterator it = awemeList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Aweme aweme = (Aweme) next;
                    ChanFeedVideoStruct chanFeedVideoStruct2 = aweme.chanFeedVideo;
                    if (chanFeedVideoStruct2 != null) {
                        str = chanFeedVideoStruct2.type;
                    } else {
                        str = null;
                    }
                    if (Intrinsics.areEqual(str, ProfileManager.VERSION) || ((chanFeedVideoStruct = aweme.chanFeedVideo) != null && chanFeedVideoStruct.bigCardUrl != null)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Aweme aweme2 = (Aweme) next;
            if (aweme2 != null) {
                ChanFeedVideoStruct chanFeedVideoStruct3 = aweme2.chanFeedVideo;
                if (chanFeedVideoStruct3 != null) {
                    chanFeedVideoStruct3.type = ProfileManager.VERSION;
                }
                this.LJII = aweme2;
            }
        }
        List<ElementPacker> listLIZ = LIZ();
        ?? arrayList = new ArrayList();
        for (Object obj : awemeList) {
            String aid2 = ((Aweme) obj).getAid();
            Aweme aweme3 = this.LJII;
            if (aweme3 != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(aid2, aid)) {
                arrayList.add(obj);
            }
        }
        for (ElementPacker elementPacker : listLIZ) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : arrayList) {
                Boolean boolValueOf = Boolean.valueOf(elementPacker.LIZJ((Aweme) obj2));
                Object arrayList2 = linkedHashMap.get(boolValueOf);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(boolValueOf, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            ConcurrentLinkedDeque<Aweme> list = elementPacker.getList();
            List listEmptyList = (List) linkedHashMap.get(Boolean.TRUE);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            list.addAll(listEmptyList);
            arrayList = (List) linkedHashMap.get(Boolean.FALSE);
            if (arrayList == 0) {
                arrayList = CollectionsKt__CollectionsKt.emptyList();
            }
        }
        return C1B79.LIZLLL(this);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy, X.InterfaceC2202891B3k
    public final List<C2Model> LJ(List<? extends Aweme> awemeList) {
        Object next;
        C2Model c2ModelLIZIZ;
        String aid;
        Object next2;
        C2Model c2ModelLIZIZ2;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        if (awemeList.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        if (this.LJI) {
            Aweme aweme = this.LJII;
            if (aweme != null) {
                Iterator it = ((List) this.LIZIZ.getValue()).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (((ICardTransformer) next2).isMeetCondition(aweme)) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                ICardTransformer iCardTransformer = (ICardTransformer) next2;
                if (iCardTransformer != null && (c2ModelLIZIZ2 = iCardTransformer.LIZIZ(aweme)) != null) {
                    arrayList.add(c2ModelLIZIZ2);
                }
            }
            this.LJI = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : awemeList) {
            String aid2 = ((Aweme) obj).getAid();
            Aweme aweme2 = this.LJII;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(aid2, aid)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Aweme aweme3 = (Aweme) it2.next();
            Iterator<T> it3 = LIZJ().iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    if (((ICardTransformer) next).isMeetCondition(aweme3)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ICardTransformer iCardTransformer2 = (ICardTransformer) next;
            if (iCardTransformer2 != null && (c2ModelLIZIZ = iCardTransformer2.LIZIZ(aweme3)) != null) {
                arrayList3.add(c2ModelLIZIZ);
            }
        }
        arrayList.addAll(arrayList3);
        return arrayList;
    }

    @Override // X.InterfaceC2202891B3k
    public final List<C2Model> LJIIJJI(List<? extends C2Model> list) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(list, "list");
        if (C1B0L.LIZ.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof InterfaceC942300aWH) {
                    arrayList2.add(obj);
                }
            }
            List listTakeLast = CollectionsKt___CollectionsKt.takeLast(arrayList2, 9);
            arrayList = new ArrayList();
            Iterator it = listTakeLast.iterator();
            while (it.hasNext()) {
                Aweme aweme = ((InterfaceC942300aWH) it.next()).getAweme();
                if (aweme != null) {
                    arrayList.add(aweme);
                }
            }
        } else {
            List listLJI = C1B79.LJI(list);
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = ((ArrayList) listLJI).iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (next instanceof InterfaceC942300aWH) {
                    arrayList3.add(next);
                }
            }
            arrayList = new ArrayList();
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                Aweme aweme2 = ((InterfaceC942300aWH) it3.next()).getAweme();
                if (aweme2 != null) {
                    arrayList.add(aweme2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            LJIJI();
        }
        List<C2Model> listLJ = LJ(LIZIZ(arrayList));
        if (listLJ.isEmpty()) {
            this.LJI = false;
        }
        return listLJ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        r2 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0066, code lost:
    
        if (r2.hasNext() == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        r6 = r2.next();
        r1 = (X.InterfaceC942300aWH) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0077, code lost:
    
        if (com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt.LIZLLL(r1.getAweme()) == false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0079, code lost:
    
        r0 = r1.getAweme();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007d, code lost:
    
        if (r0 == null) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
    
        r0 = r0.chanFeedVideo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0081, code lost:
    
        if (r0 == null) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
    
        if (r0.bigCardUrl == null) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e7, code lost:
    
        r6 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> LJIJJLI(java.util.List<? extends com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model> r10) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.FirstBigCardStrategy.LJIJJLI(java.util.List):java.util.List");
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
