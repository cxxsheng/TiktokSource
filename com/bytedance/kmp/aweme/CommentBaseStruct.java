package com.bytedance.kmp.aweme;

import X.C0END;
import X.C2394321IhP;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes50.dex */
public final class CommentBaseStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJIIJ = {null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(TextExtraStructV2$$serializer.LIZ), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(C0END.LIZ)};
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final UserBaseStruct LJI;
    public final String LJII;
    public final Integer LJIIIIZZ;
    public final List<CommentBaseStruct> LJIIIZ;
    public final List<TextExtraStructV2> LJIIJ;
    public final String LJIIJJI;
    public final Integer LJIIL;
    public final RelationDynamicLableStructV2 LJIILIIL;
    public final String LJIILJJIL;
    public final Long LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;
    public final String LJIJ;
    public final Boolean LJIJI;
    public final IMStickerStruct LJIJJ;
    public final Integer LJIJJLI;
    public final Boolean LJIL;
    public final AwemeBaseStruct LJJ;
    public final Integer LJJI;
    public final AwemeBaseStruct LJJIFFI;
    public final Boolean LJJII;
    public final List<TextMusicInfo> LJJIII;

    /* loaded from: classes54.dex */
    public static final class Companion {
        public final KSerializer<CommentBaseStruct> serializer() {
            return C2394321IhP.LIZ;
        }
    }

    public CommentBaseStruct() {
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
        this.LJJI = null;
        this.LJJIFFI = null;
        this.LJJII = null;
        this.LJJIII = null;
    }

    public CommentBaseStruct(int i, String str, String str2, String str3, Long l, Integer num, Integer num2, UserBaseStruct userBaseStruct, String str4, Integer num3, List list, List list2, String str5, Integer num4, RelationDynamicLableStructV2 relationDynamicLableStructV2, String str6, Long l2, String str7, String str8, String str9, Boolean bool, IMStickerStruct iMStickerStruct, Integer num5, Boolean bool2, AwemeBaseStruct awemeBaseStruct, Integer num6, AwemeBaseStruct awemeBaseStruct2, Boolean bool3, List list3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C2394321IhP.LIZIZ);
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
            this.LJI = userBaseStruct;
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
            this.LJIIL = num4;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = relationDynamicLableStructV2;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = str6;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = l2;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = str7;
        }
        if ((131072 & i) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = str8;
        }
        if ((262144 & i) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = str9;
        }
        if ((524288 & i) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = bool;
        }
        if ((1048576 & i) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = iMStickerStruct;
        }
        if ((2097152 & i) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = num5;
        }
        if ((4194304 & i) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = bool2;
        }
        if ((8388608 & i) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = awemeBaseStruct;
        }
        if ((16777216 & i) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = num6;
        }
        if ((33554432 & i) == 0) {
            this.LJJIFFI = null;
        } else {
            this.LJJIFFI = awemeBaseStruct2;
        }
        if ((67108864 & i) == 0) {
            this.LJJII = null;
        } else {
            this.LJJII = bool3;
        }
        if ((i & 134217728) == 0) {
            this.LJJIII = null;
        } else {
            this.LJJIII = list3;
        }
    }
}
