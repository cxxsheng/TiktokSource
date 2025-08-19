package com.bytedance.kmp.live.bean.base;

import com.bytedance.kmp.live.bean.base.LiveResponse;
import com.bytedance.kmp.live.bean.base.LiveResponseExtra;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

@Serializable
/* loaded from: classes54.dex */
public final class LiveResponse<DATA> {
    public static final Companion Companion = new Companion();
    public static final PluginGeneratedSerialDescriptor LIZJ;
    public final DATA LIZ;
    public final LiveResponseExtra LIZIZ;

    public LiveResponse() {
    }

    static {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.live.bean.base.LiveResponse", null, 2);
        pluginGeneratedSerialDescriptor.addElement("data", true);
        pluginGeneratedSerialDescriptor.addElement(MiPushMessage.KEY_EXTRA, true);
        LIZJ = pluginGeneratedSerialDescriptor;
    }

    public static final class Companion {
        public final <T0> KSerializer<LiveResponse<T0>> serializer(final KSerializer<T0> typeSerial0) {
            Intrinsics.checkNotNullParameter(typeSerial0, "typeSerial0");
            return new GeneratedSerializer<LiveResponse<DATA>>(typeSerial0) { // from class: X.0Eca
                public final /* synthetic */ PluginGeneratedSerialDescriptor LIZ;
                public final /* synthetic */ KSerializer<?> LIZIZ;

                @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                public final SerialDescriptor getDescriptor() {
                    return this.LIZ;
                }

                @Override // kotlinx.serialization.internal.GeneratedSerializer
                public final KSerializer<?>[] typeParametersSerializers() {
                    return new KSerializer[]{this.LIZIZ};
                }

                @Override // kotlinx.serialization.internal.GeneratedSerializer
                public final KSerializer<?>[] childSerializers() {
                    return new KSerializer[]{BuiltinSerializersKt.getNullable(this.LIZIZ), BuiltinSerializersKt.getNullable(C371380EaT.LIZ)};
                }

                {
                    Intrinsics.checkNotNullParameter(typeSerial0, "typeSerial0");
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.live.bean.base.LiveResponse", this, 2);
                    pluginGeneratedSerialDescriptor.addElement("data", true);
                    pluginGeneratedSerialDescriptor.addElement(MiPushMessage.KEY_EXTRA, true);
                    this.LIZ = pluginGeneratedSerialDescriptor;
                    this.LIZIZ = typeSerial0;
                }

                @Override // kotlinx.serialization.DeserializationStrategy
                public final Object deserialize(Decoder decoder) {
                    Object objDecodeNullableSerializableElement;
                    int i;
                    Intrinsics.checkNotNullParameter(decoder, "decoder");
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = this.LIZ;
                    CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
                    LiveResponseExtra liveResponseExtra = null;
                    if (compositeDecoderBeginStructure.decodeSequentially()) {
                        objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, this.LIZIZ, null);
                        liveResponseExtra = (LiveResponseExtra) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, C371380EaT.LIZ, null);
                        i = 3;
                    } else {
                        objDecodeNullableSerializableElement = null;
                        i = 0;
                        while (true) {
                            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                            if (iDecodeElementIndex == -1) {
                                break;
                            }
                            if (iDecodeElementIndex != 0) {
                                if (iDecodeElementIndex == 1) {
                                    liveResponseExtra = (LiveResponseExtra) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, C371380EaT.LIZ, liveResponseExtra);
                                    i |= 2;
                                } else {
                                    throw new UnknownFieldException(iDecodeElementIndex);
                                }
                            } else {
                                objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, this.LIZIZ, objDecodeNullableSerializableElement);
                                i |= 1;
                            }
                        }
                    }
                    compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
                    return new LiveResponse(i, objDecodeNullableSerializableElement, liveResponseExtra);
                }

                @Override // kotlinx.serialization.SerializationStrategy
                public final void serialize(Encoder encoder, Object obj) {
                    LiveResponse value = (LiveResponse) obj;
                    Intrinsics.checkNotNullParameter(encoder, "encoder");
                    Intrinsics.checkNotNullParameter(value, "value");
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = this.LIZ;
                    CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
                    KSerializer<?> kSerializer = this.LIZIZ;
                    LiveResponse.Companion companion = LiveResponse.Companion;
                    if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 0) || value.LIZ != null) {
                        compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, kSerializer, value.LIZ);
                    }
                    if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 1) || value.LIZIZ != null) {
                        compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, C371380EaT.LIZ, value.LIZIZ);
                    }
                    compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ LiveResponse(int i, Object obj, LiveResponseExtra liveResponseExtra) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, LIZJ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = obj;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = liveResponseExtra;
        }
    }
}
