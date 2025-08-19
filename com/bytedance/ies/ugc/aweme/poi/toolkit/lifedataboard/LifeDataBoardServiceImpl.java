package com.bytedance.ies.ugc.aweme.poi.toolkit.lifedataboard;

import X.C1508730pFs;
import X.C1508760pFv;
import X.C1508970pGG;
import X.C1508980pGH;
import X.C1508990pGI;
import X.C1509000pGJ;
import X.InterfaceC1509010pGK;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.poi.service.ILifeDataBoardService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LifeDataBoardServiceImpl implements ILifeDataBoardService {
    public static volatile LifeDataBoardServiceImpl LIZ;

    public static LifeDataBoardServiceImpl LJIIJJI() {
        if (LIZ == null) {
            synchronized (LifeDataBoardServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LifeDataBoardServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.ILifeDataBoardService
    public final ConcurrentHashMap<String, ConcurrentHashMap<String, ConcurrentHashMap<String, C1508730pFs>>> LIZJ() {
        return C1508980pGH.LIZ.LIZIZ.LIZIZ;
    }

    public static ILifeDataBoardService LJIIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILifeDataBoardService.class, false);
        if (serviceFromMap != null) {
            return (ILifeDataBoardService) serviceFromMap;
        }
        return LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.ILifeDataBoardService
    public final boolean LJFF(String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        C1508990pGI c1508990pGI = C1508980pGH.LIZ;
        c1508990pGI.getClass();
        if (!C1508970pGG.LIZ(domain)) {
            return false;
        }
        c1508990pGI.LIZ.remove(domain);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.ILifeDataBoardService
    public final boolean LIZIZ(String key, String domain) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(domain, "domain");
        C1508990pGI c1508990pGI = C1508980pGH.LIZ;
        c1508990pGI.getClass();
        ConcurrentHashMap<String, WeakReference<Object>> concurrentHashMap = c1508990pGI.LIZ.get(domain);
        if (concurrentHashMap != null) {
            concurrentHashMap.remove(key);
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.ILifeDataBoardService
    public final boolean LJIIIIZZ(String key, String domain) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(domain, "domain");
        C1508990pGI c1508990pGI = C1508980pGH.LIZ;
        c1508990pGI.getClass();
        ConcurrentHashMap<String, WeakReference<Object>> concurrentHashMap = c1508990pGI.LIZ.get(domain);
        if (concurrentHashMap != null) {
            return concurrentHashMap.containsKey(key);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.ILifeDataBoardService
    public final Object LJIIIZ(String key, String domain) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(domain, "domain");
        return C1508980pGH.LIZ.LIZ(key, domain);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.ILifeDataBoardService
    public final boolean LJII(String domain, InterfaceC1509010pGK callback) {
        ConcurrentHashMap<String, ArrayList<C1508760pFv>> concurrentHashMap;
        ArrayList<C1508760pFv> arrayList;
        InterfaceC1509010pGK interfaceC1509010pGK;
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1508990pGI c1508990pGI = C1508980pGH.LIZ;
        c1508990pGI.getClass();
        C1509000pGJ c1509000pGJ = c1508990pGI.LIZIZ;
        c1509000pGJ.getClass();
        if (C1508970pGG.LIZ(domain) && (concurrentHashMap = c1509000pGJ.LIZ.get(domain)) != null && (arrayList = concurrentHashMap.get("")) != null) {
            Iterator<C1508760pFv> it = arrayList.iterator();
            C1508760pFv c1508760pFv = null;
            while (it.hasNext()) {
                C1508760pFv next = it.next();
                WeakReference<InterfaceC1509010pGK> weakReference = next.LIZIZ;
                if (weakReference != null) {
                    interfaceC1509010pGK = weakReference.get();
                } else {
                    interfaceC1509010pGK = null;
                }
                if (Intrinsics.areEqual(interfaceC1509010pGK, callback)) {
                    c1508760pFv = next;
                }
            }
            if (c1508760pFv != null) {
                arrayList.remove(c1508760pFv);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.ILifeDataBoardService
    public final boolean LJI(Object obj, String key, String domain) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(domain, "domain");
        return C1508980pGH.LIZ(obj, key, domain);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.ILifeDataBoardService
    public final boolean LIZ(InterfaceC1509010pGK callback, String key, String domain) {
        ConcurrentHashMap<String, ArrayList<C1508760pFv>> concurrentHashMap;
        ArrayList<C1508760pFv> arrayList;
        InterfaceC1509010pGK interfaceC1509010pGK;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(domain, "domain");
        C1508990pGI c1508990pGI = C1508980pGH.LIZ;
        c1508990pGI.getClass();
        C1509000pGJ c1509000pGJ = c1508990pGI.LIZIZ;
        c1509000pGJ.getClass();
        if (C1508970pGG.LIZIZ(key) && (concurrentHashMap = c1509000pGJ.LIZ.get(domain)) != null && (arrayList = concurrentHashMap.get(key)) != null) {
            Iterator<C1508760pFv> it = arrayList.iterator();
            C1508760pFv c1508760pFv = null;
            while (it.hasNext()) {
                C1508760pFv next = it.next();
                WeakReference<InterfaceC1509010pGK> weakReference = next.LIZIZ;
                if (weakReference != null) {
                    interfaceC1509010pGK = weakReference.get();
                } else {
                    interfaceC1509010pGK = null;
                }
                if (Intrinsics.areEqual(interfaceC1509010pGK, callback)) {
                    c1508760pFv = next;
                }
            }
            if (c1508760pFv != null) {
                arrayList.remove(c1508760pFv);
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0072  */
    @Override // com.ss.android.ugc.aweme.poi.service.ILifeDataBoardService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(java.lang.String r6, X.InterfaceC1509010pGK r7, boolean r8) {
        /*
            r5 = this;
            java.lang.String r0 = "domain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0pGI r0 = X.C1508980pGH.LIZ
            r0.getClass()
            X.0pGJ r3 = r0.LIZIZ
            r3.getClass()
            boolean r0 = X.C1508970pGG.LIZ(r6)
            r4 = 0
            if (r0 == 0) goto L53
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.ArrayList<X.0pFv>>> r0 = r3.LIZ
            java.lang.Object r0 = r0.get(r6)
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.lang.String r2 = ""
            if (r0 == 0) goto L56
            java.lang.Object r1 = r0.get(r2)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            if (r1 == 0) goto L56
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L56
            java.util.Iterator r1 = r1.iterator()
        L39:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L56
            java.lang.Object r0 = r1.next()
            X.0pFv r0 = (X.C1508760pFv) r0
            java.lang.ref.WeakReference<X.0pGK> r0 = r0.LIZIZ
            if (r0 == 0) goto L54
            java.lang.Object r0 = r0.get()
        L4d:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L39
        L53:
            return r4
        L54:
            r0 = 0
            goto L4d
        L56:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.ArrayList<X.0pFv>>> r0 = r3.LIZ
            boolean r0 = r0.containsKey(r6)
            if (r0 != 0) goto L68
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.ArrayList<X.0pFv>>> r1 = r3.LIZ
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.put(r6, r0)
        L68:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.ArrayList<X.0pFv>>> r0 = r3.LIZ
            java.lang.Object r1 = r0.get(r6)
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            if (r1 == 0) goto L53
            boolean r0 = r1.containsKey(r2)
            if (r0 != 0) goto L80
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.put(r2, r0)
        L80:
            java.lang.Object r2 = r1.get(r2)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            if (r2 == 0) goto L97
            X.0pFv r1 = new X.0pFv
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r7)
            r1.<init>(r0)
            r1.LIZ = r8
            r2.add(r1)
        L97:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.poi.toolkit.lifedataboard.LifeDataBoardServiceImpl.LIZLLL(java.lang.String, X.0pGK, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    @Override // com.ss.android.ugc.aweme.poi.service.ILifeDataBoardService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJ(java.lang.String r7, X.InterfaceC1509010pGK r8, java.lang.String r9, boolean r10, boolean r11) {
        /*
            r6 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "domain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.0pGI r4 = X.C1508980pGH.LIZ
            r4.getClass()
            X.0pGJ r2 = r4.LIZIZ
            r2.getClass()
            boolean r0 = X.C1508970pGG.LIZIZ(r7)
            r3 = 0
            r5 = 0
            if (r0 == 0) goto L57
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.ArrayList<X.0pFv>>> r0 = r2.LIZ
            java.lang.Object r0 = r0.get(r9)
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            if (r0 == 0) goto L63
            java.lang.Object r1 = r0.get(r7)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            if (r1 == 0) goto L63
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L63
            java.util.Iterator r1 = r1.iterator()
        L3d:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r0 = r1.next()
            X.0pFv r0 = (X.C1508760pFv) r0
            java.lang.ref.WeakReference<X.0pGK> r0 = r0.LIZIZ
            if (r0 == 0) goto L61
            java.lang.Object r0 = r0.get()
        L51:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r0 == 0) goto L3d
        L57:
            if (r10 == 0) goto L60
            java.lang.Object r0 = r4.LIZ(r7, r9)
            r8.LIZ(r9, r0, r7, r3)
        L60:
            return r5
        L61:
            r0 = r3
            goto L51
        L63:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.ArrayList<X.0pFv>>> r0 = r2.LIZ
            boolean r0 = r0.containsKey(r9)
            if (r0 != 0) goto L75
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.ArrayList<X.0pFv>>> r1 = r2.LIZ
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.put(r9, r0)
        L75:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.ArrayList<X.0pFv>>> r0 = r2.LIZ
            java.lang.Object r1 = r0.get(r9)
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            if (r1 == 0) goto L57
            boolean r0 = r1.containsKey(r7)
            if (r0 != 0) goto L8d
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.put(r7, r0)
        L8d:
            java.lang.Object r2 = r1.get(r7)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            if (r2 == 0) goto La4
            X.0pFv r1 = new X.0pFv
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r8)
            r1.<init>(r0)
            r1.LIZ = r11
            r2.add(r1)
        La4:
            r5 = 1
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.poi.toolkit.lifedataboard.LifeDataBoardServiceImpl.LJ(java.lang.String, X.0pGK, java.lang.String, boolean, boolean):boolean");
    }
}
