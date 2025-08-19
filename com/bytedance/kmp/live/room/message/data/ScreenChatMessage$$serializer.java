package com.bytedance.kmp.live.room.message.data;

import com.bytedance.kmp.live.bean.User;
import com.bytedance.kmp.live.bean.User$$serializer;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.protobuf.ProtoNumber;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* loaded from: classes17.dex */
public final class ScreenChatMessage$$serializer implements GeneratedSerializer<ScreenChatMessage> {
    public static final ScreenChatMessage$$serializer LIZ;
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
        return new KSerializer[]{BuiltinSerializersKt.getNullable(MessageCommon$$serializer.LIZ), BuiltinSerializersKt.getNullable(User$$serializer.LIZ), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(MessageText$$serializer.LIZ)};
    }

    static {
        ScreenChatMessage$$serializer screenChatMessage$$serializer = new ScreenChatMessage$$serializer();
        LIZ = screenChatMessage$$serializer;
        final int i = 4;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.live.room.message.data.ScreenChatMessage", screenChatMessage$$serializer, 4);
        pluginGeneratedSerialDescriptor.addElement("common", false);
        final int i2 = 1;
        pluginGeneratedSerialDescriptor.pushAnnotation(new ProtoNumber() { // from class: com.bytedance.kmp.live.room.message.data.ScreenChatMessage$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0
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
        pluginGeneratedSerialDescriptor.addElement("user", false);
        final int i3 = 2;
        pluginGeneratedSerialDescriptor.pushAnnotation(new ProtoNumber() { // from class: com.bytedance.kmp.live.room.message.data.ScreenChatMessage$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0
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
        pluginGeneratedSerialDescriptor.addElement(MiPushMessage.KEY_CONTENT, false);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ProtoNumber() { // from class: com.bytedance.kmp.live.room.message.data.ScreenChatMessage$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0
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
        pluginGeneratedSerialDescriptor.addElement("rtfContentV2", false);
        final int i4 = 32;
        pluginGeneratedSerialDescriptor.pushAnnotation(new ProtoNumber() { // from class: com.bytedance.kmp.live.room.message.data.ScreenChatMessage$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0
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
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        MessageCommon messageCommon;
        String str;
        MessageText messageText;
        int i;
        User user;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        User user2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            messageCommon = (MessageCommon) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, MessageCommon$$serializer.LIZ, null);
            user = (User) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, User$$serializer.LIZ, null);
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, StringSerializer.INSTANCE, null);
            messageText = (MessageText) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, MessageText$$serializer.LIZ, null);
            i = 15;
        } else {
            messageCommon = null;
            str = null;
            messageText = null;
            i = 0;
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                if (iDecodeElementIndex != -1) {
                    if (iDecodeElementIndex != 0) {
                        if (iDecodeElementIndex != 1) {
                            if (iDecodeElementIndex != 2) {
                                if (iDecodeElementIndex == 3) {
                                    messageText = (MessageText) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, MessageText$$serializer.LIZ, messageText);
                                    i |= 8;
                                } else {
                                    throw new UnknownFieldException(iDecodeElementIndex);
                                }
                            } else {
                                str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, StringSerializer.INSTANCE, str);
                                i |= 4;
                            }
                        } else {
                            user2 = (User) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, User$$serializer.LIZ, user2);
                            i |= 2;
                        }
                    } else {
                        messageCommon = (MessageCommon) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, MessageCommon$$serializer.LIZ, messageCommon);
                        i |= 1;
                    }
                } else {
                    user = user2;
                    break;
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new ScreenChatMessage(i, messageCommon, user, str, messageText);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        ScreenChatMessage value = (ScreenChatMessage) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, MessageCommon$$serializer.LIZ, value.LIZ);
        compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, User$$serializer.LIZ, value.LIZIZ);
        compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, StringSerializer.INSTANCE, value.LIZJ);
        compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, MessageText$$serializer.LIZ, value.LIZLLL);
        compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
