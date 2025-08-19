package com.ss.android.ugc.aweme.live.util;

import X.C345580DZx;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class LiveLocalLifeGsonUtil {
    public static Gson LIZ;

    public static final class FixNumberTypeAdapter extends TypeAdapter<Object> {
        public final TypeAdapter<Object> LIZ = GsonUtil.getGson().getAdapter(Object.class);

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final Object com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader input) {
            Intrinsics.checkNotNullParameter(input, "input");
            JsonToken jsonTokenPeek = input.peek();
            if (jsonTokenPeek != null) {
                switch (C345580DZx.LIZ[jsonTokenPeek.ordinal()]) {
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
                            linkedTreeMap.put(input.nextName(), com_squareup_wire_ByteStringTypeAdapter__read$___twin___(input));
                        }
                        input.endObject();
                        return linkedTreeMap;
                    case 3:
                        return input.nextString();
                    case 4:
                        String strNextString = input.nextString();
                        Intrinsics.checkNotNull(strNextString);
                        if (!StringsKt__StringsKt.contains$default((CharSequence) strNextString, (CharSequence) ".", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) strNextString, (CharSequence) "e", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) strNextString, (CharSequence) "E", false, 2, (Object) null)) {
                            if (Long.parseLong(strNextString) <= 2147483647L) {
                                return Integer.valueOf(Integer.parseInt(strNextString));
                            }
                            return Long.valueOf(Long.parseLong(strNextString));
                        }
                        return Double.valueOf(Double.parseDouble(strNextString));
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
