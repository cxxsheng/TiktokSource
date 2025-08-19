package kotlinx.serialization.json.internal;

import O.O;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.internal.JsonInternalDependenciesKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNamingStrategy;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.JsonSchemaCacheKt;

/* loaded from: classes17.dex */
public class JsonTreeDecoder extends AbstractJsonTreeDecoder {
    public boolean forceNull;
    public final SerialDescriptor polyDescriptor;
    public int position;
    public final JsonObject value;

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    public JsonObject getValue() {
        return this.value;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    public boolean decodeNotNullMark() {
        if (!this.forceNull && super.decodeNotNullMark()) {
            return true;
        }
        return false;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    public JsonElement currentElement(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return (JsonElement) MapsKt__MapsKt.getValue(getValue(), tag);
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public int decodeElementIndex(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        while (this.position < descriptor.getElementsCount()) {
            int i = this.position;
            this.position = i + 1;
            String tag = getTag(descriptor, i);
            int i2 = this.position - 1;
            this.forceNull = false;
            if (getValue().containsKey((Object) tag) || absenceIsNull(descriptor, i2)) {
                if (!this.configuration.getCoerceInputValues() || !coerceInputValue(descriptor, i2, tag)) {
                    return i2;
                }
            }
        }
        return -1;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    public CompositeDecoder beginStructure(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (descriptor == this.polyDescriptor) {
            Json json = getJson();
            JsonElement jsonElementCurrentObject = currentObject();
            String serialName = this.polyDescriptor.getSerialName();
            if (jsonElementCurrentObject instanceof JsonObject) {
                return new JsonTreeDecoder(json, (JsonObject) jsonElementCurrentObject, getPolymorphicDiscriminator(), this.polyDescriptor);
            }
            throw JsonExceptionsKt.JsonDecodingException(-1, O.C("Expected ", Reflection.getOrCreateKotlinClass(JsonObject.class).getSimpleName(), ", but had ", Reflection.getOrCreateKotlinClass(jsonElementCurrentObject.getClass()).getSimpleName(), " as the serialized body of ", serialName, " at element: ", renderTagStack()), jsonElementCurrentObject.toString());
        }
        return super.beginStructure(descriptor);
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public void endStructure(SerialDescriptor descriptor) {
        Set<String> setKeySet;
        Set setEmptySet;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (!this.configuration.getIgnoreUnknownKeys() && !(descriptor.getKind() instanceof PolymorphicKind)) {
            if (JsonNamesMapKt.namingStrategy(descriptor, getJson()) == null) {
                if (!this.configuration.getUseAlternativeNames()) {
                    setKeySet = JsonInternalDependenciesKt.jsonCachedSerialNames(descriptor);
                } else {
                    Set<String> setJsonCachedSerialNames = JsonInternalDependenciesKt.jsonCachedSerialNames(descriptor);
                    Map map = (Map) JsonSchemaCacheKt.getSchemaCache(getJson()).get(descriptor, JsonNamesMapKt.getJsonDeserializationNamesKey());
                    if (map == null || (setEmptySet = map.keySet()) == null) {
                        setEmptySet = SetsKt__SetsKt.emptySet();
                    }
                    setKeySet = SetsKt___SetsKt.plus((Set) setJsonCachedSerialNames, (Iterable) setEmptySet);
                }
            } else {
                setKeySet = JsonNamesMapKt.deserializationNamesMap(getJson(), descriptor).keySet();
            }
            for (String str : getValue().keySet()) {
                if (!setKeySet.contains(str) && !Intrinsics.areEqual(str, getPolymorphicDiscriminator())) {
                    throw JsonExceptionsKt.UnknownKeyException(str, getValue().toString());
                }
            }
        }
    }

    private final boolean absenceIsNull(SerialDescriptor serialDescriptor, int i) {
        boolean z;
        if (!getJson().getConfiguration().getExplicitNulls() && !serialDescriptor.isElementOptional(i) && serialDescriptor.getElementDescriptor(i).isNullable()) {
            z = true;
        } else {
            z = false;
        }
        this.forceNull = z;
        return z;
    }

    @Override // kotlinx.serialization.internal.NamedValueDecoder
    public String elementName(SerialDescriptor descriptor, int i) {
        Object next;
        String strSerialNameForJson;
        Integer num;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        JsonNamingStrategy jsonNamingStrategyNamingStrategy = JsonNamesMapKt.namingStrategy(descriptor, getJson());
        String elementName = descriptor.getElementName(i);
        if (jsonNamingStrategyNamingStrategy == null && (!this.configuration.getUseAlternativeNames() || getValue().keySet().contains(elementName))) {
            return elementName;
        }
        Map<String, Integer> mapDeserializationNamesMap = JsonNamesMapKt.deserializationNamesMap(getJson(), descriptor);
        Iterator<T> it = getValue().keySet().iterator();
        while (true) {
            next = null;
            if (!it.hasNext() || ((num = mapDeserializationNamesMap.get((next = it.next()))) != null && num.intValue() == i)) {
                break;
            }
        }
        String str = (String) next;
        if (str != null) {
            return str;
        }
        if (jsonNamingStrategyNamingStrategy != null && (strSerialNameForJson = jsonNamingStrategyNamingStrategy.serialNameForJson(descriptor, i, elementName)) != null) {
            return strSerialNameForJson;
        }
        return elementName;
    }

    private final boolean coerceInputValue(SerialDescriptor serialDescriptor, int i, String str) {
        JsonPrimitive jsonPrimitive;
        String contentOrNull;
        boolean z;
        Json json = getJson();
        boolean zIsElementOptional = serialDescriptor.isElementOptional(i);
        SerialDescriptor elementDescriptor = serialDescriptor.getElementDescriptor(i);
        if (!zIsElementOptional || elementDescriptor.isNullable() || !(currentElement(str) instanceof JsonNull)) {
            if (Intrinsics.areEqual(elementDescriptor.getKind(), SerialKind.ENUM.INSTANCE)) {
                if (elementDescriptor.isNullable() && (currentElement(str) instanceof JsonNull)) {
                    return false;
                }
                JsonElement jsonElementCurrentElement = currentElement(str);
                if (!(jsonElementCurrentElement instanceof JsonPrimitive) || (jsonPrimitive = (JsonPrimitive) jsonElementCurrentElement) == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                    return false;
                }
                int jsonNameIndex = JsonNamesMapKt.getJsonNameIndex(elementDescriptor, json, contentOrNull);
                if (!json.getConfiguration().getExplicitNulls() && elementDescriptor.isNullable()) {
                    z = true;
                } else {
                    z = false;
                }
                if (jsonNameIndex != -3) {
                    return false;
                }
                if (zIsElementOptional || z) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonTreeDecoder(Json json, JsonObject value, String str, SerialDescriptor serialDescriptor) {
        super(json, value, str, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
        this.polyDescriptor = serialDescriptor;
    }

    public /* synthetic */ JsonTreeDecoder(Json json, JsonObject jsonObject, String str, SerialDescriptor serialDescriptor, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(json, jsonObject, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : serialDescriptor);
    }
}
