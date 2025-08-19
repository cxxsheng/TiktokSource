package com.bytedance.kmp.live.bean;

import com.bytedance.kmp.live.bean.base.ImageModel;
import com.bytedance.kmp.live.bean.base.ImageModel$$serializer;
import com.bytedance.kmp.live.bean.follow.FollowInfo;
import com.bytedance.kmp.live.bean.follow.FollowInfo$$serializer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.protobuf.ProtoNumber;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* loaded from: classes54.dex */
public final class User$$serializer implements GeneratedSerializer<User> {
    public static final User$$serializer LIZ;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor LIZIZ;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return LIZIZ;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        return new KSerializer[]{LongSerializer.INSTANCE, BuiltinSerializersKt.getNullable(ImageModel$$serializer.LIZ), stringSerializer, stringSerializer, stringSerializer, BuiltinSerializersKt.getNullable(PayGrade$$serializer.LIZ), BuiltinSerializersKt.getNullable(FollowInfo$$serializer.LIZ)};
    }

    static {
        User$$serializer user$$serializer = new User$$serializer();
        LIZ = user$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.live.bean.User", user$$serializer, 7);
        final int i = 1;
        pluginGeneratedSerialDescriptor.addElement("id", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ProtoNumber() { // from class: com.bytedance.kmp.live.bean.User$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0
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
                return 1779747127 ^ i;
            }

            @Override // kotlinx.serialization.protobuf.ProtoNumber
            public final /* synthetic */ int number() {
                return i;
            }

            @Override // java.lang.annotation.Annotation
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("@kotlinx.serialization.protobuf.ProtoNumber(number=");
                sb.append(i);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }
        });
        pluginGeneratedSerialDescriptor.addElement("avatar_medium", true);
        final int i2 = 10;
        pluginGeneratedSerialDescriptor.pushAnnotation(new ProtoNumber() { // from class: com.bytedance.kmp.live.bean.User$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0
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
                return 1779747127 ^ i2;
            }

            @Override // kotlinx.serialization.protobuf.ProtoNumber
            public final /* synthetic */ int number() {
                return i2;
            }

            @Override // java.lang.annotation.Annotation
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("@kotlinx.serialization.protobuf.ProtoNumber(number=");
                sb.append(i2);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }
        });
        pluginGeneratedSerialDescriptor.addElement("nickname", true);
        final int i3 = 3;
        pluginGeneratedSerialDescriptor.pushAnnotation(new ProtoNumber() { // from class: com.bytedance.kmp.live.bean.User$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0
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
                return 1779747127 ^ i3;
            }

            @Override // kotlinx.serialization.protobuf.ProtoNumber
            public final /* synthetic */ int number() {
                return i3;
            }

            @Override // java.lang.annotation.Annotation
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("@kotlinx.serialization.protobuf.ProtoNumber(number=");
                sb.append(i3);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }
        });
        pluginGeneratedSerialDescriptor.addElement("desensitized_nickname", true);
        final int i4 = 68;
        pluginGeneratedSerialDescriptor.pushAnnotation(new ProtoNumber() { // from class: com.bytedance.kmp.live.bean.User$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0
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
                return 1779747127 ^ i4;
            }

            @Override // kotlinx.serialization.protobuf.ProtoNumber
            public final /* synthetic */ int number() {
                return i4;
            }

            @Override // java.lang.annotation.Annotation
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("@kotlinx.serialization.protobuf.ProtoNumber(number=");
                sb.append(i4);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }
        });
        pluginGeneratedSerialDescriptor.addElement("webcast_uid", true);
        final int i5 = 73;
        pluginGeneratedSerialDescriptor.pushAnnotation(new ProtoNumber() { // from class: com.bytedance.kmp.live.bean.User$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0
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
                return 1779747127 ^ i5;
            }

            @Override // kotlinx.serialization.protobuf.ProtoNumber
            public final /* synthetic */ int number() {
                return i5;
            }

            @Override // java.lang.annotation.Annotation
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("@kotlinx.serialization.protobuf.ProtoNumber(number=");
                sb.append(i5);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }
        });
        pluginGeneratedSerialDescriptor.addElement("pay_grade", true);
        final int i6 = 23;
        pluginGeneratedSerialDescriptor.pushAnnotation(new ProtoNumber() { // from class: com.bytedance.kmp.live.bean.User$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0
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
                return 1779747127 ^ i6;
            }

            @Override // kotlinx.serialization.protobuf.ProtoNumber
            public final /* synthetic */ int number() {
                return i6;
            }

            @Override // java.lang.annotation.Annotation
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("@kotlinx.serialization.protobuf.ProtoNumber(number=");
                sb.append(i6);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }
        });
        pluginGeneratedSerialDescriptor.addElement("follow_info", true);
        final int i7 = 22;
        pluginGeneratedSerialDescriptor.pushAnnotation(new ProtoNumber() { // from class: com.bytedance.kmp.live.bean.User$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0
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
                return 1779747127 ^ i7;
            }

            @Override // kotlinx.serialization.protobuf.ProtoNumber
            public final /* synthetic */ int number() {
                return i7;
            }

            @Override // java.lang.annotation.Annotation
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("@kotlinx.serialization.protobuf.ProtoNumber(number=");
                sb.append(i7);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }
        });
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        int i;
        ImageModel imageModel;
        String strDecodeStringElement;
        PayGrade payGrade;
        long jDecodeLongElement;
        String strDecodeStringElement2;
        String strDecodeStringElement3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        FollowInfo followInfo = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 0);
            imageModel = (ImageModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, ImageModel$$serializer.LIZ, null);
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 2);
            strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 3);
            strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 4);
            payGrade = (PayGrade) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, PayGrade$$serializer.LIZ, null);
            followInfo = (FollowInfo) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, FollowInfo$$serializer.LIZ, null);
            i = NitaOptAB.OPEN_ALL;
        } else {
            i = 0;
            imageModel = null;
            strDecodeStringElement = null;
            payGrade = null;
            jDecodeLongElement = 0;
            strDecodeStringElement2 = null;
            strDecodeStringElement3 = null;
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        break;
                    case 0:
                        jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 0);
                        i |= 1;
                        break;
                    case 1:
                        imageModel = (ImageModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, ImageModel$$serializer.LIZ, imageModel);
                        i |= 2;
                        break;
                    case 2:
                        strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 2);
                        i |= 4;
                        break;
                    case 3:
                        strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 3);
                        i |= 8;
                        break;
                    case 4:
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 4);
                        i |= 16;
                        break;
                    case 5:
                        payGrade = (PayGrade) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, PayGrade$$serializer.LIZ, payGrade);
                        i |= 32;
                        break;
                    case 6:
                        followInfo = (FollowInfo) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, FollowInfo$$serializer.LIZ, followInfo);
                        i |= 64;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new User(i, jDecodeLongElement, imageModel, strDecodeStringElement, strDecodeStringElement3, strDecodeStringElement2, payGrade, followInfo);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        User value = (User) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 0) || value.LIZ != 0) {
            compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 0, value.LIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 1) || value.LIZIZ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, ImageModel$$serializer.LIZ, value.LIZIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 2) || !Intrinsics.areEqual(value.LIZJ, "")) {
            compositeEncoderBeginStructure.encodeStringElement(pluginGeneratedSerialDescriptor, 2, value.LIZJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 3) || !Intrinsics.areEqual(value.LIZLLL, "")) {
            compositeEncoderBeginStructure.encodeStringElement(pluginGeneratedSerialDescriptor, 3, value.LIZLLL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 4) || !Intrinsics.areEqual(value.LJ, "")) {
            compositeEncoderBeginStructure.encodeStringElement(pluginGeneratedSerialDescriptor, 4, value.LJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 5) || value.LJFF != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, PayGrade$$serializer.LIZ, value.LJFF);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 6) || value.LJI != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, FollowInfo$$serializer.LIZ, value.LJI);
        }
        compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
