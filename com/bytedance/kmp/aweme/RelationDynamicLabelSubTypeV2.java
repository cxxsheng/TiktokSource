package com.bytedance.kmp.aweme;

import X.C2391461Icn;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C2391461Icn.class)
/* loaded from: classes49.dex */
public final class RelationDynamicLabelSubTypeV2 {
    public static final /* synthetic */ RelationDynamicLabelSubTypeV2[] $VALUES;
    public static final Companion Companion;
    public static final RelationDynamicLabelSubTypeV2 LifeSpuCollectV2;
    public final int value = 20000;

    public final int getValue() {
        return this.value;
    }

    public static RelationDynamicLabelSubTypeV2[] values() {
        return (RelationDynamicLabelSubTypeV2[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.RelationDynamicLabelSubTypeV2$Companion] */
    static {
        RelationDynamicLabelSubTypeV2 relationDynamicLabelSubTypeV2 = new RelationDynamicLabelSubTypeV2();
        LifeSpuCollectV2 = relationDynamicLabelSubTypeV2;
        $VALUES = new RelationDynamicLabelSubTypeV2[]{relationDynamicLabelSubTypeV2};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.RelationDynamicLabelSubTypeV2.Companion
            public final KSerializer<RelationDynamicLabelSubTypeV2> serializer() {
                return new KSerializer<RelationDynamicLabelSubTypeV2>() { // from class: X.1Icn
                    public final /* synthetic */ C2391451Icm LIZ = new C2391451Icm();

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
    }

    public static RelationDynamicLabelSubTypeV2 valueOf(String str) {
        return (RelationDynamicLabelSubTypeV2) Enum.valueOf(RelationDynamicLabelSubTypeV2.class, str);
    }
}
