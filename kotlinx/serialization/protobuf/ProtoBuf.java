package kotlinx.serialization.protobuf;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.BinaryFormat;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;
import kotlinx.serialization.protobuf.internal.ByteArrayInput;
import kotlinx.serialization.protobuf.internal.ByteArrayOutput;
import kotlinx.serialization.protobuf.internal.ProtobufDecoder;
import kotlinx.serialization.protobuf.internal.ProtobufEncoder;
import kotlinx.serialization.protobuf.internal.ProtobufReader;
import kotlinx.serialization.protobuf.internal.ProtobufWriter;

/* loaded from: classes17.dex */
public abstract class ProtoBuf implements BinaryFormat {
    public static final Default Default = new Default(null);
    public final boolean encodeDefaults;
    public final SerializersModule serializersModule;

    public /* synthetic */ ProtoBuf(boolean z, SerializersModule serializersModule, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, serializersModule);
    }

    public final boolean getEncodeDefaults$kotlinx_serialization_protobuf() {
        return this.encodeDefaults;
    }

    @Override // kotlinx.serialization.SerialFormat
    public SerializersModule getSerializersModule() {
        return this.serializersModule;
    }

    public static final class Default extends ProtoBuf {
        public /* synthetic */ Default(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Default() {
            super(false, SerializersModuleBuildersKt.EmptySerializersModule(), null);
        }
    }

    public ProtoBuf(boolean z, SerializersModule serializersModule) {
        this.encodeDefaults = z;
        this.serializersModule = serializersModule;
    }

    @Override // kotlinx.serialization.BinaryFormat
    public <T> byte[] encodeToByteArray(SerializationStrategy<? super T> serializer, T t2) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        ByteArrayOutput byteArrayOutput = new ByteArrayOutput();
        new ProtobufEncoder(this, new ProtobufWriter(byteArrayOutput), serializer.getDescriptor()).encodeSerializableValue(serializer, t2);
        return byteArrayOutput.toByteArray();
    }

    @Override // kotlinx.serialization.BinaryFormat
    public <T> T decodeFromByteArray(DeserializationStrategy<? extends T> deserializer, byte[] bytes) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return (T) new ProtobufDecoder(this, new ProtobufReader(new ByteArrayInput(bytes, 0, 2, null)), deserializer.getDescriptor()).decodeSerializableValue(deserializer);
    }
}
