package com.bytedance.kmp.aweme;

import X.C0EIL;
import X.C0EIN;
import X.C0END;
import X.C2394331IhQ;
import X.C958180avt;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes50.dex */
public final class CommentStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJLJI = {null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(TextExtraStructV2$$serializer.LIZ), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(C0EIN.LIZ), null, null, null, null, null, new ArrayListSerializer(C0END.LIZ), new ArrayListSerializer(C958180avt.LIZ), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(C0EIL.LIZ), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final UserStructV2 LJI;
    public final String LJII;
    public final Integer LJIIIIZZ;
    public final List<CommentStructV2> LJIIIZ;
    public final List<TextExtraStructV2> LJIIJ;
    public final String LJIIJJI;
    public final Integer LJIIL;
    public final RelationDynamicLableStructV2 LJIILIIL;
    public final String LJIILJJIL;
    public final Long LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;
    public final String LJIJ;
    public final Boolean LJIJI;
    public final Long LJIJJ;
    public final Integer LJIJJLI;
    public final IMStickerStruct LJIL;
    public final Integer LJJ;
    public final Boolean LJJI;
    public final AwemeStructV2 LJJIFFI;
    public final String LJJII;
    public final List<CommentLabelStruct> LJJIII;
    public final Integer LJJIIJ;
    public final String LJJIIJZLJL;
    public final String LJJIIZ;
    public final AwemeStructV2 LJJIIZI;
    public final Boolean LJJIJ;
    public final List<TextMusicInfo> LJJIJIIJI;
    public final List<CommentImageStruct> LJJIJIIJIL;
    public final Integer LJJIJIL;
    public final String LJJIJL;
    public final Boolean LJJIJLIJ;
    public final String LJJIL;
    public final AdComponentStruct LJJIZ;
    public final CommentQualityTag LJJJ;
    public final Boolean LJJJI;
    public final Boolean LJJJIL;
    public final Long LJJJJ;
    public final Integer LJJJJI;
    public final Long LJJJJIZL;
    public final Long LJJJJJ;
    public final AwemeStructV2 LJJJJJL;
    public final Integer LJJJJL;
    public final Long LJJJJLI;
    public final CommentTimeInfo LJJJJLL;
    public final List<CommentVideoStruct> LJJJJZ;
    public final String LJJJJZI;
    public final Long LJJJLIIL;
    public final Integer LJJJLL;
    public final Integer LJJJLZIJ;
    public final Integer LJJJZ;
    public final String LJJL;
    public final Boolean LJJLI;
    public final String LJJLIIIIJ;
    public final CommentExtraStruct LJJLIIIJ;
    public final ItemExtraStruct LJJLIIIJILLIZJL;
    public final Boolean LJJLIIIJJI;
    public final CommentAudioStruct LJJLIIIJJIZ;
    public final Boolean LJJLIIIJL;
    public final CommentAttitudeStruct LJJLIIIJLJLI;
    public final Boolean LJJLIIIJLLLLLLLZ;
    public final CommentUserStruct LJJLIIJ;
    public final Boolean LJJLIL;
    public final String LJJLJ;
    public final String LJJLJLI;
    public final Integer LJJLL;
    public final Integer LJJZ;
    public final String LJJZZI;
    public final String LJJZZIII;
    public final Boolean LJL;
    public final Boolean LJLI;
    public final String LJLIIIL;
    public final Boolean LJLIIL;
    public final Boolean LJLIL;
    public final String LJLILLLLZI;

    /* loaded from: classes54.dex */
    public static final class Companion {
        public final KSerializer<CommentStructV2> serializer() {
            return C2394331IhQ.LIZ;
        }
    }

