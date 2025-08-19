package kotlinx.serialization.protobuf.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.protobuf.ProtoBuf;

/* loaded from: classes17.dex */
public final class RepeatedDecoder extends ProtobufDecoder {
    public int index;
    public final long tagOrSize;

    private final int decodeListIndexNoTag() {
        long j = -this.tagOrSize;
        int i = this.index + 1;
        this.index = i;
        if (i != j && !this.reader.getEof()) {
            return i;
        }
        return -1;
    }

    private final int decodeTaggedListIndex() {
        int tag;
        if (this.index == -1) {
            tag = this.reader.currentId;
        } else {
            tag = this.reader.readTag();
        }
        if (tag == ((int) (this.tagOrSize & 2147483647L))) {
            int i = this.index + 1;
            this.index = i;
            return i;
        }
        this.reader.pushBackTag();
        return -1;
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public int decodeElementIndex(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (this.tagOrSize > 0) {
            return decodeTaggedListIndex();
        }
        return decodeListIndexNoTag();
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    public long getTag(SerialDescriptor serialDescriptor, int i) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        long j = this.tagOrSize;
        if (j > 0) {
            return j;
        }
        return 19500L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RepeatedDecoder(ProtoBuf proto, ProtobufReader decoder, long j, SerialDescriptor descriptor) {
        super(proto, decoder, descriptor);
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.index = -1;
        if (j == 19500) {
            int int32NoTag = this.reader.readInt32NoTag();
            if (int32NoTag >= 0) {
                j = -int32NoTag;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Expected positive length for ");
                sb.append(descriptor);
                sb.append(", but got ");
                sb.append(int32NoTag);
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
        }
        this.tagOrSize = j;
    }
}
