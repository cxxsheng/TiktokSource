package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C962060b29;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes17.dex */
public final class FlashMobInfoStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJI;
    public final String LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final List<UrlModel> LIZLLL;
    public final Long LJ;
    public final String LJFF;
    public final String LJI;
    public final Integer LJII;
    public final String LJIIIIZZ;
    public final Boolean LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final UrlModel LJIIL;
    public final Boolean LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final PitayaRedPacketStructV2 LJIILLIIL;
    public final String LJIIZILJ;
    public final Boolean LJIJ;
    public final Long LJIJI;
    public final Long LJIJJ;
    public final String LJIJJLI;
    public final String LJIL;
    public final String LJJ;

    public static final class Companion {
        public final KSerializer<FlashMobInfoStructV2> serializer() {
            return C962060b29.LIZ;
        }
    }

    public FlashMobInfoStructV2() {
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

    static {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        LJJI = new KSerializer[]{null, null, null, new ArrayListSerializer(new ContextualSerializer(orCreateKotlinClass, c0e83, new KSerializer[0])), null, null, null, null, null, null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, null, null, null, null, null, null, null};
    }

    public FlashMobInfoStructV2(int i, String str, String str2, Long l, List list, Long l2, String str3, String str4, Integer num, String str5, Boolean bool, String str6, String str7, UrlModel urlModel, Boolean bool2, String str8, String str9, PitayaRedPacketStructV2 pitayaRedPacketStructV2, String str10, Boolean bool3, Long l3, Long l4, String str11, String str12, String str13) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C962060b29.LIZIZ);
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
            this.LIZJ = l;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = l2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str3;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str4;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = num;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str5;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = bool;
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
            this.LJIIL = urlModel;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = bool2;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = str8;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = str9;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = pitayaRedPacketStructV2;
        }
        if ((131072 & i) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = str10;
        }
        if ((262144 & i) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = bool3;
        }
        if ((524288 & i) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = l3;
        }
        if ((1048576 & i) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = l4;
        }
        if ((2097152 & i) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = str11;
        }
        if ((4194304 & i) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = str12;
        }
        if ((i & 8388608) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = str13;
        }
    }
}
