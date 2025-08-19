package com.bytedance.locallife.biz.perf;

import X.C02A8;
import X.C1494030osA;
import X.C1494080osF;
import X.C1494100osH;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PoiPredecodeExperimentV2 {
    public static final Map<String, C1494080osF> LIZ = new LinkedHashMap();
    public static final Map<String, C1494080osF> LIZIZ = new LinkedHashMap();
    public static final Map<String, C1494030osA> LIZJ = new LinkedHashMap();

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

    public static C1494080osF LIZIZ(String page, String bizCode) {
        C1494080osF c1494080osFLIZ;
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        C1494080osF c1494080osF = new C1494080osF();
        c1494080osF.LJ();
        C1494080osF c1494080osFLIZ2 = LIZ(page, bizCode, Type.LIBRA);
        if (c1494080osFLIZ2 != null) {
            c1494080osF.LIZLLL(c1494080osFLIZ2);
        }
        if (!c1494080osF.LIZ() && (c1494080osFLIZ = LIZ(page, bizCode, Type.SETTINGS)) != null) {
            c1494080osF.LIZLLL(c1494080osFLIZ);
        }
        return c1494080osF;
    }

    public static List LIZJ(String page, String bizCode) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        C1494080osF c1494080osFLIZIZ = LIZIZ(page, bizCode);
        if (!c1494080osFLIZIZ.LIZ()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<String> listLIZJ = c1494080osFLIZIZ.LIZJ();
        if (listLIZJ == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C1494080osF LIZ(String str, String str2, Type type) {
        Object objCreateFailure;
        String str3 = "poi_lynx_decode_" + str + '_' + str2;
        Object obj = null;
        try {
            int i = C1494100osH.LIZ[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    objCreateFailure = null;
                } else {
                    Map<String, C1494080osF> map = LIZIZ;
                    if (map.containsKey(str3)) {
                        return (C1494080osF) ((LinkedHashMap) map).get(str3);
                    }
                    Object value = HostServiceUtilsKt.LJIJJ().getValue("poi_lynx_opt");
                    if (value != null) {
                        JSONObject jSONObject = new JSONObject(value.toString());
                        Iterator<String> itKeys = jSONObject.keys();
                        while (true) {
                            if (!itKeys.hasNext()) {
                                break;
                            }
                            if (Intrinsics.areEqual(itKeys.next(), str3)) {
                                C1494080osF c1494080osF = (C1494080osF) C02A8.LIZ(jSONObject.optString(str3), C1494080osF.class);
                                if (c1494080osF != null) {
                                    LIZIZ.put(str3, c1494080osF);
                                }
                            }
                        }
                    }
                    objCreateFailure = (C1494080osF) ((LinkedHashMap) LIZIZ).get(str3);
                }
            } else {
                Map<String, C1494080osF> map2 = LIZ;
                if (map2.containsKey(str3)) {
                    return (C1494080osF) ((LinkedHashMap) map2).get(str3);
                }
                Object value2 = HostServiceUtilsKt.LJIJJ().getValue(str3);
                if (value2 != null) {
                    objCreateFailure = (C1494080osF) C02A8.LIZ(value2.toString(), C1494080osF.class);
                } else {
                    objCreateFailure = null;
                }
                map2.put(str3, objCreateFailure);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.biz.per1.poi226", "gconf", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C1494080osF) obj;
    }
}
