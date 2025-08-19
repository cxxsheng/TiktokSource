package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0EOB;
import X.C2394381IhV;
import X.C364720EBn;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes50.dex */
public final class EpisodeInfoStructNewV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJIJIIJIL;
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final UrlModel LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final Integer LJI;
    public final String LJII;
    public final Long LJIIIIZZ;
    public final Integer LJIIIZ;
    public final String LJIIJ;
    public final List<LVideoCoverStructV2> LJIIJJI;
    public final Integer LJIIL;
    public final PayInfoV2 LJIILIIL;
    public final Boolean LJIILJJIL;
    public final InteractControlV2 LJIILL;
    public final XiguaGuideV2 LJIILLIIL;
    public final String LJIIZILJ;
    public final Integer LJIJ;
    public final Long LJIJI;
    public final LVideoEntranceDataV2 LJIJJ;
    public final Integer LJIJJLI;
    public final List<LVideoCoverStructV2> LJIL;
    public final List<LVideoCoverStructV2> LJJ;
    public final List<LVideoCoverStructV2> LJJI;
    public final ContentChargeStructV2 LJJIFFI;
    public final EntertainmentProductStructV2 LJJII;
    public final Integer LJJIII;
    public final Long LJJIIJ;
    public final Long LJJIIJZLJL;
    public final Long LJJIIZ;
    public final EpisodeTitleV2 LJJIIZI;
    public final List<EpisodeHighlightV2> LJJIJ;
    public final WaterMarkInfoV2 LJJIJIIJI;

    /* loaded from: classes54.dex */
    public static final class Companion {
        public final KSerializer<EpisodeInfoStructNewV2> serializer() {
            return C2394381IhV.LIZ;
        }
    }

    public EpisodeInfoStructNewV2() {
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
    }

    static {
        C364720EBn c364720EBn = C364720EBn.LIZ;
        LJJIJIIJIL = new KSerializer[]{null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null, null, null, null, null, null, new ArrayListSerializer(c364720EBn), null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(c364720EBn), new ArrayListSerializer(c364720EBn), new ArrayListSerializer(c364720EBn), null, null, null, null, null, null, null, new ArrayListSerializer(C0EOB.LIZ), null};
    }

    public EpisodeInfoStructNewV2(int i, int i2, String str, String str2, Integer num, UrlModel urlModel, Long l, Long l2, Integer num2, String str3, Long l3, Integer num3, String str4, List list, Integer num4, PayInfoV2 payInfoV2, Boolean bool, InteractControlV2 interactControlV2, XiguaGuideV2 xiguaGuideV2, String str5, Integer num5, Long l4, LVideoEntranceDataV2 lVideoEntranceDataV2, Integer num6, List list2, List list3, List list4, ContentChargeStructV2 contentChargeStructV2, EntertainmentProductStructV2 entertainmentProductStructV2, Integer num7, Long l5, Long l6, Long l7, EpisodeTitleV2 episodeTitleV2, List list5, WaterMarkInfoV2 waterMarkInfoV2) {
        if (0 != 0 && (true | false)) {
            PluginExceptionsKt.throwArrayMissingFieldException(new int[]{i, i2}, new int[]{0, 0}, C2394381IhV.LIZIZ);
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
            this.LIZJ = num;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = urlModel;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = l;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = l2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = num2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str3;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = l3;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = num3;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = str4;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = list;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = num4;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = payInfoV2;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = bool;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = interactControlV2;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = xiguaGuideV2;
        }
        if ((131072 & i) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = str5;
        }
        if ((262144 & i) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = num5;
        }
        if ((524288 & i) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = l4;
        }
        if ((1048576 & i) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = lVideoEntranceDataV2;
        }
        if ((2097152 & i) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = num6;
        }
        if ((4194304 & i) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = list2;
        }
        if ((8388608 & i) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = list3;
        }
        if ((16777216 & i) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = list4;
        }
        if ((33554432 & i) == 0) {
            this.LJJIFFI = null;
        } else {
            this.LJJIFFI = contentChargeStructV2;
        }
        if ((67108864 & i) == 0) {
            this.LJJII = null;
        } else {
            this.LJJII = entertainmentProductStructV2;
        }
        if ((134217728 & i) == 0) {
            this.LJJIII = null;
        } else {
            this.LJJIII = num7;
        }
        if ((268435456 & i) == 0) {
            this.LJJIIJ = null;
        } else {
            this.LJJIIJ = l5;
        }
        if ((536870912 & i) == 0) {
            this.LJJIIJZLJL = null;
        } else {
            this.LJJIIJZLJL = l6;
        }
        if ((1073741824 & i) == 0) {
            this.LJJIIZ = null;
        } else {
            this.LJJIIZ = l7;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.LJJIIZI = null;
        } else {
            this.LJJIIZI = episodeTitleV2;
        }
        if ((i2 & 1) == 0) {
            this.LJJIJ = null;
        } else {
            this.LJJIJ = list5;
        }
        if ((i2 & 2) == 0) {
            this.LJJIJIIJI = null;
        } else {
            this.LJJIJIIJI = waterMarkInfoV2;
        }
    }
}
