package com.bytedance.kmp.aweme;

import X.C2392761Iet;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392761Iet.class)
/* loaded from: classes49.dex */
public enum TaskCreateSource {
    TaskCreateSource_Broker(1),
    TaskCreateSource_Cupid(2),
    TaskCreateSource_Merchant(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.TaskCreateSource.Companion
        public final KSerializer<TaskCreateSource> serializer() {
            return new KSerializer<TaskCreateSource>() { // from class: X.1Iet
                public final /* synthetic */ C2392751Ies LIZ = new C2392751Ies();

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

    TaskCreateSource(int i) {
        this.value = i;
    }
}
