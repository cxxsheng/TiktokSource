package com.ss.android.ugc.aweme.bullet.reader;

import X.C01SS;
import X.C2217181BjN;
import X.C2217191BjO;
import X.C2217201BjP;
import X.C2217211BjQ;
import X.C2217221BjR;
import X.C601602Gd;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.SimpleBookProvider;
import com.dragon.reader.lib.datalevel.model.BookResult;
import com.dragon.reader.lib.datalevel.model.Catalog;
import com.dragon.reader.lib.datalevel.model.CatalogResult;
import com.dragon.reader.lib.datalevel.model.ChapterItem;
import com.dragon.reader.lib.datalevel.model.Result;
import com.dragon.reader.lib.dispatcher.DataDispatcher;
import com.dragon.reader.lib.exception.ReaderException;
import com.dragon.reader.lib.model.ProgressData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes43.dex */
public final class SearchBookProvider extends SimpleBookProvider {
    public final ReaderClient c;
    public final DataDispatcher<Result> d;
    public C2217191BjO e;
    public List<C2217181BjN> f;
    public LinkedHashMap<String, ChapterItem> g;
    public C2217191BjO h;
    public boolean i;
    public String j;
    public final Map<String, C2217191BjO> k;

    @Override // com.dragon.reader.lib.datalevel.SimpleBookProvider, com.dragon.reader.lib.interfaces.IBookProvider
    public final void onBookDestroy() {
        super.onBookDestroy();
        this.d.onDestroy();
    }

    public final void LJFF() {
        LinkedHashMap<String, ChapterItem> linkedHashMapLIZIZ = LIZIZ();
        this.c.getBookProviderProxy().getBook().setChapterLinkedHashMap(linkedHashMapLIZIZ);
        this.c.getCatalogProvider().notifyBookChanged();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateBookLinkedHashMap:  ");
        sb.append(linkedHashMapLIZIZ.keySet());
        StringBuilderCache.release(sb);
    }

