package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.AnonymousClass0968;
import X.C096R;
import X.C1001440c3f;
import X.C1906380zbF;
import X.C1910330zhc;
import X.InterfaceC20787516Fy;
import android.text.TextUtils;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoEvent;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiBusinessHeadCollectPlugin extends PoiDetailBizContainerPlugin implements InterfaceC20787516Fy {
    public int d;
    public final AnonymousClass0968 e = HostServiceUtilsKt.LJIJI();

    @Override // X.InterfaceC20787516Fy
    public final void BJ() {
    }

    @Override // X.InterfaceC20787516Fy
    public final void L8() {
    }

    @Override // X.InterfaceC20787516Fy
    public final void kd() {
    }

    @Override // X.InterfaceC20787516Fy
    public void onImShareDialogEvent(boolean z) {
        C096R.onImShareDialogEvent(this, z);
    }

    @Override // X.InterfaceC20787516Fy
    public final void bK(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // X.InterfaceC20787516Fy
    public final void wn(C1001440c3f event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        this.e.LIZIZ(this);
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        this.e.LIZ(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILL(C1906380zbF lifeData) {
        String strOptString;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        JSONObject jSONObject = (JSONObject) LJ().LJJJJZI(1, "insert_component_type").getValue();
        if (jSONObject != null) {
            strOptString = jSONObject.optString("insert_component_type");
        } else {
            strOptString = null;
        }
        if (TextUtils.equals("poi_detail_merchant_follow", strOptString)) {
            LJJIIJZLJL(true);
        }
    }

    public final void LJJIIJZLJL(boolean z) {
        String poiId;
        DitoNode ditoNode;
        List<DitoEvent> events;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        PoiDetail poiDetailLJIL = LJIL();
        if (poiDetailLJIL == null || (poiId = poiDetailLJIL.getPoiId()) == null) {
            poiId = "";
        }
        linkedHashMap.put("poi_id", poiId);
        if (z) {
            linkedHashMap.put("use_follow_info", Boolean.TRUE);
        }
        C1910330zhc c1910330zhcLJIIIIZZ = LJI().LJIIIIZZ("poi_insert_info");
        if (c1910330zhcLJIIIIZZ != null && (ditoNode = c1910330zhcLJIIIIZZ.LIZ) != null && (events = ditoNode.getEvents()) != null) {
            for (DitoEvent ditoEvent : events) {
                if (TextUtils.equals("poi_collect", ditoEvent.getName())) {
                    DitoViewModel.LIZIZ(LJI(), ditoEvent.getActions(), linkedHashMap, null, null, null, 28);
                    return;
                }
            }
        }
    }

    @Override // X.InterfaceC20787516Fy
    public void onJsEvent(String str, JSONObject jSONObject) {
        C096R.onJsEvent(this, str, jSONObject);
    }

    @Override // X.InterfaceC20787516Fy
    public void onPoiComboCollectEvent(String str, String str2) {
        C096R.onPoiComboCollectEvent(this, str, str2);
    }

    @Override // X.InterfaceC20787516Fy
    public void onAwemeVideoEvent(int i, String str, Object obj) {
        C096R.onAwemeVideoEvent(this, i, str, obj);
    }

    @Override // X.InterfaceC20787516Fy
    public void onCollectEvent(String str, int i, boolean z, boolean z2, String str2, int i2) {
        PoiBundle poiBundleLJIJJLI = LJIJJLI();
        if (poiBundleLJIJJLI != null && i != 0 && Intrinsics.areEqual(str, poiBundleLJIJJLI.poiId) && z && this.d == 0) {
            this.d = 1;
            LJJIIJZLJL(false);
        }
    }
}
