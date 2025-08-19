package com.bytedance.kmp.aweme;

import X.C2392981IfF;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392981IfF.class)
/* loaded from: classes49.dex */
public enum TaskMaterialType {
    TaskMaterialType_Challenge(2),
    TaskMaterialType_Music(3),
    TaskMaterialType_Sticker(4),
    TaskMaterialType_Mv(5),
    TaskMaterialType_Mention(7),
    TaskMaterialType_Duet(8);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.TaskMaterialType.Companion
        public final KSerializer<TaskMaterialType> serializer() {
            return new KSerializer<TaskMaterialType>() { // from class: X.1IfF
                public final /* synthetic */ C2392971IfE LIZ = new C2392971IfE();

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

    TaskMaterialType(int i) {
        this.value = i;
    }
}
