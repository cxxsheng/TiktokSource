package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C2394291IhM;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes50.dex */
public final class RoomStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJIIZI;
    public final String LIZ;
    public final Long LIZIZ;
    public final Integer LIZJ;
    public final UserStructV2 LIZLLL;
    public final String LJ;
    public final Integer LJFF;
    public final Long LJI;
    public final Long LJII;
    public final Long LJIIIIZZ;
    public final StreamUrlStructV2 LJIIIZ;
    public final ShareStructV2 LJIIJ;
    public final Integer LJIIJJI;
    public final Integer LJIIL;
    public final Integer LJIILIIL;
    public final Boolean LJIILJJIL;
    public final UrlModel LJIILL;
    public final UrlModel LJIILLIIL;
    public final String LJIIZILJ;
    public final StreamUrlStructV2 LJIJ;
    public final UrlModel LJIJI;
    public final String LJIJJ;
    public final String LJIJJLI;
    public final Double LJIL;
    public final Double LJJ;
    public final Integer LJJI;
    public final Integer LJJIFFI;
    public final Integer LJJII;
    public final Boolean LJJIII;
    public final Boolean LJJIIJ;
    public final TVStationRoomStruct LJJIIJZLJL;
    public final String LJJIIZ;

    /* loaded from: classes54.dex */
    public static final class Companion {
        public final KSerializer<RoomStructV2> serializer() {
            return C2394291IhM.LIZ;
        }
    }

    public RoomStructV2() {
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
        this.LJJIIJ = null;
        this.LJJIIJZLJL = null;
        this.LJJIIZ = null;
    }

    static {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        LJJIIZI = new KSerializer[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new ContextualSerializer(orCreateKotlinClass, BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, null, null, null, null, null, null, null};
    }

    public RoomStructV2(int i, String str, Long l, Integer num, UserStructV2 userStructV2, String str2, Integer num2, Long l2, Long l3, Long l4, StreamUrlStructV2 streamUrlStructV2, ShareStructV2 shareStructV2, Integer num3, Integer num4, Integer num5, Boolean bool, UrlModel urlModel, UrlModel urlModel2, String str3, StreamUrlStructV2 streamUrlStructV22, UrlModel urlModel3, String str4, String str5, Double d, Double d2, Integer num6, Integer num7, Integer num8, Boolean bool2, Boolean bool3, TVStationRoomStruct tVStationRoomStruct, String str6) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C2394291IhM.LIZIZ);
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
            this.LIZJ = num;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = userStructV2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = l2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = l3;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = l4;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = streamUrlStructV2;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = shareStructV2;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = num3;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = num4;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = num5;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = bool;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = urlModel;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = urlModel2;
        }
        if ((131072 & i) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = str3;
        }
        if ((262144 & i) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = streamUrlStructV22;
        }
        if ((524288 & i) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = urlModel3;
        }
        if ((1048576 & i) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = str4;
        }
        if ((2097152 & i) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = str5;
        }
        if ((4194304 & i) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = d;
        }
        if ((8388608 & i) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = d2;
        }
        if ((16777216 & i) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = num6;
        }
        if ((33554432 & i) == 0) {
            this.LJJIFFI = null;
        } else {
            this.LJJIFFI = num7;
        }
        if ((67108864 & i) == 0) {
            this.LJJII = null;
        } else {
            this.LJJII = num8;
        }
        if ((134217728 & i) == 0) {
            this.LJJIII = null;
        } else {
            this.LJJIII = bool2;
        }
        if ((268435456 & i) == 0) {
            this.LJJIIJ = null;
        } else {
            this.LJJIIJ = bool3;
        }
        if ((536870912 & i) == 0) {
            this.LJJIIJZLJL = null;
        } else {
            this.LJJIIJZLJL = tVStationRoomStruct;
        }
        if ((i & 1073741824) == 0) {
            this.LJJIIZ = null;
        } else {
            this.LJJIIZ = str6;
        }
    }
}
