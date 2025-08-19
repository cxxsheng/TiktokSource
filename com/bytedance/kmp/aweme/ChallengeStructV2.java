package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0EBX;
import X.C2394361IhT;
import X.C2401031IsE;
import X.C366310EHq;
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
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes50.dex */
public final class ChallengeStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJLL;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final UserStructV2 LJ;
    public final Integer LJFF;
    public final ShareStructV2 LJI;
    public final List<MusicStructV2> LJII;
    public final Integer LJIIIIZZ;
    public final String LJIIIZ;
    public final Integer LJIIJ;
    public final UrlModel LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final Boolean LJIILL;
    public final Integer LJIILLIIL;
    public final UrlModel LJIIZILJ;
    public final Integer LJIJ;
    public final Long LJIJI;
    public final DisclaimerStructV2 LJIJJ;
    public final Boolean LJIJJLI;
    public final Boolean LJIL;
    public final CategoryCoverStructV2 LJJ;
    public final String LJJI;
    public final String LJJIFFI;
    public final Integer LJJII;
    public final Integer LJJIII;
    public final AnnouncementStructV2 LJJIIJ;
    public final Integer LJJIIJZLJL;
    public final Integer LJJIIZ;
    public final String LJJIIZI;
    public final List<String> LJJIJ;
    public final IconButtonStructV2 LJJIJIIJI;
    public final String LJJIJIIJIL;
    public final String LJJIJIL;
    public final Integer LJJIJL;
    public final String LJJIJLIJ;
    public final String LJJIL;
    public final Integer LJJIZ;
    public final RelatedMediaSourceStruct LJJJ;
    public final String LJJJI;
    public final Integer LJJJIL;
    public final Integer LJJJJ;
    public final Boolean LJJJJI;
    public final Integer LJJJJIZL;
    public final UserStructV2 LJJJJJ;
    public final List<ChallengeBannerStruct> LJJJJJL;
    public final Boolean LJJJJL;
    public final ChallengeI18nStruct LJJJJLI;
    public final Integer LJJJJLL;
    public final Integer LJJJJZ;
    public final BackGroundGradientStruct LJJJJZI;
    public final BillboardStruct LJJJLIIL;
    public final Integer LJJJLL;
    public final ChallengeExtraAttrStruct LJJJLZIJ;
    public final List<ShowTabsStruct> LJJJZ;
    public final Integer LJJL;
    public final String LJJLI;
    public final String LJJLIIIIJ;
    public final String LJJLIIIJ;
    public final RawMapStruct LJJLIIIJILLIZJL;
    public final SeriesStructV2 LJJLIIIJJI;
    public final String LJJLIIIJJIZ;
    public final String LJJLIIIJL;
    public final String LJJLIIIJLJLI;
    public final String LJJLIIIJLLLLLLLZ;
    public final Long LJJLIIJ;
    public final Long LJJLIL;
    public final RawMapStruct LJJLJ;
    public final Integer LJJLJLI;

    /* loaded from: classes54.dex */
    public static final class Companion {
        public final KSerializer<ChallengeStructV2> serializer() {
            return C2394361IhT.LIZ;
        }
    }

    public ChallengeStructV2(int i, int i2, int i3, String str, String str2, String str3, String str4, UserStructV2 userStructV2, Integer num, ShareStructV2 shareStructV2, List list, Integer num2, String str5, Integer num3, UrlModel urlModel, String str6, String str7, String str8, Boolean bool, Integer num4, UrlModel urlModel2, Integer num5, Long l, DisclaimerStructV2 disclaimerStructV2, Boolean bool2, Boolean bool3, CategoryCoverStructV2 categoryCoverStructV2, String str9, String str10, Integer num6, Integer num7, AnnouncementStructV2 announcementStructV2, Integer num8, Integer num9, String str11, List list2, IconButtonStructV2 iconButtonStructV2, String str12, String str13, Integer num10, String str14, String str15, Integer num11, RelatedMediaSourceStruct relatedMediaSourceStruct, String str16, Integer num12, Integer num13, Boolean bool4, Integer num14, UserStructV2 userStructV22, List list3, Boolean bool5, ChallengeI18nStruct challengeI18nStruct, Integer num15, Integer num16, BackGroundGradientStruct backGroundGradientStruct, BillboardStruct billboardStruct, Integer num17, ChallengeExtraAttrStruct challengeExtraAttrStruct, List list4, Integer num18, String str17, String str18, String str19, RawMapStruct rawMapStruct, SeriesStructV2 seriesStructV2, String str20, String str21, String str22, String str23, Long l2, Long l3, RawMapStruct rawMapStruct2, Integer num19) {
        if (0 != 0) {
            PluginExceptionsKt.throwArrayMissingFieldException(new int[]{i, i2, i3}, new int[]{0, 0, 0}, C2394361IhT.LIZIZ);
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
            this.LJ = userStructV2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = shareStructV2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = list;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = num2;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str5;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = num3;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = urlModel;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = str6;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = str7;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = str8;
        }
        if ((i & 32768) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = bool;
        }
        if ((i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = num4;
        }
        if ((i & 131072) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = urlModel2;
        }
        if ((i & 262144) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = num5;
        }
        if ((i & 524288) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = l;
        }
        if ((i & 1048576) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = disclaimerStructV2;
        }
        if ((i & 2097152) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = bool2;
        }
        if ((i & 4194304) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = bool3;
        }
        if ((i & 8388608) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = categoryCoverStructV2;
        }
        if ((i & ViewCompat.MEASURED_STATE_TOO_SMALL) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = str9;
        }
        if ((33554432 & i) == 0) {
            this.LJJIFFI = null;
        } else {
            this.LJJIFFI = str10;
        }
        if ((67108864 & i) == 0) {
            this.LJJII = null;
        } else {
            this.LJJII = num6;
        }
        if ((134217728 & i) == 0) {
            this.LJJIII = null;
        } else {
            this.LJJIII = num7;
        }
        if ((268435456 & i) == 0) {
            this.LJJIIJ = null;
        } else {
            this.LJJIIJ = announcementStructV2;
        }
        if ((536870912 & i) == 0) {
            this.LJJIIJZLJL = null;
        } else {
            this.LJJIIJZLJL = num8;
        }
        if ((1073741824 & i) == 0) {
            this.LJJIIZ = null;
        } else {
            this.LJJIIZ = num9;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.LJJIIZI = null;
        } else {
            this.LJJIIZI = str11;
        }
        if ((i2 & 1) == 0) {
            this.LJJIJ = null;
        } else {
            this.LJJIJ = list2;
        }
        if ((i2 & 2) == 0) {
            this.LJJIJIIJI = null;
        } else {
            this.LJJIJIIJI = iconButtonStructV2;
        }
        if ((i2 & 4) == 0) {
            this.LJJIJIIJIL = null;
        } else {
            this.LJJIJIIJIL = str12;
        }
        if ((i2 & 8) == 0) {
            this.LJJIJIL = null;
        } else {
            this.LJJIJIL = str13;
        }
        if ((i2 & 16) == 0) {
            this.LJJIJL = null;
        } else {
            this.LJJIJL = num10;
        }
        if ((i2 & 32) == 0) {
            this.LJJIJLIJ = null;
        } else {
            this.LJJIJLIJ = str14;
        }
        if ((i2 & 64) == 0) {
            this.LJJIL = null;
        } else {
            this.LJJIL = str15;
        }
        if ((i2 & 128) == 0) {
            this.LJJIZ = null;
        } else {
            this.LJJIZ = num11;
        }
        if ((i2 & 256) == 0) {
            this.LJJJ = null;
        } else {
            this.LJJJ = relatedMediaSourceStruct;
        }
        if ((i2 & 512) == 0) {
            this.LJJJI = null;
        } else {
            this.LJJJI = str16;
        }
        if ((i2 & 1024) == 0) {
            this.LJJJIL = null;
        } else {
            this.LJJJIL = num12;
        }
        if ((i2 & 2048) == 0) {
            this.LJJJJ = null;
        } else {
            this.LJJJJ = num13;
        }
        if ((i2 & 4096) == 0) {
            this.LJJJJI = null;
        } else {
            this.LJJJJI = bool4;
        }
        if ((i2 & 8192) == 0) {
            this.LJJJJIZL = null;
        } else {
            this.LJJJJIZL = num14;
        }
        if ((i2 & 16384) == 0) {
            this.LJJJJJ = null;
        } else {
            this.LJJJJJ = userStructV22;
        }
        if ((i2 & 32768) == 0) {
            this.LJJJJJL = null;
        } else {
            this.LJJJJJL = list3;
        }
        if ((i2 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJJJJL = null;
        } else {
            this.LJJJJL = bool5;
        }
        if ((i2 & 131072) == 0) {
            this.LJJJJLI = null;
        } else {
            this.LJJJJLI = challengeI18nStruct;
        }
        if ((i2 & 262144) == 0) {
            this.LJJJJLL = null;
        } else {
            this.LJJJJLL = num15;
        }
        if ((i2 & 524288) == 0) {
            this.LJJJJZ = null;
        } else {
            this.LJJJJZ = num16;
        }
        if ((i2 & 1048576) == 0) {
            this.LJJJJZI = null;
        } else {
            this.LJJJJZI = backGroundGradientStruct;
        }
        if ((i2 & 2097152) == 0) {
            this.LJJJLIIL = null;
        } else {
            this.LJJJLIIL = billboardStruct;
        }
        if ((i2 & 4194304) == 0) {
            this.LJJJLL = null;
        } else {
            this.LJJJLL = num17;
        }
        if ((i2 & 8388608) == 0) {
            this.LJJJLZIJ = null;
        } else {
            this.LJJJLZIJ = challengeExtraAttrStruct;
        }
        if ((i2 & ViewCompat.MEASURED_STATE_TOO_SMALL) == 0) {
            this.LJJJZ = null;
        } else {
            this.LJJJZ = list4;
        }
        if ((33554432 & i2) == 0) {
            this.LJJL = null;
        } else {
            this.LJJL = num18;
        }
        if ((67108864 & i2) == 0) {
            this.LJJLI = null;
        } else {
            this.LJJLI = str17;
        }
        if ((134217728 & i2) == 0) {
            this.LJJLIIIIJ = null;
        } else {
            this.LJJLIIIIJ = str18;
        }
        if ((268435456 & i2) == 0) {
            this.LJJLIIIJ = null;
        } else {
            this.LJJLIIIJ = str19;
        }
        if ((536870912 & i2) == 0) {
            this.LJJLIIIJILLIZJL = null;
        } else {
            this.LJJLIIIJILLIZJL = rawMapStruct;
        }
        if ((1073741824 & i2) == 0) {
            this.LJJLIIIJJI = null;
        } else {
            this.LJJLIIIJJI = seriesStructV2;
        }
        if ((Integer.MIN_VALUE & i2) == 0) {
            this.LJJLIIIJJIZ = null;
        } else {
            this.LJJLIIIJJIZ = str20;
        }
        if ((i3 & 1) == 0) {
            this.LJJLIIIJL = null;
        } else {
            this.LJJLIIIJL = str21;
        }
        if ((i3 & 2) == 0) {
            this.LJJLIIIJLJLI = null;
        } else {
            this.LJJLIIIJLJLI = str22;
        }
        if ((i3 & 4) == 0) {
            this.LJJLIIIJLLLLLLLZ = null;
        } else {
            this.LJJLIIIJLLLLLLLZ = str23;
        }
        if ((i3 & 8) == 0) {
            this.LJJLIIJ = null;
        } else {
            this.LJJLIIJ = l2;
        }
        if ((i3 & 16) == 0) {
            this.LJJLIL = null;
        } else {
            this.LJJLIL = l3;
        }
        if ((i3 & 32) == 0) {
            this.LJJLJ = null;
        } else {
            this.LJJLJ = rawMapStruct2;
        }
        if ((i3 & 64) == 0) {
            this.LJJLJLI = null;
        } else {
            this.LJJLJLI = num19;
        }
    }

    public ChallengeStructV2() {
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
        LJJLL = new KSerializer[]{null, null, null, null, null, null, null, new ArrayListSerializer(C2401031IsE.LIZ), null, null, null, new ContextualSerializer(orCreateKotlinClass, BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null, null, null, null, null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(C0EBX.LIZ), null, null, null, null, null, null, null, null, new ArrayListSerializer(C366310EHq.LIZ), null, null, null, null, null, null, null, null, null, null, null, null, null, null};
    }
}
