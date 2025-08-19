package com.ss.android.ugc.aweme.poi.experiment;

import X.C944160aZH;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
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
public abstract class PoiLynxOptExperiment<T> {
    public final Class<?> LIZ;
    public final Map<String, T> LIZIZ;
    public final Map<String, T> LIZJ;

    public abstract String LIZJ();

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

    public PoiLynxOptExperiment(Class<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.LIZ = clazz;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new LinkedHashMap();
    }

    public final T LIZIZ(String str, String str2) {
        T tLIZ = LIZ(str, str2, Type.LIBRA);
        if (tLIZ == null) {
            return LIZ(str, str2, Type.SETTINGS);
        }
        return tLIZ;
    }

    public final T LIZ(String str, String str2, Type type) {
        Object objFromJson;
        StringBuilder sb = new StringBuilder();
        sb.append(LIZJ());
        sb.append('_');
        if (str == null) {
            str = "default";
        }
        sb.append(str);
        sb.append('_');
        if (str2 == null) {
            str2 = "default";
        }
        sb.append(str2);
        String string = sb.toString();
        try {
            int i = C944160aZH.LIZ[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    objFromJson = (T) null;
                } else {
                    if (this.LIZJ.containsKey(string)) {
                        return (T) ((LinkedHashMap) this.LIZJ).get(string);
                    }
                    Object valueByKey = ConfigCenter.getInstance().getValueByKey("poi_lynx_opt");
                    if (valueByKey != null) {
                        JSONObject jSONObject = new JSONObject(valueByKey.toString());
                        Iterator<String> itKeys = jSONObject.keys();
                        while (true) {
                            if (!itKeys.hasNext()) {
                                break;
                            }
                            if (Intrinsics.areEqual(itKeys.next(), string)) {
                                Object objFromJson2 = GsonUtil.fromJson(jSONObject.optString(string), (Class<Object>) this.LIZ);
                                if (objFromJson2 != null) {
                                    this.LIZJ.put(string, objFromJson2);
                                }
                            }
                        }
                    }
                    objFromJson = (T) ((LinkedHashMap) this.LIZJ).get(string);
                }
            } else {
                if (this.LIZIZ.containsKey(string)) {
                    return (T) ((LinkedHashMap) this.LIZIZ).get(string);
                }
                Object valueByKey2 = ConfigCenter.getInstance().getValueByKey(string);
                if (valueByKey2 != null) {
                    objFromJson = new Gson().fromJson(valueByKey2.toString(), (Class) this.LIZ);
                } else {
                    objFromJson = null;
                }
                this.LIZIZ.put(string, objFromJson);
            }
            Result.m1866constructorimpl(objFromJson);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ex.poi180", "gconf", "java/lang/Throwable", ProfileManager.VERSION);
            objFromJson = (T) ResultKt.createFailure(th);
            Result.m1866constructorimpl(objFromJson);
        }
        if (Result.m1872isFailureimpl(objFromJson)) {
            return null;
        }
        return (T) objFromJson;
    }
}
