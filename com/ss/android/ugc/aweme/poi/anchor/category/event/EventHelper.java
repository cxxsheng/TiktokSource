package com.ss.android.ugc.aweme.poi.anchor.category.event;

import X.C041T;
import X.C1289540jYL;
import X.C16EO;
import X.C1972707hK;
import X.C207708169n;
import X.C2401111IsM;
import X.C882420Ycn;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.utils.NearbyStateMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.poi.anchor.IEvent;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class EventHelper extends IEvent {
    public final C207708169n LJI;

    public final JSONObject LIZJ() {
        String strOptString;
        String str;
        C207708169n c207708169n = this.LJI;
        Aweme aweme = c207708169n.d;
        JSONObject jSONObject = c207708169n.b;
        String str2 = c207708169n.e;
        C1289540jYL c1289540jYL = new C1289540jYL();
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        LogPbBean logPbBean = new LogPbBean();
        if (jSONObject == null || (strOptString = jSONObject.optString("request_id")) == null) {
            strOptString = "";
        }
        logPbBean.setImprId(strOptString);
        c1289540jYL.LIZIZ("log_pb", c882420Ycn.LIZ(logPbBean));
        c1289540jYL.LIZIZ("impr_type", C16EO.LJIIJ(aweme));
        if (this.LJI.aM()) {
            str = "poi_comment";
        } else {
            str = "poi";
        }
        c1289540jYL.LIZIZ("anchor_type", str);
        if (TextUtils.equals(str2, "general_search") || TextUtils.equals(str2, "compilation_detail") || TextUtils.equals(str2, "playlist_detail")) {
            c1289540jYL.LIZIZ("enter_method", "click_label");
        }
        String strEl1 = this.LJI.el1();
        if (strEl1 != null) {
            c1289540jYL.LIZIZ("search_params", strEl1);
        }
        C2401111IsM.LIZIZ.LLLLLILLIL().LJFF();
        NearbyStateMobHelper.LIZ.LJIIJJI(aweme, str2, new ALambdaS941S0100000_4(c1289540jYL, 77));
        JSONObject jSONObjectLIZJ = c1289540jYL.LIZJ();
        Intrinsics.checkNotNullExpressionValue(jSONObjectLIZJ, "build(...)");
        return jSONObjectLIZJ;
    }

    public EventHelper(C207708169n vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.LJI = vm;
    }

    public final void LIZLLL(JSONObject jSONObject, Aweme aweme) throws JSONException {
        JSONObject jSONObject2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        try {
            String strOptString = jSONObject.optString("life_extra_info");
            if (C041T.LIZ(strOptString)) {
                jSONObject2 = new JSONObject(strOptString);
            } else {
                jSONObject2 = new JSONObject("{}");
            }
            JSONObject jSONObjectLJIIIIZZ = PoiMobUtils.LJIIIIZZ(jSONObject2, aweme);
            if (jSONObjectLJIIIIZZ != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIIIIZZ);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            jSONObject.put("life_extra_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.cat.ev.EventHelper", "hlifexi", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
