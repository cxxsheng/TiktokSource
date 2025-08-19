package com.bytedance.kmp.aweme;

import X.C2394021Igv;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2394021Igv.class)
/* loaded from: classes49.dex */
public enum DownloadSettingEnum {
    DownloadSettingEnum_ALLOW(0),
    DownloadSettingEnum_AUTHOR_DENY(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.DownloadSettingEnum.Companion
        public final KSerializer<DownloadSettingEnum> serializer() {
            return new KSerializer<DownloadSettingEnum>() { // from class: X.1Igv
                public final /* synthetic */ C2394011Igu LIZ = new C2394011Igu();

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

    DownloadSettingEnum(int i) {
        this.value = i;
    }
}
