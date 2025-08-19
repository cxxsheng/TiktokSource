package com.ss.android.ugc.aweme.poi.experiment;

import X.C1494210osS;
import X.C1494230osU;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PoiPredecodeExperimentV2 {
    public static final Map<String, C1494210osS> LIZ = new LinkedHashMap();
    public static final Map<String, C1494210osS> LIZIZ = new LinkedHashMap();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type LIBRA;
        public static final Type SETTINGS;
        public final String value;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("LIBRA", 0, "libra");
            LIBRA = type;
            Type type2 = new Type("SETTINGS", 1, "settings");
            SETTINGS = type2;
            Type[] typeArr = {type, type2};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i, String str2) {
            this.value = str2;
        }
    }

    static {
        new LinkedHashMap();
    }

    public static C1494210osS LIZIZ(String page, String bizCode) {
        C1494210osS c1494210osSLIZ;
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        C1494210osS c1494210osS = new C1494210osS();
        c1494210osS.LJ();
        C1494210osS c1494210osSLIZ2 = LIZ(page, bizCode, Type.LIBRA);
        if (c1494210osSLIZ2 != null) {
            c1494210osS.LIZLLL(c1494210osSLIZ2);
        }
        if (!c1494210osS.LIZ() && (c1494210osSLIZ = LIZ(page, bizCode, Type.SETTINGS)) != null) {
            c1494210osS.LIZLLL(c1494210osSLIZ);
        }
        return c1494210osS;
    }

    public static List LIZJ(String page, String bizCode) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        C1494210osS c1494210osSLIZIZ = LIZIZ(page, bizCode);
        if (!c1494210osSLIZIZ.LIZ()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<String> listLIZIZ = c1494210osSLIZIZ.LIZIZ();
        if (listLIZIZ == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLIZIZ;
    }

    public static List LIZLLL(String page, String bizCode) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        C1494210osS c1494210osSLIZIZ = LIZIZ(page, bizCode);
        if (!c1494210osSLIZIZ.LIZ()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<String> listLIZJ = c1494210osSLIZIZ.LIZJ();
        if (listLIZJ == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C1494210osS LIZ(String str, String str2, Type type) {
        Object objCreateFailure;
        String str3 = "poi_lynx_decode_" + str + '_' + str2;
        Object obj = null;
        try {
            int i = C1494230osU.LIZ[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    objCreateFailure = null;
                } else {
                    Map<String, C1494210osS> map = LIZIZ;
                    if (map.containsKey(str3)) {
                        return (C1494210osS) ((LinkedHashMap) map).get(str3);
                    }
                    Object valueByKey = ConfigCenter.getInstance().getValueByKey("poi_lynx_opt");
                    if (valueByKey != null) {
                        JSONObject jSONObject = new JSONObject(valueByKey.toString());
                        Iterator<String> itKeys = jSONObject.keys();
                        while (true) {
                            if (!itKeys.hasNext()) {
                                break;
                            }
                            if (Intrinsics.areEqual(itKeys.next(), str3)) {
                                C1494210osS c1494210osS = (C1494210osS) GsonUtil.fromJson(jSONObject.optString(str3), C1494210osS.class);
                                if (c1494210osS != null) {
                                    LIZIZ.put(str3, c1494210osS);
                                }
                            }
                        }
                    }
                    objCreateFailure = (C1494210osS) ((LinkedHashMap) LIZIZ).get(str3);
                }
            } else {
                Map<String, C1494210osS> map2 = LIZ;
                if (map2.containsKey(str3)) {
                    return (C1494210osS) ((LinkedHashMap) map2).get(str3);
                }
                Object valueByKey2 = ConfigCenter.getInstance().getValueByKey(str3);
                if (valueByKey2 != null) {
                    objCreateFailure = (C1494210osS) GsonUtil.fromJson(valueByKey2.toString(), C1494210osS.class);
                } else {
                    objCreateFailure = null;
                }
                map2.put(str3, objCreateFailure);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ex.poi226", "gconf", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C1494210osS) obj;
    }
}
