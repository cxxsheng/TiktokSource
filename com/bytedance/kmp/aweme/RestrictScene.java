package com.bytedance.kmp.aweme;

import X.C2392321IeB;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392321IeB.class)
/* loaded from: classes49.dex */
public enum RestrictScene {
    RestrictSceneNone(0),
    GreyOut(1),
    AddTag(2),
    ClickPopupWindow(3),
    EnterPopupWindow(101),
    ButtonGreyOut(201),
    ClickButtonPopupWindow(202),
    SpuSetTopButtonGreyOut(210),
    SpuSetTopButtonOnlyToast(211),
    ProductButtonGreyOut(301),
    ProductClickButtonClickToast(302),
    ProductClickButtonClickToastAndPass(303);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.RestrictScene.Companion
        public final KSerializer<RestrictScene> serializer() {
            return new KSerializer<RestrictScene>() { // from class: X.1IeB
                public final /* synthetic */ C2392311IeA LIZ = new C2392311IeA();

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

    RestrictScene(int i) {
        this.value = i;
    }
}
