package io.github.alexzhirkevich.compottie.internal.animation;

import X.C0ESL;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.JsonTransformingSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class BezierInterpolation {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new JsonTransformingSerializer<List<? extends Float>>() { // from class: X.0ESI
        {
            BuiltinSerializersKt.ListSerializer(BuiltinSerializersKt.serializer(FloatCompanionObject.INSTANCE));
        }

        @Override // kotlinx.serialization.json.JsonTransformingSerializer
        public final JsonElement transformDeserialize(JsonElement element) {
            Intrinsics.checkNotNullParameter(element, "element");
            if (element instanceof JsonPrimitive) {
                return new JsonArray(CollectionsKt__CollectionsJVMKt.listOf(element));
            }
            return element;
        }
    }, new JsonTransformingSerializer<List<? extends Float>>() { // from class: X.0ESI
        {
            BuiltinSerializersKt.ListSerializer(BuiltinSerializersKt.serializer(FloatCompanionObject.INSTANCE));
        }

        @Override // kotlinx.serialization.json.JsonTransformingSerializer
        public final JsonElement transformDeserialize(JsonElement element) {
            Intrinsics.checkNotNullParameter(element, "element");
            if (element instanceof JsonPrimitive) {
                return new JsonArray(CollectionsKt__CollectionsJVMKt.listOf(element));
            }
            return element;
        }
    }};
    public final List<Float> LIZ;
    public final List<Float> LIZIZ;

    public static final class Companion {
        public final KSerializer<BezierInterpolation> serializer() {
            return C0ESL.LIZ;
        }
    }

    public BezierInterpolation(int i, List list, List list2) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, C0ESL.LIZIZ);
        }
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
