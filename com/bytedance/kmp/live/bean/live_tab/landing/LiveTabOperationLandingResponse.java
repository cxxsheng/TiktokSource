package com.bytedance.kmp.live.bean.live_tab.landing;

import com.bytedance.kmp.live.bean.feed.Extra;
import com.bytedance.kmp.live.bean.live_tab.landing.LiveTabOperationLandingResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

@Serializable
/* loaded from: classes54.dex */
public final class LiveTabOperationLandingResponse<T, R extends Extra> {
    public static final Companion Companion = new Companion();
    public static final PluginGeneratedSerialDescriptor LIZJ;
    public final List<T> LIZ;
    public final R LIZIZ;

    public LiveTabOperationLandingResponse() {
    }

    static {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.live.bean.live_tab.landing.LiveTabOperationLandingResponse", null, 2);
        pluginGeneratedSerialDescriptor.addElement("data", true);
        pluginGeneratedSerialDescriptor.addElement(MiPushMessage.KEY_EXTRA, true);
        LIZJ = pluginGeneratedSerialDescriptor;
    }

    public static final class Companion {
        public final <T0, T1> KSerializer<LiveTabOperationLandingResponse<T0, T1>> serializer(final KSerializer<T0> typeSerial0, final KSerializer<T1> typeSerial1) {
            Intrinsics.checkNotNullParameter(typeSerial0, "typeSerial0");
            Intrinsics.checkNotNullParameter(typeSerial1, "typeSerial1");
            return new GeneratedSerializer<LiveTabOperationLandingResponse<T, R>>(typeSerial0, typeSerial1) { // from class: X.0EgF
                public final /* synthetic */ PluginGeneratedSerialDescriptor LIZ;
                public final /* synthetic */ KSerializer<?> LIZIZ;
                public final /* synthetic */ KSerializer<?> LIZJ;

                @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                public final SerialDescriptor getDescriptor() {
                    return this.LIZ;
                }

                @Override // kotlinx.serialization.internal.GeneratedSerializer
                public final KSerializer<?>[] typeParametersSerializers() {
                    return new KSerializer[]{this.LIZIZ, this.LIZJ};
                }

                @Override // kotlinx.serialization.internal.GeneratedSerializer
                public final KSerializer<?>[] childSerializers() {
                    return new KSerializer[]{BuiltinSerializersKt.getNullable(new ArrayListSerializer(this.LIZIZ)), BuiltinSerializersKt.getNullable(this.LIZJ)};
                }

                @Override // kotlinx.serialization.DeserializationStrategy
                public final Object deserialize(Decoder decoder) {
                    List list;
                    int i;
                    Intrinsics.checkNotNullParameter(decoder, "decoder");
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = this.LIZ;
                    CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
                    Extra extra = null;
                    if (compositeDecoderBeginStructure.decodeSequentially()) {
                        list = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, new ArrayListSerializer(this.LIZIZ), null);
                        extra = (Extra) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, this.LIZJ, null);
                        i = 3;
                    } else {
                        list = null;
                        i = 0;
                        while (true) {
                            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                            if (iDecodeElementIndex == -1) {
                                break;
                            }
                            if (iDecodeElementIndex != 0) {
                                if (iDecodeElementIndex == 1) {
                                    extra = (Extra) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, this.LIZJ, extra);
                                    i |= 2;
                                } else {
                                    throw new UnknownFieldException(iDecodeElementIndex);
                                }
                            } else {
                                list = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, new ArrayListSerializer(this.LIZIZ), list);
                                i |= 1;
                            }
                        }
                    }
                    compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
                    return new LiveTabOperationLandingResponse(i, list, extra);
                }

                {
                    Intrinsics.checkNotNullParameter(typeSerial0, "typeSerial0");
                    Intrinsics.checkNotNullParameter(typeSerial1, "typeSerial1");
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.live.bean.live_tab.landing.LiveTabOperationLandingResponse", this, 2);
                    pluginGeneratedSerialDescriptor.addElement("data", true);
                    pluginGeneratedSerialDescriptor.addElement(MiPushMessage.KEY_EXTRA, true);
                    this.LIZ = pluginGeneratedSerialDescriptor;
                    this.LIZIZ = typeSerial0;
                    this.LIZJ = typeSerial1;
                }

                @Override // kotlinx.serialization.SerializationStrategy
                public final void serialize(Encoder encoder, Object obj) {
                    LiveTabOperationLandingResponse value = (LiveTabOperationLandingResponse) obj;
                    Intrinsics.checkNotNullParameter(encoder, "encoder");
                    Intrinsics.checkNotNullParameter(value, "value");
                    SerialDescriptor serialDescriptor = this.LIZ;
                    CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
                    KSerializer<?> kSerializer = this.LIZIZ;
                    KSerializer<?> kSerializer2 = this.LIZJ;
                    LiveTabOperationLandingResponse.Companion companion = LiveTabOperationLandingResponse.Companion;
                    if (compositeEncoderBeginStructure.shouldEncodeElementDefault(serialDescriptor, 0) || value.LIZ != null) {
                        compositeEncoderBeginStructure.encodeNullableSerializableElement(serialDescriptor, 0, new ArrayListSerializer(kSerializer), value.LIZ);
                    }
                    if (compositeEncoderBeginStructure.shouldEncodeElementDefault(serialDescriptor, 1) || value.LIZIZ != 0) {
                        compositeEncoderBeginStructure.encodeNullableSerializableElement(serialDescriptor, 1, kSerializer2, value.LIZIZ);
                    }
                    compositeEncoderBeginStructure.endStructure(serialDescriptor);
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ LiveTabOperationLandingResponse(int i, List list, Extra extra) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, LIZJ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = extra;
        }
    }
}
