package com.ss.android.ugc.aweme.lancet;

import X.C1258560ikN;
import X.C1277240jEV;
import X.C1277250jEW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.experiment.ObjCachePoolSizeAB;
import com.ss.android.ugc.aweme.experiment.ObjMemoryOptAB;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.memory.OptJSONStringer;
import java.io.IOException;
import java.lang.reflect.Type;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class MemoryOptLancet {
    public static final int stringBuilderInitSize = ((Number) ObjCachePoolSizeAB.LIZLLL.getValue()).intValue();

    public String jsonElement2String() {
        StringBuilder sb;
        if (!((Boolean) ObjMemoryOptAB.LIZJ.getValue()).booleanValue()) {
            return (String) Origin.call();
        }
        try {
            if (!ObjMemoryOptAB.LIZ()) {
                sb = C1277250jEW.LIZ();
            } else {
                sb = new StringBuilder(stringBuilderInitSize);
            }
            C1277240jEV c1277240jEV = new C1277240jEV(sb);
            JsonWriter jsonWriter = new JsonWriter(c1277240jEV);
            jsonWriter.setLenient(true);
            Streams.write((JsonElement) This.get(), jsonWriter);
            String string = c1277240jEV.toString();
            if (!ObjMemoryOptAB.LIZ()) {
                C1277250jEW.LIZIZ(sb);
                return string;
            }
            return string;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.mem12", "jele1str", "java/io/IOException", ProfileManager.VERSION);
            throw new AssertionError(e);
        }
    }

    public String toString() {
        boolean z;
        StringBuilder sb;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (String) Origin.call();
        }
        if (ObjMemoryOptAB.LIZIZ() && OptJSONStringer.LIZLLL()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return (String) Origin.call();
        }
        Object obj = This.get();
        if (obj == null) {
            return (String) Origin.call();
        }
        try {
            if (!ObjMemoryOptAB.LIZ()) {
                sb = C1277250jEW.LIZ();
            } else {
                sb = new StringBuilder(stringBuilderInitSize);
            }
            OptJSONStringer optJSONStringer = new OptJSONStringer(sb);
            OptJSONStringer.LIZ(optJSONStringer, (JSONObject) obj);
            String string = optJSONStringer.toString();
            if (!ObjMemoryOptAB.LIZ()) {
                C1277250jEW.LIZIZ(sb);
                return string;
            }
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.mem12", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public String toJson(JsonElement jsonElement) {
        StringBuilder sb;
        if (C1258560ikN.LIZ == 1) {
            if (!ObjMemoryOptAB.LIZ()) {
                sb = C1277250jEW.LIZ();
            } else {
                sb = new StringBuilder(stringBuilderInitSize);
            }
            C1277240jEV c1277240jEV = new C1277240jEV(sb);
            GsonProtectorUtils.toJson((Gson) This.get(), jsonElement, (Appendable) c1277240jEV);
            String string = c1277240jEV.toString();
            if (!ObjMemoryOptAB.LIZ()) {
                C1277250jEW.LIZIZ(sb);
            }
            return string;
        }
        return (String) Origin.call();
    }

    public String toJson(Object obj, Type type) {
        StringBuilder sb;
        if (C1258560ikN.LIZ == 1) {
            if (!ObjMemoryOptAB.LIZ()) {
                sb = C1277250jEW.LIZ();
            } else {
                sb = new StringBuilder(stringBuilderInitSize);
            }
            C1277240jEV c1277240jEV = new C1277240jEV(sb);
            GsonProtectorUtils.toJson((Gson) This.get(), obj, type, c1277240jEV);
            String string = c1277240jEV.toString();
            if (!ObjMemoryOptAB.LIZ()) {
                C1277250jEW.LIZIZ(sb);
            }
            return string;
        }
        return (String) Origin.call();
    }
}
