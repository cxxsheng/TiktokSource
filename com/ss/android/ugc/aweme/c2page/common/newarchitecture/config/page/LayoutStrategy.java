package com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page;

import X.C1B7B;
import X.C1B7C;
import X.C1B7E;
import X.C1B7F;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.layout.ElementPacker;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes42.dex */
public abstract class LayoutStrategy {
    public C1B7E LIZ = C1B7F.LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS877S0100000_46(this, 169));

    public abstract List<ElementPacker> LIZJ();

    public final List<ElementPacker> LIZLLL() {
        return (List) this.LIZIZ.getValue();
    }

    public void LIZIZ() {
        Iterator<T> it = LIZLLL().iterator();
        while (it.hasNext()) {
            ((ElementPacker) it.next()).LIZ.clear();
        }
        this.LIZ = C1B7F.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutStrategy] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.ArrayList, java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.List] */
    public List<Aweme> LIZ(List<? extends Aweme> awemeList) {
        C1B7F c1b7f;
        int iIndexOf;
        C1B7F c1b7f2;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        if (!LIZLLL().isEmpty()) {
            for (ElementPacker elementPacker : LIZLLL()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : awemeList) {
                    Boolean boolValueOf = Boolean.valueOf(elementPacker.LIZIZ((Aweme) obj));
                    Object arrayList = linkedHashMap.get(boolValueOf);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(boolValueOf, arrayList);
                    }
                    ((List) arrayList).add(obj);
                }
                LinkedBlockingQueue<Aweme> linkedBlockingQueue = elementPacker.LIZ;
                List listEmptyList = (List) linkedHashMap.get(Boolean.TRUE);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                linkedBlockingQueue.addAll(listEmptyList);
                awemeList = (List) linkedHashMap.get(Boolean.FALSE);
                if (awemeList == 0) {
                    awemeList = CollectionsKt__CollectionsKt.emptyList();
                }
            }
            awemeList = new ArrayList<>();
            C1B7E c1b7e = this.LIZ;
            if (!(c1b7e instanceof C1B7F)) {
                if (c1b7e instanceof C1B7B) {
                    Iterator it = LIZLLL().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(next.getClass()), ((C1B7B) c1b7e).LIZ)) {
                            if (next != null && (iIndexOf = LIZLLL().indexOf(next)) != -1) {
                                LJ(this.LIZ, awemeList, LIZLLL().subList(iIndexOf, LIZLLL().size()));
                                if (Intrinsics.areEqual(this.LIZ, C1B7F.LIZ)) {
                                    do {
                                        c1b7f2 = C1B7F.LIZ;
                                        LJ(c1b7f2, awemeList, LIZLLL());
                                    } while (Intrinsics.areEqual(this.LIZ, c1b7f2));
                                    return awemeList;
                                }
                            }
                        }
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                do {
                    c1b7f = C1B7F.LIZ;
                    LJ(c1b7f, awemeList, LIZLLL());
                } while (Intrinsics.areEqual(this.LIZ, c1b7f));
            }
        }
        return awemeList;
    }

    public final void LJ(C1B7E c1b7e, ArrayList<Aweme> arrayList, List<? extends ElementPacker> list) {
        Iterator<? extends ElementPacker> it = list.iterator();
        while (it.hasNext()) {
            C1B7C c1b7cLJII = it.next().LJII(this, c1b7e, false, AFLambdaS353S0000000_1.get$arr$(91));
            arrayList.addAll(c1b7cLJII.LIZ);
            c1b7e = c1b7cLJII.LIZIZ;
            if (!Intrinsics.areEqual(c1b7e, C1B7F.LIZ)) {
                break;
            }
        }
        this.LIZ = c1b7e;
    }
}
