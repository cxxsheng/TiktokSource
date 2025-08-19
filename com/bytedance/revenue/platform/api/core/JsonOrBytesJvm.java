package com.bytedance.revenue.platform.api.core;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.annotations.JsonAdapter;
import java.lang.reflect.Type;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(Adapter.class)
/* loaded from: classes27.dex */
public final class JsonOrBytesJvm {
    public final JsonElement LIZ;
    public final byte[] LIZIZ;
    public final JsonParser LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public JsonOrBytesJvm() {
        this(null, null);
    }

    public final boolean LIZ() {
        if (this.LIZ == null && this.LIZIZ == null) {
            return false;
        }
        return true;
    }

    public final JsonElement LIZIZ() {
        return (JsonElement) this.LIZLLL.getValue();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsonOrBytes(json=");
        sb.append(this.LIZ);
        sb.append(", bytes=");
        String string = Arrays.toString(this.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
        sb.append(string);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JsonOrBytesJvm(JsonElement json) {
        this(json, null);
        Intrinsics.checkNotNullParameter(json, "json");
    }

    public JsonOrBytesJvm(JsonElement jsonElement, byte[] bArr) {
        this.LIZ = jsonElement;
        this.LIZIZ = bArr;
        this.LIZJ = new JsonParser();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 382));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 381));
    }

    /* loaded from: classes39.dex */
    public static final class Adapter implements JsonSerializer<JsonOrBytesJvm>, JsonDeserializer<JsonOrBytesJvm> {
        @Override // com.google.gson.JsonDeserializer
        public final JsonOrBytesJvm deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
            Intrinsics.checkNotNullParameter(context, "context");
            return new JsonOrBytesJvm(json, null);
        }

        @Override // com.google.gson.JsonSerializer
        public final JsonElement serialize(JsonOrBytesJvm jsonOrBytesJvm, Type typeOfSrc, JsonSerializationContext context) {
            JsonOrBytesJvm src = jsonOrBytesJvm;
            Intrinsics.checkNotNullParameter(src, "src");
            Intrinsics.checkNotNullParameter(typeOfSrc, "typeOfSrc");
            Intrinsics.checkNotNullParameter(context, "context");
            return src.LIZIZ();
        }
    }
}
