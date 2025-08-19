package com.bytedance.kmp.aweme;

import X.C2394311IhO;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes50.dex */
public final class CommonCommentStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJI = {null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(TextExtraStructV2$$serializer.LIZ), null, null, null, null, null, null, null, null, null, null, null, null, null};
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final RelativeUserStructV2 LJI;
    public final String LJII;
    public final Integer LJIIIIZZ;
    public final List<CommonCommentStructV2> LJIIIZ;
    public final List<TextExtraStructV2> LJIIJ;
    public final String LJIIJJI;
    public final Long LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final Boolean LJIILLIIL;
    public final Integer LJIIZILJ;
    public final Integer LJIJ;
    public final Boolean LJIJI;
    public final Boolean LJIJJ;
    public final String LJIJJLI;
    public final String LJIL;
    public final String LJJ;

    /* loaded from: classes54.dex */
    public static final class Companion {
        public final KSerializer<CommonCommentStructV2> serializer() {
            return C2394311IhO.LIZ;
        }
    }

    public CommonCommentStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LJIILLIIL = null;
        this.LJIIZILJ = null;
        this.LJIJ = null;
        this.LJIJI = null;
        this.LJIJJ = null;
        this.LJIJJLI = null;
        this.LJIL = null;
        this.LJJ = null;
    }

    public CommonCommentStructV2(int i, String str, String str2, String str3, Long l, Integer num, Integer num2, RelativeUserStructV2 relativeUserStructV2, String str4, Integer num3, List list, List list2, String str5, Long l2, String str6, String str7, String str8, Boolean bool, Integer num4, Integer num5, Boolean bool2, Boolean bool3, String str9, String str10, String str11) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C2394311IhO.LIZIZ);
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
            this.LIZJ = str3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = l;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = relativeUserStructV2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str4;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = num3;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = list;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = list2;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = str5;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = l2;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = str6;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = str7;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = str8;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = bool;
        }
        if ((131072 & i) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = num4;
        }
        if ((262144 & i) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = num5;
        }
        if ((524288 & i) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = bool2;
        }
        if ((1048576 & i) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = bool3;
        }
        if ((2097152 & i) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = str9;
        }
        if ((4194304 & i) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = str10;
        }
        if ((i & 8388608) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = str11;
        }
    }
}
