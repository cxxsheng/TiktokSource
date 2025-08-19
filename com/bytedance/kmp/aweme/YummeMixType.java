package com.bytedance.kmp.aweme;

import X.C2393221Ifd;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393221Ifd.class)
/* loaded from: classes49.dex */
public enum YummeMixType {
    YummeAuthor(1),
    YummeOperation(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.YummeMixType.Companion
        public final KSerializer<YummeMixType> serializer() {
            return new KSerializer<YummeMixType>() { // from class: X.1Ifd
                public final /* synthetic */ C2393211Ifc LIZ = new C2393211Ifc();

                @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                public final SerialDescriptor getDescriptor() {
                    return this.LIZ.LIZJ;
                }

                @Override // kotlinx.serialization.DeserializationStrategy
                public final Object deserialize(Decoder decoder) {
                    Intrinsics.checkNotNullParameter(decoder, "decoder");
                    return this.LIZ.deserialize(decoder);
                }

                @Override // kotlinx.serialization.SerializationStrategy
                public final void serialize(Encoder encoder, Object value) {
                    Intrinsics.checkNotNullParameter(encoder, "encoder");
                    Intrinsics.checkNotNullParameter(value, "value");
                    this.LIZ.serialize(encoder, value);
                }
            };
        }
    };
    public final int value;

    public final int getValue() {
        return this.value;
    }

    YummeMixType(int i) {
        this.value = i;
    }
}
