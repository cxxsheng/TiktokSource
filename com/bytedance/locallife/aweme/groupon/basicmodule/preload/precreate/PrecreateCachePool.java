package com.bytedance.locallife.aweme.groupon.basicmodule.preload.precreate;

import X.C1002310c54;
import X.C427220GiL;
import X.C972830bJW;
import X.C973550bKg;
import X.C974270bLq;
import X.C974280bLr;
import X.C974310bLu;
import X.InterfaceC973870bLC;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.TriggerAction;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.UtilsKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PrecreateCachePool {
    public final Map<C974280bLr, Map<C974310bLu, List<C974270bLq>>> LIZ = new LinkedHashMap();
    public final Map<String, Boolean> LIZIZ = new LinkedHashMap();
    public final Map<String, Integer> LIZJ = new LinkedHashMap();
    public final Map<String, Integer> LIZLLL = new LinkedHashMap();

    public final void LIZLLL() {
        Unit unit;
        synchronized (this.LIZ) {
            Iterator it = ((LinkedHashMap) this.LIZ).entrySet().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((Map) ((Map.Entry) it.next()).getValue()).entrySet().iterator();
                while (it2.hasNext()) {
                    Iterator it3 = ((Iterable) ((Map.Entry) it2.next()).getValue()).iterator();
                    while (it3.hasNext()) {
                        try {
                            InterfaceC973870bLC interfaceC973870bLC = ((C974270bLq) it3.next()).LIZ;
                            if (interfaceC973870bLC != null) {
                                interfaceC973870bLC.LJIILLIIL();
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                            Result.m1866constructorimpl(unit);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas2.pre1.pre49.PrecreateCachePool", "relal", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }
            }
            ((LinkedHashMap) this.LIZ).clear();
        }
    }

    public final Map<C974310bLu, Integer> LIZIZ(C974280bLr page) {
        Map<C974310bLu, Integer> map;
        Intrinsics.checkNotNullParameter(page, "page");
        synchronized (this.LIZ) {
            Map map2 = (Map) ((LinkedHashMap) this.LIZ).get(page);
            if (map2 != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
                for (Object obj : map2.entrySet()) {
                    linkedHashMap.put(((Map.Entry) obj).getKey(), Integer.valueOf(((List) ((Map.Entry) obj).getValue()).size()));
                }
                map = MapsKt__MapsKt.toMap(linkedHashMap);
            } else {
                map = null;
            }
        }
        return map;
    }

    public final void LJ(Context context, NearbyPageType nearbyPageType) {
        Collection collectionValues;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        synchronized (this.LIZ) {
            Map map = (Map) ((LinkedHashMap) this.LIZ).get(new C974280bLr(context, nearbyPageType));
            if (map != null && (collectionValues = map.values()) != null) {
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((List) it.next()).iterator();
                    while (it2.hasNext()) {
                        InterfaceC973870bLC interfaceC973870bLC = ((C974270bLq) it2.next()).LIZ;
                        if (interfaceC973870bLC != null) {
                            interfaceC973870bLC.LJIILLIIL();
                        }
                    }
                }
            }
            this.LIZ.remove(new C974280bLr(context, nearbyPageType));
        }
    }

    public final InterfaceC973870bLC LIZ(Context context, NearbyPageType nearbyPageType, String url) {
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        Intrinsics.checkNotNullParameter(url, "url");
        int iIntValue3 = -1;
        if (!UtilsKt.LIZJ()) {
            LJFF(url, -1, nearbyPageType, null);
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("尝试获取预创建容器，对应的url为");
        sb.append(url);
        sb.append(",context为");
        sb.append(context);
        sb.append(",nearbyPageType为");
        sb.append(nearbyPageType);
        UtilsKt.LJFF(StringBuilderCache.release(sb));
        Integer num = (Integer) ((LinkedHashMap) this.LIZJ).get(url);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Integer num2 = (Integer) ((LinkedHashMap) this.LIZLLL).get(url);
        if (num2 != null) {
            iIntValue3 = num2.intValue();
        }
        if (iIntValue < iIntValue3) {
            Map<String, Integer> map = this.LIZJ;
            Integer num3 = (Integer) ((LinkedHashMap) map).get(url);
            if (num3 != null) {
                iIntValue2 = num3.intValue();
            } else {
                iIntValue2 = 0;
            }
            map.put(url, Integer.valueOf(iIntValue2 + 1));
        }
        synchronized (this.LIZ) {
            Map map2 = (Map) ((LinkedHashMap) this.LIZ).get(new C974280bLr(context, nearbyPageType));
            if (map2 != null && !map2.isEmpty()) {
                List list = (List) map2.get(new C974310bLu(url));
                if (list != null && !list.isEmpty()) {
                    C974270bLq c974270bLq = (C974270bLq) list.remove(0);
                    InterfaceC973870bLC interfaceC973870bLC = c974270bLq.LIZ;
                    if (interfaceC973870bLC == null) {
                        LJFF(url, -4, nearbyPageType, null);
                        return null;
                    }
                    if (!interfaceC973870bLC.isPreloadSuccess()) {
                        LJFF(url, -5, nearbyPageType, null);
                        return null;
                    }
                    InterfaceC973870bLC interfaceC973870bLC2 = c974270bLq.LIZ;
                    LJFF(url, 1, nearbyPageType, c974270bLq.LIZIZ);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("触发了获取预创建容器，对应的url为");
                    sb2.append(url);
                    UtilsKt.LJFF(StringBuilderCache.release(sb2));
                    return interfaceC973870bLC2;
                }
                LJFF(url, -3, nearbyPageType, null);
                return null;
            }
            LJFF(url, -2, nearbyPageType, null);
            return null;
        }
    }

    public final void LIZJ(C974280bLr page, C974310bLu key, C974270bLq c974270bLq) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.LIZ) {
            if (c974270bLq == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("预创建产物放入缓存池，对应的页面类型为");
            sb.append(page);
            sb.append(",key为");
            sb.append(key);
            UtilsKt.LJFF(StringBuilderCache.release(sb));
            if (this.LIZ.containsKey(page)) {
                Map map = (Map) ((LinkedHashMap) this.LIZ).get(page);
                if (map == null) {
                    this.LIZ.put(page, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(key, CollectionsKt__CollectionsKt.mutableListOf(c974270bLq))));
                } else {
                    List list = (List) map.get(key);
                    if (list == null) {
                        map.put(key, CollectionsKt__CollectionsKt.mutableListOf(c974270bLq));
                    } else {
                        list.add(c974270bLq);
                    }
                }
            } else {
                this.LIZ.put(page, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(key, CollectionsKt__CollectionsKt.mutableListOf(c974270bLq))));
            }
        }
    }

    public final void LJFF(final String str, final int i, final NearbyPageType nearbyPageType, final TriggerAction triggerAction) {
        int iIntValue;
        int iIntValue2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取创建预容器，code:");
        sb.append(i);
        sb.append(",url:");
        sb.append(str);
        UtilsKt.LJFF(StringBuilderCache.release(sb));
        Integer num = (Integer) ((LinkedHashMap) this.LIZJ).get(str);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Integer num2 = (Integer) ((LinkedHashMap) this.LIZLLL).get(str);
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = -1;
        }
        if (iIntValue <= iIntValue2) {
            Object obj = ((LinkedHashMap) this.LIZIZ).get(str);
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(obj, bool)) {
                if (Intrinsics.areEqual(((LinkedHashMap) this.LIZJ).get(str), ((LinkedHashMap) this.LIZLLL).get(str))) {
                    this.LIZIZ.put(str, bool);
                }
                if (i == 1) {
                    C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
                    NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(nearbyPageType);
                    if (nearbyC2FmpManagerLIZIZ != null) {
                        nearbyC2FmpManagerLIZIZ.LJJIFFI(str, false, true);
                    }
                }
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: com.bytedance.locallife.aweme.groupon.basicmodule.preload.precreate.PrecreateCachePool$reportPreloadContainerGetResult$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", String.valueOf(i)), TuplesKt.to("load_url", str), TuplesKt.to("in_valid_days", C427220GiL.LIZ(UtilsKt.LJ())), TuplesKt.to("page_type", nearbyPageType.getEnterFrom()), TuplesKt.to("type", "precreate"));
                        TriggerAction triggerAction2 = triggerAction;
                        int i2 = i;
                        PrecreateCachePool precreateCachePool = this;
                        if (triggerAction2 != null) {
                            mapMutableMapOf.put("trigger_action", triggerAction2.name());
                        }
                        if (i2 != 1) {
                            synchronized (precreateCachePool.LIZ) {
                                mapMutableMapOf.put("preload_urls", CollectionsKt___CollectionsKt.joinToString$default(((LinkedHashMap) precreateCachePool.LIZ).values(), null, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(35), 31, null));
                            }
                        }
                        C1002310c54.LIZJ("nearby_c2_lynx_preload_result", mapMutableMapOf);
                    }
                });
            }
        }
    }
}
