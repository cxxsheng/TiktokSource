package com.bytedance.android.shopping.mall.homepage.pagecard.dynamicparams;

import X.C587430MuA;
import X.C592080N3z;
import X.InterfaceC588280MvX;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class WhiteBoardDynamicParamsController extends DynamicParamsController {
    public final Map<String, Double> LJ = new LinkedHashMap();
    public String LJFF;
    public boolean LJI;

    public final void LJ(String sceneID) {
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        this.LJFF = sceneID;
        InterfaceC588280MvX interfaceC588280MvXLIZIZ = C592080N3z.LIZIZ(sceneID);
        if (interfaceC588280MvXLIZIZ != null) {
            this.LJ.put("ec.wb.dynamic.ParamsByTabID", Double.valueOf(Double.valueOf(interfaceC588280MvXLIZIZ.LJ("ec.wb.dynamic.ParamsByTabID", new ALambdaS898S0100000_14(this, 262))).doubleValue()));
        }
        InterfaceC588280MvX interfaceC588280MvXLIZIZ2 = C592080N3z.LIZIZ(sceneID);
        if (interfaceC588280MvXLIZIZ2 != null) {
            this.LJ.put("ec.wb.dynamic.ParamsByAPIKey", Double.valueOf(Double.valueOf(interfaceC588280MvXLIZIZ2.LJ("ec.wb.dynamic.ParamsByAPIKey", new ALambdaS898S0100000_14(this, 263))).doubleValue()));
        }
        InterfaceC588280MvX interfaceC588280MvXLIZIZ3 = C592080N3z.LIZIZ(sceneID);
        if (interfaceC588280MvXLIZIZ3 != null) {
            this.LJ.put("ec.wb.dynamic.CommonParams", Double.valueOf(Double.valueOf(interfaceC588280MvXLIZIZ3.LJ("ec.wb.dynamic.CommonParams", new ALambdaS898S0100000_14(this, 264))).doubleValue()));
        }
    }

    public final void LIZLLL(DynamicParamsType dynamicParamsType, Object obj) {
        String str;
        if ((obj instanceof String) && (str = (String) obj) != null) {
            try {
                Map<String, Object> map = BtmExtKt.toMap(new JSONObject(str));
                LIZIZ(MapsKt__MapsKt.mapOf(TuplesKt.to("paramsType", Integer.valueOf(dynamicParamsType.getValue())), TuplesKt.to("params", map)));
                this.LJI = true;
                Lazy lazy = ECMallLogUtil.LIZ;
                C587430MuA c587430MuA = C587430MuA.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleWhiteBoardParams ,");
                sb.append(map);
                ECMallLogUtil.LIZLLL(c587430MuA, StringBuilderCache.release(sb));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.pag1.dyn7.whi1", "hwhiboap", "org/json/JSONException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "paras white board dynamic params error");
            }
        }
    }
}
