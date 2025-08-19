package com.ss.android.ugc.aweme.search.components.monitor;

import X.C0YR2;
import X.C0Z1B;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.metrics.VideoPlayFinishEvent;
import com.ss.android.ugc.aweme.search.components.absettings.SearchVideoMobEventFixSearchParamsAB;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class VideoPlayFinishMobEvent extends VideoPlayFinishEvent {
    public static final /* synthetic */ int LLIIIJ = 0;
    public final ItemMobParam LLIIIILZ;

    @Override // X.AbstractC20793016Ib
    public final void LJIJ() {
        super.LJIJ();
        LJIL();
    }

    @Override // com.ss.android.ugc.aweme.metrics.CommonMetricsEvent, X.AbstractC20793016Ib
    public final void LJIIJ() {
        super.LJIIJ();
        LJJJJZ(C0YR2.LJ(this.LJJIIZ, "play_time", this.LIZJ, this.LLIIIILZ));
    }

    public VideoPlayFinishMobEvent(ItemMobParam itemMobParam) {
        this.LLIIIILZ = itemMobParam;
    }

    public final void LJJJJZ(Map<String, String> params) {
        Object obj;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!SearchVideoMobEventFixSearchParamsAB.LIZ()) {
            appendExtraParams(params);
            return;
        }
        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(params);
        Map<String, String> map = this.LJIILIIL;
        String str = null;
        if (map != null) {
            obj = ((HashMap) map).get("search_params");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        }
        JSONObject jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(str);
        if (jSONObjectOrNull == null) {
            jSONObjectOrNull = new JSONObject();
        }
        JSONObject jSONObjectOrNull2 = StringExt_androidKt.toJSONObjectOrNull(mutableMap.get("search_params"));
        if (jSONObjectOrNull2 == null) {
            jSONObjectOrNull2 = new JSONObject();
        }
        C0Z1B.LJ(jSONObjectOrNull2, jSONObjectOrNull, false);
        if (jSONObjectOrNull2.length() > 0) {
            mutableMap.put("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull2));
        }
        appendExtraParams(mutableMap);
    }
}
