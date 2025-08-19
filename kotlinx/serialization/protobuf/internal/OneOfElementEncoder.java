package kotlinx.serialization.protobuf.internal;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.protobuf.ProtoBuf;
import kotlinx.serialization.protobuf.ProtoNumber;

/* loaded from: classes17.dex */
public final class OneOfElementEncoder extends ProtobufEncoder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneOfElementEncoder(ProtoBuf proto, ProtobufWriter parentWriter, SerialDescriptor descriptor) {
        boolean z;
        super(proto, parentWriter, descriptor);
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(parentWriter, "parentWriter");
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
            if (CollectionsKt___CollectionsKt.singleOrNull((List) arrayList) != null) {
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
