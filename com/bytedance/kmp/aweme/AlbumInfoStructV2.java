package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0EA8;
import X.C2394391IhW;
import X.C364720EBn;
import X.C365930EGe;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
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
public final class AlbumInfoStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJJJZI;
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final List<String> LJFF;
    public final List<String> LJI;
    public final List<String> LJII;
    public final String LJIIIIZZ;
    public final Long LJIIIZ;
    public final UrlModel LJIIJ;
    public final List<ActorInfoStructV2> LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final Integer LJIILJJIL;
    public final List<LanguageInfoStructV2> LJIILL;
    public final Integer LJIILLIIL;
    public final Integer LJIIZILJ;
    public final String LJIJ;
    public final Long LJIJI;
    public final int[] LJIJJ;
    public final Integer LJIJJLI;
    public final Long LJIL;
    public final String LJJ;
    public final Integer LJJI;
    public final String LJJIFFI;
    public final String LJJII;
    public final String LJJIII;
    public final List<LVideoCoverStructV2> LJJIIJ;
    public final PayInfoV2 LJJIIJZLJL;
    public final Boolean LJJIIZ;
    public final InteractControlV2 LJJIIZI;
    public final XiguaGuideV2 LJJIJ;
    public final AlbumAdInfoV2 LJJIJIIJI;
    public final Long LJJIJIIJIL;
    public final String LJJIJIL;
    public final List<LVideoCoverStructV2> LJJIJL;
    public final List<LVideoCoverStructV2> LJJIJLIJ;
    public final List<LVideoCoverStructV2> LJJIL;
    public final ContentChargeStructV2 LJJIZ;
    public final EntertainmentProductStructV2 LJJJ;
    public final Integer LJJJI;
    public final Integer LJJJIL;
    public final Integer LJJJJ;
    public final Boolean LJJJJI;
    public final String LJJJJIZL;
    public final String LJJJJJ;
    public final String LJJJJJL;
    public final Integer LJJJJL;
    public final String LJJJJLI;
    public final List<String> LJJJJLL;
    public final List<ActorInfoStructV2> LJJJJZ;

    /* loaded from: classes54.dex */
    public static final class Companion {
        public final KSerializer<AlbumInfoStructV2> serializer() {
            return C2394391IhW.LIZ;
        }
    }

    public AlbumInfoStructV2() {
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
        this.LJJIL = null;
        this.LJJIZ = null;
        this.LJJJ = null;
        this.LJJJI = null;
        this.LJJJIL = null;
        this.LJJJJ = null;
        this.LJJJJI = null;
        this.LJJJJIZL = null;
        this.LJJJJJ = null;
        this.LJJJJJL = null;
        this.LJJJJL = null;
        this.LJJJJLI = null;
        this.LJJJJLL = null;
        this.LJJJJZ = null;
    }

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        C0EA8 c0ea8 = C0EA8.LIZ;
        C364720EBn c364720EBn = C364720EBn.LIZ;
        LJJJJZI = new KSerializer[]{null, null, null, null, null, new ArrayListSerializer(stringSerializer), new ArrayListSerializer(stringSerializer), new ArrayListSerializer(stringSerializer), null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), new ArrayListSerializer(c0ea8), null, null, null, new ArrayListSerializer(C365930EGe.LIZ), null, null, null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(c364720EBn), null, null, null, null, null, null, null, new ArrayListSerializer(c364720EBn), new ArrayListSerializer(c364720EBn), new ArrayListSerializer(c364720EBn), null, null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(stringSerializer), new ArrayListSerializer(c0ea8)};
    }

    public AlbumInfoStructV2(int i, int i2, String str, String str2, Integer num, Integer num2, Integer num3, List list, List list2, List list3, String str3, Long l, UrlModel urlModel, List list4, String str4, String str5, Integer num4, List list5, Integer num5, Integer num6, String str6, Long l2, int[] iArr, Integer num7, Long l3, String str7, Integer num8, String str8, String str9, String str10, List list6, PayInfoV2 payInfoV2, Boolean bool, InteractControlV2 interactControlV2, XiguaGuideV2 xiguaGuideV2, AlbumAdInfoV2 albumAdInfoV2, Long l4, String str11, List list7, List list8, List list9, ContentChargeStructV2 contentChargeStructV2, EntertainmentProductStructV2 entertainmentProductStructV2, Integer num9, Integer num10, Integer num11, Boolean bool2, String str12, String str13, String str14, Integer num12, String str15, List list10, List list11) {
        if (0 != 0) {
            PluginExceptionsKt.throwArrayMissingFieldException(new int[]{i, i2}, new int[]{0, 0}, C2394391IhW.LIZIZ);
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
            this.LIZLLL = num2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = list;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = list2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = list3;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str3;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = l;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = urlModel;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = list4;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = str4;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = str5;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = num4;
        }
        if ((i & 32768) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = list5;
        }
        if ((i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = num5;
        }
        if ((i & 131072) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = num6;
        }
        if ((i & 262144) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = str6;
        }
        if ((i & 524288) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = l2;
        }
        if ((1048576 & i) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = iArr;
        }
        if ((2097152 & i) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = num7;
        }
        if ((4194304 & i) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = l3;
        }
        if ((8388608 & i) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = str7;
        }
        if ((16777216 & i) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = num8;
        }
        if ((33554432 & i) == 0) {
            this.LJJIFFI = null;
        } else {
            this.LJJIFFI = str8;
        }
        if ((67108864 & i) == 0) {
            this.LJJII = null;
        } else {
            this.LJJII = str9;
        }
        if ((134217728 & i) == 0) {
            this.LJJIII = null;
        } else {
            this.LJJIII = str10;
        }
        if ((268435456 & i) == 0) {
            this.LJJIIJ = null;
        } else {
            this.LJJIIJ = list6;
        }
        if ((536870912 & i) == 0) {
            this.LJJIIJZLJL = null;
        } else {
            this.LJJIIJZLJL = payInfoV2;
        }
        if ((1073741824 & i) == 0) {
            this.LJJIIZ = null;
        } else {
            this.LJJIIZ = bool;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.LJJIIZI = null;
        } else {
            this.LJJIIZI = interactControlV2;
        }
        if ((i2 & 1) == 0) {
            this.LJJIJ = null;
        } else {
            this.LJJIJ = xiguaGuideV2;
        }
        if ((i2 & 2) == 0) {
            this.LJJIJIIJI = null;
        } else {
            this.LJJIJIIJI = albumAdInfoV2;
        }
        if ((i2 & 4) == 0) {
            this.LJJIJIIJIL = null;
        } else {
            this.LJJIJIIJIL = l4;
        }
        if ((i2 & 8) == 0) {
            this.LJJIJIL = null;
        } else {
            this.LJJIJIL = str11;
        }
        if ((i2 & 16) == 0) {
            this.LJJIJL = null;
        } else {
            this.LJJIJL = list7;
        }
        if ((i2 & 32) == 0) {
            this.LJJIJLIJ = null;
        } else {
            this.LJJIJLIJ = list8;
        }
        if ((i2 & 64) == 0) {
            this.LJJIL = null;
        } else {
            this.LJJIL = list9;
        }
        if ((i2 & 128) == 0) {
            this.LJJIZ = null;
        } else {
            this.LJJIZ = contentChargeStructV2;
        }
        if ((i2 & 256) == 0) {
            this.LJJJ = null;
        } else {
            this.LJJJ = entertainmentProductStructV2;
        }
        if ((i2 & 512) == 0) {
            this.LJJJI = null;
        } else {
            this.LJJJI = num9;
        }
        if ((i2 & 1024) == 0) {
            this.LJJJIL = null;
        } else {
            this.LJJJIL = num10;
        }
        if ((i2 & 2048) == 0) {
            this.LJJJJ = null;
        } else {
            this.LJJJJ = num11;
        }
        if ((i2 & 4096) == 0) {
            this.LJJJJI = null;
        } else {
            this.LJJJJI = bool2;
        }
        if ((i2 & 8192) == 0) {
            this.LJJJJIZL = null;
        } else {
            this.LJJJJIZL = str12;
        }
        if ((i2 & 16384) == 0) {
            this.LJJJJJ = null;
        } else {
            this.LJJJJJ = str13;
        }
        if ((i2 & 32768) == 0) {
            this.LJJJJJL = null;
        } else {
            this.LJJJJJL = str14;
        }
        if ((i2 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJJJJL = null;
        } else {
            this.LJJJJL = num12;
        }
        if ((i2 & 131072) == 0) {
            this.LJJJJLI = null;
        } else {
            this.LJJJJLI = str15;
        }
        if ((i2 & 262144) == 0) {
            this.LJJJJLL = null;
        } else {
            this.LJJJJLL = list10;
        }
        if ((i2 & 524288) == 0) {
            this.LJJJJZ = null;
        } else {
            this.LJJJJZ = list11;
        }
    }
}
