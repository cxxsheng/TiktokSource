package com.bytedance.kmp.aweme;

import X.C2390641IbT;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390641IbT.class)
/* loaded from: classes49.dex */
public enum AdLinkType {
    AD_LINK_TYPE_NONE(0),
    AD_LINK_TYPE_LINK(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AdLinkType.Companion
        public final KSerializer<AdLinkType> serializer() {
            return new KSerializer<AdLinkType>() { // from class: X.1IbT
                public final /* synthetic */ C2390631IbS LIZ = new C2390631IbS();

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

    AdLinkType(int i) {
        this.value = i;
    }
}
