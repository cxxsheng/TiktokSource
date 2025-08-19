package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0E9B;
import X.C2394201IhD;
import X.C2401031IsE;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes50.dex */
public final class TrendsInfoV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJIIJZLJL = {null, null, null, null, new ArrayListSerializer(C2394201IhD.LIZ), null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null, new ArrayListSerializer(C2401031IsE.LIZ), new ArrayListSerializer(C0E9B.LIZ), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};
    public final Long LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final Integer LIZLLL;
    public final List<TrendsMaterialV2> LJ;
    public final String LJFF;
    public final String LJI;
    public final List<String> LJII;
    public final Integer LJIIIIZZ;
    public final List<MusicStructV2> LJIIIZ;
    public final List<UnifiedMusicGroupStructV2> LJIIJ;
    public final UrlModel LJIIJJI;
    public final Long LJIIL;
    public final Long LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;
    public final ShareStructV2 LJIJ;
    public final String LJIJI;
    public final HotTrendsLabelStructV2 LJIJJ;
    public final Boolean LJIJJLI;
    public final Boolean LJIL;
    public final Long LJJ;
    public final Long LJJI;
    public final String LJJIFFI;
    public final CollectTrendsV2 LJJII;
    public final String LJJIII;
    public final String LJJIIJ;

    /* loaded from: classes54.dex */
    public static final class Companion {
        public final KSerializer<TrendsInfoV2> serializer() {
            return TrendsInfoV2$$serializer.LIZ;
        }
    }

    public TrendsInfoV2() {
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
    }

    public /* synthetic */ TrendsInfoV2(int i, Long l, String str, Long l2, Integer num, List list, String str2, String str3, List list2, Integer num2, List list3, List list4, UrlModel urlModel, Long l3, Long l4, String str4, String str5, String str6, String str7, ShareStructV2 shareStructV2, String str8, HotTrendsLabelStructV2 hotTrendsLabelStructV2, Boolean bool, Boolean bool2, Long l5, Long l6, String str9, CollectTrendsV2 collectTrendsV2, String str10, String str11) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, TrendsInfoV2$$serializer.LIZ.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = l2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = list;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str3;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = list2;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = num2;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = list3;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = list4;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = urlModel;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = l3;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = l4;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = str4;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = str5;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = str6;
        }
        if ((131072 & i) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = str7;
        }
        if ((262144 & i) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = shareStructV2;
        }
        if ((524288 & i) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = str8;
        }
        if ((1048576 & i) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = hotTrendsLabelStructV2;
        }
        if ((2097152 & i) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = bool;
        }
        if ((4194304 & i) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = bool2;
        }
        if ((8388608 & i) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = l5;
        }
        if ((16777216 & i) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = l6;
        }
        if ((33554432 & i) == 0) {
            this.LJJIFFI = null;
        } else {
            this.LJJIFFI = str9;
        }
        if ((67108864 & i) == 0) {
            this.LJJII = null;
        } else {
            this.LJJII = collectTrendsV2;
        }
        if ((134217728 & i) == 0) {
            this.LJJIII = null;
        } else {
            this.LJJIII = str10;
        }
        if ((i & 268435456) == 0) {
            this.LJJIIJ = null;
        } else {
            this.LJJIIJ = str11;
        }
    }
}
