package com.ss.android.ugc.aweme.search.components.monitor;

import X.C0YR2;
import X.C0Z1B;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.metrics.VideoPlayTimeEvent;
import com.ss.android.ugc.aweme.search.components.absettings.SearchVideoMobEventFixSearchParamsAB;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class VideoPlayTimeMobEvent extends VideoPlayTimeEvent {
    public static final /* synthetic */ int LLJJIJIIJIL = 0;
    public final ItemMobParam LLJJIII;
    public boolean LLJJIJI;

    @Override // X.AbstractC20793016Ib
    public final void LJIJ() {
        super.LJIJ();
        LJIL();
    }

    @Override // com.ss.android.ugc.aweme.metrics.CommonMetricsEvent, X.AbstractC20793016Ib
    public final void LJIIJ() {
        super.LJIIJ();
        if (!this.LLJJIJI) {
            LLIIJI(C0YR2.LJ(this.LJJIIZ, "play_time", this.LIZJ, this.LLJJIII));
        }
    }

    public VideoPlayTimeMobEvent(ItemMobParam itemMobParam) {
        this.LLJJIII = itemMobParam;
    }

    public final void LLIIJLIL(Integer num) {
        if (num != null) {
            num.intValue();
            this.LJIIJJI = String.valueOf(num);
        }
    }

    public final void LLIIJI(Map<String, String> params) {
        Object obj;
        Intrinsics.checkNotNullParameter(params, "params");
        this.LLJJIJI = true;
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
