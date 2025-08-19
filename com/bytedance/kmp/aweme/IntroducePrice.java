package com.bytedance.kmp.aweme;

import X.C367120EKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class IntroducePrice {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final Integer LIZIZ;
    public final Boolean LIZJ;
    public final Long LIZLLL;
    public final String LJ;
    public final RawMapStruct LJFF;

    public static final class Companion {
        public final KSerializer<IntroducePrice> serializer() {
            return C367120EKt.LIZ;
        }
    }

    public IntroducePrice() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public IntroducePrice(int i, Long l, Integer num, Boolean bool, Long l2, String str, RawMapStruct rawMapStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367120EKt.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = l2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = rawMapStruct;
        }
    }
}
