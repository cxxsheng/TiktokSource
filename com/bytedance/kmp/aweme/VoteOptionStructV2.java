package com.bytedance.kmp.aweme;

import X.C958250aw0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes17.dex */
public final class VoteOptionStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;
    public final String LIZLLL;

    public static final class Companion {
        public final KSerializer<VoteOptionStructV2> serializer() {
            return C958250aw0.LIZ;
        }
    }

    public VoteOptionStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public VoteOptionStructV2(int i, Long l, Long l2, String str, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C958250aw0.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = l2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
    }
}
