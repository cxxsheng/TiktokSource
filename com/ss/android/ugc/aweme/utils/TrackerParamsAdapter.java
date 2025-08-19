package com.ss.android.ugc.aweme.utils;

import X.C400001aF;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class TrackerParamsAdapter extends TypeAdapter<Map<String, ? extends String>> {
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Map<String, ? extends String> com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader jsonReader) {
        boolean z;
        HashMap<String, String> mapLIZ = null;
        try {
            String strCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___ = TypeAdapters.STRING.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
            if (strCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___ != null && strCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                mapLIZ = C400001aF.LIZ(new JSONObject(strCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___));
                return mapLIZ;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.tra43", "rea", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return mapLIZ;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter out, Map<String, ? extends String> map) {
        Map<String, ? extends String> map2 = map;
        Intrinsics.checkNotNullParameter(out, "out");
        if (map2 == null) {
            out.nullValue();
        } else {
            out.value(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map2)));
        }
    }
}
