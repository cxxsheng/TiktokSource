package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.C1906380zbF;
import X.C1906960zcB;
import X.C786010Ulg;
import X.InterfaceC1906970zcC;
import Y.AComparatorS72S0000000_19;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiBusinessFooterPlugin extends PoiDetailBizContainerPlugin implements InterfaceC1906970zcC {
    public final CopyOnWriteArrayList<C786010Ulg> d = new CopyOnWriteArrayList<>();
    public String e = "";

    @Override // X.InterfaceC1906970zcC
    public final String LIZLLL() {
        return this.e;
    }

    public final void LJJIIJZLJL() throws JSONException {
        String str;
        if (this.d.size() > 0) {
            CopyOnWriteArrayList<C786010Ulg> copyOnWriteArrayList = this.d;
            if (copyOnWriteArrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(copyOnWriteArrayList, new AComparatorS72S0000000_19(17));
            }
            String str2 = this.d.get(0).LIZ;
            if (!Intrinsics.areEqual(str2, this.e)) {
                this.e = str2;
            }
            MutableLiveData mutableLiveDataLJJJJZI = LJ().LJJJJZI(1, "poi_footer_card_refresh_event");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("card_key", str2);
            mutableLiveDataLJJJJZI.setValue(jSONObject);
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject2 = new JSONObject();
            PoiBundle poiBundleLJIJJLI = LJIJJLI();
            if (poiBundleLJIJJLI == null || (str = poiBundleLJIJJLI.sessionId) == null) {
                str = "";
            }
            jSONObject2.put("session_id", str);
            jSONObject2.put("card_key", str2);
            EventCenter.enqueueEvent(new Event("poi_footer_card_refresh_event", jCurrentTimeMillis, new ReadableMapImpl(jSONObject2)));
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        String str;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        PoiBundle poiBundleLJIJJLI = LJIJJLI();
        if (poiBundleLJIJJLI != null && (str = poiBundleLJIJJLI.sessionId) != null) {
            C1906960zcB.LIZ.put(str, new WeakReference<>(this));
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        String str;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        PoiBundle poiBundleLJIJJLI = LJIJJLI();
        if (poiBundleLJIJJLI != null && (str = poiBundleLJIJJLI.sessionId) != null) {
            C1906960zcB.LIZ.remove(str);
        }
    }

    @Override // X.InterfaceC1906970zcC
    public final boolean LIZIZ(C786010Ulg card) throws JSONException {
        Intrinsics.checkNotNullParameter(card, "card");
        Iterator<C786010Ulg> it = this.d.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().LIZ, card.LIZ)) {
                return false;
            }
        }
        boolean zAdd = this.d.add(card);
        LJJIIJZLJL();
        return zAdd;
    }

    @Override // X.InterfaceC1906970zcC
    public final void LIZ(String cardKey) throws JSONException {
        int iIntValue;
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        Iterator<C786010Ulg> it = this.d.iterator();
        Integer numValueOf = null;
        int i = 0;
        while (it.hasNext()) {
            C786010Ulg next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(next.LIZ, cardKey)) {
                numValueOf = Integer.valueOf(i);
            }
            i = i2;
        }
        if (numValueOf != null && this.d.size() > (iIntValue = numValueOf.intValue())) {
            this.d.remove(iIntValue);
            LJJIIJZLJL();
        }
    }
}
