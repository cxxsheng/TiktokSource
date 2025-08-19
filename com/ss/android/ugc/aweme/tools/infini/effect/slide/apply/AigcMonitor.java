package com.ss.android.ugc.aweme.tools.infini.effect.slide.apply;

import X.C0U6Q;
import X.C428510GkQ;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcMonitor {
    public final C0U6Q LIZ;
    public int LIZIZ;
    public final long LIZJ;
    public final Lazy LIZLLL;
    public int LJ;
    public long LJFF;
    public boolean LJI;

    public final ConcurrentHashMap<String, C428510GkQ> LIZJ() {
        return (ConcurrentHashMap) this.LIZLLL.getValue();
    }

    public final void LJ() {
        Collection<C428510GkQ> collectionValues = LIZJ().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        int i = 1;
        if (!collectionValues.isEmpty()) {
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                if (!((C428510GkQ) it.next()).LJ) {
                    return;
                }
            }
        }
        if (LIZJ().size() < this.LIZIZ) {
            return;
        }
        C0U6Q c0u6q = this.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("aigc_request_count", Integer.valueOf(LIZJ().size()));
        Collection<C428510GkQ> collectionValues2 = LIZJ().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        for (C428510GkQ c428510GkQ : collectionValues2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aigc_duration_");
            sb.append(c428510GkQ.LIZ);
            linkedHashMap.put(StringBuilderCache.release(sb), Long.valueOf(c428510GkQ.LIZJ));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aigc_status_");
            sb2.append(c428510GkQ.LIZ);
            linkedHashMap.put(StringBuilderCache.release(sb2), Integer.valueOf(c428510GkQ.LIZLLL));
        }
        linkedHashMap.put("aigc_all_time", Long.valueOf(System.currentTimeMillis() - this.LIZJ));
        linkedHashMap.put("aigc_really_request", Long.valueOf(this.LJFF));
        linkedHashMap.put("aigc_unify_loading", Boolean.valueOf(this.LJI));
        Collection<C428510GkQ> collectionValues3 = LIZJ().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues3, "<get-values>(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues3, 10));
        Iterator<T> it2 = collectionValues3.iterator();
        while (it2.hasNext()) {
            arrayList.add(Integer.valueOf(((C428510GkQ) it2.next()).LIZLLL));
        }
        if (!arrayList.isEmpty()) {
            Iterator it3 = arrayList.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                if (((Number) it3.next()).intValue() != 1) {
                    i = 2;
                    if (!arrayList.isEmpty()) {
                        Iterator it4 = arrayList.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                break;
                            }
                            if (((Number) it4.next()).intValue() != 2) {
                                i = 3;
                                if (!arrayList.isEmpty()) {
                                    Iterator it5 = arrayList.iterator();
                                    while (true) {
                                        if (it5.hasNext()) {
                                            if (((Number) it5.next()).intValue() != 3) {
                                                i = 4;
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        linkedHashMap.put("aigc_all_status", Integer.valueOf(i));
        c0u6q.LIZLLL(linkedHashMap);
    }

    public AigcMonitor(C0U6Q videoCallback) {
        Intrinsics.checkNotNullParameter(videoCallback, "videoCallback");
        this.LIZ = videoCallback;
        this.LIZJ = System.currentTimeMillis();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(788));
    }

    public final void LIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        C428510GkQ c428510GkQ = LIZJ().get(id);
        if (c428510GkQ != null) {
            c428510GkQ.LIZJ = System.currentTimeMillis() - c428510GkQ.LIZIZ;
            c428510GkQ.LIZLLL = 2;
            c428510GkQ.LJ = true;
        }
        LJ();
    }

    public final void LIZLLL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (id.length() == 0) {
            return;
        }
        ConcurrentHashMap<String, C428510GkQ> concurrentHashMapLIZJ = LIZJ();
        C428510GkQ c428510GkQ = new C428510GkQ();
        c428510GkQ.LIZIZ = System.currentTimeMillis();
        int i = this.LJ;
        this.LJ = i + 1;
        c428510GkQ.LIZ = i;
        concurrentHashMapLIZJ.put(id, c428510GkQ);
    }

    public final void LIZIZ(String id, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(id, "id");
        C428510GkQ c428510GkQ = LIZJ().get(id);
        if (c428510GkQ != null) {
            c428510GkQ.LIZJ = System.currentTimeMillis() - c428510GkQ.LIZIZ;
            if (z) {
                i = 1;
            } else {
                i = 3;
            }
            c428510GkQ.LIZLLL = i;
            c428510GkQ.LJ = true;
        }
        LJ();
    }
}
