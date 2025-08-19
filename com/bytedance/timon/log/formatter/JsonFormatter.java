package com.bytedance.timon.log.formatter;

import X.C01F4;
import X.C1249540iVp;
import X.InterfaceC1249600iVv;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.timon.log.model.TimonLog;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class JsonFormatter implements InterfaceC1249600iVv {
    public static final Gson LIZ;
    public static final JsonFormatter LIZIZ = new JsonFormatter();

    @Override // X.InterfaceC1249600iVv
    public final String name() {
        return "json";
    }

    public static final class TimonActionTypeAdapter extends TypeAdapter<C01F4> {
        static {
            new TimonActionTypeAdapter();
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [X.01F4, com.google.gson.JsonElement] */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final C01F4 com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader jsonReader) {
            if (this == TypeAdapters.JSON_ELEMENT) {
                return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
            }
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public final /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, C01F4 c01f4) {
        }
    }

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(C1249540iVp.class, PackageTypeAdapter.LIZ);
        gsonBuilder.registerTypeAdapter(TimonLog.class, TimonLogTypeAdapter.LIZ);
        LIZ = gsonBuilder.create();
    }

    public static final class PackageTypeAdapter extends TypeAdapter<C1249540iVp> {
        public static final PackageTypeAdapter LIZ = new PackageTypeAdapter();

        /* JADX WARN: Type inference failed for: r0v3, types: [X.0iVp, com.google.gson.JsonElement] */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final C1249540iVp com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader jsonReader) {
            if (this == TypeAdapters.JSON_ELEMENT) {
                return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
            }
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter jsonWriter, C1249540iVp c1249540iVp) throws IOException {
            C1249540iVp c1249540iVp2 = c1249540iVp;
            if (c1249540iVp2 != null) {
                jsonWriter.beginObject();
                jsonWriter.name("hybridLogs");
                jsonWriter.beginArray();
                Iterator<T> it = c1249540iVp2.LIZLLL.iterator();
                while (it.hasNext()) {
                    jsonWriter.value(GsonProtectorUtils.toJson(JsonFormatter.LIZ, it.next()));
                }
                jsonWriter.endArray();
                jsonWriter.name("logs");
                jsonWriter.beginArray();
                for (TimonLog timonLog : c1249540iVp2.LIZ) {
                    TimonLogTypeAdapter.LIZ.getClass();
                    TimonLogTypeAdapter.LIZ(jsonWriter, timonLog);
                }
                jsonWriter.endArray();
                jsonWriter.name("stack_tree");
                jsonWriter.beginArray();
                Iterator<T> it2 = c1249540iVp2.LIZJ.iterator();
                while (it2.hasNext()) {
                    jsonWriter.value(Integer.valueOf(((Number) it2.next()).intValue()));
                }
                jsonWriter.endArray();
                jsonWriter.endObject();
            }
        }
    }

    public static final class TimonLogTypeAdapter extends TypeAdapter<TimonLog> {
        public static final TimonLogTypeAdapter LIZ = new TimonLogTypeAdapter();

        /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.timon.log.model.TimonLog, com.google.gson.JsonElement] */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final TimonLog com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader jsonReader) {
            if (this == TypeAdapters.JSON_ELEMENT) {
                return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
            }
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public final /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, TimonLog timonLog) throws IOException {
            LIZ(jsonWriter, timonLog);
        }

        public static void LIZ(JsonWriter jsonWriter, TimonLog timonLog) throws IOException {
            if (timonLog == null) {
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name("type");
            jsonWriter.value(Integer.valueOf(timonLog.LIZJ.ordinal()));
            TimonLog.LogType logType = timonLog.LIZJ;
            if (logType == TimonLog.LogType.ApiCall || logType == TimonLog.LogType.ShieldFilter) {
                jsonWriter.name("api_id");
                jsonWriter.value(Integer.valueOf(timonLog.LJ));
                jsonWriter.name("is_downgrade");
                jsonWriter.value(timonLog.LJI);
            }
            String str = timonLog.LJFF;
            if (str != null && str.length() > 0) {
                jsonWriter.name("bpea_token");
                jsonWriter.value(timonLog.LJFF);
            }
            if (!timonLog.LJII.isEmpty()) {
                jsonWriter.name("params");
                jsonWriter.beginObject();
                for (Map.Entry<String, String> entry : timonLog.LJII.entrySet()) {
                    jsonWriter.name(entry.getKey());
                    jsonWriter.value(entry.getValue());
                }
                jsonWriter.endObject();
            }
            if (timonLog.LJIIIIZZ > 0) {
                jsonWriter.name("count");
                jsonWriter.value(Integer.valueOf(timonLog.LJIIIIZZ));
            }
            String str2 = timonLog.LJIIJ;
            if (str2 != null && str2.length() > 0) {
                jsonWriter.name("top_page");
                jsonWriter.value(timonLog.LJIIJ);
            }
            if (timonLog.LJIIJJI > 0) {
                jsonWriter.name("app_mode");
                jsonWriter.value(Integer.valueOf(timonLog.LJIIJJI));
            }
            if (timonLog.LJIIL != -1) {
                jsonWriter.name("hash_token");
                jsonWriter.value(Integer.valueOf(timonLog.LJIIL));
            }
            if (timonLog.LIZ.length != 0) {
                jsonWriter.name("token_traces");
                jsonWriter.beginArray();
                for (int i : timonLog.LIZ) {
                    jsonWriter.value(Integer.valueOf(i));
                }
                jsonWriter.endArray();
            }
            jsonWriter.name("timestamps");
            jsonWriter.beginArray();
            Iterator<T> it = timonLog.LIZJ().iterator();
            while (it.hasNext()) {
                jsonWriter.value(((Number) it.next()).longValue());
            }
            jsonWriter.endArray();
            jsonWriter.endObject();
        }
    }

    @Override // X.InterfaceC1249600iVv
    public final String format(C1249540iVp c1249540iVp) {
        String json = GsonProtectorUtils.toJson(LIZ, c1249540iVp);
        Intrinsics.checkExpressionValueIsNotNull(json, "gson.toJson(data)");
        return json;
    }
}
