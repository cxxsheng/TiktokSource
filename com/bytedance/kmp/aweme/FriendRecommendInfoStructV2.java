package com.bytedance.kmp.aweme;

import X.C0E9C;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FriendRecommendInfoStructV2 {
    public static final Companion Companion = new Companion();
    public final Double LIZ;
    public final Double LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;
    public final String LJ;
    public final Integer LJFF;

    public static final class Companion {
        public final KSerializer<FriendRecommendInfoStructV2> serializer() {
            return C0E9C.LIZ;
        }
    }

    public FriendRecommendInfoStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public FriendRecommendInfoStructV2(int i, Double d, Double d2, String str, Long l, String str2, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E9C.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = d;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = d2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = l;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num;
        }
    }
}
