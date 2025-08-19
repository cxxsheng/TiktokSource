package kotlinx.serialization.protobuf.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.protobuf.ProtoBuf;

/* loaded from: classes17.dex */
public final class OneOfPolymorphicEncoder extends ProtobufEncoder {
    public final ProtobufWriter parentWriter;

    @Override // kotlinx.serialization.protobuf.internal.ProtobufEncoder, kotlinx.serialization.encoding.Encoder
    public CompositeEncoder beginStructure(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (Intrinsics.areEqual(descriptor, this.descriptor)) {
            return this;
        }
        return new OneOfElementEncoder(this.proto, this.parentWriter, descriptor);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder, kotlinx.serialization.encoding.Encoder
    public Encoder encodeInline(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        encodeTaggedInline(HelpersKt.overrideId(popTag(), (int) (HelpersKt.extractParameters(descriptor, 0) & 2147483647L)), descriptor);
        return this;
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufEncoder, kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public void encodeTaggedString(long j, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (j != 19501) {
            super.encodeTaggedString(j, value);
        }
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufEncoder, kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public long getTag(SerialDescriptor serialDescriptor, int i) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        if (i != 0) {
            if (i == 1) {
                return HelpersKt.extractParameters(serialDescriptor, i);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unsupported index: ");
            sb.append(i);
            sb.append(" in a oneOf type ");
            sb.append(serialDescriptor.getSerialName());
            sb.append(", which should be using generic polymorphic serializer");
            throw new SerializationException(StringBuilderCache.release(sb));
        }
        return 19501L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneOfPolymorphicEncoder(ProtoBuf proto, ProtobufWriter parentWriter, SerialDescriptor descriptor) {
        super(proto, parentWriter, descriptor);
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(parentWriter, "parentWriter");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.parentWriter = parentWriter;
        if (descriptor.getKind() instanceof PolymorphicKind) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The serializer of one of type ");
        sb.append(descriptor.getSerialName());
        sb.append(" should be using generic polymorphic serializer, but got ");
        sb.append(descriptor.getKind());
        sb.append('.');
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }
}
