package com.bytedance.kmp.aweme;

import X.C2393581IgD;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393581IgD.class)
/* loaded from: classes49.dex */
public enum PublishGuideTipsButtonActionType {
    DIRECT_JUMP(0),
    NEED_HALF_SCREEN_POPUP(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PublishGuideTipsButtonActionType.Companion
        public final KSerializer<PublishGuideTipsButtonActionType> serializer() {
            return new KSerializer<PublishGuideTipsButtonActionType>() { // from class: X.1IgD
                public final /* synthetic */ C2393571IgC LIZ = new C2393571IgC();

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

    PublishGuideTipsButtonActionType(int i) {
        this.value = i;
    }
}
