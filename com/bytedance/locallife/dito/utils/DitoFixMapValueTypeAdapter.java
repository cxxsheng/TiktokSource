package com.bytedance.locallife.dito.utils;

import X.C1912680zlP;
import X.C345560DZv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DitoFixMapValueTypeAdapter extends TypeAdapter<Object> {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final TypeAdapter<Object> LIZJ;

    public DitoFixMapValueTypeAdapter() {
        Dito dito = Dito.LIZ;
        this.LIZ = C1912680zlP.LJIIJ().getDecodeTrackParamsMapJsonSelf();
        this.LIZIZ = C1912680zlP.LJIIJ().getFixMapValueDowngradeToString();
        TypeAdapter<Object> adapter = Dito.LIZIZ().getAdapter(Object.class);
        Intrinsics.checkNotNullExpressionValue(adapter, "gson.getAdapter(Any::class.java)");
        this.LIZJ = adapter;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Object com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader in) {
        String string;
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(in);
        }
        Intrinsics.checkNotNullParameter(in, "in");
        if (!this.LIZ) {
            return this.LIZJ.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(in);
        }
        if (this.LIZIZ) {
            JsonObject asJsonObject = new JsonParser().parse(in).getAsJsonObject();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set<Map.Entry<String, JsonElement>> setEntrySet = asJsonObject.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "jsonObject.entrySet()");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "item.key");
                if (jsonElement.isJsonPrimitive()) {
                    string = jsonElement.getAsString();
                } else {
                    string = jsonElement.toString();
                }
                linkedHashMap.put(key, string);
            }
            return linkedHashMap;
        }
        return LIZ(in);
    }

    public final Object LIZ(JsonReader in) throws IOException, NumberFormatException {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(in, "in");
        JsonToken jsonTokenPeek = in.peek();
        if (jsonTokenPeek == null) {
            i = -1;
        } else {
            i = C345560DZv.LIZ[jsonTokenPeek.ordinal()];
        }
        switch (i) {
            case 1:
                ArrayList arrayList = new ArrayList();
                in.beginArray();
                while (in.hasNext()) {
                    arrayList.add(LIZ(in));
                }
                in.endArray();
                break;
            case 2:
                LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
                in.beginObject();
                while (in.hasNext()) {
                    String strNextName = in.nextName();
                    Intrinsics.checkNotNullExpressionValue(strNextName, "`in`.nextName()");
                    linkedTreeMap.put(strNextName, LIZ(in));
                }
                in.endObject();
                break;
            case 4:
                double dNextDouble = in.nextDouble();
                if (dNextDouble <= 9.223372036854776E18d) {
                    long j = (long) dNextDouble;
                    if (dNextDouble == j) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        break;
                    } else {
                        try {
                            break;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.lo.dit.ut.dit28", "fixnum1tdou1rea", "java/lang/Exception", ProfileManager.VERSION);
                            return Long.valueOf(j);
                        }
                    }
                } else {
                    break;
                }
            case 6:
                in.nextNull();
                break;
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, Object obj) {
        this.LIZJ.write(jsonWriter, obj);
    }
}
