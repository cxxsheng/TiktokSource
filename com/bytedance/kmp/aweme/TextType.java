package com.bytedance.kmp.aweme;

import X.C2393961Igp;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393961Igp.class)
/* loaded from: classes49.dex */
public enum TextType {
    UserText(0),
    ChallengeText(1),
    ForwardUserText(2),
    ReplyUserText(3),
    StickerText(4),
    SearchText(5),
    MusicText(6),
    Title(7),
    TitleSeparator(8),
    FansLuckyDrawJoinText(9),
    FansLuckyDrawWinnerText(10),
    FloatRedText(11),
    HotspotText(12),
    CustomizeRichText(14),
    GroupShare(16),
    TimeText(18),
    LVideoWorkDetail(19),
    LVideoSplitLine(20),
    ManageSearchKeyword(21),
    AbstractHighlight(30);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.TextType.Companion
        public final KSerializer<TextType> serializer() {
            return new KSerializer<TextType>() { // from class: X.1Igp
                public final /* synthetic */ C2393951Igo LIZ = new C2393951Igo();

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

    TextType(int i) {
        this.value = i;
    }
}
