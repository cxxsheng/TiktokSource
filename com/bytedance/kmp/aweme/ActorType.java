package com.bytedance.kmp.aweme;

import X.C1IZH;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IZH.class)
/* loaded from: classes49.dex */
public enum ActorType {
    Actor_Undefined(0),
    Actor(1),
    Scriptwriter(2),
    Director(3),
    MainActor(4),
    Presenter(5),
    Judge(6),
    Player(7),
    Guest(8),
    Recognition(60);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.ActorType.Companion
        public final KSerializer<ActorType> serializer() {
            return new KSerializer<ActorType>() { // from class: X.1IZH
                public final /* synthetic */ C1IZG LIZ = new C1IZG();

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

    ActorType(int i) {
        this.value = i;
    }
}
