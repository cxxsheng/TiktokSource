package com.ss.android.ugc.aweme.poidetail.container.plugin.business;

import X.C1906430zbK;
import X.C1906980zcD;
import X.C786020Ulh;
import Y.AComparatorS72S0000000_19;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiBusinessFooterPlugin extends PoiDetailBizContainerPlugin {
    public final CopyOnWriteArrayList<C786020Ulh> d = new CopyOnWriteArrayList<>();
    public String e = "";

    public final void LJIIZILJ() {
        String str;
        if (this.d.size() > 0) {
            CopyOnWriteArrayList<C786020Ulh> copyOnWriteArrayList = this.d;
            if (copyOnWriteArrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(copyOnWriteArrayList, new AComparatorS72S0000000_19(58));
            }
            String str2 = this.d.get(0).LIZ;
            if (!Intrinsics.areEqual(str2, this.e)) {
                this.e = str2;
            }
            MutableLiveData mutableLiveDataLJJJJZ = LIZ().LJJJJZ(1, "poi_footer_card_refresh_event");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("card_key", str2);
            mutableLiveDataLJJJJZ.setValue(jSONObject);
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject2 = new JSONObject();
            PoiBundle poiBundleLJIILL = LJIILL();
            if (poiBundleLJIILL == null || (str = poiBundleLJIILL.sessionId) == null) {
                str = "";
            }
            jSONObject2.put("session_id", str);
            jSONObject2.put("card_key", str2);
            EventCenter.enqueueEvent(new Event("poi_footer_card_refresh_event", jCurrentTimeMillis, new ReadableMapImpl(jSONObject2)));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJII(C1906430zbK lifeData) {
        String str;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        EventBusWrapper.register(this);
        PoiBundle poiBundleLJIILL = LJIILL();
        if (poiBundleLJIILL != null && (str = poiBundleLJIILL.sessionId) != null) {
            C1906980zcD.LIZ.put(str, new WeakReference<>(this));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIIZZ(C1906430zbK lifeData) {
        String str;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        EventBusWrapper.unregister(this);
        PoiBundle poiBundleLJIILL = LJIILL();
        if (poiBundleLJIILL != null && (str = poiBundleLJIILL.sessionId) != null) {
            C1906980zcD.LIZ.remove(str);
        }
    }
}
