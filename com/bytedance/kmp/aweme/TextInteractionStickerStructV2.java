package com.bytedance.kmp.aweme;

import X.C0EP1;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TextInteractionStickerStructV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final MentionStickerStructV2 LIZJ;
    public final HashTagStickerStructV2 LIZLLL;
    public final HotspotInfoStructV2 LJ;

    public static final class Companion {
        public final KSerializer<TextInteractionStickerStructV2> serializer() {
            return C0EP1.LIZ;
        }
    }

    public TextInteractionStickerStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public TextInteractionStickerStructV2(int i, Integer num, Integer num2, MentionStickerStructV2 mentionStickerStructV2, HashTagStickerStructV2 hashTagStickerStructV2, HotspotInfoStructV2 hotspotInfoStructV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EP1.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = mentionStickerStructV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = hashTagStickerStructV2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = hotspotInfoStructV2;
        }
    }
}
