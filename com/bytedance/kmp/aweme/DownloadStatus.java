package com.bytedance.kmp.aweme;

import X.C1IYJ;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IYJ.class)
/* loaded from: classes49.dex */
public enum DownloadStatus {
    ALLOW_DOWNLOAD(0),
    AD_PREVENT(1),
    GEO_PREVENT(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.DownloadStatus.Companion
        public final KSerializer<DownloadStatus> serializer() {
            return new KSerializer<DownloadStatus>() { // from class: X.1IYJ
                public final /* synthetic */ C1IYI LIZ = new C1IYI();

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

    DownloadStatus(int i) {
        this.value = i;
    }
}
