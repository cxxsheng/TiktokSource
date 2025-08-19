package com.minigame.merge.miniapp.report.gametimeline;

import X.C0IZA;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class RouteIdData {
    public final String LIZ;
    public final GroupConfig LIZIZ;
    public final GroupConfig LIZJ;
    public final GroupConfig LIZLLL;
    public JSONArray LJ;
    public boolean LJFF;
    public boolean LJI;
    public Long LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public long LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public final Lazy LJIJI;

    public RouteIdData(String routeId, String appId) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.LIZ = routeId;
        BdpTask.Companion companion = BdpTask.Companion;
        this.LIZIZ = companion.produceGroup();
        this.LIZJ = companion.produceGroup();
        this.LIZLLL = companion.produceGroup();
        this.LJ = new JSONArray();
        this.LJIIJJI = true;
        this.LJIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(146));
    }

    public final void LIZ(String name, JSONObject obj) throws JSONException {
        C0IZA c0iza;
        String strOptString;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(obj, "obj");
        synchronized (this.LJIJI.getValue()) {
            c0iza = (C0IZA) ((HashMap) this.LJIJI.getValue()).get(name);
            if (c0iza == null) {
                c0iza = new C0IZA(new JSONArray());
                ((HashMap) this.LJIJI.getValue()).put(name, c0iza);
            }
        }
        JSONObject jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(obj));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("common");
        jSONObject.remove("collectName");
        jSONObject.remove("common");
        c0iza.LIZ.put(jSONObject);
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            if (itKeys != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    c0iza.LIZJ.put(next, jSONObjectOptJSONObject.get(next));
                }
            }
            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("na_diagnose_type")) != null && strOptString.length() > 0) {
                c0iza.LIZIZ = true;
            }
        }
    }
}
