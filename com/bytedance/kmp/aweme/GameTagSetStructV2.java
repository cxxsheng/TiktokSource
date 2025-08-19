package com.bytedance.kmp.aweme;

import X.C364650EBg;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class GameTagSetStructV2 {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final GameTagInfoV2 LIZIZ;
    public final ContentTypeTagInfoV2 LIZJ;

    public static final class Companion {
        public final KSerializer<GameTagSetStructV2> serializer() {
            return C364650EBg.LIZ;
        }
    }

    public GameTagSetStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public GameTagSetStructV2(int i, Boolean bool, GameTagInfoV2 gameTagInfoV2, ContentTypeTagInfoV2 contentTypeTagInfoV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364650EBg.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = gameTagInfoV2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = contentTypeTagInfoV2;
        }
    }
}
