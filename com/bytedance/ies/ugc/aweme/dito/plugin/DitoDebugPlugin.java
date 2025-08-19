package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C506370Jmi;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.poi.service.IPoiDebugService;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.ALambdaS260S0300000_37;
import kotlin.jvm.internal.ALambdaS61S0210000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class DitoDebugPlugin extends AbsDitoPlugin {
    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin, X.InterfaceC1911420zjN
    public final String getName() {
        return "dito_debug_plugin";
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        boolean zIsCheckMobEnable;
        super.LJFF();
        LJ().g.LJJJZ().observeForever(new C506370Jmi(new ALambdaS921S0100000_37(this, 173)));
        LJ().g.LJJLIIIJLJLI().observeForever(new C506370Jmi(new ALambdaS921S0100000_37(this, 174)));
        LJ().g.LJJLIIIJLLLLLLLZ().observeForever(new C506370Jmi(new ALambdaS921S0100000_37(this, 175)));
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        IPoiDebugService iPoiDebugService = (IPoiDebugService) ServiceManager.get().getService(IPoiDebugService.class);
        if (iPoiDebugService != null) {
            zIsCheckMobEnable = iPoiDebugService.isCheckMobEnable();
        } else {
            zIsCheckMobEnable = false;
        }
        LJ().g.LJJLI().observeForever(new C506370Jmi(new ALambdaS61S0210000_37(this, booleanRef, zIsCheckMobEnable, 0)));
        LJ().g.LJJLIIIJILLIZJL().observeForever(new C506370Jmi(AFLambdaS389S0000000_31.get$arr$(37)));
        LJ().g.LJJIJIIJI().observeForever(new C506370Jmi(new ALambdaS260S0300000_37(this, booleanRef, new Ref.IntRef(), 13)));
    }

    public final void LJI() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String string;
        DitoFragment ditoFragmentLIZIZ = LIZIZ();
        if (ditoFragmentLIZIZ == null) {
            return;
        }
        Gson gson = new Gson();
        IPoiDebugService iPoiDebugService = (IPoiDebugService) ServiceManager.get().getService(IPoiDebugService.class);
        if (iPoiDebugService != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle arguments = ditoFragmentLIZIZ.getArguments();
            if (arguments != null && (string = arguments.getString("router_uri")) != null && DitoExtUtilsKt.isNotNullOrEmpty(string)) {
                linkedHashMap.put("Schema", string);
            }
            Bundle arguments2 = ditoFragmentLIZIZ.getArguments();
            String simpleName = "";
            if (arguments2 == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            } else {
                JSONObject jSONObject = new JSONObject();
                for (String str : arguments2.keySet()) {
                    Object obj = arguments2.get(str);
                    try {
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.plu.DitoDebugPlugin", "buntj", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (!(obj instanceof String) && !(obj instanceof Integer) && !(obj instanceof Boolean) && !(obj instanceof Float) && !(obj instanceof Double) && !(obj instanceof Long)) {
                        jSONObject.put(str, gson.fromJson(gson.toJson(obj), Object.class));
                    } else {
                        jSONObject.put(str, obj);
                    }
                }
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            }
            linkedHashMap.put("路由参数", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            String canonicalName = ditoFragmentLIZIZ.getClass().getCanonicalName();
            if (canonicalName == null) {
                canonicalName = "";
            }
            linkedHashMap.put("页面实现", canonicalName);
            RecyclerView recyclerView = ditoFragmentLIZIZ.l;
            if (recyclerView != null) {
                simpleName = recyclerView.getClass().getSimpleName();
            }
            linkedHashMap.put("body实现", simpleName);
            String json = GsonProtectorUtils.toJson(gson, Dito.LIZIZ.LIZ);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            linkedHashMap.put("请求参数", json);
            String json2 = GsonProtectorUtils.toJson(gson, ditoFragmentLIZIZ.cW().y);
            Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
            linkedHashMap.put("埋点参数", json2);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Set<String> setKeySet = ditoFragmentLIZIZ.cW().z.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            for (Object obj2 : setKeySet) {
                Intrinsics.checkNotNull(obj2);
                linkedHashMap2.put(obj2, String.valueOf(ditoFragmentLIZIZ.cW().z.get(obj2)));
            }
            String json3 = GsonProtectorUtils.toJson(gson, linkedHashMap2);
            Intrinsics.checkNotNullExpressionValue(json3, "toJson(...)");
            linkedHashMap.put("paramsMap", json3);
            iPoiDebugService.updatePageMessage(linkedHashMap);
        }
    }
}
