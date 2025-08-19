package com.bytedance.kmp.aweme;

import X.C0EBH;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CommentPermissionInfoV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Boolean LIZIZ;
    public final Boolean LIZJ;
    public final Boolean LIZLLL;
    public final Boolean LJ;

    public static final class Companion {
        public final KSerializer<CommentPermissionInfoV2> serializer() {
            return C0EBH.LIZ;
        }
    }

    public CommentPermissionInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public CommentPermissionInfoV2(int i, Integer num, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EBH.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bool;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = bool3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = bool4;
        }
    }
}
