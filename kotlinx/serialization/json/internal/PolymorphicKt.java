package kotlinx.serialization.json.internal;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.annotation.Annotation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.PolymorphicSerializerKt;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import kotlinx.serialization.internal.JsonInternalDependenciesKt;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonClassDiscriminator;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* loaded from: classes17.dex */
public final class PolymorphicKt {

    /* loaded from: classes13.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ClassDiscriminatorMode.values().length];
            try {
                iArr[ClassDiscriminatorMode.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ClassDiscriminatorMode.POLYMORPHIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ClassDiscriminatorMode.ALL_JSON_OBJECTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void checkKind(SerialKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (!(kind instanceof SerialKind.ENUM)) {
            if (!(kind instanceof PrimitiveKind)) {
                if (!(kind instanceof PolymorphicKind)) {
                    return;
                }
                "Actual serializer for polymorphic cannot be polymorphic itself".toString();
                throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself");
            }
            "Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead".toString();
            throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        "Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead".toString();
        throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
    }

    public static final String classDiscriminator(SerialDescriptor serialDescriptor, Json json) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        for (Annotation annotation : serialDescriptor.getAnnotations()) {
            if (annotation instanceof JsonClassDiscriminator) {
                return ((JsonClassDiscriminator) annotation).discriminator();
            }
        }
        return json.getConfiguration().getClassDiscriminator();
    }

    public static final Void throwJsonElementPolymorphicException(String str, JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Class with serial name ");
        sb.append(str);
        sb.append(" cannot be serialized polymorphically because it is represented as ");
        sb.append(Reflection.getOrCreateKotlinClass(element.getClass()).getSimpleName());
        sb.append(". Make sure that its JsonTransformingSerializer returns JsonObject, so class discriminator can be added to it.");
        throw new JsonEncodingException(StringBuilderCache.release(sb));
    }

    public static final void validateIfSealed(SerializationStrategy<?> serializationStrategy, SerializationStrategy<?> serializationStrategy2, String str) {
        if (!(serializationStrategy instanceof SealedClassSerializer) || !JsonInternalDependenciesKt.jsonCachedSerialNames(serializationStrategy2.getDescriptor()).contains(str)) {
            return;
        }
        String serialName = ((SealedClassSerializer) serializationStrategy).getDescriptor().getSerialName();
        String serialName2 = serializationStrategy2.getDescriptor().getSerialName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Sealed class '");
        sb.append(serialName2);
        sb.append("' cannot be serialized as base class '");
        sb.append(serialName);
        sb.append("' because it has property name that conflicts with JSON class discriminator '");
        sb.append(str);
        sb.append("'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public static final <T> T decodeSerializableValuePolymorphic(JsonDecoder jsonDecoder, DeserializationStrategy<? extends T> deserializer, Function0<String> path) {
        String contentOrNull;
        JsonPrimitive jsonPrimitive;
        Intrinsics.checkNotNullParameter(jsonDecoder, "<this>");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(path, "path");
        if ((deserializer instanceof AbstractPolymorphicSerializer) && !jsonDecoder.getJson().getConfiguration().getUseArrayPolymorphism()) {
            AbstractPolymorphicSerializer abstractPolymorphicSerializer = (AbstractPolymorphicSerializer) deserializer;
            String strClassDiscriminator = classDiscriminator(abstractPolymorphicSerializer.getDescriptor(), jsonDecoder.getJson());
            JsonElement jsonElementDecodeJsonElement = jsonDecoder.decodeJsonElement();
            String serialName = abstractPolymorphicSerializer.getDescriptor().getSerialName();
            if (jsonElementDecodeJsonElement instanceof JsonObject) {
                JsonObject jsonObject = (JsonObject) jsonElementDecodeJsonElement;
                JsonElement jsonElement = (JsonElement) jsonObject.get((Object) strClassDiscriminator);
                if (jsonElement != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) != null) {
                    contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive);
                } else {
                    contentOrNull = null;
                }
                try {
                    DeserializationStrategy deserializationStrategyFindPolymorphicSerializer = PolymorphicSerializerKt.findPolymorphicSerializer((AbstractPolymorphicSerializer) deserializer, jsonDecoder, contentOrNull);
                    Intrinsics.checkNotNull(deserializationStrategyFindPolymorphicSerializer, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.decodeSerializableValuePolymorphic>");
                    return (T) TreeJsonDecoderKt.readPolymorphicJson(jsonDecoder.getJson(), strClassDiscriminator, jsonObject, deserializationStrategyFindPolymorphicSerializer);
                } catch (SerializationException e) {
                    String message = e.getMessage();
                    Intrinsics.checkNotNull(message);
                    throw JsonExceptionsKt.JsonDecodingException(-1, message, jsonObject.toString());
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected ");
            sb.append(Reflection.getOrCreateKotlinClass(JsonObject.class).getSimpleName());
            sb.append(", but had ");
            sb.append(Reflection.getOrCreateKotlinClass(jsonElementDecodeJsonElement.getClass()).getSimpleName());
            sb.append(" as the serialized body of ");
            sb.append(serialName);
            sb.append(" at element: ");
            sb.append(path.invoke());
            throw JsonExceptionsKt.JsonDecodingException(-1, StringBuilderCache.release(sb), jsonElementDecodeJsonElement.toString());
        }
        return deserializer.deserialize(jsonDecoder);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x009b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, kotlinx.serialization.descriptors.StructureKind.OBJECT.INSTANCE) == false) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void encodePolymorphically(kotlinx.serialization.json.JsonEncoder r4, kotlinx.serialization.SerializationStrategy<? super T> r5, T r6, kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, kotlin.Unit> r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "ifPolymorphic"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            kotlinx.serialization.json.Json r0 = r4.getJson()
            kotlinx.serialization.json.JsonConfiguration r0 = r0.getConfiguration()
            boolean r0 = r0.getUseArrayPolymorphism()
            if (r0 == 0) goto L21
            r5.serialize(r4, r6)
            return
        L21:
            boolean r2 = r5 instanceof kotlinx.serialization.internal.AbstractPolymorphicSerializer
            r3 = 1
            if (r2 == 0) goto L69
            kotlinx.serialization.json.Json r0 = r4.getJson()
            kotlinx.serialization.json.JsonConfiguration r0 = r0.getConfiguration()
            kotlinx.serialization.json.ClassDiscriminatorMode r1 = r0.getClassDiscriminatorMode()
            kotlinx.serialization.json.ClassDiscriminatorMode r0 = kotlinx.serialization.json.ClassDiscriminatorMode.NONE
            if (r1 != r0) goto L9d
            r3 = 0
        L37:
            if (r2 == 0) goto L58
            r2 = r5
            kotlinx.serialization.internal.AbstractPolymorphicSerializer r2 = (kotlinx.serialization.internal.AbstractPolymorphicSerializer) r2
            if (r6 == 0) goto Laa
            kotlinx.serialization.SerializationStrategy r1 = kotlinx.serialization.PolymorphicSerializerKt.findPolymorphicSerializer(r2, r4, r6)
            if (r3 == 0) goto L47
            validateIfSealed(r5, r1, r3)
        L47:
            kotlinx.serialization.descriptors.SerialDescriptor r0 = r1.getDescriptor()
            kotlinx.serialization.descriptors.SerialKind r0 = r0.getKind()
            checkKind(r0)
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.encodePolymorphically>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            r5 = r1
        L58:
            if (r3 == 0) goto L65
            kotlinx.serialization.descriptors.SerialDescriptor r0 = r5.getDescriptor()
            java.lang.String r0 = r0.getSerialName()
            r7.invoke(r3, r0)
        L65:
            r5.serialize(r4, r6)
            return
        L69:
            kotlinx.serialization.json.Json r0 = r4.getJson()
            kotlinx.serialization.json.JsonConfiguration r0 = r0.getConfiguration()
            kotlinx.serialization.json.ClassDiscriminatorMode r0 = r0.getClassDiscriminatorMode()
            int[] r1 = kotlinx.serialization.json.internal.PolymorphicKt.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r3) goto L65
            r0 = 2
            if (r1 == r0) goto L65
            r0 = 3
            if (r1 != r0) goto Lca
            kotlinx.serialization.descriptors.SerialDescriptor r0 = r5.getDescriptor()
            kotlinx.serialization.descriptors.SerialKind r1 = r0.getKind()
            kotlinx.serialization.descriptors.StructureKind$CLASS r0 = kotlinx.serialization.descriptors.StructureKind.CLASS.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L9d
            kotlinx.serialization.descriptors.StructureKind$OBJECT r0 = kotlinx.serialization.descriptors.StructureKind.OBJECT.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L65
        L9d:
            kotlinx.serialization.descriptors.SerialDescriptor r1 = r5.getDescriptor()
            kotlinx.serialization.json.Json r0 = r4.getJson()
            java.lang.String r3 = classDiscriminator(r1, r0)
            goto L37
        Laa:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "Value for serializer "
            r1.<init>(r0)
            kotlinx.serialization.descriptors.SerialDescriptor r0 = r2.getDescriptor()
            r1.append(r0)
            java.lang.String r0 = " should always be non-null. Please report issue to the kotlinx.serialization tracker."
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r1.toString()
            r0.<init>(r1)
            throw r0
        Lca:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.PolymorphicKt.encodePolymorphically(kotlinx.serialization.json.JsonEncoder, kotlinx.serialization.SerializationStrategy, java.lang.Object, kotlin.jvm.functions.Function2):void");
    }
}
