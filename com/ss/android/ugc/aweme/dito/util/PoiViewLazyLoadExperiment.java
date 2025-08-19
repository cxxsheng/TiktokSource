package com.ss.android.ugc.aweme.dito.util;

import X.C1019580cWv;
import X.C944150aZG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class PoiViewLazyLoadExperiment {
    public static final Map<String, C1019580cWv> LIZ = new LinkedHashMap();
    public static final Map<String, C1019580cWv> LIZIZ = new LinkedHashMap();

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

    /* JADX WARN: Multi-variable type inference failed */
    public static C1019580cWv LIZ(String str, Type type) {
        Object objCreateFailure;
        String strConcat = str.concat("_poi_view_lazy_load_config");
        Object obj = null;
        try {
            int i = C944150aZG.LIZ[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    objCreateFailure = null;
                } else {
                    Map<String, C1019580cWv> map = LIZIZ;
                    if (map.containsKey(strConcat)) {
                        return (C1019580cWv) ((LinkedHashMap) map).get(strConcat);
                    }
                    Object valueByKey = ConfigCenter.getInstance().getValueByKey("poi_lynx_lazy_settings");
                    if (valueByKey != null) {
                        JSONObject jSONObject = new JSONObject(valueByKey.toString());
                        Iterator<String> itKeys = jSONObject.keys();
                        while (true) {
                            if (!itKeys.hasNext()) {
                                break;
                            }
                            if (Intrinsics.areEqual(itKeys.next(), strConcat)) {
                                C1019580cWv c1019580cWv = (C1019580cWv) GsonUtil.fromJson(jSONObject.optString(strConcat), C1019580cWv.class);
                                if (c1019580cWv != null) {
                                    LIZIZ.put(strConcat, c1019580cWv);
                                }
                            }
                        }
                    }
                    objCreateFailure = (C1019580cWv) ((LinkedHashMap) LIZIZ).get(strConcat);
                }
            } else {
                Map<String, C1019580cWv> map2 = LIZ;
                if (map2.containsKey(strConcat)) {
                    return (C1019580cWv) ((LinkedHashMap) map2).get(strConcat);
                }
                Object valueByKey2 = ConfigCenter.getInstance().getValueByKey(strConcat);
                if (valueByKey2 != null) {
                    objCreateFailure = (C1019580cWv) GsonUtil.fromJson(valueByKey2.toString(), C1019580cWv.class);
                } else {
                    objCreateFailure = null;
                }
                map2.put(strConcat, objCreateFailure);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dit.uti.poi202", "gconf", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C1019580cWv) obj;
    }
}
