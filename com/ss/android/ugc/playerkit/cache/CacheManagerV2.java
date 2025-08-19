package com.ss.android.ugc.playerkit.cache;

import X.C13PL;
import X.C13QI;
import X.C13QJ;
import X.C13QK;
import X.C13QL;
import X.C13QM;
import X.C13QN;
import X.C13QO;
import X.C13QS;
import X.C785990Ule;
import X.InterfaceC20045313Om;
import com.ss.android.ugc.playerkit.cache.ICacheManager;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS454S0000000_40;
import kotlin.jvm.internal.ALambdaS977S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class CacheManagerV2 implements ICacheManager {
    public static final CacheManagerV2 LIZIZ = new CacheManagerV2();
    public static final ConcurrentHashMap<String, C13QL> LIZJ = new ConcurrentHashMap<>();
    public static Lambda LIZLLL = AFLambdaS454S0000000_40.get$arr$(10);

    @Override // com.ss.android.ugc.playerkit.cache.ICacheManager
    public final void LIZJ(SimVideoUrlModel simVideoUrlModel) {
        if (simVideoUrlModel == null) {
            return;
        }
        LIZJ.remove(LJIIIZ(simVideoUrlModel));
    }

    @Override // com.ss.android.ugc.playerkit.cache.ICacheManager
    public final void LJ(InterfaceC20045313Om<String, C13QM> func) {
        Intrinsics.checkNotNullParameter(func, "func");
        LIZLLL = new ALambdaS977S0100000_40(func, (InterfaceC20045313Om<String, C13QM>) 24);
    }

    public static C13QJ LJII(SimVideoUrlModel simVideoUrlModel) {
        C13QL c13ql = LIZJ.get(LJIIIZ(simVideoUrlModel));
        if (c13ql == null) {
            return C13QS.LIZ;
        }
        return c13ql;
    }

    public static String LJIIIIZZ(String str) {
        String[] strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null).toArray(new String[0]);
        if (strArr.length <= 1) {
            return str;
        }
        return strArr[0];
    }

    public static String LJIIIZ(SimVideoUrlModel simVideoUrlModel) {
        String dashVideoId = simVideoUrlModel.getDashVideoId();
        if (dashVideoId == null) {
            String urlKey = simVideoUrlModel.getUrlKey();
            if (urlKey == null) {
                urlKey = "";
            }
            return LJIIIIZZ(urlKey);
        }
        return dashVideoId;
    }

    @Override // com.ss.android.ugc.playerkit.cache.ICacheManager
    public final C13QJ LIZIZ(String str) {
        if (str == null) {
            return C13QS.LIZ;
        }
        String strLIZIZ = C13QI.LIZIZ(str);
        if (strLIZIZ == null) {
            strLIZIZ = LJIIIIZZ(str);
        }
        C13QL c13ql = LIZJ.get(strLIZIZ);
        if (c13ql == null) {
            return C13QS.LIZ;
        }
        return c13ql;
    }

    @Override // com.ss.android.ugc.playerkit.cache.ICacheManager
    public final C13QJ LJFF(String str) {
        if (str == null) {
            return C13QS.LIZ;
        }
        String strLIZIZ = C13QI.LIZIZ(str);
        if (strLIZIZ == null) {
            strLIZIZ = LJIIIIZZ(str);
        }
        C13QL c13ql = LIZJ.get(strLIZIZ);
        if (c13ql == null) {
            return C13QS.LIZ;
        }
        if (PlayerSettingCenter.getCacheInfoByCacheKeyOpt().booleanValue()) {
            return c13ql.LJ(str);
        }
        if (Intrinsics.areEqual(c13ql.key(), str)) {
            return c13ql;
        }
        return C13QS.LIZ;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r3v2, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r3v3, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r3v4, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r3v7, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    public final C13QJ LJI(SimVideoUrlModel simVideoUrlModel) {
        C13QK c13qk;
        if (!simVideoUrlModel.hasValidDash()) {
            C13QJ c13qjLIZLLL = LIZLLL(simVideoUrlModel, ICacheManager.CacheMode.FromMemory);
            if (!Intrinsics.areEqual(c13qjLIZLLL, C13QS.LIZ)) {
                LIZLLL.invoke(c13qjLIZLLL.key(), Long.valueOf(c13qjLIZLLL.LIZJ()));
            } else {
                List<SimBitRate> bitRate = simVideoUrlModel.getBitRate();
                if (bitRate != null) {
                    Iterator<T> it = bitRate.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        SimBitRate simBitRate = (SimBitRate) next;
                        if (simBitRate.getUrlKey() != null) {
                            ?? r3 = LIZLLL;
                            String urlKey = simBitRate.getUrlKey();
                            Intrinsics.checkNotNull(urlKey);
                            if (((C13QJ) r3.invoke(urlKey, Long.valueOf(simBitRate.getSize()))).LIZIZ() > 0) {
                                if (next == null) {
                                    break;
                                }
                            }
                        }
                    }
                    LIZLLL.invoke(LJIIIZ(simVideoUrlModel), Long.valueOf(simVideoUrlModel.getSize()));
                } else {
                    LIZLLL.invoke(LJIIIZ(simVideoUrlModel), Long.valueOf(simVideoUrlModel.getSize()));
                }
            }
            ConcurrentHashMap<String, C13QL> concurrentHashMap = LIZJ;
            String strLJIIIZ = LJIIIZ(simVideoUrlModel);
            if (concurrentHashMap.get(strLJIIIZ) == null) {
                concurrentHashMap.putIfAbsent(strLJIIIZ, new C13QO(LJIIIZ(simVideoUrlModel)));
            }
        } else {
            C13QJ c13qjLIZLLL2 = LIZLLL(simVideoUrlModel, ICacheManager.CacheMode.FromMemory);
            if (!Intrinsics.areEqual(c13qjLIZLLL2, C13QS.LIZ)) {
                Iterator<T> it2 = c13qjLIZLLL2.children().iterator();
                while (it2.hasNext()) {
                    LIZLLL.invoke(((C13QJ) it2.next()).key(), Long.valueOf(c13qjLIZLLL2.LIZJ()));
                }
            } else {
                String originUri = simVideoUrlModel.getOriginUri();
                if (originUri != null && (c13qk = C13QI.LIZIZ.get(originUri)) != null) {
                    Collection<C785990Ule> collectionValues = c13qk.LIZ.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    List<C785990Ule> list = CollectionsKt___CollectionsKt.toList(collectionValues);
                    if (list != null) {
                        for (C785990Ule c785990Ule : list) {
                            LIZLLL.invoke(c785990Ule.LIZ, Long.valueOf(c785990Ule.LIZJ));
                        }
                    }
                }
            }
            ConcurrentHashMap<String, C13QL> concurrentHashMap2 = LIZJ;
            String strLJIIIZ2 = LJIIIZ(simVideoUrlModel);
            if (concurrentHashMap2.get(strLJIIIZ2) != null || concurrentHashMap2.putIfAbsent(strLJIIIZ2, new C13QN(LJIIIZ(simVideoUrlModel))) == null) {
            }
        }
        return LJII(simVideoUrlModel);
    }

    @Override // com.ss.android.ugc.playerkit.cache.ICacheManager
    public final C13QJ LIZLLL(SimVideoUrlModel simVideoUrlModel, ICacheManager.CacheMode cacheMode) {
        Intrinsics.checkNotNullParameter(cacheMode, "cacheMode");
        if (simVideoUrlModel == null) {
            return C13QS.LIZ;
        }
        int i = C13PL.LIZ[cacheMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    C13QJ c13qjLJII = LJII(simVideoUrlModel);
                    if (Intrinsics.areEqual(c13qjLJII, C13QS.LIZ) || (PlayerSettingCenter.getTryQueryCacheAgain() && c13qjLJII.LIZIZ() <= 0)) {
                        return LJI(simVideoUrlModel);
                    }
                    return c13qjLJII;
                }
                throw new NoWhenBranchMatchedException();
            }
            return LJI(simVideoUrlModel);
        }
        return LJII(simVideoUrlModel);
    }

    @Override // com.ss.android.ugc.playerkit.cache.ICacheManager
    public final void LIZ(String str, long j, long j2, ICacheManager.CacheFrom from) {
        C13QL c13ql;
        C13QL c13qlPutIfAbsent;
        C13QL c13qlPutIfAbsent2;
        Intrinsics.checkNotNullParameter(from, "from");
        if (j2 > 0 && j > 0 && str != null) {
            String strLIZIZ = C13QI.LIZIZ(str);
            if (strLIZIZ != null) {
                ConcurrentHashMap<String, C13QL> concurrentHashMap = LIZJ;
                C13QL c13qn = concurrentHashMap.get(strLIZIZ);
                if (c13qn == null && (c13qlPutIfAbsent2 = concurrentHashMap.putIfAbsent(strLIZIZ, (c13qn = new C13QN(strLIZIZ)))) != null) {
                    c13qn = c13qlPutIfAbsent2;
                }
                c13ql = c13qn;
            } else {
                String strLJIIIIZZ = LJIIIIZZ(str);
                ConcurrentHashMap<String, C13QL> concurrentHashMap2 = LIZJ;
                C13QL c13qo = concurrentHashMap2.get(strLJIIIIZZ);
                if (c13qo == null && (c13qlPutIfAbsent = concurrentHashMap2.putIfAbsent(strLJIIIIZZ, (c13qo = new C13QO(strLJIIIIZZ)))) != null) {
                    c13qo = c13qlPutIfAbsent;
                }
                c13ql = c13qo;
            }
            c13ql.LIZ(str, j, j2, from);
        }
    }
}
