package com.bytedance.kmp.aweme;

import X.C1IY7;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IY7.class)
/* loaded from: classes50.dex */
public enum MusicStructV2PreventItemDownloadStatusV2 {
    STATUS_UNKNOWN(0),
    STATUS_WHITELIST(1),
    STATUS_BLACKLIST(2),
    STATUS_SKIP(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.MusicStructV2PreventItemDownloadStatusV2.Companion
        public final KSerializer<MusicStructV2PreventItemDownloadStatusV2> serializer() {
            return new KSerializer<MusicStructV2PreventItemDownloadStatusV2>() { // from class: X.1IY7
                public final /* synthetic */ C1IYB LIZ = new C1IYB();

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

    MusicStructV2PreventItemDownloadStatusV2(int i) {
        this.value = i;
    }
}
