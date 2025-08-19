package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0EOF;
import X.C2394221IhF;
import X.C2394371IhU;
import X.C958280aw3;
import X.C960960b0N;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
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
/* loaded from: classes50.dex */
public final class VideoStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJLL;
    public final UrlModel LIZ;
    public final UrlModel LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final UrlModel LJ;
    public final UrlModel LJFF;
    public final String LJI;
    public final UrlModel LJII;
    public final Boolean LJIIIIZZ;
    public final UrlModel LJIIIZ;
    public final List<BitRateStructV2> LJIIJ;
    public final UrlModel LJIIJJI;
    public final Integer LJIIL;
    public final UrlModel LJIILIIL;
    public final Boolean LJIILJJIL;
    public final UrlModel LJIILL;
    public final Integer LJIILLIIL;
    public final UrlModel LJIIZILJ;
    public final UrlModel LJIJ;
    public final UrlModel LJIJI;
    public final Long LJIJJ;
    public final Integer LJIJJLI;
    public final String LJIL;
    public final Boolean LJJ;
    public final String LJJI;
    public final PlayTokenAuthStructV2 LJJIFFI;
    public final UrlModel LJJII;
    public final Integer LJJIII;
    public final List<BigThumbV2> LJJIIJ;
    public final String LJJIIJZLJL;
    public final UrlModel LJJIIZ;
    public final UrlModel LJJIIZI;
    public final Integer LJJIJ;
    public final AudioStructV2 LJJIJIIJI;
    public final UrlModel LJJIJIIJIL;
    public final Integer LJJIJIL;
    public final String LJJIJL;
    public final UrlModel LJJIJLIJ;
    public final UrlModel LJJIL;
    public final UrlModel LJJIZ;
    public final List<BitrateAudioStructV2> LJJJ;
    public final UrlModel LJJJI;
    public final UrlModel LJJJIL;
    public final String LJJJJ;
    public final UrlModel LJJJJI;
    public final VideoSharpInfoV2 LJJJJIZL;
    public final UrlModel LJJJJJ;
    public final UrlModel LJJJJJL;
    public final UrlModel LJJJJL;
    public final UrlModel LJJJJLI;
    public final UrlModel LJJJJLL;
    public final UrlModel LJJJJZ;
    public final VideoTag LJJJJZI;
    public final Double LJJJLIIL;
    public final Boolean LJJJLL;
    public final Boolean LJJJLZIJ;
    public final Integer LJJJZ;
    public final List<VideoTag> LJJL;
    public final Boolean LJJLI;
    public final UrlModel LJJLIIIIJ;
    public final UrlModel LJJLIIIJ;
    public final UrlModel LJJLIIIJILLIZJL;
    public final Integer LJJLIIIJJI;
    public final UrlModel LJJLIIIJJIZ;
    public final UrlModel LJJLIIIJL;
    public final UrlModel LJJLIIIJLJLI;
    public final UrlModel LJJLIIIJLLLLLLLZ;
    public final String LJJLIIJ;
    public final UrlModel LJJLIL;
    public final UrlModel LJJLJ;
    public final Long LJJLJLI;

    /* loaded from: classes54.dex */
    public static final class Companion {
        public final KSerializer<VideoStructV2> serializer() {
            return C2394371IhU.LIZ;
        }
    }

    public VideoStructV2(int i, int i2, int i3, UrlModel urlModel, UrlModel urlModel2, Integer num, Integer num2, UrlModel urlModel3, UrlModel urlModel4, String str, UrlModel urlModel5, Boolean bool, UrlModel urlModel6, List list, UrlModel urlModel7, Integer num3, UrlModel urlModel8, Boolean bool2, UrlModel urlModel9, Integer num4, UrlModel urlModel10, UrlModel urlModel11, UrlModel urlModel12, Long l, Integer num5, String str2, Boolean bool3, String str3, PlayTokenAuthStructV2 playTokenAuthStructV2, UrlModel urlModel13, Integer num6, List list2, String str4, UrlModel urlModel14, UrlModel urlModel15, Integer num7, AudioStructV2 audioStructV2, UrlModel urlModel16, Integer num8, String str5, UrlModel urlModel17, UrlModel urlModel18, UrlModel urlModel19, List list3, UrlModel urlModel20, UrlModel urlModel21, String str6, UrlModel urlModel22, VideoSharpInfoV2 videoSharpInfoV2, UrlModel urlModel23, UrlModel urlModel24, UrlModel urlModel25, UrlModel urlModel26, UrlModel urlModel27, UrlModel urlModel28, VideoTag videoTag, Double d, Boolean bool4, Boolean bool5, Integer num9, List list4, Boolean bool6, UrlModel urlModel29, UrlModel urlModel30, UrlModel urlModel31, Integer num10, UrlModel urlModel32, UrlModel urlModel33, UrlModel urlModel34, UrlModel urlModel35, String str7, UrlModel urlModel36, UrlModel urlModel37, Long l2) {
        if (0 != 0) {
            PluginExceptionsKt.throwArrayMissingFieldException(new int[]{i, i2, i3}, new int[]{0, 0, 0}, C2394371IhU.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = urlModel;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = urlModel2;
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
            this.LJ = urlModel3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = urlModel4;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = urlModel5;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = bool;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = urlModel6;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = list;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = urlModel7;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = num3;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = urlModel8;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = bool2;
        }
        if ((i & 32768) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = urlModel9;
        }
        if ((i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = num4;
        }
        if ((i & 131072) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = urlModel10;
        }
        if ((i & 262144) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = urlModel11;
        }
        if ((i & 524288) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = urlModel12;
        }
        if ((i & 1048576) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = l;
        }
        if ((i & 2097152) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = num5;
        }
        if ((i & 4194304) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = str2;
        }
        if ((i & 8388608) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = bool3;
        }
        if ((i & ViewCompat.MEASURED_STATE_TOO_SMALL) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = str3;
        }
        if ((33554432 & i) == 0) {
            this.LJJIFFI = null;
        } else {
            this.LJJIFFI = playTokenAuthStructV2;
        }
        if ((67108864 & i) == 0) {
            this.LJJII = null;
        } else {
            this.LJJII = urlModel13;
        }
        if ((134217728 & i) == 0) {
            this.LJJIII = null;
        } else {
            this.LJJIII = num6;
        }
        if ((268435456 & i) == 0) {
            this.LJJIIJ = null;
        } else {
            this.LJJIIJ = list2;
        }
        if ((536870912 & i) == 0) {
            this.LJJIIJZLJL = null;
        } else {
            this.LJJIIJZLJL = str4;
        }
        if ((1073741824 & i) == 0) {
            this.LJJIIZ = null;
        } else {
            this.LJJIIZ = urlModel14;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.LJJIIZI = null;
        } else {
            this.LJJIIZI = urlModel15;
        }
        if ((i2 & 1) == 0) {
            this.LJJIJ = null;
        } else {
            this.LJJIJ = num7;
        }
        if ((i2 & 2) == 0) {
            this.LJJIJIIJI = null;
        } else {
            this.LJJIJIIJI = audioStructV2;
        }
        if ((i2 & 4) == 0) {
            this.LJJIJIIJIL = null;
        } else {
            this.LJJIJIIJIL = urlModel16;
        }
        if ((i2 & 8) == 0) {
            this.LJJIJIL = null;
        } else {
            this.LJJIJIL = num8;
        }
        if ((i2 & 16) == 0) {
            this.LJJIJL = null;
        } else {
            this.LJJIJL = str5;
        }
        if ((i2 & 32) == 0) {
            this.LJJIJLIJ = null;
        } else {
            this.LJJIJLIJ = urlModel17;
        }
        if ((i2 & 64) == 0) {
            this.LJJIL = null;
        } else {
            this.LJJIL = urlModel18;
        }
        if ((i2 & 128) == 0) {
            this.LJJIZ = null;
        } else {
            this.LJJIZ = urlModel19;
        }
        if ((i2 & 256) == 0) {
            this.LJJJ = null;
        } else {
            this.LJJJ = list3;
        }
        if ((i2 & 512) == 0) {
            this.LJJJI = null;
        } else {
            this.LJJJI = urlModel20;
        }
        if ((i2 & 1024) == 0) {
            this.LJJJIL = null;
        } else {
            this.LJJJIL = urlModel21;
        }
        if ((i2 & 2048) == 0) {
            this.LJJJJ = null;
        } else {
            this.LJJJJ = str6;
        }
        if ((i2 & 4096) == 0) {
            this.LJJJJI = null;
        } else {
            this.LJJJJI = urlModel22;
        }
        if ((i2 & 8192) == 0) {
            this.LJJJJIZL = null;
        } else {
            this.LJJJJIZL = videoSharpInfoV2;
        }
        if ((i2 & 16384) == 0) {
            this.LJJJJJ = null;
        } else {
            this.LJJJJJ = urlModel23;
        }
        if ((i2 & 32768) == 0) {
            this.LJJJJJL = null;
        } else {
            this.LJJJJJL = urlModel24;
        }
        if ((i2 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJJJJL = null;
        } else {
            this.LJJJJL = urlModel25;
        }
        if ((i2 & 131072) == 0) {
            this.LJJJJLI = null;
        } else {
            this.LJJJJLI = urlModel26;
        }
        if ((i2 & 262144) == 0) {
            this.LJJJJLL = null;
        } else {
            this.LJJJJLL = urlModel27;
        }
        if ((i2 & 524288) == 0) {
            this.LJJJJZ = null;
        } else {
            this.LJJJJZ = urlModel28;
        }
        if ((i2 & 1048576) == 0) {
            this.LJJJJZI = null;
        } else {
            this.LJJJJZI = videoTag;
        }
        if ((i2 & 2097152) == 0) {
            this.LJJJLIIL = null;
        } else {
            this.LJJJLIIL = d;
        }
        if ((i2 & 4194304) == 0) {
            this.LJJJLL = null;
        } else {
            this.LJJJLL = bool4;
        }
        if ((i2 & 8388608) == 0) {
            this.LJJJLZIJ = null;
        } else {
            this.LJJJLZIJ = bool5;
        }
        if ((i2 & ViewCompat.MEASURED_STATE_TOO_SMALL) == 0) {
            this.LJJJZ = null;
        } else {
            this.LJJJZ = num9;
        }
        if ((33554432 & i2) == 0) {
            this.LJJL = null;
        } else {
            this.LJJL = list4;
        }
        if ((67108864 & i2) == 0) {
            this.LJJLI = null;
        } else {
            this.LJJLI = bool6;
        }
        if ((134217728 & i2) == 0) {
            this.LJJLIIIIJ = null;
        } else {
            this.LJJLIIIIJ = urlModel29;
        }
        if ((268435456 & i2) == 0) {
            this.LJJLIIIJ = null;
        } else {
            this.LJJLIIIJ = urlModel30;
        }
        if ((536870912 & i2) == 0) {
            this.LJJLIIIJILLIZJL = null;
        } else {
            this.LJJLIIIJILLIZJL = urlModel31;
        }
        if ((1073741824 & i2) == 0) {
            this.LJJLIIIJJI = null;
        } else {
            this.LJJLIIIJJI = num10;
        }
        if ((Integer.MIN_VALUE & i2) == 0) {
            this.LJJLIIIJJIZ = null;
        } else {
            this.LJJLIIIJJIZ = urlModel32;
        }
        if ((i3 & 1) == 0) {
            this.LJJLIIIJL = null;
        } else {
            this.LJJLIIIJL = urlModel33;
        }
        if ((i3 & 2) == 0) {
            this.LJJLIIIJLJLI = null;
        } else {
            this.LJJLIIIJLJLI = urlModel34;
        }
        if ((i3 & 4) == 0) {
            this.LJJLIIIJLLLLLLLZ = null;
        } else {
            this.LJJLIIIJLLLLLLLZ = urlModel35;
        }
        if ((i3 & 8) == 0) {
            this.LJJLIIJ = null;
        } else {
            this.LJJLIIJ = str7;
        }
        if ((i3 & 16) == 0) {
            this.LJJLIL = null;
        } else {
            this.LJJLIL = urlModel36;
        }
        if ((i3 & 32) == 0) {
            this.LJJLJ = null;
        } else {
            this.LJJLJ = urlModel37;
        }
        if ((i3 & 64) == 0) {
            this.LJJLJLI = null;
        } else {
            this.LJJLJLI = l2;
        }
    }

    public VideoStructV2() {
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
        this.LJJJJZI = null;
        this.LJJJLIIL = null;
        this.LJJJLL = null;
        this.LJJJLZIJ = null;
        this.LJJJZ = null;
        this.LJJL = null;
        this.LJJLI = null;
        this.LJJLIIIIJ = null;
        this.LJJLIIIJ = null;
        this.LJJLIIIJILLIZJL = null;
        this.LJJLIIIJJI = null;
        this.LJJLIIIJJIZ = null;
        this.LJJLIIIJL = null;
        this.LJJLIIIJLJLI = null;
        this.LJJLIIIJLLLLLLLZ = null;
        this.LJJLIIJ = null;
        this.LJJLIL = null;
        this.LJJLJ = null;
        this.LJJLJLI = null;
    }

    static {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        LJJLL = new KSerializer[]{new ContextualSerializer(orCreateKotlinClass, BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ArrayListSerializer(C2394221IhF.LIZ), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, new ArrayListSerializer(C960960b0N.LIZ), null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ArrayListSerializer(C958280aw3.LIZ), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, null, new ArrayListSerializer(C0EOF.LIZ), null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null};
    }
}
