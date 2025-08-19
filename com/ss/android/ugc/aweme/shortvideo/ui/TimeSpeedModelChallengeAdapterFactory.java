package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C346260Db3;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TimeSpeedModelChallengeAdapterFactory implements TypeAdapterFactory {

    public static final class TimeSpeedModelChallengeAdapter extends TypeAdapter<List<? extends AVChallenge>> {
        public final TypeAdapter<AVChallenge> LIZ;

        public TimeSpeedModelChallengeAdapter(Gson gson) {
            Intrinsics.checkNotNullParameter(gson, "gson");
            this.LIZ = gson.getAdapter(AVChallenge.class);
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final List<? extends AVChallenge> com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) {
            if (jsonReader != null) {
                JsonToken jsonTokenPeek = jsonReader.peek();
                if (jsonTokenPeek != null) {
                    int i = C346260Db3.LIZ[jsonTokenPeek.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                return CollectionsKt__CollectionsJVMKt.listOf(this.LIZ.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader));
                            }
                        } else {
                            jsonReader.beginArray();
                            ArrayList arrayList = new ArrayList();
                            while (jsonReader.hasNext()) {
                                AVChallenge aVChallengeCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___ = this.LIZ.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
                                Intrinsics.checkNotNullExpressionValue(aVChallengeCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___, "read(...)");
                                arrayList.add(aVChallengeCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___);
                            }
                            jsonReader.endArray();
                            return arrayList;
                        }
                    } else {
                        return null;
                    }
                }
                throw new JsonParseException("Expected JSON ARRAY or JSON OBJECT ");
            }
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter jsonWriter, List<? extends AVChallenge> list) {
            List<? extends AVChallenge> list2 = list;
            if (jsonWriter != null) {
                if (list2 != null) {
                    jsonWriter.beginArray();
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        this.LIZ.write(jsonWriter, it.next());
                    }
                    jsonWriter.endArray();
                    return;
                }
                jsonWriter.nullValue();
            }
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!Intrinsics.areEqual(type, new TypeToken<List<AVChallenge>>() { // from class: X.0Db4
        }) && !Intrinsics.areEqual(type.getRawType(), AVChallenge.class)) {
            return null;
        }
        return new TimeSpeedModelChallengeAdapter(gson);
    }
}
