package com.bytedance.kmp.aweme;

import X.C2392701Ien;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392701Ien.class)
/* loaded from: classes49.dex */
public enum PoiDetailItemTagType {
    POI_DETAIL_TAG_ITEM_FOOD(1),
    POI_DETAIL_TAG_ITEM_DOU_LANDLORD(2),
    POI_DETAIL_TAG_ITEM_USER_RELATION_FRIEND(3),
    POI_DETAIL_TAG_ITEM_USER_RELATION_FOLLOW(4),
    POI_DETAIL_TAG_ITEM_USER_SELF_PUBLISH(5);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PoiDetailItemTagType.Companion
        public final KSerializer<PoiDetailItemTagType> serializer() {
            return new KSerializer<PoiDetailItemTagType>() { // from class: X.1Ien
                public final /* synthetic */ C2392691Iem LIZ = new C2392691Iem();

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

    PoiDetailItemTagType(int i) {
        this.value = i;
    }
}