    public CommentStructV2(int i, int i2, int i3, String str, String str2, String str3, Long l, Integer num, Integer num2, UserStructV2 userStructV2, String str4, Integer num3, List list, List list2, String str5, Integer num4, RelationDynamicLableStructV2 relationDynamicLableStructV2, String str6, Long l2, String str7, String str8, String str9, Boolean bool, Long l3, Integer num5, IMStickerStruct iMStickerStruct, Integer num6, Boolean bool2, AwemeStructV2 awemeStructV2, String str10, List list3, Integer num7, String str11, String str12, AwemeStructV2 awemeStructV22, Boolean bool3, List list4, List list5, Integer num8, String str13, Boolean bool4, String str14, AdComponentStruct adComponentStruct, CommentQualityTag commentQualityTag, Boolean bool5, Boolean bool6, Long l4, Integer num9, Long l5, Long l6, AwemeStructV2 awemeStructV23, Integer num10, Long l7, CommentTimeInfo commentTimeInfo, List list6, String str15, Long l8, Integer num11, Integer num12, Integer num13, String str16, Boolean bool7, String str17, CommentExtraStruct commentExtraStruct, ItemExtraStruct itemExtraStruct, Boolean bool8, CommentAudioStruct commentAudioStruct, Boolean bool9, CommentAttitudeStruct commentAttitudeStruct, Boolean bool10, CommentUserStruct commentUserStruct, Boolean bool11, String str18, String str19, Integer num14, Integer num15, String str20, String str21, Boolean bool12, Boolean bool13, String str22, Boolean bool14, Boolean bool15, String str23) {
        if (0 != 0) {
            PluginExceptionsKt.throwArrayMissingFieldException(new int[]{i, i2, i3}, new int[]{0, 0, 0}, C2394331IhQ.LIZIZ);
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
            this.LIZLLL = l;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = userStructV2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str4;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = num3;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = list;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = list2;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = str5;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = num4;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = relationDynamicLableStructV2;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = str6;
        }
        if ((i & 32768) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = l2;
        }
        if ((i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = str7;
        }
        if ((i & 131072) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = str8;
        }
        if ((i & 262144) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = str9;
        }
        if ((i & 524288) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = bool;
        }
        if ((i & 1048576) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = l3;
        }
        if ((i & 2097152) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = num5;
        }
        if ((i & 4194304) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = iMStickerStruct;
        }
        if ((i & 8388608) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = num6;
        }
        if ((i & ViewCompat.MEASURED_STATE_TOO_SMALL) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = bool2;
        }
        if ((33554432 & i) == 0) {
            this.LJJIFFI = null;
        } else {
            this.LJJIFFI = awemeStructV2;
        }
        if ((67108864 & i) == 0) {
            this.LJJII = null;
        } else {
            this.LJJII = str10;
        }
        if ((134217728 & i) == 0) {
            this.LJJIII = null;
        } else {
            this.LJJIII = list3;
        }
        if ((268435456 & i) == 0) {
            this.LJJIIJ = null;
        } else {
            this.LJJIIJ = num7;
        }
        if ((536870912 & i) == 0) {
            this.LJJIIJZLJL = null;
        } else {
            this.LJJIIJZLJL = str11;
        }
        if ((1073741824 & i) == 0) {
            this.LJJIIZ = null;
        } else {
            this.LJJIIZ = str12;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.LJJIIZI = null;
        } else {
            this.LJJIIZI = awemeStructV22;
        }
        if ((i2 & 1) == 0) {
            this.LJJIJ = null;
        } else {
            this.LJJIJ = bool3;
        }
        if ((i2 & 2) == 0) {
            this.LJJIJIIJI = null;
        } else {
            this.LJJIJIIJI = list4;
        }
        if ((i2 & 4) == 0) {
            this.LJJIJIIJIL = null;
        } else {
            this.LJJIJIIJIL = list5;
        }
        if ((i2 & 8) == 0) {
            this.LJJIJIL = null;
        } else {
            this.LJJIJIL = num8;
        }
        if ((i2 & 16) == 0) {
            this.LJJIJL = null;
        } else {
            this.LJJIJL = str13;
        }
        if ((i2 & 32) == 0) {
            this.LJJIJLIJ = null;
        } else {
            this.LJJIJLIJ = bool4;
        }
        if ((i2 & 64) == 0) {
            this.LJJIL = null;
        } else {
            this.LJJIL = str14;
        }
        if ((i2 & 128) == 0) {
            this.LJJIZ = null;
        } else {
            this.LJJIZ = adComponentStruct;
        }
        if ((i2 & 256) == 0) {
            this.LJJJ = null;
        } else {
            this.LJJJ = commentQualityTag;
        }
        if ((i2 & 512) == 0) {
            this.LJJJI = null;
        } else {
            this.LJJJI = bool5;
        }
        if ((i2 & 1024) == 0) {
            this.LJJJIL = null;
        } else {
            this.LJJJIL = bool6;
        }
        if ((i2 & 2048) == 0) {
            this.LJJJJ = null;
        } else {
            this.LJJJJ = l4;
        }
        if ((i2 & 4096) == 0) {
            this.LJJJJI = null;
        } else {
            this.LJJJJI = num9;
        }
        if ((i2 & 8192) == 0) {
            this.LJJJJIZL = null;
        } else {
            this.LJJJJIZL = l5;
        }
        if ((i2 & 16384) == 0) {
            this.LJJJJJ = null;
        } else {
            this.LJJJJJ = l6;
        }
        if ((i2 & 32768) == 0) {
            this.LJJJJJL = null;
        } else {
            this.LJJJJJL = awemeStructV23;
        }
        if ((i2 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJJJJL = null;
        } else {
            this.LJJJJL = num10;
        }
        if ((i2 & 131072) == 0) {
            this.LJJJJLI = null;
        } else {
            this.LJJJJLI = l7;
        }
        if ((i2 & 262144) == 0) {
            this.LJJJJLL = null;
        } else {
            this.LJJJJLL = commentTimeInfo;
        }
        if ((i2 & 524288) == 0) {
            this.LJJJJZ = null;
        } else {
            this.LJJJJZ = list6;
        }
        if ((i2 & 1048576) == 0) {
            this.LJJJJZI = null;
        } else {
            this.LJJJJZI = str15;
        }
        if ((i2 & 2097152) == 0) {
            this.LJJJLIIL = null;
        } else {
            this.LJJJLIIL = l8;
        }
        if ((i2 & 4194304) == 0) {
            this.LJJJLL = null;
        } else {
            this.LJJJLL = num11;
        }
        if ((i2 & 8388608) == 0) {
            this.LJJJLZIJ = null;
        } else {
            this.LJJJLZIJ = num12;
        }
        if ((i2 & ViewCompat.MEASURED_STATE_TOO_SMALL) == 0) {
            this.LJJJZ = null;
        } else {
            this.LJJJZ = num13;
        }
        if ((33554432 & i2) == 0) {
            this.LJJL = null;
        } else {
            this.LJJL = str16;
        }
        if ((67108864 & i2) == 0) {
            this.LJJLI = null;
        } else {
            this.LJJLI = bool7;
        }
        if ((134217728 & i2) == 0) {
            this.LJJLIIIIJ = null;
        } else {
            this.LJJLIIIIJ = str17;
        }
        if ((268435456 & i2) == 0) {
            this.LJJLIIIJ = null;
        } else {
            this.LJJLIIIJ = commentExtraStruct;
        }
        if ((536870912 & i2) == 0) {
            this.LJJLIIIJILLIZJL = null;
        } else {
            this.LJJLIIIJILLIZJL = itemExtraStruct;
        }
        if ((1073741824 & i2) == 0) {
            this.LJJLIIIJJI = null;
        } else {
            this.LJJLIIIJJI = bool8;
        }
        if ((Integer.MIN_VALUE & i2) == 0) {
            this.LJJLIIIJJIZ = null;
        } else {
            this.LJJLIIIJJIZ = commentAudioStruct;
        }
        if ((i3 & 1) == 0) {
            this.LJJLIIIJL = null;
        } else {
            this.LJJLIIIJL = bool9;
        }
        if ((i3 & 2) == 0) {
            this.LJJLIIIJLJLI = null;
        } else {
            this.LJJLIIIJLJLI = commentAttitudeStruct;
        }
        if ((i3 & 4) == 0) {
            this.LJJLIIIJLLLLLLLZ = null;
        } else {
            this.LJJLIIIJLLLLLLLZ = bool10;
        }
        if ((i3 & 8) == 0) {
            this.LJJLIIJ = null;
        } else {
            this.LJJLIIJ = commentUserStruct;
        }
        if ((i3 & 16) == 0) {
            this.LJJLIL = null;
        } else {
            this.LJJLIL = bool11;
        }
        if ((i3 & 32) == 0) {
            this.LJJLJ = null;
        } else {
            this.LJJLJ = str18;
        }
        if ((i3 & 64) == 0) {
            this.LJJLJLI = null;
        } else {
            this.LJJLJLI = str19;
        }
        if ((i3 & 128) == 0) {
            this.LJJLL = null;
        } else {
            this.LJJLL = num14;
        }
        if ((i3 & 256) == 0) {
            this.LJJZ = null;
        } else {
            this.LJJZ = num15;
        }
        if ((i3 & 512) == 0) {
            this.LJJZZI = null;
        } else {
            this.LJJZZI = str20;
        }
        if ((i3 & 1024) == 0) {
            this.LJJZZIII = null;
        } else {
            this.LJJZZIII = str21;
        }
        if ((i3 & 2048) == 0) {
            this.LJL = null;
        } else {
            this.LJL = bool12;
        }
        if ((i3 & 4096) == 0) {
            this.LJLI = null;
        } else {
            this.LJLI = bool13;
        }
        if ((i3 & 8192) == 0) {
            this.LJLIIIL = null;
        } else {
            this.LJLIIIL = str22;
        }
        if ((i3 & 16384) == 0) {
            this.LJLIIL = null;
        } else {
            this.LJLIIL = bool14;
        }
        if ((i3 & 32768) == 0) {
            this.LJLIL = null;
        } else {
            this.LJLIL = bool15;
        }
        if ((i3 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJLILLLLZI = null;
        } else {
            this.LJLILLLLZI = str23;
        }
    }

    public CommentStructV2() {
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
        this.LJJLL = null;
        this.LJJZ = null;
        this.LJJZZI = null;
        this.LJJZZIII = null;
        this.LJL = null;
        this.LJLI = null;
        this.LJLIIIL = null;
        this.LJLIIL = null;
        this.LJLIL = null;
        this.LJLILLLLZI = null;
    }
}
