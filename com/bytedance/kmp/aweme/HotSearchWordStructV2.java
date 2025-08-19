package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0E86;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class HotSearchWordStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIL = {null, null, null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};
    public final String LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final UrlModel LJFF;
    public final String LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final Boolean LJIIJJI;
    public final String LJIIL;
    public final Integer LJIILIIL;
    public final Integer LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final Long LJIIZILJ;
    public final List<HotSearchWordStructV2> LJIJ;
    public final HotWordGuideInfoStructV2 LJIJI;
    public final Long LJIJJ;
    public final String LJIJJLI;

    public static final class Companion {
        public final KSerializer<HotSearchWordStructV2> serializer() {
            return C0E86.LIZ;
        }
    }

    public HotSearchWordStructV2() {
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
    }

    public HotSearchWordStructV2(int i, String str, Integer num, Integer num2, String str2, String str3, UrlModel urlModel, String str4, Integer num3, Integer num4, String str5, String str6, Boolean bool, String str7, Integer num5, Integer num6, String str8, String str9, Long l, List list, HotWordGuideInfoStructV2 hotWordGuideInfoStructV2, Long l2, String str10) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E86.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = urlModel;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str4;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = num3;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = num4;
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
            this.LJIIJJI = bool;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = str7;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = num5;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = num6;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = str8;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = str9;
        }
        if ((131072 & i) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = l;
        }
        if ((262144 & i) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = list;
        }
        if ((524288 & i) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = hotWordGuideInfoStructV2;
        }
        if ((1048576 & i) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = l2;
        }
        if ((i & 2097152) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = str10;
        }
    }
}
