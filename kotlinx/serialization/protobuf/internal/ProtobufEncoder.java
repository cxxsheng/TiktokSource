package kotlinx.serialization.protobuf.internal;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.MapLikeSerializer;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.protobuf.ProtoBuf;
import kotlinx.serialization.protobuf.ProtoIntegerType;

/* loaded from: classes17.dex */
public class ProtobufEncoder extends ProtobufTaggedEncoder {
    public final SerialDescriptor descriptor;
    public final ProtoBuf proto;
    public final ProtobufWriter writer;

    public static /* synthetic */ void getSerializersModule$annotations() {
    }

    @Override // kotlinx.serialization.encoding.Encoder, kotlinx.serialization.encoding.CompositeEncoder
    public SerializersModule getSerializersModule() {
        return this.proto.getSerializersModule();
    }

    private final void serializeByteArray(byte[] bArr) {
        long jPopTagOrDefault = popTagOrDefault();
        if (jPopTagOrDefault == 19500) {
            this.writer.writeBytes(bArr);
        } else {
            this.writer.writeBytes(bArr, (int) (jPopTagOrDefault & 2147483647L));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CompositeEncoder beginStructure(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        SerialKind kind = descriptor.getKind();
        if (Intrinsics.areEqual(kind, StructureKind.LIST.INSTANCE)) {
            if (HelpersKt.isPackable(descriptor.getElementDescriptor(0)) && HelpersKt.isPacked(getCurrentTagOrDefault())) {
                return new PackedArrayEncoder(this.proto, this.writer, getCurrentTagOrDefault(), descriptor, null, 16, 0 == true ? 1 : 0);
            }
            return new RepeatedEncoder(this.proto, this.writer, getCurrentTagOrDefault(), descriptor);
        }
        if (!Intrinsics.areEqual(kind, StructureKind.CLASS.INSTANCE) && !Intrinsics.areEqual(kind, StructureKind.OBJECT.INSTANCE) && !(kind instanceof PolymorphicKind)) {
            if (Intrinsics.areEqual(kind, StructureKind.MAP.INSTANCE)) {
                return new MapRepeatedEncoder(this.proto, getCurrentTagOrDefault(), this.writer, descriptor);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("This serial kind is not supported as structure: ");
            sb.append(descriptor);
            throw new SerializationException(StringBuilderCache.release(sb));
        }
        long currentTagOrDefault = getCurrentTagOrDefault();
        if (currentTagOrDefault == 19500 && Intrinsics.areEqual(descriptor, this.descriptor)) {
            return this;
        }
        if (HelpersKt.isOneOf(currentTagOrDefault)) {
            return new OneOfPolymorphicEncoder(this.proto, this.writer, descriptor);
        }
        return new ObjectEncoder(this.proto, getCurrentTagOrDefault(), this.writer, null, descriptor, 8, 0 == true ? 1 : 0);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public void encodeTaggedBoolean(long j, boolean z) {
        encodeTaggedInt(j, z ? 1 : 0);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public void encodeTaggedByte(long j, byte b) {
        encodeTaggedInt(j, b);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public void encodeTaggedChar(long j, char c) {
        encodeTaggedInt(j, c);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public void encodeTaggedShort(long j, short s) {
        encodeTaggedInt(j, s);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public long getTag(SerialDescriptor serialDescriptor, int i) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        return HelpersKt.extractParameters(serialDescriptor, i);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder, kotlinx.serialization.encoding.CompositeEncoder
    public boolean shouldEncodeElementDefault(SerialDescriptor descriptor, int i) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.proto.getEncodeDefaults$kotlinx_serialization_protobuf();
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public void encodeTaggedDouble(long j, double d) {
        if (j == 19500) {
            this.writer.writeDouble(d);
        } else {
            this.writer.writeDouble(d, (int) (j & 2147483647L));
        }
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public void encodeTaggedFloat(long j, float f) {
        if (j == 19500) {
            this.writer.writeFloat(f);
        } else {
            this.writer.writeFloat(f, (int) (j & 2147483647L));
        }
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public void encodeTaggedInt(long j, int i) {
        if (j == 19500) {
            this.writer.writeInt(i);
        } else {
            this.writer.writeInt(i, (int) (2147483647L & j), HelpersKt.getIntegerType(j));
        }
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public void encodeTaggedLong(long j, long j2) {
        if (j == 19500) {
            this.writer.writeLong(j2);
        } else {
            this.writer.writeLong(j2, (int) (2147483647L & j), HelpersKt.getIntegerType(j));
        }
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public void encodeTaggedString(long j, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (j == 19500) {
            this.writer.writeString(value);
        } else {
            this.writer.writeString(value, (int) (j & 2147483647L));
        }
    }

    private final <T> void serializeMap(SerializationStrategy<? super T> serializationStrategy, T t2) {
        Intrinsics.checkNotNull(serializationStrategy, "null cannot be cast to non-null type kotlinx.serialization.internal.MapLikeSerializer<kotlin.Any?, kotlin.Any?, T of kotlinx.serialization.protobuf.internal.ProtobufEncoder.serializeMap, *>");
        MapLikeSerializer mapLikeSerializer = (MapLikeSerializer) serializationStrategy;
        KSerializer kSerializerSetSerializer = BuiltinSerializersKt.SetSerializer(BuiltinSerializersKt.MapEntrySerializer(mapLikeSerializer.getKeySerializer(), mapLikeSerializer.getValueSerializer()));
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        kSerializerSetSerializer.serialize(this, ((Map) t2).entrySet());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder, kotlinx.serialization.encoding.Encoder
    public <T> void encodeSerializableValue(SerializationStrategy<? super T> serializer, T t2) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (serializer instanceof MapLikeSerializer) {
            serializeMap(serializer, t2);
        } else if (Intrinsics.areEqual(serializer.getDescriptor(), BuiltinSerializersKt.ByteArraySerializer().getDescriptor())) {
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type kotlin.ByteArray");
            serializeByteArray((byte[]) t2);
        } else {
            serializer.serialize(this, t2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder, kotlinx.serialization.encoding.Encoder
    public CompositeEncoder beginCollection(SerialDescriptor descriptor, int i) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        SerialKind kind = descriptor.getKind();
        StructureKind.LIST list = StructureKind.LIST.INSTANCE;
        if (Intrinsics.areEqual(kind, list)) {
            long currentTagOrDefault = getCurrentTagOrDefault();
            if (HelpersKt.isPacked(currentTagOrDefault) && HelpersKt.isPackable(descriptor.getElementDescriptor(0))) {
                return new PackedArrayEncoder(this.proto, this.writer, getCurrentTagOrDefault(), descriptor, null, 16, 0 == true ? 1 : 0);
            }
            if (currentTagOrDefault == 19500) {
                this.writer.writeInt(i);
            }
            if (Intrinsics.areEqual(this.descriptor.getKind(), list) && currentTagOrDefault != 19500 && !Intrinsics.areEqual(this.descriptor, descriptor)) {
                return new NestedRepeatedEncoder(this.proto, this.writer, currentTagOrDefault, descriptor, null, 16, 0 == true ? 1 : 0);
            }
            return new RepeatedEncoder(this.proto, this.writer, currentTagOrDefault, descriptor);
        }
        if (Intrinsics.areEqual(kind, StructureKind.MAP.INSTANCE)) {
            return new MapRepeatedEncoder(this.proto, getCurrentTag(), this.writer, descriptor);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("This serial kind is not supported as collection: ");
        sb.append(descriptor);
        throw new SerializationException(StringBuilderCache.release(sb));
    }

    public ProtobufEncoder(ProtoBuf proto, ProtobufWriter writer, SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.proto = proto;
        this.writer = writer;
        this.descriptor = descriptor;
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public void encodeTaggedEnum(long j, SerialDescriptor enumDescriptor, int i) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        int iExtractProtoId = HelpersKt.extractProtoId(enumDescriptor, i, true);
        if (j == 19500) {
            this.writer.writeInt(iExtractProtoId);
        } else {
            this.writer.writeInt(iExtractProtoId, (int) (j & 2147483647L), ProtoIntegerType.DEFAULT);
        }
    }
}
