package com.bytedance.kmp.aweme;

import X.C2393761IgV;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393761IgV.class)
/* loaded from: classes49.dex */
public enum PublishLandingTab {
    UNKNOWN_TAB(0),
    FRIEND_TAB(1),
    RECOMMEND_TAB(2),
    FOLLOW_TAB(3),
    NEARBY_TAB(4),
    WANNA_TAB_FRIEND(5),
    WANNA_TAB_FOLLOW(6);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PublishLandingTab.Companion
        public final KSerializer<PublishLandingTab> serializer() {
            return new KSerializer<PublishLandingTab>() { // from class: X.1IgV
                public final /* synthetic */ C2393751IgU LIZ = new C2393751IgU();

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

    PublishLandingTab(int i) {
        this.value = i;
    }
}
