package com.bytedance.android.shopping.sku.inner.tracker;

import X.C351820Dk1;
import X.C351870Dk6;
import X.C599240NVn;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.ec.core.sku.SkuPerformanceOpt;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS183S1100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuYataTracker {
    public final SkuParams LIZ;
    public final EventActionImpl LIZIZ;
    public volatile long LIZJ;
    public volatile long LIZLLL;
    public final Map<String, String> LJ;
    public Map<String, String> LJFF;
    public final Map<String, String> LJI;
    public final C351870Dk6 LJII;

    public final synchronized void LIZLLL(Map<String, ? extends Object> map) {
        String string;
        Intrinsics.checkNotNullParameter(map, "map");
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            Map<String, String> map2 = this.LJI;
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                string = value.toString();
            } else {
                string = null;
            }
            map2.put(key, string);
        }
    }

    public SkuYataTracker(SkuParams skuParams) {
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        this.LIZ = skuParams;
        this.LIZIZ = new EventActionImpl(null, 1, null);
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
        pairArr[1] = TuplesKt.to("EVENT_PAGE_TECHNOLOGY", "YATA_Android");
        Float currentFontScale = ECAppInfoService.INSTANCE.getCurrentFontScale();
        pairArr[2] = TuplesKt.to("font_scale", currentFontScale != null ? currentFontScale.toString() : null);
        pairArr[3] = TuplesKt.to("biz_identifier", skuParams.getBizIdentifier());
        pairArr[4] = TuplesKt.to("gecko_channel_version", String.valueOf(C599240NVn.LIZ("ecom_sku_pannel_template")));
        this.LJ = MapsKt__MapsKt.mapOf(pairArr);
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LJII = new C351870Dk6(new ALambdaS891S0100000_7(this, 469));
    }

    public final void LIZ(String str, Map<String, String> map) {
        if (Intrinsics.areEqual(str, "sku_action")) {
            Lazy lazy = SkuCommonLog.LIZ;
            SkuCommonLog.LIZ("SkuTracker", new ALambdaS183S1100000_7(str, this, 34));
            map.put("sku_action_index", String.valueOf(this.LIZJ));
            this.LIZJ++;
            return;
        }
        if (!Intrinsics.areEqual(str, "sku_content_show")) {
            return;
        }
        Lazy lazy2 = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuTracker", new ALambdaS183S1100000_7(str, this, 35));
        map.put("sku_action_index", String.valueOf(this.LIZLLL));
        this.LIZLLL++;
    }

    public final void LIZIZ(PageFinder pageFinder, String eventName, Map<String, ? extends Object> params) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get("btm");
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(params.size()));
        Iterator<T> it = params.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                string2 = value.toString();
            } else {
                string2 = null;
            }
            linkedHashMap.put(key, string2);
        }
        LIZJ(eventName, string, pageFinder, linkedHashMap);
    }

    public final synchronized void LJ(PageFinder pageFinder, Map map, boolean z) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(map, "map");
        Lazy lazy = SkuPerformanceOpt.LIZ;
        if (BuyNowPerformanceOpt.LJIIIIZZ()) {
            if (z) {
                Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(this.LIZ.getEventParams());
                String strAppendEntranceInfo = EcomBcmTracker.appendEntranceInfo(pageFinder, this.LIZ.getEventParams().get("entrance_info"));
                if (strAppendEntranceInfo != null) {
                    mutableMap.put("entrance_info", strAppendEntranceInfo);
                    this.LIZ.setEventParams(mutableMap);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(this.LIZ.getEventParams());
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            for (Object obj : map.entrySet()) {
                Object key = ((Map.Entry) obj).getKey();
                Object value = ((Map.Entry) obj).getValue();
                if (value != null) {
                    string2 = value.toString();
                } else {
                    string2 = null;
                }
                linkedHashMap2.put(key, string2);
            }
            linkedHashMap.putAll(linkedHashMap2);
            this.LJFF = linkedHashMap;
        } else {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            LinkedHashMap linkedHashMap4 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            for (Object obj2 : map.entrySet()) {
                Object key2 = ((Map.Entry) obj2).getKey();
                Object value2 = ((Map.Entry) obj2).getValue();
                if (value2 != null) {
                    string = value2.toString();
                } else {
                    string = null;
                }
                linkedHashMap4.put(key2, string);
            }
            linkedHashMap3.putAll(linkedHashMap4);
            this.LJFF = linkedHashMap3;
        }
    }

    public final synchronized void LIZJ(String str, String str2, PageFinder pageFinder, Map<String, String> map) {
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuTracker", new ALambdaS105S1000000_7(str, 83));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.LJ);
        linkedHashMap.putAll(this.LJFF);
        linkedHashMap.putAll(map);
        LIZ(str, linkedHashMap);
        C351870Dk6 c351870Dk6 = this.LJII;
        C351820Dk1 c351820Dk1 = new C351820Dk1(str, str2, pageFinder, linkedHashMap);
        c351870Dk6.getClass();
        if (c351870Dk6.LIZIZ) {
            c351870Dk6.LIZJ.add(c351820Dk1);
        } else {
            c351870Dk6.LIZ.invoke(c351820Dk1);
        }
    }
}
