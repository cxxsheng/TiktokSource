package kotlinx.serialization.protobuf.internal;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.internal.AbstractCollectionSerializer;
import kotlinx.serialization.internal.ElementMarker;
import kotlinx.serialization.internal.MapLikeSerializer;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.protobuf.ProtoBuf;
import kotlinx.serialization.protobuf.ProtoIntegerType;

/* loaded from: classes17.dex */
public class ProtobufDecoder extends ProtobufTaggedDecoder {
    public final SerialDescriptor descriptor;
    public final ElementMarker elementMarker;
    public Map<Integer, Integer> index2IdMap;
    public int[] indexCache;
    public boolean nullValue;
    public final ProtoBuf proto;
    public final ProtobufReader reader;
    public Map<Integer, Integer> sparseIndexCache;

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public void endStructure(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder, kotlinx.serialization.encoding.Decoder
    public boolean decodeNotNullMark() {
        return !this.nullValue;
    }

    @Override // kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.CompositeDecoder
    public SerializersModule getSerializersModule() {
        return this.proto.getSerializersModule();
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    public byte decodeTaggedByte(long j) {
        return (byte) decodeTaggedInt(j);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    public char decodeTaggedChar(long j) {
        return (char) decodeTaggedInt(j);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    public short decodeTaggedShort(long j) {
        return (short) decodeTaggedInt(j);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder, kotlinx.serialization.encoding.Decoder
    public <T> T decodeSerializableValue(DeserializationStrategy<? extends T> deserializer) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (T) decodeSerializableValue(deserializer, null);
    }

    private final byte[] deserializeByteArray(byte[] bArr) {
        byte[] byteArray;
        if (getCurrentTagOrDefault() == 19500) {
            byteArray = this.reader.readByteArrayNoTag();
        } else {
            byteArray = this.reader.readByteArray();
        }
        if (bArr != null) {
            return ArraysKt___ArraysJvmKt.plus(bArr, byteArray);
        }
        return byteArray;
    }

    private final int getIndexByNum(int i) {
        int[] iArr = this.indexCache;
        if (iArr != null) {
            if (i >= 0 && i < iArr.length) {
                return iArr[i];
            }
            return -1;
        }
        return getIndexByNumSlowPath(i);
    }

    private final int getIndexByNumSlowPath(int i) {
        Map<Integer, Integer> map = this.sparseIndexCache;
        Intrinsics.checkNotNull(map);
        Integer num = map.get(Integer.valueOf(i));
        if (num == null) {
            num = -1;
        }
        return num.intValue();
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    public double decodeTaggedDouble(long j) {
        if (j == 19500) {
            return this.reader.readDoubleNoTag();
        }
        return this.reader.readDouble();
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    public float decodeTaggedFloat(long j) {
        if (j == 19500) {
            return this.reader.readFloatNoTag();
        }
        return this.reader.readFloat();
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    public int decodeTaggedInt(long j) {
        if (j == 19500) {
            return this.reader.readInt32NoTag();
        }
        return this.reader.readInt(HelpersKt.getIntegerType(j));
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    public long decodeTaggedLong(long j) {
        if (j == 19500) {
            return this.reader.readLongNoTag();
        }
        return this.reader.readLong(HelpersKt.getIntegerType(j));
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    public String decodeTaggedString(long j) {
        if (j == 19500) {
            return this.reader.readStringNoTag();
        }
        return this.reader.readString();
    }

    public int decodeElementIndex(SerialDescriptor descriptor) {
        Map<Integer, Integer> map;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        while (true) {
            int tag = this.reader.readTag();
            if (tag == -1) {
                return this.elementMarker.nextUnmarkedIndex();
            }
            int indexByNum = getIndexByNum(tag);
            if (indexByNum == -1) {
                this.reader.skipElement();
            } else {
                if (HelpersKt.isOneOf(HelpersKt.extractParameters(descriptor, indexByNum)) && (map = this.index2IdMap) != null) {
                    map.put(Integer.valueOf(indexByNum), Integer.valueOf(tag));
                }
                this.elementMarker.mark(indexByNum);
                return indexByNum;
            }
        }
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    public boolean decodeTaggedBoolean(long j) {
        int iDecodeTaggedInt = decodeTaggedInt(j);
        if (iDecodeTaggedInt != 0) {
            if (iDecodeTaggedInt == 1) {
                return true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unexpected boolean value: ");
            sb.append(iDecodeTaggedInt);
            throw new SerializationException(StringBuilderCache.release(sb));
        }
        return false;
    }

    public final void populateCache(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int elementsCount = descriptor.getElementsCount();
        if (elementsCount < 32) {
            int[] iArr = new int[elementsCount + 1];
            for (int i = 0; i < elementsCount; i++) {
                int iExtractProtoId = HelpersKt.extractProtoId(descriptor, i, false);
                if (iExtractProtoId <= elementsCount && iExtractProtoId != -2) {
                    iArr[iExtractProtoId] = i;
                } else {
                    populateCacheMap(descriptor, elementsCount);
                    return;
                }
            }
            this.indexCache = iArr;
            return;
        }
        populateCacheMap(descriptor, elementsCount);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder, kotlinx.serialization.encoding.Decoder
    public CompositeDecoder beginStructure(SerialDescriptor descriptor) {
        Integer num;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        SerialKind kind = descriptor.getKind();
        StructureKind.LIST list = StructureKind.LIST.INSTANCE;
        if (Intrinsics.areEqual(kind, list)) {
            long currentTagOrDefault = getCurrentTagOrDefault();
            if (Intrinsics.areEqual(this.descriptor.getKind(), list) && currentTagOrDefault != 19500 && !Intrinsics.areEqual(this.descriptor, descriptor)) {
                ProtobufReader protobufReaderMakeDelimited = ProtobufDecodingKt.makeDelimited(this.reader, currentTagOrDefault);
                protobufReaderMakeDelimited.readTag();
                return new RepeatedDecoder(this.proto, protobufReaderMakeDelimited, 1 | 0 | ProtoIntegerType.DEFAULT.getSignature$kotlinx_serialization_protobuf(), descriptor);
            }
            if (this.reader.currentType == 2 && HelpersKt.isPackable(descriptor.getElementDescriptor(0))) {
                return new PackedArrayDecoder(this.proto, new ProtobufReader(this.reader.objectInput()), descriptor);
            }
            return new RepeatedDecoder(this.proto, this.reader, currentTagOrDefault, descriptor);
        }
        if (!Intrinsics.areEqual(kind, StructureKind.CLASS.INSTANCE) && !Intrinsics.areEqual(kind, StructureKind.OBJECT.INSTANCE) && !(kind instanceof PolymorphicKind)) {
            if (Intrinsics.areEqual(kind, StructureKind.MAP.INSTANCE)) {
                return new MapEntryReader(this.proto, ProtobufDecodingKt.makeDelimitedForced(this.reader, getCurrentTagOrDefault()), getCurrentTagOrDefault(), descriptor);
            }
            throw new SerializationException("Primitives are not supported at top-level");
        }
        long currentTagOrDefault2 = getCurrentTagOrDefault();
        if (currentTagOrDefault2 == 19500 && Intrinsics.areEqual(this.descriptor, descriptor)) {
            return this;
        }
        if (HelpersKt.isOneOf(currentTagOrDefault2)) {
            int i = ((int) (2147483647L & currentTagOrDefault2)) - 1;
            Map<Integer, Integer> map = this.index2IdMap;
            if (map != null && (num = map.get(Integer.valueOf(i))) != null) {
                currentTagOrDefault2 = HelpersKt.overrideId(currentTagOrDefault2, num.intValue());
            }
            return new OneOfPolymorphicReader(this.proto, this.reader, currentTagOrDefault2, descriptor);
        }
        return new ProtobufDecoder(this.proto, ProtobufDecodingKt.makeDelimited(this.reader, currentTagOrDefault2), descriptor);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    public int decodeTaggedEnum(long j, SerialDescriptor enumDescription) {
        Intrinsics.checkNotNullParameter(enumDescription, "enumDescription");
        return findIndexByTag(enumDescription, decodeTaggedInt(j));
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    public long getTag(SerialDescriptor serialDescriptor, int i) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        return HelpersKt.extractParameters(serialDescriptor, i);
    }

    private final int findIndexByTag(SerialDescriptor serialDescriptor, int i) {
        if (i < serialDescriptor.getElementsCount() && i >= 0 && HelpersKt.extractProtoId(serialDescriptor, i, true) == i) {
            return i;
        }
        return findIndexByTagSlowPath(serialDescriptor, i);
    }

    private final int findIndexByTagSlowPath(SerialDescriptor serialDescriptor, int i) {
        int elementsCount = serialDescriptor.getElementsCount();
        for (int i2 = 0; i2 < elementsCount; i2++) {
            if (HelpersKt.extractProtoId(serialDescriptor, i2, true) == i) {
                return i2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(" is not among valid ");
        sb.append(this.descriptor.getSerialName());
        sb.append(" enum proto numbers");
        throw new ProtobufDecodingException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    public <T> T decodeSerializableValue(DeserializationStrategy<? extends T> deserializer, T t2) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        if (deserializer instanceof MapLikeSerializer) {
            return (T) deserializeMap(deserializer, t2);
        }
        if (Intrinsics.areEqual(deserializer.getDescriptor(), BuiltinSerializersKt.ByteArraySerializer().getDescriptor())) {
            return (T) deserializeByteArray((byte[]) t2);
        }
        if (deserializer instanceof AbstractCollectionSerializer) {
            return (T) ((AbstractCollectionSerializer) deserializer).merge(this, t2);
        }
        return deserializer.deserialize(this);
    }

    public final boolean readIfAbsent(SerialDescriptor serialDescriptor, int i) {
        if (!serialDescriptor.isElementOptional(i)) {
            SerialDescriptor elementDescriptor = serialDescriptor.getElementDescriptor(i);
            SerialKind kind = elementDescriptor.getKind();
            if (!Intrinsics.areEqual(kind, StructureKind.MAP.INSTANCE) && !Intrinsics.areEqual(kind, StructureKind.LIST.INSTANCE)) {
                if (elementDescriptor.isNullable()) {
                    this.nullValue = true;
                    return true;
                }
            } else {
                this.nullValue = false;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.util.HashMap, java.util.LinkedHashMap] */
    private final <T> T deserializeMap(DeserializationStrategy<? extends T> deserializationStrategy, T t2) {
        Map map;
        Intrinsics.checkNotNull(deserializationStrategy, "null cannot be cast to non-null type kotlinx.serialization.internal.MapLikeSerializer<kotlin.Any?, kotlin.Any?, T of kotlinx.serialization.protobuf.internal.ProtobufDecoder.deserializeMap, *>");
        MapLikeSerializer mapLikeSerializer = (MapLikeSerializer) deserializationStrategy;
        KSerializer kSerializerMapEntrySerializer = BuiltinSerializersKt.MapEntrySerializer(mapLikeSerializer.getKeySerializer(), mapLikeSerializer.getValueSerializer());
        Set setEntrySet = null;
        if ((t2 instanceof Map) && (map = (Map) t2) != null) {
            setEntrySet = map.entrySet();
        }
        KSerializer kSerializerSetSerializer = BuiltinSerializersKt.SetSerializer(kSerializerMapEntrySerializer);
        Intrinsics.checkNotNull(kSerializerSetSerializer, "null cannot be cast to non-null type kotlinx.serialization.internal.AbstractCollectionSerializer<kotlin.collections.Map.Entry<kotlin.Any?, kotlin.Any?>, kotlin.collections.Set<kotlin.collections.Map.Entry<kotlin.Any?, kotlin.Any?>>, *>");
        Set<Map.Entry> set = (Set) ((AbstractCollectionSerializer) kSerializerSetSerializer).merge(this, setEntrySet);
        ?? r3 = (T) new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10)), 16));
        for (Map.Entry entry : set) {
            r3.put(entry.getKey(), entry.getValue());
        }
        return r3;
    }

    private final void populateCacheMap(SerialDescriptor serialDescriptor, int i) {
        HashMap map = new HashMap(i, 1.0f);
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (HelpersKt.extractProtoId(serialDescriptor, i3, false) == -2) {
                List<SerialDescriptor> allOneOfSerializerOfField = HelpersKt.getAllOneOfSerializerOfField(serialDescriptor.getElementDescriptor(i3), getSerializersModule());
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(allOneOfSerializerOfField, 10));
                Iterator<T> it = allOneOfSerializerOfField.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf((int) (HelpersKt.extractParameters((SerialDescriptor) it.next(), 0) & 2147483647L)));
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    putProtoId(map, ((Number) it2.next()).intValue(), i3);
                }
                i2++;
            } else {
                putProtoId(map, HelpersKt.extractProtoId(serialDescriptor, i3, false), i3);
            }
        }
        if (i2 > 0) {
            this.index2IdMap = new HashMap(i2, 1.0f);
        }
        this.sparseIndexCache = map;
    }

    private final void putProtoId(Map<Integer, Integer> map, int i, int i2) {
        map.put(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public ProtobufDecoder(ProtoBuf proto, ProtobufReader reader, SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.proto = proto;
        this.reader = reader;
        this.descriptor = descriptor;
        this.elementMarker = new ElementMarker(descriptor, new ProtobufDecoder$elementMarker$1(this));
        populateCache(descriptor);
    }
}
