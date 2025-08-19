package com.bytedance.kmp.aweme;

import X.C2392261Ie5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392261Ie5.class)
/* loaded from: classes49.dex */
public enum MissionType {
    MissionType_All(0),
    MissionType_Star(1),
    MissionType_Live(2),
    MissionType_National(3),
    MissionType_Game(4),
    MissionType_Operation(5),
    MissionType_Smallapp(9),
    MissionType_Recommend(100);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.MissionType.Companion
        public final KSerializer<MissionType> serializer() {
            return new KSerializer<MissionType>() { // from class: X.1Ie5
                public final /* synthetic */ C2392251Ie4 LIZ = new C2392251Ie4();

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

    MissionType(int i) {
        this.value = i;
    }
}
