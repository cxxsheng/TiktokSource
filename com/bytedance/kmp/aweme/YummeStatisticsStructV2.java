package com.bytedance.kmp.aweme;

import X.C0EAK;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class YummeStatisticsStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final Long LJFF;

    public static final class Companion {
        public final KSerializer<YummeStatisticsStructV2> serializer() {
            return C0EAK.LIZ;
        }
    }

    public YummeStatisticsStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public YummeStatisticsStructV2(int i, String str, Long l, Long l2, Long l3, Long l4, Long l5) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EAK.LIZIZ);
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
            this.LJFF = l5;
        }
    }
}
