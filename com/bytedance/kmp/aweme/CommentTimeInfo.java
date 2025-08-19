package com.bytedance.kmp.aweme;

import X.C368790ERe;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CommentTimeInfo {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final Float LIZIZ;
    public final Long LIZJ;
    public final Float LIZLLL;

    public static final class Companion {
        public final KSerializer<CommentTimeInfo> serializer() {
            return C368790ERe.LIZ;
        }
    }

    public CommentTimeInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public CommentTimeInfo(int i, Long l, Float f, Long l2, Float f2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368790ERe.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = f;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = l2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = f2;
        }
    }
}
