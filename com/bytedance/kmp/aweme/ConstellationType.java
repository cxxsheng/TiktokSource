package com.bytedance.kmp.aweme;

import X.C2391121IcF;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391121IcF.class)
/* loaded from: classes49.dex */
public enum ConstellationType {
    Unknown(0),
    BaiYang(1),
    JinNiu(2),
    ShuangZi(3),
    JuXie(4),
    ShiZi(5),
    ChuNv(6),
    TianCheng(7),
    TianXie(8),
    SheShou(9),
    MoJie(10),
    ShuiPing(11),
    ShuangYu(12);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.ConstellationType.Companion
        public final KSerializer<ConstellationType> serializer() {
            return new KSerializer<ConstellationType>() { // from class: X.1IcF
                public final /* synthetic */ C2391111IcE LIZ = new C2391111IcE();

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

    ConstellationType(int i) {
        this.value = i;
    }
}
