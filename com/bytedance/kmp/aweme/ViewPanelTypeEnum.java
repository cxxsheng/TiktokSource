package com.bytedance.kmp.aweme;

import X.C2392361IeF;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392361IeF.class)
/* loaded from: classes49.dex */
public enum ViewPanelTypeEnum {
    ViewPanelTypeEnum_Normal(1),
    ViewPanelTypeEnum_SingleViewPanel(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.ViewPanelTypeEnum.Companion
        public final KSerializer<ViewPanelTypeEnum> serializer() {
            return new KSerializer<ViewPanelTypeEnum>() { // from class: X.1IeF
                public final /* synthetic */ C2392351IeE LIZ = new C2392351IeE();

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

    ViewPanelTypeEnum(int i) {
        this.value = i;
    }
}
