package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C368610EQm;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class MarketingCouponStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJIFFI = {null, null, null, null, null, null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Long LJFF;
    public final Boolean LJI;
    public final String LJII;
    public final UrlModel LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final Boolean LJIILJJIL;
    public final RawMapStruct LJIILL;
    public final String LJIILLIIL;
    public final RawMapStruct LJIIZILJ;
    public final PoiEntryStruct LJIJ;
    public final Integer LJIJI;
    public final PriceCouponTextStruct LJIJJ;
    public final Integer LJIJJLI;
    public final String LJIL;
    public final String LJJ;
    public final String LJJI;

    public static final class Companion {
        public final KSerializer<MarketingCouponStruct> serializer() {
            return C368610EQm.LIZ;
        }
    }

    public MarketingCouponStruct() {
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
    }

    public MarketingCouponStruct(int i, String str, String str2, String str3, Integer num, Integer num2, Long l, Boolean bool, String str4, UrlModel urlModel, String str5, String str6, String str7, String str8, String str9, Boolean bool2, RawMapStruct rawMapStruct, String str10, RawMapStruct rawMapStruct2, PoiEntryStruct poiEntryStruct, Integer num3, PriceCouponTextStruct priceCouponTextStruct, Integer num4, String str11, String str12, String str13) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368610EQm.LIZIZ);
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
            this.LIZLLL = num;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = l;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = bool;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str4;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = urlModel;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str5;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = str6;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = str7;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = str8;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = str9;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = bool2;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = rawMapStruct;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = str10;
        }
        if ((131072 & i) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = rawMapStruct2;
        }
        if ((262144 & i) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = poiEntryStruct;
        }
        if ((524288 & i) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = num3;
        }
        if ((1048576 & i) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = priceCouponTextStruct;
        }
        if ((2097152 & i) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = num4;
        }
        if ((4194304 & i) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = str11;
        }
        if ((8388608 & i) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = str12;
        }
        if ((i & ViewCompat.MEASURED_STATE_TOO_SMALL) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = str13;
        }
    }
}
