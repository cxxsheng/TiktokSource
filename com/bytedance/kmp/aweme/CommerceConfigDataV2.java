package com.bytedance.kmp.aweme;

import X.C0E9T;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CommerceConfigDataV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final ItemLikeEggDataV2 LIZJ;
    public final StickerPendantStructV2 LIZLLL;
    public final String LJ;

    public static final class Companion {
        public final KSerializer<CommerceConfigDataV2> serializer() {
            return C0E9T.LIZ;
        }
    }

    public CommerceConfigDataV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public CommerceConfigDataV2(int i, Integer num, Integer num2, ItemLikeEggDataV2 itemLikeEggDataV2, StickerPendantStructV2 stickerPendantStructV2, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E9T.LIZIZ);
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
            this.LIZJ = itemLikeEggDataV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = stickerPendantStructV2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str;
        }
    }
}