    public final LinkedHashMap<String, ChapterItem> LIZIZ() {
        int iIntValue;
        LinkedHashMap<String, ChapterItem> linkedHashMap = new LinkedHashMap<>();
        for (C2217181BjN c2217181BjN : this.f) {
            Integer numLIZIZ = c2217181BjN.LIZIZ();
            if (numLIZIZ != null) {
                iIntValue = numLIZIZ.intValue();
            } else {
                iIntValue = 0;
            }
            String strLIZ = c2217181BjN.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            linkedHashMap.put(C01SS.LIZ(String.valueOf(iIntValue), strLIZ), new ChapterItem(C01SS.LIZ(String.valueOf(iIntValue), strLIZ), strLIZ));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        r0 = r0.LJIIJJI();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        if (X.C601602Gd.LIZJ(r0) == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
    
        r0 = r7.h.LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
    
        if (r0 == null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        if (r0.LJI() == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
    
        r0 = r7.h.LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        if (r0 == null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
    
        r2 = r0.LJIIJJI();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
    
        r0 = r7.h.LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (r0 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        r1 = r0.LJI();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
    
        r5 = new X.C2217181BjN(r2, r1, r7.h.LIZLLL());
        r5.LIZLLL = true;
        X.C601602Gd.LIZLLL(r7.f, new kotlin.jvm.internal.ALambdaS931S0100000_47(r5, 70));
        r7.f.add(r5);
        r0 = r7.h.LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0087, code lost:
    
        if (r0 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0089, code lost:
    
        r0 = r0.LIZLLL();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008d, code lost:
    
        if (r0 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008f, code lost:
    
        r4 = r0.LIZIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0097, code lost:
    
        if (X.C601602Gd.LIZJ(r4) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0099, code lost:
    
        r4 = r7.f;
        r0 = r7.h.LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a8, code lost:
    
        if (r0 == null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00aa, code lost:
    
        r0 = r0.LIZLLL();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ae, code lost:
    
        if (r0 == null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b0, code lost:
    
        r1 = r0.LIZIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b4, code lost:
    
        if (r1 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b6, code lost:
    
        r1 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b8, code lost:
    
        r3 = new X.C2217181BjN("fakePage", 0, r1);
        r3.LIZLLL = true;
        r4.add(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c2, code lost:
    
        LJFF();
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("addFakeData:  ");
        r1.append(r5.LIZ());
        com.bytedance.memoryx.StringBuilderCache.release(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d8, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d9, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00db, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00de, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002a, code lost:
    
        r0 = r7.h.LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0030, code lost:
    
        if (r0 == null) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            r7 = this;
            java.util.List<X.1BjN> r0 = r7.f
            java.util.Iterator r5 = r0.iterator()
        L6:
            boolean r0 = r5.hasNext()
            r4 = 0
            if (r0 == 0) goto L2a
            java.lang.Object r3 = r5.next()
            r1 = r3
            X.1BjN r1 = (X.C2217181BjN) r1
            java.lang.Integer r0 = r1.LIZIZ()
            java.lang.String r2 = java.lang.String.valueOf(r0)
            java.lang.String r1 = r1.LIZ()
            X.1BjO r0 = r7.h
            boolean r0 = LIZLLL(r2, r1, r0)
            if (r0 == 0) goto L6
            if (r3 != 0) goto Ld8
        L2a:
            X.1BjO r0 = r7.h
            X.1BjQ r0 = r0.LIZJ()
            if (r0 == 0) goto Lde
            java.lang.String r0 = r0.LJIIJJI()
        L36:
            boolean r0 = X.C601602Gd.LIZJ(r0)
            if (r0 == 0) goto Ld8
            X.1BjO r0 = r7.h
            X.1BjQ r0 = r0.LIZJ()
            if (r0 == 0) goto Ld8
            java.lang.Integer r0 = r0.LJI()
            if (r0 == 0) goto Ld8
            X.1BjN r5 = new X.1BjN
            X.1BjO r0 = r7.h
            X.1BjQ r0 = r0.LIZJ()
            if (r0 == 0) goto Ldb
            java.lang.String r2 = r0.LJIIJJI()
        L58:
            X.1BjO r0 = r7.h
            X.1BjQ r0 = r0.LIZJ()
            if (r0 == 0) goto Ld9
            java.lang.Integer r1 = r0.LJI()
        L64:
            X.1BjO r0 = r7.h
            java.lang.String r0 = r0.LIZLLL()
            r5.<init>(r2, r1, r0)
            r6 = 1
            r5.LIZLLL = r6
            java.util.List<X.1BjN> r2 = r7.f
            kotlin.jvm.internal.ALambdaS931S0100000_47 r1 = new kotlin.jvm.internal.ALambdaS931S0100000_47
            r0 = 70
            r1.<init>(r5, r0)
            X.C601602Gd.LIZLLL(r2, r1)
            java.util.List<X.1BjN> r0 = r7.f
            r0.add(r5)
            X.1BjO r0 = r7.h
            X.1BjQ r0 = r0.LIZJ()
            if (r0 == 0) goto L93
            X.1BjP r0 = r0.LIZLLL()
            if (r0 == 0) goto L93
            java.lang.String r4 = r0.LIZIZ()
        L93:
            boolean r0 = X.C601602Gd.LIZJ(r4)
            if (r0 == 0) goto Lc2
            java.util.List<X.1BjN> r4 = r7.f
            X.1BjN r3 = new X.1BjN
            r0 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            X.1BjO r0 = r7.h
            X.1BjQ r0 = r0.LIZJ()
            if (r0 == 0) goto Lb6
            X.1BjP r0 = r0.LIZLLL()
            if (r0 == 0) goto Lb6
            java.lang.String r1 = r0.LIZIZ()
            if (r1 != 0) goto Lb8
        Lb6:
            java.lang.String r1 = ""
        Lb8:
            java.lang.String r0 = "fakePage"
            r3.<init>(r0, r2, r1)
            r3.LIZLLL = r6
            r4.add(r3)
        Lc2:
            r7.LJFF()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "addFakeData:  "
            r1.append(r0)
            java.lang.String r0 = r5.LIZ()
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
        Ld8:
            return
        Ld9:
            r1 = r4
            goto L64
        Ldb:
            r2 = r4
            goto L58
        Lde:
            r0 = r4
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.reader.SearchBookProvider.LJ():void");
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public final Result prepareBook(String bookId) {
        String strLIZJ;
        String strLIZ;
        String strLJIIIIZZ;
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        C2217211BjQ c2217211BjQLIZJ = this.e.LIZJ();
        String str = "";
        if (c2217211BjQLIZJ == null || (strLIZJ = c2217211BjQLIZJ.LIZJ()) == null) {
            strLIZJ = "";
        }
        C2217211BjQ c2217211BjQLIZJ2 = this.e.LIZJ();
        if (c2217211BjQLIZJ2 == null || (strLIZ = c2217211BjQLIZJ2.LIZ()) == null) {
            strLIZ = "";
        }
        C2217211BjQ c2217211BjQLIZJ3 = this.e.LIZJ();
        if (c2217211BjQLIZJ3 != null && (strLJIIIIZZ = c2217211BjQLIZJ3.LJIIIIZZ()) != null) {
            str = strLJIIIIZZ;
        }
        return new BookResult(bookId, strLIZJ, str, strLIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031 A[PHI: r3
      0x0031: PHI (r3v3 java.lang.String) = (r3v1 java.lang.String), (r3v4 java.lang.String) binds: [B:15:0x002f, B:13:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.dragon.reader.lib.datalevel.model.Result getOriginalContent(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "chapterId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r3 = ""
            kotlin.Pair r2 = X.C01SS.LIZIZ(r6)
            r0 = 0
            if (r2 == 0) goto L4d
            java.lang.Object r1 = r2.getFirst()
            java.lang.Object r0 = r2.getSecond()
        L16:
            java.lang.String r4 = ""
            if (r1 == 0) goto L4f
            if (r0 == 0) goto L4f
            X.1BjO r1 = r5.LIZJ(r6)
            if (r1 == 0) goto L2e
            X.1BjQ r0 = r1.LIZJ()
            if (r0 == 0) goto L2e
            java.lang.String r3 = r0.LJII()
            if (r3 != 0) goto L31
        L2e:
            r3 = r4
            if (r1 == 0) goto L3e
        L31:
            X.1BjQ r0 = r1.LIZJ()
            if (r0 == 0) goto L3e
            java.lang.String r0 = r0.LJIIJJI()
            if (r0 == 0) goto L3e
            r4 = r0
        L3e:
            com.dragon.reader.lib.datalevel.model.ChapterInfo r2 = new com.dragon.reader.lib.datalevel.model.ChapterInfo
            r2.<init>(r6, r4)
            com.dragon.reader.lib.datalevel.model.OriginalContentResult r1 = new com.dragon.reader.lib.datalevel.model.OriginalContentResult
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r1.<init>(r2, r3, r0)
            return r1
        L4d:
            r1 = r0
            goto L16
        L4f:
            com.dragon.reader.lib.datalevel.model.OriginalContentResult r2 = new com.dragon.reader.lib.datalevel.model.OriginalContentResult
            com.dragon.reader.lib.datalevel.model.ChapterInfo r1 = new com.dragon.reader.lib.datalevel.model.ChapterInfo
            r1.<init>(r6, r4)
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r2.<init>(r1, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.reader.SearchBookProvider.getOriginalContent(java.lang.String):com.dragon.reader.lib.datalevel.model.Result");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchBookProvider(ReaderClient client) {
        super(client);
        Intrinsics.checkNotNullParameter(client, "client");
        this.c = client;
        this.d = new DataDispatcher<>(true);
        this.e = new C2217191BjO("", new C2217211BjQ("", new C2217221BjR("", "", "", "", "", "", "", "", "", "", ""), "", null, null, "", "", "", "", "", "", new C2217201BjP("", "", ""), null, "", "", "", Boolean.FALSE, 0, "", "", 0), "", 0);
        this.f = new ArrayList();
        new ArrayList();
        this.g = new LinkedHashMap<>();
        this.h = new C2217191BjO("", new C2217211BjQ("", new C2217221BjR("", "", "", "", "", "", "", "", "", "", ""), "", null, null, "", "", "", "", "", "", new C2217201BjP("", "", ""), null, "", "", "", Boolean.FALSE, 0, "", "", 0), "", 0);
        this.i = true;
        this.k = new LinkedHashMap();
    }

    public final C2217191BjO LIZJ(String chapterId) {
        Object next;
        Integer numLJI;
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        Pair<String, String> pairLIZIZ = C01SS.LIZIZ(chapterId);
        Object obj = null;
        if (pairLIZIZ == null) {
            return null;
        }
        String first = pairLIZIZ.getFirst();
        String second = pairLIZIZ.getSecond();
        if (first == null || second == null) {
            return null;
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) chapterId, (CharSequence) "_next_page", false, 2, (Object) null)) {
            Iterator it = ((LinkedHashMap) this.k).entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Map.Entry entry = (Map.Entry) next;
                    C2217211BjQ c2217211BjQLIZJ = ((C2217191BjO) entry.getValue()).LIZJ();
                    if (c2217211BjQLIZJ != null) {
                        numLJI = c2217211BjQLIZJ.LJI();
                    } else {
                        numLJI = null;
                    }
                    if (Intrinsics.areEqual(String.valueOf(numLJI), first) && StringsKt__StringsKt.contains$default((CharSequence) entry.getKey(), (CharSequence) second, false, 2, (Object) null)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Map.Entry entry2 = (Map.Entry) next;
            if (entry2 == null) {
                return null;
            }
            return (C2217191BjO) entry2.getValue();
        }
        Iterator it2 = ((LinkedHashMap) this.k).values().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (LIZLLL(first, second, (C2217191BjO) next2)) {
                obj = next2;
                break;
            }
        }
        return (C2217191BjO) obj;
    }

    @Override // com.dragon.reader.lib.interfaces.IBookProvider
    public final Result prepareCatalog(String bookId) {
        int iNextIndex;
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        if (!this.i) {
            this.i = true;
            Objects.toString(this.g.keySet());
            List<C2217181BjN> list = this.f;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C2217181BjN) it.next()).LIZ());
            }
            return new CatalogResult(bookId, this.c.getBookProviderProxy().getBook().getCatalogTreeList(), this.c.getBookProviderProxy().getBook().getChapterLinkedHashMap(), null, 8, null);
        }
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap<String, ChapterItem> linkedHashMap = new LinkedHashMap<>();
        List<C2217181BjN> list2 = this.f;
        ListIterator<C2217181BjN> listIterator = list2.listIterator(list2.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                C2217181BjN c2217181BjNPrevious = listIterator.previous();
                if (LIZLLL(String.valueOf(c2217181BjNPrevious.LIZIZ()), c2217181BjNPrevious.LIZ(), this.h)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        if (iNextIndex == -1) {
            for (C2217181BjN c2217181BjN : this.f) {
                Integer numLIZIZ = c2217181BjN.LIZIZ();
                if (numLIZIZ != null) {
                    iIntValue2 = numLIZIZ.intValue();
                } else {
                    iIntValue2 = 0;
                }
                String strLIZ = c2217181BjN.LIZ();
                if (strLIZ == null) {
                    strLIZ = "";
                }
                arrayList2.add(new Catalog(String.valueOf(iIntValue2), strLIZ));
                linkedHashMap.put(C01SS.LIZ(String.valueOf(iIntValue2), strLIZ), new ChapterItem(C01SS.LIZ(String.valueOf(iIntValue2), strLIZ), strLIZ));
                if (!c2217181BjN.LIZLLL) {
                    this.j = C01SS.LIZ(String.valueOf(c2217181BjN.LIZIZ()), c2217181BjN.LIZ());
                }
            }
        } else {
            int size = this.f.size();
            while (iNextIndex < size) {
                Integer numLIZIZ2 = this.f.get(iNextIndex).LIZIZ();
                if (numLIZIZ2 != null) {
                    iIntValue = numLIZIZ2.intValue();
                } else {
                    iIntValue = 0;
                }
                String strLIZ2 = this.f.get(iNextIndex).LIZ();
                if (strLIZ2 == null) {
                    strLIZ2 = "";
                }
                arrayList2.add(new Catalog(String.valueOf(iIntValue), strLIZ2));
                linkedHashMap.put(C01SS.LIZ(String.valueOf(iIntValue), strLIZ2), new ChapterItem(C01SS.LIZ(String.valueOf(iIntValue), strLIZ2), strLIZ2));
                if (!this.f.get(iNextIndex).LIZLLL) {
                    this.j = C01SS.LIZ(String.valueOf(iIntValue), strLIZ2);
                }
                iNextIndex++;
            }
        }
        this.g = linkedHashMap;
        Objects.toString(linkedHashMap.keySet());
        List<C2217181BjN> list3 = this.f;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((C2217181BjN) it2.next()).LIZ());
        }
        return new CatalogResult(bookId, arrayList2, linkedHashMap, null, 8, null);
    }

    @Override // com.dragon.reader.lib.datalevel.SimpleBookProvider, com.dragon.reader.lib.interfaces.IBookProvider
    public final ProgressData prepareProgress(String bookId) throws ReaderException {
        Object obj;
        C2217181BjN c2217181BjNPrevious;
        C2217211BjQ c2217211BjQLIZJ;
        String strLJIIL;
        Integer numLJI;
        Integer numLJI2;
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        ProgressData progressDataEmpty = ProgressData.empty();
        List<C2217181BjN> list = this.f;
        ListIterator<C2217181BjN> listIterator = list.listIterator(list.size());
        while (true) {
            obj = null;
            if (listIterator.hasPrevious()) {
                c2217181BjNPrevious = listIterator.previous();
                C2217181BjN c2217181BjN = c2217181BjNPrevious;
                if (LIZLLL(String.valueOf(c2217181BjN.LIZIZ()), String.valueOf(c2217181BjN.LIZ()), this.h)) {
                    break;
                }
            } else {
                c2217181BjNPrevious = null;
                break;
            }
        }
        C2217181BjN c2217181BjN2 = c2217181BjNPrevious;
        if (c2217181BjN2 != null) {
            C2217191BjO c2217191BjO = this.h;
            if (c2217191BjO != null && (c2217211BjQLIZJ = c2217191BjO.LIZJ()) != null && (strLJIIL = c2217211BjQLIZJ.LJIIL()) != null && !StringsKt__StringsKt.contains$default((CharSequence) strLJIIL, (CharSequence) String.valueOf(c2217181BjN2.LIZJ()), false, 2, (Object) null)) {
                String strLIZ = c2217181BjN2.LIZ();
                if (strLIZ != null) {
                    String strLIZ2 = C01SS.LIZ(String.valueOf(c2217181BjN2.LIZIZ()), c2217181BjN2.LIZ());
                    C2217191BjO c2217191BjO2 = this.h;
                    Map<String, C2217191BjO> map = this.k;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZ2);
                    sb.append("_next_page");
                    map.put(StringBuilderCache.release(sb), c2217191BjO2);
                    List<C2217181BjN> list2 = this.f;
                    ListIterator<C2217181BjN> listIterator2 = list2.listIterator(list2.size());
                    while (true) {
                        if (!listIterator2.hasPrevious()) {
                            break;
                        }
                        C2217181BjN c2217181BjNPrevious2 = listIterator2.previous();
                        if (LIZLLL(String.valueOf(c2217181BjNPrevious2.LIZIZ()), c2217181BjNPrevious2.LIZ(), c2217191BjO2)) {
                            int iNextIndex = listIterator2.nextIndex();
                            if (iNextIndex != -1) {
                                int i = iNextIndex + 1;
                                if (i >= list2.size()) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(strLIZ);
                                    sb2.append("_next_page");
                                    String strRelease = StringBuilderCache.release(sb2);
                                    C2217211BjQ c2217211BjQLIZJ2 = c2217191BjO2.LIZJ();
                                    if (c2217211BjQLIZJ2 != null) {
                                        numLJI2 = c2217211BjQLIZJ2.LJI();
                                    } else {
                                        numLJI2 = null;
                                    }
                                    C2217181BjN c2217181BjN3 = new C2217181BjN(strRelease, numLJI2, c2217191BjO2.LIZLLL());
                                    c2217181BjN3.LIZLLL = list2.get(iNextIndex).LIZLLL;
                                    list2.add(c2217181BjN3);
                                } else {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(strLIZ);
                                    sb3.append("_next_page");
                                    String strRelease2 = StringBuilderCache.release(sb3);
                                    C2217211BjQ c2217211BjQLIZJ3 = c2217191BjO2.LIZJ();
                                    if (c2217211BjQLIZJ3 != null) {
                                        numLJI = c2217211BjQLIZJ3.LJI();
                                    } else {
                                        numLJI = null;
                                    }
                                    C2217181BjN c2217181BjN4 = new C2217181BjN(strRelease2, numLJI, c2217191BjO2.LIZLLL());
                                    c2217181BjN4.LIZLLL = list2.get(iNextIndex).LIZLLL;
                                    list2.add(i, c2217181BjN4);
                                }
                                if (C601602Gd.LIZJ(c2217191BjO2.LIZLLL())) {
                                    Iterator<T> it = list2.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        Object next = it.next();
                                        if (Intrinsics.areEqual(((C2217181BjN) next).LIZ(), "fakePage")) {
                                            obj = next;
                                            break;
                                        }
                                    }
                                    C2217181BjN c2217181BjN5 = (C2217181BjN) obj;
                                    if (c2217181BjN5 != null) {
                                        c2217181BjN5.LIZLLL(c2217191BjO2.LIZLLL());
                                    }
                                }
                            }
                        }
                    }
                    LJFF();
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(C01SS.LIZ(String.valueOf(c2217181BjN2.LIZIZ()), c2217181BjN2.LIZ()));
                sb4.append("_next_page");
                progressDataEmpty.setId(StringBuilderCache.release(sb4));
                progressDataEmpty.setPageIndex(0);
                Intrinsics.checkNotNull(progressDataEmpty);
                return progressDataEmpty;
            }
            progressDataEmpty.setId(C01SS.LIZ(String.valueOf(c2217181BjN2.LIZIZ()), c2217181BjN2.LIZ()));
            progressDataEmpty.setPageIndex(0);
            Intrinsics.checkNotNull(progressDataEmpty);
            return progressDataEmpty;
        }
        progressDataEmpty.setId(getReaderClient().getCatalogProvider().getId(0));
        progressDataEmpty.setPageIndex(0);
        if (this.k.containsKey(progressDataEmpty.getId())) {
            Intrinsics.checkNotNull(progressDataEmpty);
            return progressDataEmpty;
        }
        throw new ReaderException(-1001, "can't find progress id");
    }

    public static boolean LIZLLL(String str, String str2, C2217191BjO novelData) {
        Integer numLJI;
        String strLJIIJJI;
        String strLJIIIZ;
        Intrinsics.checkNotNullParameter(novelData, "novelData");
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            C2217211BjQ c2217211BjQLIZJ = novelData.LIZJ();
            if (c2217211BjQLIZJ != null) {
                numLJI = c2217211BjQLIZJ.LJI();
            } else {
                numLJI = null;
            }
            String strValueOf = String.valueOf(numLJI);
            C2217211BjQ c2217211BjQLIZJ2 = novelData.LIZJ();
            if (c2217211BjQLIZJ2 != null) {
                strLJIIJJI = c2217211BjQLIZJ2.LJIIJJI();
            } else {
                strLJIIJJI = null;
            }
            C2217211BjQ c2217211BjQLIZJ3 = novelData.LIZJ();
            if (c2217211BjQLIZJ3 != null) {
                strLJIIIZ = c2217211BjQLIZJ3.LJIIIZ();
            } else {
                strLJIIIZ = null;
            }
            if (str != null && str.length() != 0 && str2 != null && str2.length() != 0 && strValueOf.length() != 0 && strLJIIJJI != null && strLJIIJJI.length() != 0) {
                if (!Intrinsics.areEqual(str, "0") && !Intrinsics.areEqual(strValueOf, "0")) {
                    if (Intrinsics.areEqual(str, strValueOf)) {
                        if (!StringsKt__StringsKt.contains$default((CharSequence) new Regex("\\s").replace(strLJIIJJI, ""), (CharSequence) new Regex("\\s").replace(str2, ""), false, 2, (Object) null) && (strLJIIIZ == null || !StringsKt__StringsKt.contains$default((CharSequence) strLJIIIZ, (CharSequence) str2, false, 2, (Object) null))) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else if (!StringsKt__StringsKt.contains$default((CharSequence) strLJIIJJI, (CharSequence) str2, false, 2, (Object) null)) {
                    if (strLJIIIZ != null && StringsKt__StringsKt.contains$default((CharSequence) strLJIIIZ, (CharSequence) str2, false, 2, (Object) null)) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void LIZ(LinkedHashMap<String, ChapterItem> linkedHashMap, Map.Entry<String, ChapterItem> entry, C2217191BjO c2217191BjO) {
        Integer numLJI;
        Integer numLJI2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(entry.getKey());
        sb.append("_next_page");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(entry.getValue().getChapterId());
        sb2.append("_next_page");
        linkedHashMap.put(strRelease, new ChapterItem(StringBuilderCache.release(sb2), entry.getValue().getChapterName()));
        Map<String, C2217191BjO> map = this.k;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(entry.getKey());
        sb3.append("_next_page");
        map.put(StringBuilderCache.release(sb3), c2217191BjO);
        List<C2217181BjN> list = this.f;
        ListIterator<C2217181BjN> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            C2217181BjN c2217181BjNPrevious = listIterator.previous();
            if (LIZLLL(String.valueOf(c2217181BjNPrevious.LIZIZ()), c2217181BjNPrevious.LIZ(), c2217191BjO)) {
                int iNextIndex = listIterator.nextIndex();
                if (iNextIndex != -1) {
                    int i = iNextIndex + 1;
                    Object obj = null;
                    if (i >= list.size()) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(entry.getValue().getChapterName());
                        sb4.append("_next_page");
                        String strRelease2 = StringBuilderCache.release(sb4);
                        C2217211BjQ c2217211BjQLIZJ = c2217191BjO.LIZJ();
                        if (c2217211BjQLIZJ != null) {
                            numLJI2 = c2217211BjQLIZJ.LJI();
                        } else {
                            numLJI2 = null;
                        }
                        C2217181BjN c2217181BjN = new C2217181BjN(strRelease2, numLJI2, c2217191BjO.LIZLLL());
                        c2217181BjN.LIZLLL = list.get(iNextIndex).LIZLLL;
                        list.add(c2217181BjN);
                    } else {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(entry.getValue().getChapterName());
                        sb5.append("_next_page");
                        String strRelease3 = StringBuilderCache.release(sb5);
                        C2217211BjQ c2217211BjQLIZJ2 = c2217191BjO.LIZJ();
                        if (c2217211BjQLIZJ2 != null) {
                            numLJI = c2217211BjQLIZJ2.LJI();
                        } else {
                            numLJI = null;
                        }
                        C2217181BjN c2217181BjN2 = new C2217181BjN(strRelease3, numLJI, c2217191BjO.LIZLLL());
                        c2217181BjN2.LIZLLL = list.get(iNextIndex).LIZLLL;
                        list.add(i, c2217181BjN2);
                    }
                    if (C601602Gd.LIZJ(c2217191BjO.LIZLLL())) {
                        Iterator<T> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (Intrinsics.areEqual(((C2217181BjN) next).LIZ(), "fakePage")) {
                                obj = next;
                                break;
                            }
                        }
                        C2217181BjN c2217181BjN3 = (C2217181BjN) obj;
                        if (c2217181BjN3 != null) {
                            c2217181BjN3.LIZLLL(c2217191BjO.LIZLLL());
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }
}
