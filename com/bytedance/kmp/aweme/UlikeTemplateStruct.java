package com.bytedance.kmp.aweme;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes50.dex */
public final class UlikeTemplateStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJIL;
    public final Long LIZ;
    public final UserStructV2 LIZIZ;
    public final MusicStructV2 LIZJ;
    public final VideoStructV2 LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Integer LJI;
    public final Long LJII;
    public final String LJIIIIZZ;
    public final Boolean LJIIIZ;
    public final String LJIIJ;
    public final Long LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final List<String> LJIILLIIL;
    public final Long LJIIZILJ;
    public final Long LJIJ;
    public final String LJIJI;
    public final Integer LJIJJ;
    public final String LJIJJLI;
    public final Integer LJIL;
    public final Long LJJ;
    public final List<String> LJJI;
    public final Long LJJIFFI;
    public final DynamicSlotsConfig LJJII;
    public final Integer LJJIII;
    public final String LJJIIJ;
    public final String LJJIIJZLJL;
    public final Integer LJJIIZ;
    public final String LJJIIZI;
    public final Long LJJIJ;
    public final String LJJIJIIJI;
    public final List<String> LJJIJIIJIL;
    public final Long LJJIJIL;
    public final String LJJIJL;
    public final String LJJIJLIJ;

    /* loaded from: classes54.dex */
    public static final class Companion {
        public final KSerializer<UlikeTemplateStruct> serializer() {
            return UlikeTemplateStruct$$serializer.LIZ;
        }
    }

    public UlikeTemplateStruct() {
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
        this.LJJIIZI = null;
        this.LJJIJ = null;
        this.LJJIJIIJI = null;
        this.LJJIJIIJIL = null;
        this.LJJIJIL = null;
        this.LJJIJL = null;
        this.LJJIJLIJ = null;
    }

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LJJIL = new KSerializer[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(stringSerializer), null, null, null, null, null, null, null, new ArrayListSerializer(stringSerializer), null, null, null, null, null, null, null, null, null, new ArrayListSerializer(stringSerializer), null, null, null};
    }

    public /* synthetic */ UlikeTemplateStruct(int i, int i2, Long l, UserStructV2 userStructV2, MusicStructV2 musicStructV2, VideoStructV2 videoStructV2, String str, String str2, Integer num, Long l2, String str3, Boolean bool, String str4, Long l3, String str5, String str6, String str7, String str8, List list, Long l4, Long l5, String str9, Integer num2, String str10, Integer num3, Long l6, List list2, Long l7, DynamicSlotsConfig dynamicSlotsConfig, Integer num4, String str11, String str12, Integer num5, String str13, Long l8, String str14, List list3, Long l9, String str15, String str16) {
        if (0 != 0) {
            PluginExceptionsKt.throwArrayMissingFieldException(new int[]{i, i2}, new int[]{0, 0}, UlikeTemplateStruct$$serializer.LIZ.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = userStructV2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = musicStructV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = videoStructV2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = num;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = l2;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str3;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = bool;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = str4;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = l3;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = str5;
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
            this.LJIILLIIL = list;
        }
        if ((131072 & i) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = l4;
        }
        if ((262144 & i) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = l5;
        }
        if ((524288 & i) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = str9;
        }
        if ((1048576 & i) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = num2;
        }
        if ((2097152 & i) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = str10;
        }
        if ((4194304 & i) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = num3;
        }
        if ((8388608 & i) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = l6;
        }
        if ((16777216 & i) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = list2;
        }
        if ((33554432 & i) == 0) {
            this.LJJIFFI = null;
        } else {
            this.LJJIFFI = l7;
        }
        if ((67108864 & i) == 0) {
            this.LJJII = null;
        } else {
            this.LJJII = dynamicSlotsConfig;
        }
        if ((134217728 & i) == 0) {
            this.LJJIII = null;
        } else {
            this.LJJIII = num4;
        }
        if ((268435456 & i) == 0) {
            this.LJJIIJ = null;
        } else {
            this.LJJIIJ = str11;
        }
        if ((536870912 & i) == 0) {
            this.LJJIIJZLJL = null;
        } else {
            this.LJJIIJZLJL = str12;
        }
        if ((1073741824 & i) == 0) {
            this.LJJIIZ = null;
        } else {
            this.LJJIIZ = num5;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.LJJIIZI = null;
        } else {
            this.LJJIIZI = str13;
        }
        if ((i2 & 1) == 0) {
            this.LJJIJ = null;
        } else {
            this.LJJIJ = l8;
        }
        if ((i2 & 2) == 0) {
            this.LJJIJIIJI = null;
        } else {
            this.LJJIJIIJI = str14;
        }
        if ((i2 & 4) == 0) {
            this.LJJIJIIJIL = null;
        } else {
            this.LJJIJIIJIL = list3;
        }
        if ((i2 & 8) == 0) {
            this.LJJIJIL = null;
        } else {
            this.LJJIJIL = l9;
        }
        if ((i2 & 16) == 0) {
            this.LJJIJL = null;
        } else {
            this.LJJIJL = str15;
        }
        if ((i2 & 32) == 0) {
            this.LJJIJLIJ = null;
        } else {
            this.LJJIJLIJ = str16;
        }
    }
}
