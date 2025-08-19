package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C368740EQz;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class MixStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJIJIIJI;
    public final String LIZ;
    public final String LIZIZ;
    public final UrlModel LIZJ;
    public final UrlModel LIZLLL;
    public final MixStatusStructV2 LJ;
    public final MixStatisStructV2 LJFF;
    public final String LJI;
    public final UserStructV2 LJII;
    public final String LJIIIIZZ;
    public final ShareStructV2 LJIIIZ;
    public final Integer LJIIJ;
    public final Integer LJIIJJI;
    public final Integer LJIIL;
    public final Integer LJIILIIL;
    public final ChargeStrategyStructV2 LJIILJJIL;
    public final MixChargeStructV2 LJIILL;
    public final Integer LJIILLIIL;
    public final Integer LJIIZILJ;
    public final long[] LJIJ;
    public final Integer LJIJI;
    public final Integer LJIJJ;
    public final AutoMixAuthorInfo LJIJJLI;
    public final Long LJIL;
    public final Long LJJ;
    public final long[] LJJI;
    public final AwemeAnchorStructV2 LJJIFFI;
    public final String LJJII;
    public final Long LJJIII;
    public final Integer LJJIIJ;
    public final Integer LJJIIJZLJL;
    public final AwemeAnchorListStructV2 LJJIIZ;
    public final Boolean LJJIIZI;
    public final MixVipInfoStruct LJJIJ;

    public static final class Companion {
        public final KSerializer<MixStructV2> serializer() {
            return C368740EQz.LIZ;
        }
    }

    public MixStructV2() {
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
    }

    static {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        LJJIJIIJI = new KSerializer[]{null, null, new ContextualSerializer(orCreateKotlinClass, BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};
    }

    public MixStructV2(int i, int i2, String str, String str2, UrlModel urlModel, UrlModel urlModel2, MixStatusStructV2 mixStatusStructV2, MixStatisStructV2 mixStatisStructV2, String str3, UserStructV2 userStructV2, String str4, ShareStructV2 shareStructV2, Integer num, Integer num2, Integer num3, Integer num4, ChargeStrategyStructV2 chargeStrategyStructV2, MixChargeStructV2 mixChargeStructV2, Integer num5, Integer num6, long[] jArr, Integer num7, Integer num8, AutoMixAuthorInfo autoMixAuthorInfo, Long l, Long l2, long[] jArr2, AwemeAnchorStructV2 awemeAnchorStructV2, String str5, Long l3, Integer num9, Integer num10, AwemeAnchorListStructV2 awemeAnchorListStructV2, Boolean bool, MixVipInfoStruct mixVipInfoStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwArrayMissingFieldException(new int[]{i, i2}, new int[]{0, 0}, C368740EQz.LIZIZ);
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
            this.LIZJ = urlModel;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = urlModel2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = mixStatusStructV2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = mixStatisStructV2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str3;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = userStructV2;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str4;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = shareStructV2;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = num;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = num2;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = num3;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = num4;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = chargeStrategyStructV2;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = mixChargeStructV2;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = num5;
        }
        if ((131072 & i) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = num6;
        }
        if ((262144 & i) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = jArr;
        }
        if ((524288 & i) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = num7;
        }
        if ((1048576 & i) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = num8;
        }
        if ((2097152 & i) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = autoMixAuthorInfo;
        }
        if ((4194304 & i) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = l;
        }
        if ((8388608 & i) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = l2;
        }
        if ((16777216 & i) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = jArr2;
        }
        if ((33554432 & i) == 0) {
            this.LJJIFFI = null;
        } else {
            this.LJJIFFI = awemeAnchorStructV2;
        }
        if ((67108864 & i) == 0) {
            this.LJJII = null;
        } else {
            this.LJJII = str5;
        }
        if ((134217728 & i) == 0) {
            this.LJJIII = null;
        } else {
            this.LJJIII = l3;
        }
        if ((268435456 & i) == 0) {
            this.LJJIIJ = null;
        } else {
            this.LJJIIJ = num9;
        }
        if ((536870912 & i) == 0) {
            this.LJJIIJZLJL = null;
        } else {
            this.LJJIIJZLJL = num10;
        }
        if ((1073741824 & i) == 0) {
            this.LJJIIZ = null;
        } else {
            this.LJJIIZ = awemeAnchorListStructV2;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.LJJIIZI = null;
        } else {
            this.LJJIIZI = bool;
        }
        if ((i2 & 1) == 0) {
            this.LJJIJ = null;
        } else {
            this.LJJIJ = mixVipInfoStruct;
        }
    }
}
