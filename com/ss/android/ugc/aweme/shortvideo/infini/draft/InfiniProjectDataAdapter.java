package com.ss.android.ugc.aweme.shortvideo.infini.draft;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class InfiniProjectDataAdapter<T> implements JsonSerializer<T>, JsonDeserializer<T> {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Class<T> LIZ;

    public InfiniProjectDataAdapter(Class<T> implementationClass) {
        Intrinsics.checkNotNullParameter(implementationClass, "implementationClass");
        this.LIZ = implementationClass;
    }

    @Override // com.google.gson.JsonDeserializer
    public final T deserialize(JsonElement jsonElement, Type typeOfT, JsonDeserializationContext context) {
        Intrinsics.checkNotNullParameter(jsonElement, "jsonElement");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        return (T) context.deserialize(jsonElement, this.LIZ);
    }

    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(T t2, Type type, JsonSerializationContext context) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNull(t2);
        JsonElement jsonElementSerialize = context.serialize(t2, t2.getClass());
        Intrinsics.checkNotNullExpressionValue(jsonElementSerialize, "serialize(...)");
        return jsonElementSerialize;
    }
}
