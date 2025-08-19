package kotlinx.serialization.json.internal;

import O.O;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt___StringsKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.PolymorphicSerializerKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import kotlinx.serialization.internal.NamedValueDecoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.modules.SerializersModule;

/* loaded from: classes17.dex */
public abstract class AbstractJsonTreeDecoder extends NamedValueDecoder implements JsonDecoder {
    public final JsonConfiguration configuration;
    public final Json json;
    public final String polymorphicDiscriminator;
    public final JsonElement value;

    public /* synthetic */ AbstractJsonTreeDecoder(Json json, JsonElement jsonElement, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(json, jsonElement, str);
    }

    @Override // kotlinx.serialization.internal.NamedValueDecoder
    public String composeName(String parentName, String childName) {
        Intrinsics.checkNotNullParameter(parentName, "parentName");
        Intrinsics.checkNotNullParameter(childName, "childName");
        return childName;
    }

    public abstract JsonElement currentElement(String str);

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public Void decodeTaggedNull(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return null;
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public void endStructure(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    public Json getJson() {
        return this.json;
    }

    public final String getPolymorphicDiscriminator() {
        return this.polymorphicDiscriminator;
    }

    public JsonElement getValue() {
        return this.value;
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    public JsonElement decodeJsonElement() {
        return currentObject();
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    public boolean decodeNotNullMark() {
        return !(currentObject() instanceof JsonNull);
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.CompositeDecoder
    public SerializersModule getSerializersModule() {
        return getJson().getSerializersModule();
    }

    public final JsonElement currentObject() {
        JsonElement jsonElementCurrentElement;
        String currentTagOrNull = getCurrentTagOrNull();
        if (currentTagOrNull == null || (jsonElementCurrentElement = currentElement(currentTagOrNull)) == null) {
            return getValue();
        }
        return jsonElementCurrentElement;
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public boolean decodeTaggedNotNullMark(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (currentElement(tag) != JsonNull.INSTANCE) {
            return true;
        }
        return false;
    }

    public final String renderTagStack(String currentTag) {
        Intrinsics.checkNotNullParameter(currentTag, "currentTag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(renderTagStack());
        sb.append('.');
        sb.append(currentTag);
        return StringBuilderCache.release(sb);
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    public Decoder decodeInline(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (getCurrentTagOrNull() != null) {
            return super.decodeInline(descriptor);
        }
        return new JsonPrimitiveDecoder(getJson(), getValue(), this.polymorphicDiscriminator).decodeInline(descriptor);
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public boolean decodeTaggedBoolean(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementCurrentElement = currentElement(tag);
        if (jsonElementCurrentElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementCurrentElement;
            try {
                Boolean booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive);
                if (booleanOrNull != null) {
                    return booleanOrNull.booleanValue();
                }
                unparsedPrimitive(jsonPrimitive, "boolean", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                unparsedPrimitive(jsonPrimitive, "boolean", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw JsonExceptionsKt.JsonDecodingException(-1, O.C("Expected ", Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName(), ", but had ", Reflection.getOrCreateKotlinClass(jsonElementCurrentElement.getClass()).getSimpleName(), " as the serialized body of boolean at element: ", renderTagStack(tag)), jsonElementCurrentElement.toString());
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public byte decodeTaggedByte(String tag) {
        Byte bValueOf;
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementCurrentElement = currentElement(tag);
        if (jsonElementCurrentElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementCurrentElement;
            try {
                int i = JsonElementKt.getInt(jsonPrimitive);
                if (-128 <= i && i <= 127 && (bValueOf = Byte.valueOf((byte) i)) != null) {
                    return bValueOf.byteValue();
                }
                unparsedPrimitive(jsonPrimitive, "byte", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                unparsedPrimitive(jsonPrimitive, "byte", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw JsonExceptionsKt.JsonDecodingException(-1, O.C("Expected ", Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName(), ", but had ", Reflection.getOrCreateKotlinClass(jsonElementCurrentElement.getClass()).getSimpleName(), " as the serialized body of byte at element: ", renderTagStack(tag)), jsonElementCurrentElement.toString());
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public char decodeTaggedChar(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementCurrentElement = currentElement(tag);
        if (jsonElementCurrentElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementCurrentElement;
            try {
                return StringsKt___StringsKt.single(jsonPrimitive.getContent());
            } catch (IllegalArgumentException unused) {
                unparsedPrimitive(jsonPrimitive, "char", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw JsonExceptionsKt.JsonDecodingException(-1, O.C("Expected ", Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName(), ", but had ", Reflection.getOrCreateKotlinClass(jsonElementCurrentElement.getClass()).getSimpleName(), " as the serialized body of char at element: ", renderTagStack(tag)), jsonElementCurrentElement.toString());
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public double decodeTaggedDouble(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementCurrentElement = currentElement(tag);
        if (jsonElementCurrentElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementCurrentElement;
            try {
                double d = JsonElementKt.getDouble(jsonPrimitive);
                if (getJson().getConfiguration().getAllowSpecialFloatingPointValues() || (!Double.isInfinite(d) && !Double.isNaN(d))) {
                    return d;
                }
                throw JsonExceptionsKt.InvalidFloatingPointDecoded(Double.valueOf(d), tag, currentObject().toString());
            } catch (IllegalArgumentException unused) {
                unparsedPrimitive(jsonPrimitive, "double", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw JsonExceptionsKt.JsonDecodingException(-1, O.C("Expected ", Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName(), ", but had ", Reflection.getOrCreateKotlinClass(jsonElementCurrentElement.getClass()).getSimpleName(), " as the serialized body of double at element: ", renderTagStack(tag)), jsonElementCurrentElement.toString());
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public float decodeTaggedFloat(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementCurrentElement = currentElement(tag);
        if (jsonElementCurrentElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementCurrentElement;
            try {
                float f = JsonElementKt.getFloat(jsonPrimitive);
                if (getJson().getConfiguration().getAllowSpecialFloatingPointValues() || (!Float.isInfinite(f) && !Float.isNaN(f))) {
                    return f;
                }
                throw JsonExceptionsKt.InvalidFloatingPointDecoded(Float.valueOf(f), tag, currentObject().toString());
            } catch (IllegalArgumentException unused) {
                unparsedPrimitive(jsonPrimitive, "float", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw JsonExceptionsKt.JsonDecodingException(-1, O.C("Expected ", Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName(), ", but had ", Reflection.getOrCreateKotlinClass(jsonElementCurrentElement.getClass()).getSimpleName(), " as the serialized body of float at element: ", renderTagStack(tag)), jsonElementCurrentElement.toString());
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public int decodeTaggedInt(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementCurrentElement = currentElement(tag);
        if (jsonElementCurrentElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementCurrentElement;
            try {
                return JsonElementKt.getInt(jsonPrimitive);
            } catch (IllegalArgumentException unused) {
                unparsedPrimitive(jsonPrimitive, "int", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw JsonExceptionsKt.JsonDecodingException(-1, O.C("Expected ", Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName(), ", but had ", Reflection.getOrCreateKotlinClass(jsonElementCurrentElement.getClass()).getSimpleName(), " as the serialized body of int at element: ", renderTagStack(tag)), jsonElementCurrentElement.toString());
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public long decodeTaggedLong(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementCurrentElement = currentElement(tag);
        if (jsonElementCurrentElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementCurrentElement;
            try {
                return JsonElementKt.getLong(jsonPrimitive);
            } catch (IllegalArgumentException unused) {
                unparsedPrimitive(jsonPrimitive, "long", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw JsonExceptionsKt.JsonDecodingException(-1, O.C("Expected ", Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName(), ", but had ", Reflection.getOrCreateKotlinClass(jsonElementCurrentElement.getClass()).getSimpleName(), " as the serialized body of long at element: ", renderTagStack(tag)), jsonElementCurrentElement.toString());
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public short decodeTaggedShort(String tag) {
        Short shValueOf;
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementCurrentElement = currentElement(tag);
        if (jsonElementCurrentElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementCurrentElement;
            try {
                int i = JsonElementKt.getInt(jsonPrimitive);
                if (-32768 <= i && i <= 32767 && (shValueOf = Short.valueOf((short) i)) != null) {
                    return shValueOf.shortValue();
                }
                unparsedPrimitive(jsonPrimitive, "short", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                unparsedPrimitive(jsonPrimitive, "short", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw JsonExceptionsKt.JsonDecodingException(-1, O.C("Expected ", Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName(), ", but had ", Reflection.getOrCreateKotlinClass(jsonElementCurrentElement.getClass()).getSimpleName(), " as the serialized body of short at element: ", renderTagStack(tag)), jsonElementCurrentElement.toString());
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    public <T> T decodeSerializableValue(DeserializationStrategy<? extends T> deserializer) {
        String contentOrNull;
        JsonPrimitive jsonPrimitive;
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        if ((deserializer instanceof AbstractPolymorphicSerializer) && !getJson().getConfiguration().getUseArrayPolymorphism()) {
            AbstractPolymorphicSerializer abstractPolymorphicSerializer = (AbstractPolymorphicSerializer) deserializer;
            String strClassDiscriminator = PolymorphicKt.classDiscriminator(abstractPolymorphicSerializer.getDescriptor(), getJson());
            JsonElement jsonElementDecodeJsonElement = decodeJsonElement();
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
                    DeserializationStrategy deserializationStrategyFindPolymorphicSerializer = PolymorphicSerializerKt.findPolymorphicSerializer((AbstractPolymorphicSerializer) deserializer, this, contentOrNull);
                    Intrinsics.checkNotNull(deserializationStrategyFindPolymorphicSerializer, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.decodeSerializableValuePolymorphic>");
                    return (T) TreeJsonDecoderKt.readPolymorphicJson(getJson(), strClassDiscriminator, jsonObject, deserializationStrategyFindPolymorphicSerializer);
                } catch (SerializationException e) {
                    String message = e.getMessage();
                    Intrinsics.checkNotNull(message);
                    throw JsonExceptionsKt.JsonDecodingException(-1, message, jsonObject.toString());
                }
            }
            throw JsonExceptionsKt.JsonDecodingException(-1, O.C("Expected ", Reflection.getOrCreateKotlinClass(JsonObject.class).getSimpleName(), ", but had ", Reflection.getOrCreateKotlinClass(jsonElementDecodeJsonElement.getClass()).getSimpleName(), " as the serialized body of ", serialName, " at element: ", renderTagStack()), jsonElementDecodeJsonElement.toString());
        }
        return deserializer.deserialize(this);
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public String decodeTaggedString(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementCurrentElement = currentElement(tag);
        if (jsonElementCurrentElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementCurrentElement;
            if (jsonPrimitive instanceof JsonLiteral) {
                if (!jsonPrimitive.isString() && !getJson().getConfiguration().isLenient()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("String literal for key '");
                    sb.append(tag);
                    sb.append("' should be quoted at element: ");
                    sb.append(renderTagStack(tag));
                    sb.append(".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.");
                    throw JsonExceptionsKt.JsonDecodingException(-1, StringBuilderCache.release(sb), currentObject().toString());
                }
                return jsonPrimitive.getContent();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Expected string value for a non-null key '");
            sb2.append(tag);
            sb2.append("', got null literal instead at element: ");
            sb2.append(renderTagStack(tag));
            throw JsonExceptionsKt.JsonDecodingException(-1, StringBuilderCache.release(sb2), currentObject().toString());
        }
        throw JsonExceptionsKt.JsonDecodingException(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementCurrentElement.getClass()).getSimpleName() + " as the serialized body of string at element: " + renderTagStack(tag), jsonElementCurrentElement.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    public CompositeDecoder beginStructure(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        JsonElement jsonElementCurrentObject = currentObject();
        SerialKind kind = descriptor.getKind();
        if (!Intrinsics.areEqual(kind, StructureKind.LIST.INSTANCE) && !(kind instanceof PolymorphicKind)) {
            if (Intrinsics.areEqual(kind, StructureKind.MAP.INSTANCE)) {
                Json json = getJson();
                SerialDescriptor serialDescriptorCarrierDescriptor = WriteModeKt.carrierDescriptor(descriptor.getElementDescriptor(0), json.getSerializersModule());
                SerialKind kind2 = serialDescriptorCarrierDescriptor.getKind();
                if (!(kind2 instanceof PrimitiveKind) && !Intrinsics.areEqual(kind2, SerialKind.ENUM.INSTANCE)) {
                    if (json.getConfiguration().getAllowStructuredMapKeys()) {
                        Json json2 = getJson();
                        String serialName = descriptor.getSerialName();
                        if (jsonElementCurrentObject instanceof JsonArray) {
                            return new JsonTreeListDecoder(json2, (JsonArray) jsonElementCurrentObject);
                        }
                        throw JsonExceptionsKt.JsonDecodingException(-1, O.C("Expected ", Reflection.getOrCreateKotlinClass(JsonArray.class).getSimpleName(), ", but had ", Reflection.getOrCreateKotlinClass(jsonElementCurrentObject.getClass()).getSimpleName(), " as the serialized body of ", serialName, " at element: ", renderTagStack()), jsonElementCurrentObject.toString());
                    }
                    throw JsonExceptionsKt.InvalidKeyKindException(serialDescriptorCarrierDescriptor);
                }
                Json json3 = getJson();
                String serialName2 = descriptor.getSerialName();
                if (jsonElementCurrentObject instanceof JsonObject) {
                    return new JsonTreeMapDecoder(json3, (JsonObject) jsonElementCurrentObject);
                }
                throw JsonExceptionsKt.JsonDecodingException(-1, O.C("Expected ", Reflection.getOrCreateKotlinClass(JsonObject.class).getSimpleName(), ", but had ", Reflection.getOrCreateKotlinClass(jsonElementCurrentObject.getClass()).getSimpleName(), " as the serialized body of ", serialName2, " at element: ", renderTagStack()), jsonElementCurrentObject.toString());
            }
            Json json4 = getJson();
            String serialName3 = descriptor.getSerialName();
            if (jsonElementCurrentObject instanceof JsonObject) {
                return new JsonTreeDecoder(json4, (JsonObject) jsonElementCurrentObject, this.polymorphicDiscriminator, null, 8, 0 == true ? 1 : 0);
            }
            throw JsonExceptionsKt.JsonDecodingException(-1, O.C("Expected ", Reflection.getOrCreateKotlinClass(JsonObject.class).getSimpleName(), ", but had ", Reflection.getOrCreateKotlinClass(jsonElementCurrentObject.getClass()).getSimpleName(), " as the serialized body of ", serialName3, " at element: ", renderTagStack()), jsonElementCurrentObject.toString());
        }
        Json json5 = getJson();
        String serialName4 = descriptor.getSerialName();
        if (jsonElementCurrentObject instanceof JsonArray) {
            return new JsonTreeListDecoder(json5, (JsonArray) jsonElementCurrentObject);
        }
        throw JsonExceptionsKt.JsonDecodingException(-1, O.C("Expected ", Reflection.getOrCreateKotlinClass(JsonArray.class).getSimpleName(), ", but had ", Reflection.getOrCreateKotlinClass(jsonElementCurrentObject.getClass()).getSimpleName(), " as the serialized body of ", serialName4, " at element: ", renderTagStack()), jsonElementCurrentObject.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ <T extends JsonElement> T cast(JsonElement value, SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        String serialName = descriptor.getSerialName();
        Intrinsics.reifiedOperationMarker(3, "T");
        if (value instanceof JsonElement) {
            return value;
        }
        Intrinsics.reifiedOperationMarker(4, "T");
        throw JsonExceptionsKt.JsonDecodingException(-1, O.C("Expected ", Reflection.getOrCreateKotlinClass(JsonElement.class).getSimpleName(), ", but had ", Reflection.getOrCreateKotlinClass(value.getClass()).getSimpleName(), " as the serialized body of ", serialName, " at element: ", renderTagStack()), value.toString());
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public int decodeTaggedEnum(String tag, SerialDescriptor enumDescriptor) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        Json json = getJson();
        JsonElement jsonElementCurrentElement = currentElement(tag);
        String serialName = enumDescriptor.getSerialName();
        if (jsonElementCurrentElement instanceof JsonPrimitive) {
            return JsonNamesMapKt.getJsonNameIndexOrThrow$default(enumDescriptor, json, ((JsonPrimitive) jsonElementCurrentElement).getContent(), null, 4, null);
        }
        throw JsonExceptionsKt.JsonDecodingException(-1, O.C("Expected ", Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName(), ", but had ", Reflection.getOrCreateKotlinClass(jsonElementCurrentElement.getClass()).getSimpleName(), " as the serialized body of ", serialName, " at element: ", renderTagStack(tag)), jsonElementCurrentElement.toString());
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public Decoder decodeTaggedInline(String tag, SerialDescriptor inlineDescriptor) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        if (StreamingJsonEncoderKt.isUnsignedNumber(inlineDescriptor)) {
            Json json = getJson();
            JsonElement jsonElementCurrentElement = currentElement(tag);
            String serialName = inlineDescriptor.getSerialName();
            if (jsonElementCurrentElement instanceof JsonPrimitive) {
                return new JsonDecoderForUnsignedTypes(StringJsonLexerKt.StringJsonLexer(json, ((JsonPrimitive) jsonElementCurrentElement).getContent()), getJson());
            }
            throw JsonExceptionsKt.JsonDecodingException(-1, O.C("Expected ", Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName(), ", but had ", Reflection.getOrCreateKotlinClass(jsonElementCurrentElement.getClass()).getSimpleName(), " as the serialized body of ", serialName, " at element: ", renderTagStack(tag)), jsonElementCurrentElement.toString());
        }
        super.decodeTaggedInline((AbstractJsonTreeDecoder) tag, inlineDescriptor);
        return this;
    }

    public final JsonPrimitive getPrimitiveValue(String tag, SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        JsonElement jsonElementCurrentElement = currentElement(tag);
        String serialName = descriptor.getSerialName();
        if (jsonElementCurrentElement instanceof JsonPrimitive) {
            return (JsonPrimitive) jsonElementCurrentElement;
        }
        throw JsonExceptionsKt.JsonDecodingException(-1, O.C("Expected ", Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName(), ", but had ", Reflection.getOrCreateKotlinClass(jsonElementCurrentElement.getClass()).getSimpleName(), " as the serialized body of ", serialName, " at element: ", renderTagStack(tag)), jsonElementCurrentElement.toString());
    }

    public AbstractJsonTreeDecoder(Json json, JsonElement jsonElement, String str) {
        this.json = json;
        this.value = jsonElement;
        this.polymorphicDiscriminator = str;
        this.configuration = getJson().getConfiguration();
    }

    private final Void unparsedPrimitive(JsonPrimitive jsonPrimitive, String str, String str2) {
        StringBuilder sb;
        String str3;
        if (StringsKt__StringsJVMKt.startsWith$default(str, "i", false, 2, null)) {
            sb = StringBuilderCache.get();
            str3 = "an ";
        } else {
            sb = StringBuilderCache.get();
            str3 = "a ";
        }
        sb.append(str3);
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Failed to parse literal '");
        sb2.append(jsonPrimitive);
        sb2.append("' as ");
        sb2.append(strRelease);
        sb2.append(" value at element: ");
        sb2.append(renderTagStack(str2));
        throw JsonExceptionsKt.JsonDecodingException(-1, StringBuilderCache.release(sb2), currentObject().toString());
    }

    private final <T> T getPrimitiveValue(String str, String str2, Function1<? super JsonPrimitive, ? extends T> function1) {
        JsonElement jsonElementCurrentElement = currentElement(str);
        if (jsonElementCurrentElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementCurrentElement;
            try {
                T tInvoke = function1.invoke(jsonPrimitive);
                if (tInvoke != null) {
                    return tInvoke;
                }
                unparsedPrimitive(jsonPrimitive, str2, str);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                unparsedPrimitive(jsonPrimitive, str2, str);
                throw new KotlinNothingValueException();
            }
        }
        throw JsonExceptionsKt.JsonDecodingException(-1, O.C("Expected ", Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName(), ", but had ", Reflection.getOrCreateKotlinClass(jsonElementCurrentElement.getClass()).getSimpleName(), " as the serialized body of ", str2, " at element: ", renderTagStack(str)), jsonElementCurrentElement.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ <T extends JsonElement> T cast(JsonElement value, String serialName, String tag) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.reifiedOperationMarker(3, "T");
        if (value instanceof JsonElement) {
            return value;
        }
        Intrinsics.reifiedOperationMarker(4, "T");
        throw JsonExceptionsKt.JsonDecodingException(-1, O.C("Expected ", Reflection.getOrCreateKotlinClass(JsonElement.class).getSimpleName(), ", but had ", Reflection.getOrCreateKotlinClass(value.getClass()).getSimpleName(), " as the serialized body of ", serialName, " at element: ", renderTagStack(tag)), value.toString());
    }

    public /* synthetic */ AbstractJsonTreeDecoder(Json json, JsonElement jsonElement, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(json, jsonElement, (i & 4) != 0 ? null : str, null);
    }
}
