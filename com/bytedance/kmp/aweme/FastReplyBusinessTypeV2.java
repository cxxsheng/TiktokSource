package com.bytedance.kmp.aweme;

import X.C2392861If3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392861If3.class)
/* loaded from: classes49.dex */
public enum FastReplyBusinessTypeV2 {
    FastReplyBusinessType_Unknown(0),
    FastReplyBusinessType_UnreadMention(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.FastReplyBusinessTypeV2.Companion
        public final KSerializer<FastReplyBusinessTypeV2> serializer() {
            return new KSerializer<FastReplyBusinessTypeV2>() { // from class: X.1If3
                public final /* synthetic */ C2392851If2 LIZ = new C2392851If2();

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

    FastReplyBusinessTypeV2(int i) {
        this.value = i;
    }
}
