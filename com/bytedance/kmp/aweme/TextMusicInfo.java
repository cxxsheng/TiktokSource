package com.bytedance.kmp.aweme;

import X.C0END;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TextMusicInfo {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Long LIZIZ;
    public final Integer LIZJ;
    public final MusicStructV2 LIZLLL;

    public static final class Companion {
        public final KSerializer<TextMusicInfo> serializer() {
            return C0END.LIZ;
        }
    }

    public TextMusicInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public TextMusicInfo(int i, Integer num, Long l, Integer num2, MusicStructV2 musicStructV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0END.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = musicStructV2;
        }
    }
}
