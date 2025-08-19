package com.bytedance.creativex.camerakit.camera.bytebench.manager;

import X.C1377110lpa;
import X.InterfaceC699930RQu;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class DefaultBTCInfoPersistenceManager {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(125));

    public final Keva LIZIZ() {
        return (Keva) this.LIZ.getValue();
    }

    public final C1377110lpa LIZ() {
        List listEmptyList;
        Map linkedHashMap;
        Map linkedHashMap2;
        Map linkedHashMap3;
        String string = LIZIZ().getString("btc_info_model_main_space_id", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (string.length() == 0) {
            return null;
        }
        try {
            listEmptyList = (List) CukaieManifest.LJ().fromJson(LIZIZ().getString("btc_info_model_space_list", ""), new TypeToken<List<String>>() { // from class: X.089d
            }.getType());
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.cam5.cam1.by.man.def8", "gspa2idli", "java/lang/Exception", ProfileManager.VERSION);
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        try {
            linkedHashMap = (Map) CukaieManifest.LJ().fromJson(LIZIZ().getString("btc_info_model_static_strategy_map", ""), new TypeToken<Map<String, List<String>>>() { // from class: X.01lV
            }.getType());
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cre.cam5.cam1.by.man.def8", "gsta3str10ma", "java/lang/Exception", ProfileManager.VERSION);
            linkedHashMap = new LinkedHashMap();
        }
        try {
            linkedHashMap2 = (Map) CukaieManifest.LJ().fromJson(LIZIZ().getString("btc_info_model_dynamic_strategy_map", ""), new TypeToken<Map<String, List<String>>>() { // from class: X.01lU
            }.getType());
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.cre.cam5.cam1.by.man.def8", "gdystr10ma", "java/lang/Exception", ProfileManager.VERSION);
            linkedHashMap2 = new LinkedHashMap();
        }
        try {
            linkedHashMap3 = (Map) CukaieManifest.LJ().fromJson(LIZIZ().getString("btc_info_model_static_struct_map", ""), new TypeToken<Map<String, JsonObject>>() { // from class: X.01lW
            }.getType());
            if (linkedHashMap3 == null) {
                linkedHashMap3 = new LinkedHashMap();
            }
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.b.cre.cam5.cam1.by.man.def8", "gsta3str5ma", "java/lang/Exception", ProfileManager.VERSION);
            linkedHashMap3 = new LinkedHashMap();
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BTC_get, CukaieManifest.gson.fromJson(info.staticStruct): ");
        sb.append(linkedHashMap3);
        interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
        return new C1377110lpa(string, listEmptyList, linkedHashMap, linkedHashMap2, linkedHashMap3);
    }
}
