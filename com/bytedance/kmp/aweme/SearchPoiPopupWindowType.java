package com.bytedance.kmp.aweme;

import X.C2393941Ign;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393941Ign.class)
/* loaded from: classes49.dex */
public enum SearchPoiPopupWindowType {
    SearchPoiPopupWindowType_HAS_FORBID_CATEGORY(1),
    SearchPoiPopupWindowType_WithoutCommerce(2),
    SearchPoiPopupWindowType_HasCommerce(3),
    SearchPoiPopupWindowType_PreWithoutCommerce(4),
    SearchPoiPopupWindowType_General(5),
    SearchPoiPopupWindowType_WithoutImageAlbumCommerce(6);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.SearchPoiPopupWindowType.Companion
        public final KSerializer<SearchPoiPopupWindowType> serializer() {
            return new KSerializer<SearchPoiPopupWindowType>() { // from class: X.1Ign
                public final /* synthetic */ C2393931Igm LIZ = new C2393931Igm();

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

    SearchPoiPopupWindowType(int i) {
        this.value = i;
    }
}
