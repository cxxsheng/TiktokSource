package com.bytedance.kmp.aweme;

import X.C2391741IdF;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391741IdF.class)
/* loaded from: classes49.dex */
public enum ButtonOperateTypeEnum {
    CloseWindow(1),
    JumpSchema(2),
    ExitCurPage(3),
    SkipWindow(4),
    KeepWindowAndJumpSchema(5);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.ButtonOperateTypeEnum.Companion
        public final KSerializer<ButtonOperateTypeEnum> serializer() {
            return new KSerializer<ButtonOperateTypeEnum>() { // from class: X.1IdF
                public final /* synthetic */ C2391731IdE LIZ = new C2391731IdE();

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

    ButtonOperateTypeEnum(int i) {
        this.value = i;
    }
}
