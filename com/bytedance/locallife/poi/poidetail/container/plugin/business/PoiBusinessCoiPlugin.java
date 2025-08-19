package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.C1908520zeh;
import X.C1912220zkf;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiBusinessCoiPlugin extends PoiDetailBizContainerPlugin {
    public final AtomicBoolean d = new AtomicBoolean(false);
    public int e = -1;
    public int f = -1;
    public int g = -1;

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin
    public final void LJJIIJ(C1908520zeh data) {
        List<String> list;
        Map<String, List<String>> layout;
        Map<String, List<String>> layout2;
        Intrinsics.checkNotNullParameter(data, "data");
        DitoPage ditoPage = data.LIZIZ;
        List<String> list2 = null;
        if (ditoPage != null && (layout2 = ditoPage.getLayout()) != null) {
            list = layout2.get("poi_detail_coi_double_loop");
        } else {
            list = null;
        }
        DitoPage ditoPage2 = data.LIZIZ;
        if (ditoPage2 != null && (layout = ditoPage2.getLayout()) != null) {
            list2 = layout.get("poi_detail_coi_single_loop");
        }
        if ((list == null || list.isEmpty()) && (list2 == null || list2.isEmpty())) {
            return;
        }
        C1912220zkf.LJIILJJIL(LJI(), 0L, new ALambdaS868S0100000_37(this, 213));
    }

    public final void LJJIIJZLJL(int i) {
        PoiBundle poiBundle;
        String str;
        if (this.g != i) {
            Object obj = LJI().A.get("poi_bundle");
            if (obj instanceof PoiBundle) {
                poiBundle = (PoiBundle) obj;
            } else {
                poiBundle = null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            if (poiBundle == null || (str = poiBundle.sessionId) == null) {
                str = "";
            }
            jSONObject.put("session_id", str);
            jSONObject.put("status", i);
            EventCenter.enqueueEvent(new Event("poi_coi_cover_status_event", jCurrentTimeMillis, new ReadableMapImpl(jSONObject)));
            this.g = i;
        }
    }

    public final void LJJIIZ(int i) {
        PoiBundle poiBundle;
        String str;
        if (this.f != i) {
            Object obj = LJI().A.get("poi_bundle");
            if (obj instanceof PoiBundle) {
                poiBundle = (PoiBundle) obj;
            } else {
                poiBundle = null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            if (poiBundle == null || (str = poiBundle.sessionId) == null) {
                str = "";
            }
            jSONObject.put("session_id", str);
            jSONObject.put("status", i);
            EventCenter.enqueueEvent(new Event("poi_coi_status_event", jCurrentTimeMillis, new ReadableMapImpl(jSONObject)));
            this.f = i;
        }
    }
}
