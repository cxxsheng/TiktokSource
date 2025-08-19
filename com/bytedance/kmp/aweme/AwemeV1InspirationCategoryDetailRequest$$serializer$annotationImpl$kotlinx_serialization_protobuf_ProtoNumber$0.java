package com.bytedance.kmp.aweme;

import com.bytedance.memoryx.StringBuilderCache;
import kotlinx.serialization.protobuf.ProtoNumber;

/* loaded from: classes54.dex */
public /* synthetic */ class AwemeV1InspirationCategoryDetailRequest$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0 implements ProtoNumber {
    public final /* synthetic */ int number;

    public AwemeV1InspirationCategoryDetailRequest$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(int i) {
        this.number = i;
    }

    @Override // java.lang.annotation.Annotation
    public final /* synthetic */ Class annotationType() {
        return ProtoNumber.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        return (obj instanceof ProtoNumber) && number() == ((ProtoNumber) obj).number();
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return 1779747127 ^ this.number;
    }

    @Override // kotlinx.serialization.protobuf.ProtoNumber
    public final /* synthetic */ int number() {
        return this.number;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("@kotlinx.serialization.protobuf.ProtoNumber(number=");
        sb.append(this.number);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
