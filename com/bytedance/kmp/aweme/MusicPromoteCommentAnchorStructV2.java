package com.bytedance.kmp.aweme;

import X.C0EAX;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class MusicPromoteCommentAnchorStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final MusicPromoteLinkInfoStructV2 LIZLLL;

    public static final class Companion {
        public final KSerializer<MusicPromoteCommentAnchorStructV2> serializer() {
            return C0EAX.LIZ;
        }
    }

    public MusicPromoteCommentAnchorStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public MusicPromoteCommentAnchorStructV2(int i, String str, String str2, Long l, MusicPromoteLinkInfoStructV2 musicPromoteLinkInfoStructV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EAX.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = l;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = musicPromoteLinkInfoStructV2;
        }
    }
}
