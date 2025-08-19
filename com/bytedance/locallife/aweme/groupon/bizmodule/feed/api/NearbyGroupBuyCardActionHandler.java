package com.bytedance.locallife.aweme.groupon.bizmodule.feed.api;

import X.C021T;
import X.C983290baO;
import X.C985920bed;
import X.InterfaceC985880beZ;
import android.util.LruCache;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyGroupBuyCardActionHandler implements InterfaceC985880beZ {
    public final LruCache<String, C985920bed> LIZ = new LruCache<>(100);
    public C983290baO LIZIZ;

    @Override // X.InterfaceC985880beZ
    public final String LIZIZ() throws JSONException {
        boolean z;
        Collection<C985920bed> collectionValues = this.LIZ.snapshot().values();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
        for (C985920bed c985920bed : collectionValues) {
            String str = c985920bed.LIZIZ;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            if (!z) {
                try {
                    JSONObject jSONObject = new JSONObject(c985920bed.LIZIZ);
                    jSONObject.put("timestamp", c985920bed.LIZJ);
                    jSONObject.put("card_click", c985920bed.LIZLLL);
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject.put("card_dislike", c985920bed.LJ));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.f.api.car38", "toLastActionInfo", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            arrayList.add(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        String strLIZJ = C021T.LIZJ(arrayList);
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "apply(...)");
        return strLIZJ;
    }

    @Override // X.InterfaceC985880beZ
    public final void LIZ(NearbyC2CardData nearbyC2CardData) {
        if (nearbyC2CardData == null) {
            return;
        }
        LIZLLL(nearbyC2CardData, new ALambdaS907S0100000_23(this, 46));
    }

    @Override // X.InterfaceC985880beZ
    public final void LIZJ(View view, NearbyC2CardData nearbyC2CardData) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (nearbyC2CardData == null) {
            return;
        }
        LIZLLL(nearbyC2CardData, new ALambdaS907S0100000_23(this, 45));
        C983290baO c983290baO = this.LIZIZ;
        if (c983290baO != null) {
            c983290baO.LIZ(view, nearbyC2CardData);
        }
    }

    public final void LIZLLL(NearbyC2CardData nearbyC2CardData, Function1<? super C985920bed, Unit> function1) {
        String uniqueId = nearbyC2CardData.getUniqueId();
        String str = "";
        if (uniqueId == null) {
            uniqueId = "";
        }
        C985920bed c985920bed = this.LIZ.get(uniqueId);
        if (c985920bed == null) {
            String uniqueId2 = nearbyC2CardData.getUniqueId();
            if (uniqueId2 != null) {
                str = uniqueId2;
            }
            c985920bed = new C985920bed(System.currentTimeMillis(), str, nearbyC2CardData.getLatestImpressionTransportInfo(), false, false);
        }
        function1.invoke(c985920bed);
    }
}
