package com.bytedance.locallife.live.util;

import X.C345570DZw;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class LiveLocalLifeGsonUtil {
    public static Gson LIZ;

    public static final class FixNumberTypeAdapter extends TypeAdapter<Object> {
        public final TypeAdapter<Object> LIZ = LiveLifeSaaSUtil.LIZJ().getAdapter(Object.class);

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final Object com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) {
            if (this == TypeAdapters.JSON_ELEMENT) {
                return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
            }
            return LIZ(jsonReader);
        }

        public final Object LIZ(JsonReader input) {
            Intrinsics.checkNotNullParameter(input, "input");
            JsonToken jsonTokenPeek = input.peek();
            if (jsonTokenPeek != null) {
                switch (C345570DZw.LIZ[jsonTokenPeek.ordinal()]) {
                    case 1:
                        ArrayList arrayList = new ArrayList();
                        input.beginArray();
                        while (input.hasNext()) {
                            arrayList.add(com_squareup_wire_ByteStringTypeAdapter__read$___twin___(input));
                        }
                        input.endArray();
                        return arrayList;
                    case 2:
                        LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
                        input.beginObject();
                        while (input.hasNext()) {
                            String strNextName = input.nextName();
                            Intrinsics.checkNotNullExpressionValue(strNextName, "input.nextName()");
                            linkedTreeMap.put(strNextName, com_squareup_wire_ByteStringTypeAdapter__read$___twin___(input));
                        }
                        input.endObject();
                        return linkedTreeMap;
                    case 3:
                        return input.nextString();
                    case 4:
                        String numberStr = input.nextString();
                        Intrinsics.checkNotNullExpressionValue(numberStr, "numberStr");
                        if (!StringsKt__StringsKt.contains$default((CharSequence) numberStr, (CharSequence) ".", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) numberStr, (CharSequence) "e", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) numberStr, (CharSequence) "E", false, 2, (Object) null)) {
                            if (Long.parseLong(numberStr) <= 2147483647L) {
                                return Integer.valueOf(Integer.parseInt(numberStr));
                            }
                            return Long.valueOf(Long.parseLong(numberStr));
                        }
                        return Double.valueOf(Double.parseDouble(numberStr));
                    case 5:
                        return Boolean.valueOf(input.nextBoolean());
                    case 6:
                        input.nextNull();
                        return null;
                }
            }
            throw new IllegalStateException();
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter out, Object obj) {
            Intrinsics.checkNotNullParameter(out, "out");
            this.LIZ.write(out, obj);
        }
    }
}
