package kotlinx.serialization.protobuf.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.protobuf.ProtoBuf;

/* loaded from: classes17.dex */
public final class OneOfPolymorphicReader extends ProtobufDecoder {
    public boolean contentDecoded;
    public final long parentTag;
    public boolean serialNameDecoded;

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder, kotlinx.serialization.encoding.Decoder
    public CompositeDecoder beginStructure(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (Intrinsics.areEqual(descriptor, this.descriptor)) {
            return this;
        }
        return new OneOfElementReader(this.proto, this.reader, descriptor);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public int decodeElementIndex(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (!this.serialNameDecoded) {
            this.serialNameDecoded = true;
            return 0;
        }
        if (!this.contentDecoded) {
            this.contentDecoded = true;
            return 1;
        }
        return -1;
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    public String decodeTaggedString(long j) {
        String serialName;
        if (j == 19501) {
            SerialDescriptor actualOneOfSerializer = HelpersKt.getActualOneOfSerializer(this.descriptor, getSerializersModule(), (int) (this.parentTag & 2147483647L));
            if (actualOneOfSerializer != null && (serialName = actualOneOfSerializer.getSerialName()) != null) {
                return serialName;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cannot find a subclass of ");
            sb.append(this.descriptor.getSerialName());
            sb.append(" annotated with @ProtoNumber(");
            sb.append((int) (this.parentTag & 2147483647L));
            sb.append(").");
            throw new SerializationException(StringBuilderCache.release(sb));
        }
        return super.decodeTaggedString(j);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    public long getTag(SerialDescriptor serialDescriptor, int i) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        if (i == 0) {
            return 19501L;
        }
        return HelpersKt.extractParameters(serialDescriptor, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneOfPolymorphicReader(ProtoBuf proto, ProtobufReader decoder, long j, SerialDescriptor descriptor) {
        super(proto, decoder, descriptor);
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.parentTag = j;
    }
}
