package com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload;

import X.C1002310c54;
import X.C427220GiL;
import X.C972830bJW;
import X.C973550bKg;
import X.C974270bLq;
import X.C974280bLr;
import X.C974310bLu;
import X.InterfaceC973870bLC;
import android.content.Context;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.TriggerAction;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.UtilsKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PreloadedCachePool {
    public final Map<String, Boolean> LIZ = new LinkedHashMap();
    public final Map<C974280bLr, Map<C974310bLu, List<C974270bLq>>> LIZIZ = new LinkedHashMap();
    public final Map<String, Integer> LIZJ = new LinkedHashMap();
    public final Map<String, Integer> LIZLLL = new LinkedHashMap();

    public final Map<C974310bLu, Integer> LIZ(C974280bLr page) {
        Map<C974310bLu, Integer> map;
        Intrinsics.checkNotNullParameter(page, "page");
        synchronized (this.LIZIZ) {
            Map map2 = (Map) ((LinkedHashMap) this.LIZIZ).get(page);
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

    public final void LIZJ(Context context, NearbyPageType nearbyPageType) {
        Collection collectionValues;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        synchronized (this.LIZIZ) {
            Map map = (Map) ((LinkedHashMap) this.LIZIZ).get(new C974280bLr(context, nearbyPageType));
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
            this.LIZIZ.remove(new C974280bLr(context, nearbyPageType));
        }
    }

    public final void LIZIZ(C974280bLr page, C974310bLu key, C974270bLq c974270bLq) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.LIZIZ) {
            if (c974270bLq == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("预加载产物放入缓存池，对应的页面类型为");
            sb.append(page);
            sb.append(",key为");
            sb.append(key);
            sb.append(",预加载产物为");
            sb.append(c974270bLq);
            UtilsKt.LJFF(StringBuilderCache.release(sb));
            if (this.LIZIZ.containsKey(page)) {
                Map map = (Map) ((LinkedHashMap) this.LIZIZ).get(page);
                if (map == null) {
                    this.LIZIZ.put(page, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(key, CollectionsKt__CollectionsKt.mutableListOf(c974270bLq))));
                } else {
                    List list = (List) map.get(key);
                    if (list == null) {
                        map.put(key, CollectionsKt__CollectionsKt.mutableListOf(c974270bLq));
                    } else {
                        list.add(c974270bLq);
                    }
                }
            } else {
                this.LIZIZ.put(page, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(key, CollectionsKt__CollectionsKt.mutableListOf(c974270bLq))));
            }
        }
    }

    public final void LIZLLL(final String str, final int i, final NearbyPageType nearbyPageType, final TriggerAction triggerAction) {
        int iIntValue;
        int iIntValue2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取预加载容器，code:");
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
            Object obj = ((LinkedHashMap) this.LIZ).get(str);
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(obj, bool)) {
                if (Intrinsics.areEqual(((LinkedHashMap) this.LIZJ).get(str), ((LinkedHashMap) this.LIZLLL).get(str))) {
                    this.LIZ.put(str, bool);
                }
                if (i == 1) {
                    C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
                    NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(nearbyPageType);
                    if (nearbyC2FmpManagerLIZIZ != null) {
                        nearbyC2FmpManagerLIZIZ.LJJIFFI(str, true, false);
                    }
                }
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload.PreloadedCachePool$reportPreloadContainerGetResult$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", String.valueOf(i)), TuplesKt.to("load_url", str), TuplesKt.to("in_valid_days", C427220GiL.LIZ(UtilsKt.LJ())), TuplesKt.to("page_type", nearbyPageType.getEnterFrom()), TuplesKt.to("type", "preload"));
                        TriggerAction triggerAction2 = triggerAction;
                        int i2 = i;
                        PreloadedCachePool preloadedCachePool = this;
                        if (triggerAction2 != null) {
                            mapMutableMapOf.put("trigger_action", triggerAction2.name());
                        }
                        if (i2 != 1) {
                            synchronized (preloadedCachePool.LIZIZ) {
                                mapMutableMapOf.put("preload_urls", CollectionsKt___CollectionsKt.joinToString$default(((LinkedHashMap) preloadedCachePool.LIZIZ).values(), null, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(40), 31, null));
                            }
                        }
                        C1002310c54.LIZJ("nearby_c2_lynx_preload_result", mapMutableMapOf);
                    }
                });
            }
        }
    }
}
