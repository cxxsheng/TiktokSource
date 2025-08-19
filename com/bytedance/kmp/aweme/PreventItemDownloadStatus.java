package com.bytedance.kmp.aweme;

import X.C1IY6;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IY6.class)
/* loaded from: classes50.dex */
public enum PreventItemDownloadStatus {
    STATUS_UNKNOWN(0),
    STATUS_WHITELIST(1),
    STATUS_BLACKLIST(2),
    STATUS_SKIP(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PreventItemDownloadStatus.Companion
        public final KSerializer<PreventItemDownloadStatus> serializer() {
            return new KSerializer<PreventItemDownloadStatus>() { // from class: X.1IY6
                public final /* synthetic */ C1IYA LIZ = new C1IYA();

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

    PreventItemDownloadStatus(int i) {
        this.value = i;
    }
}
