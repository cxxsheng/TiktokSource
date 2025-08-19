package kotlinx.serialization.protobuf.internal;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.protobuf.ProtoBuf;
import kotlinx.serialization.protobuf.ProtoNumber;

/* loaded from: classes17.dex */
public final class OneOfElementReader extends ProtobufDecoder {
    public final int classId;
    public boolean contentDecoded;

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public int decodeElementIndex(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (this.contentDecoded) {
            return -1;
        }
        this.contentDecoded = true;
        return 0;
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder, kotlinx.serialization.encoding.Decoder
    public CompositeDecoder beginStructure(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        SerialKind kind = descriptor.getKind();
        if (!Intrinsics.areEqual(kind, StructureKind.CLASS.INSTANCE) && !Intrinsics.areEqual(kind, StructureKind.OBJECT.INSTANCE) && !(kind instanceof PolymorphicKind)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Type ");
            sb.append(descriptor.getKind());
            sb.append(" cannot be directly child of oneof element");
            throw new SerializationException(StringBuilderCache.release(sb));
        }
        long currentTagOrDefault = getCurrentTagOrDefault();
        if (currentTagOrDefault == 19500 && Intrinsics.areEqual(this.descriptor, descriptor)) {
            return this;
        }
        if (!HelpersKt.isOneOf(currentTagOrDefault)) {
            return new ProtobufDecoder(this.proto, ProtobufDecodingKt.makeDelimited(this.reader, currentTagOrDefault), descriptor);
        }
        throw new SerializationException("An oneof element cannot be directly child of another oneof element");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneOfElementReader(ProtoBuf proto, ProtobufReader decoder, SerialDescriptor descriptor) {
        boolean z;
        super(proto, decoder, descriptor);
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (descriptor.getElementsCount() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            List<Annotation> elementAnnotations = descriptor.getElementAnnotations(0);
            ArrayList arrayList = new ArrayList();
            for (Object obj : elementAnnotations) {
                if (obj instanceof ProtoNumber) {
                    arrayList.add(obj);
                }
            }
            ProtoNumber protoNumber = (ProtoNumber) CollectionsKt___CollectionsKt.singleOrNull((List) arrayList);
            if (protoNumber != null) {
                this.classId = protoNumber.number();
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Implementation of oneOf type ");
            sb.append(descriptor.getSerialName());
            sb.append(" should have @ProtoNumber annotation");
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Implementation of oneOf type ");
        sb2.append(descriptor.getSerialName());
        sb2.append(" should contain only 1 element, but get ");
        sb2.append(descriptor.getElementsCount());
        String strRelease2 = StringBuilderCache.release(sb2);
        strRelease2.toString();
        throw new IllegalArgumentException(strRelease2);
    }
}
