package com.ss.android.ugc.aweme.search.utils;

import X.C345590DZy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes53.dex */
public class SearchJsonTypeAdapter extends TypeAdapter<Object> {
    public final TypeAdapter<Object> LIZ = new Gson().getAdapter(Object.class);

    public static Map LIZIZ(String str) {
        String strLIZ = LIZ(Boolean.FALSE, str);
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(new TypeToken<Map<String, Object>>() { // from class: X.088t
        }.getType(), new SearchJsonTypeAdapter());
        return (Map) GsonProtectorUtils.fromJson(gsonBuilder.create(), strLIZ, new TypeToken<Map<String, Object>>() { // from class: X.088u
        }.getType());
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Object com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) throws IOException, NumberFormatException {
        JsonToken jsonTokenPeek = jsonReader.peek();
        switch (C345590DZy.LIZ[jsonTokenPeek.ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    arrayList.add(com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader));
                }
                jsonReader.endArray();
                return arrayList;
            case 2:
                LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    linkedTreeMap.put(jsonReader.nextName(), com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader));
                }
                jsonReader.endObject();
                return linkedTreeMap;
            case 3:
                return jsonReader.nextString();
            case 4:
                double dNextDouble = jsonReader.nextDouble();
                if (dNextDouble > 9.223372036854776E18d) {
                    return String.valueOf(dNextDouble);
                }
                long j = (long) dNextDouble;
                if (dNextDouble == j) {
                    return Long.valueOf(j);
                }
                return Double.valueOf(dNextDouble);
            case 5:
                return Boolean.valueOf(jsonReader.nextBoolean());
            case 6:
                jsonReader.nextNull();
                return jsonTokenPeek;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, Object obj) {
        this.LIZ.write(jsonWriter, obj);
    }

    public static String LIZ(Boolean bool, String str) {
        try {
            try {
                return URLDecoder.decode(str, "utf-8");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ut.sea315", "decur", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("SearchJsonTypeAdapter", e.toString());
                if (!bool.booleanValue() && (e instanceof IllegalArgumentException)) {
                    return LIZ(Boolean.TRUE, str.replaceAll("%(?![0-9a-fA-F]{2})", "%25"));
                }
                return "";
            }
        } catch (Throwable unused) {
            return "";
        }
    }
}
