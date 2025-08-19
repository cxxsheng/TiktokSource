package com.bytedance.kmp.aweme;

import X.C0EGR;
import X.C0EKS;
import X.C0EMA;
import X.C0EOW;
import X.C0EOX;
import X.C0EOY;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LiveProductStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJIIZI;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final Integer LJII;
    public final String LJIIIIZZ;
    public final Integer LJIIIZ;
    public final String LJIIJ;
    public final List<PlatformCampaignTagInfo> LJIIJJI;
    public final List<ProductTag> LJIIL;
    public final String LJIILIIL;
    public final Long LJIILJJIL;
    public final Long LJIILL;
    public final String LJIILLIIL;
    public final Boolean LJIIZILJ;
    public final String LJIJ;
    public final List<HighlightPosition> LJIJI;
    public final RawMapStruct LJIJJ;
    public final String LJIJJLI;
    public final List<LiveProductTagInfo> LJIL;
    public final List<LiveProductTagInfo> LJJ;
    public final MainImageTag LJJI;
    public final CommonTextStruct LJJIFFI;
    public final String LJJII;
    public final CommonTextStruct LJJIII;
    public final CommonTextStruct LJJIIJ;
    public final GoodsDebugInfo LJJIIJZLJL;
    public final List<CommonTextStruct> LJJIIZ;

    public static final class Companion {
        public final KSerializer<LiveProductStruct> serializer() {
            return C0EOX.LIZ;
        }
    }

    public LiveProductStruct() {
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
        C0EKS c0eks = C0EKS.LIZ;
        LJJIIZI = new KSerializer[]{null, null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(C0EOY.LIZ), new ArrayListSerializer(C0EOW.LIZ), null, null, null, null, null, null, new ArrayListSerializer(C0EGR.LIZ), null, null, new ArrayListSerializer(c0eks), new ArrayListSerializer(c0eks), null, null, null, null, null, null, new ArrayListSerializer(C0EMA.LIZ)};
    }

    public LiveProductStruct(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, String str8, Integer num2, String str9, List list, List list2, String str10, Long l, Long l2, String str11, Boolean bool, String str12, List list3, RawMapStruct rawMapStruct, String str13, List list4, List list5, MainImageTag mainImageTag, CommonTextStruct commonTextStruct, String str14, CommonTextStruct commonTextStruct2, CommonTextStruct commonTextStruct3, GoodsDebugInfo goodsDebugInfo, List list6) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EOX.LIZIZ);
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
            this.LIZLLL = str4;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str5;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str6;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str7;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = num;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str8;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = num2;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = str9;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = list;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = list2;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = str10;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = l;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = l2;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = str11;
        }
        if ((131072 & i) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = bool;
        }
        if ((262144 & i) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = str12;
        }
        if ((524288 & i) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = list3;
        }
        if ((1048576 & i) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = rawMapStruct;
        }
        if ((2097152 & i) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = str13;
        }
        if ((4194304 & i) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = list4;
        }
        if ((8388608 & i) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = list5;
        }
        if ((16777216 & i) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = mainImageTag;
        }
        if ((33554432 & i) == 0) {
            this.LJJIFFI = null;
        } else {
            this.LJJIFFI = commonTextStruct;
        }
        if ((67108864 & i) == 0) {
            this.LJJII = null;
        } else {
            this.LJJII = str14;
        }
        if ((134217728 & i) == 0) {
            this.LJJIII = null;
        } else {
            this.LJJIII = commonTextStruct2;
        }
        if ((268435456 & i) == 0) {
            this.LJJIIJ = null;
        } else {
            this.LJJIIJ = commonTextStruct3;
        }
        if ((536870912 & i) == 0) {
            this.LJJIIJZLJL = null;
        } else {
            this.LJJIIJZLJL = goodsDebugInfo;
        }
        if ((i & 1073741824) == 0) {
            this.LJJIIZ = null;
        } else {
            this.LJJIIZ = list6;
        }
    }
}
