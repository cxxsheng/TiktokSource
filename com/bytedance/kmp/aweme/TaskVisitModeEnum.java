package com.bytedance.kmp.aweme;

import X.C2393621IgH;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393621IgH.class)
/* loaded from: classes49.dex */
public enum TaskVisitModeEnum {
    FreeVisit(1),
    CoopVisit(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.TaskVisitModeEnum.Companion
        public final KSerializer<TaskVisitModeEnum> serializer() {
            return new KSerializer<TaskVisitModeEnum>() { // from class: X.1IgH
                public final /* synthetic */ C2393611IgG LIZ = new C2393611IgG();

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

    TaskVisitModeEnum(int i) {
        this.value = i;
    }
}
