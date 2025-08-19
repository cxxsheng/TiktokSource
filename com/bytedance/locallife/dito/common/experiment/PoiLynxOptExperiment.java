package com.bytedance.locallife.dito.common.experiment;

import X.C1007840cDz;
import X.C1019540cWr;
import X.C1905200zZL;
import X.C1912680zlP;
import X.InterfaceC1007190cCw;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public abstract class PoiLynxOptExperiment<T> {
    public final Class<?> LIZ;
    public final Map<String, T> LIZIZ;
    public final Map<String, T> LIZJ;

    public abstract String LIZJ();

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
        Object objLIZ;
        Object objLIZIZ;
        Object objLIZIZ2;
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
            int i = C1019540cWr.LIZ[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    objLIZ = (T) null;
                } else {
                    if (this.LIZJ.containsKey(string)) {
                        return (T) ((LinkedHashMap) this.LIZJ).get(string);
                    }
                    Dito dito = Dito.LIZ;
                    InterfaceC1007190cCw interfaceC1007190cCwLIZ = C1912680zlP.LIZ();
                    if (interfaceC1007190cCwLIZ != null && (objLIZIZ2 = ((C1905200zZL) interfaceC1007190cCwLIZ).LIZIZ("poi_lynx_opt")) != null) {
                        JSONObject jSONObject = new JSONObject(objLIZIZ2.toString());
                        Iterator<String> itKeys = jSONObject.keys();
                        while (true) {
                            if (!itKeys.hasNext()) {
                                break;
                            }
                            if (Intrinsics.areEqual(itKeys.next(), string)) {
                                Object objLIZ2 = C1007840cDz.LIZ(jSONObject.optString(string), this.LIZ);
                                if (objLIZ2 != null) {
                                    this.LIZJ.put(string, objLIZ2);
                                }
                            }
                        }
                    }
                    objLIZ = (T) ((LinkedHashMap) this.LIZJ).get(string);
                }
            } else {
                if (this.LIZIZ.containsKey(string)) {
                    return (T) ((LinkedHashMap) this.LIZIZ).get(string);
                }
                Dito dito2 = Dito.LIZ;
                InterfaceC1007190cCw interfaceC1007190cCwLIZ2 = C1912680zlP.LIZ();
                if (interfaceC1007190cCwLIZ2 != null && (objLIZIZ = ((C1905200zZL) interfaceC1007190cCwLIZ2).LIZIZ(string)) != null) {
                    objLIZ = C1007840cDz.LIZ(objLIZIZ.toString(), this.LIZ);
                } else {
                    objLIZ = null;
                }
                this.LIZIZ.put(string, objLIZ);
            }
            Result.m1866constructorimpl(objLIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.dit.com.ex.poi180", "gconf", "java/lang/Throwable", ProfileManager.VERSION);
            objLIZ = (T) ResultKt.createFailure(th);
            Result.m1866constructorimpl(objLIZ);
        }
        if (Result.m1872isFailureimpl(objLIZ)) {
            return null;
        }
        return (T) objLIZ;
    }
}
