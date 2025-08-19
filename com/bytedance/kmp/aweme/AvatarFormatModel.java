package com.bytedance.kmp.aweme;

import X.C958150avq;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes17.dex */
public final class AvatarFormatModel {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final Long LIZIZ;
    public final Boolean LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final String LJFF;

    public static final class Companion {
        public final KSerializer<AvatarFormatModel> serializer() {
            return C958150avq.LIZ;
        }
    }

    public AvatarFormatModel() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public AvatarFormatModel(int i, Long l, Long l2, Boolean bool, Long l3, Long l4, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C958150avq.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = l3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = l4;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str;
        }
    }
}
