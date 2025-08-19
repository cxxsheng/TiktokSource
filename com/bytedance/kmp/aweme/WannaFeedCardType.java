package com.bytedance.kmp.aweme;

import X.C2392581Ieb;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392581Ieb.class)
/* loaded from: classes49.dex */
public enum WannaFeedCardType {
    Search(1),
    Operation(2),
    LightFeedBack(3),
    JumpFeedBack(4),
    HotList(5),
    PreTab(6),
    WannaApp(7),
    InsertItem(8),
    SearchWannaApp(9),
    CommonLynx(1000);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.WannaFeedCardType.Companion
        public final KSerializer<WannaFeedCardType> serializer() {
            return new KSerializer<WannaFeedCardType>() { // from class: X.1Ieb
                public final /* synthetic */ C2392571Iea LIZ = new C2392571Iea();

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

    WannaFeedCardType(int i) {
        this.value = i;
    }
}
