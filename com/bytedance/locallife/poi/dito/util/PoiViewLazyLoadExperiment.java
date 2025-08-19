package com.bytedance.locallife.poi.dito.util;

import X.C02A8;
import X.C1019550cWs;
import X.C1019570cWu;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class PoiViewLazyLoadExperiment {
    public static final Map<String, C1019570cWu> LIZ = new LinkedHashMap();
    public static final Map<String, C1019570cWu> LIZIZ = new LinkedHashMap();

    public enum Type {
        LIBRA("libra"),
        SETTINGS("settings");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        Type(String str) {
            this.value = str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C1019570cWu LIZ(String str, Type type) {
        Object objCreateFailure;
        String strConcat = str.concat("_poi_view_lazy_load_config");
        Object obj = null;
        try {
            int i = C1019550cWs.LIZ[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    objCreateFailure = null;
                } else {
                    Map<String, C1019570cWu> map = LIZIZ;
                    if (map.containsKey(strConcat)) {
                        return (C1019570cWu) ((LinkedHashMap) map).get(strConcat);
                    }
                    Object value = HostServiceUtilsKt.LJIJJ().getValue("poi_lynx_lazy_settings");
                    if (value != null) {
                        JSONObject jSONObject = new JSONObject(value.toString());
                        Iterator<String> itKeys = jSONObject.keys();
                        while (true) {
                            if (!itKeys.hasNext()) {
                                break;
                            }
                            if (Intrinsics.areEqual(itKeys.next(), strConcat)) {
                                C1019570cWu c1019570cWu = (C1019570cWu) C02A8.LIZ(jSONObject.optString(strConcat), C1019570cWu.class);
                                if (c1019570cWu != null) {
                                    LIZIZ.put(strConcat, c1019570cWu);
                                }
                            }
                        }
                    }
                    objCreateFailure = (C1019570cWu) ((LinkedHashMap) LIZIZ).get(strConcat);
                }
            } else {
                Map<String, C1019570cWu> map2 = LIZ;
                if (map2.containsKey(strConcat)) {
                    return (C1019570cWu) ((LinkedHashMap) map2).get(strConcat);
                }
                Object value2 = HostServiceUtilsKt.LJIJJ().getValue(strConcat);
                if (value2 != null) {
                    objCreateFailure = (C1019570cWu) C02A8.LIZ(value2.toString(), C1019570cWu.class);
                } else {
                    objCreateFailure = null;
                }
                map2.put(strConcat, objCreateFailure);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.p.dit.uti.poi202", "gconf", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C1019570cWu) obj;
    }
}
