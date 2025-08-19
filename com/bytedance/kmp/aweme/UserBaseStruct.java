package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0E8U;
import X.C0ERS;
import X.C2394361IhT;
import X.C366480EIh;
import X.C958240avz;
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
/* loaded from: classes17.dex */
public final class UserBaseStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJLJLLL;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final UrlModel LJ;
    public final UrlModel LJFF;
    public final UrlModel LJI;
    public final Boolean LJII;
    public final Integer LJIIIIZZ;
    public final Boolean LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final Boolean LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final Integer LJIILL;
    public final Long LJIILLIIL;
    public final String LJIIZILJ;
    public final Long LJIJ;
    public final String LJIJI;
    public final ShareStructV2 LJIJJ;
    public final Boolean LJIJJLI;
    public final Integer LJIL;
    public final OriginalMusicianStructV2 LJJ;
    public final String LJJI;
    public final Boolean LJJIFFI;
    public final Integer LJJII;
    public final List<FollowersDetailV2> LJJIII;
    public final Boolean LJJIIJ;
    public final String LJJIIJZLJL;
    public final Integer LJJIIZ;
    public final Integer LJJIIZI;
    public final CommerceInfoStructV2 LJJIJ;
    public final Boolean LJJIJIIJI;
    public final Integer LJJIJIIJIL;
    public final UrlModel LJJIJIL;
    public final Integer LJJIJL;
    public final Boolean LJJIJLIJ;
    public final Integer LJJIL;
    public final Boolean LJJIZ;
    public final UrlModel LJJJ;
    public final List<UrlModel> LJJJI;
    public final String LJJJIL;
    public final String LJJJJ;
    public final String LJJJJI;
    public final AvatarDecorationStructV2 LJJJJIZL;
    public final Integer LJJJJJ;
    public final UrlModel LJJJJJL;
    public final UrlModel LJJJJL;
    public final UrlModel LJJJJLI;
    public final LifeStoryBlockStructV2 LJJJJLL;
    public final Boolean LJJJJZ;
    public final Boolean LJJJJZI;
    public final Boolean LJJJLIIL;
    public final List<UrlModel> LJJJLL;
    public final AdCoverTitleV2 LJJJLZIJ;
    public final String LJJJZ;
    public final LiveHonorStructV2 LJJL;
    public final UrlModel LJJLI;
    public final UrlModel LJJLIIIIJ;
    public final HotsearchSprintStructV2 LJJLIIIJ;
    public final String LJJLIIIJILLIZJL;
    public final BlueVBrandInfoStructV2 LJJLIIIJJI;
    public final CommerceUserStructV2 LJJLIIIJJIZ;
    public final List<RelativeUserStructV2> LJJLIIIJL;
    public final QuickShopStructV2 LJJLIIIJLJLI;
    public final String LJJLIIIJLLLLLLLZ;
    public final List<ChallengeStructV2> LJJLIIJ;
    public final String LJJLIL;
    public final String LJJLJ;
    public final Boolean LJJLJLI;
    public final Integer LJJLL;
    public final Integer LJJZ;
    public final Integer LJJZZI;
    public final String LJJZZIII;
    public final Boolean LJL;
    public final Integer LJLI;
    public final PermissionStructV2 LJLIIIL;
    public final Integer LJLIIL;
    public final Boolean LJLIL;
    public final Boolean LJLILLLLZI;
    public final Integer LJLJI;
    public final Integer LJLJJI;
    public final Integer LJLJJL;
    public final String LJLJJLL;
    public final String LJLJL;
    public final List<PrivateRelationStructV2> LJLJLJ;

    /* loaded from: classes54.dex */
    public static final class Companion {
        public final KSerializer<UserBaseStruct> serializer() {
            return C958240avz.LIZ;
        }
    }

    public UserBaseStruct(int i, int i2, int i3, String str, String str2, String str3, String str4, UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3, Boolean bool, Integer num, Boolean bool2, String str5, String str6, Boolean bool3, String str7, String str8, Integer num2, Long l, String str9, Long l2, String str10, ShareStructV2 shareStructV2, Boolean bool4, Integer num3, OriginalMusicianStructV2 originalMusicianStructV2, String str11, Boolean bool5, Integer num4, List list, Boolean bool6, String str12, Integer num5, Integer num6, CommerceInfoStructV2 commerceInfoStructV2, Boolean bool7, Integer num7, UrlModel urlModel4, Integer num8, Boolean bool8, Integer num9, Boolean bool9, UrlModel urlModel5, List list2, String str13, String str14, String str15, AvatarDecorationStructV2 avatarDecorationStructV2, Integer num10, UrlModel urlModel6, UrlModel urlModel7, UrlModel urlModel8, LifeStoryBlockStructV2 lifeStoryBlockStructV2, Boolean bool10, Boolean bool11, Boolean bool12, List list3, AdCoverTitleV2 adCoverTitleV2, String str16, LiveHonorStructV2 liveHonorStructV2, UrlModel urlModel9, UrlModel urlModel10, HotsearchSprintStructV2 hotsearchSprintStructV2, String str17, BlueVBrandInfoStructV2 blueVBrandInfoStructV2, CommerceUserStructV2 commerceUserStructV2, List list4, QuickShopStructV2 quickShopStructV2, String str18, List list5, String str19, String str20, Boolean bool13, Integer num11, Integer num12, Integer num13, String str21, Boolean bool14, Integer num14, PermissionStructV2 permissionStructV2, Integer num15, Boolean bool15, Boolean bool16, Integer num16, Integer num17, Integer num18, String str22, String str23, List list6) {
        if (0 != 0) {
            PluginExceptionsKt.throwArrayMissingFieldException(new int[]{i, i2, i3}, new int[]{0, 0, 0}, C958240avz.LIZIZ);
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
            this.LJ = urlModel;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = urlModel2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = urlModel3;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = bool;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = num;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = bool2;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = str5;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = str6;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = bool3;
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
            this.LJIILL = num2;
        }
        if ((i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = l;
        }
        if ((i & 131072) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = str9;
        }
        if ((i & 262144) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = l2;
        }
        if ((i & 524288) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = str10;
        }
        if ((i & 1048576) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = shareStructV2;
        }
        if ((i & 2097152) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = bool4;
        }
        if ((i & 4194304) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = num3;
        }
        if ((i & 8388608) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = originalMusicianStructV2;
        }
        if ((i & ViewCompat.MEASURED_STATE_TOO_SMALL) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = str11;
        }
        if ((33554432 & i) == 0) {
            this.LJJIFFI = null;
        } else {
            this.LJJIFFI = bool5;
        }
        if ((67108864 & i) == 0) {
            this.LJJII = null;
        } else {
            this.LJJII = num4;
        }
        if ((134217728 & i) == 0) {
            this.LJJIII = null;
        } else {
            this.LJJIII = list;
        }
        if ((268435456 & i) == 0) {
            this.LJJIIJ = null;
        } else {
            this.LJJIIJ = bool6;
        }
        if ((536870912 & i) == 0) {
            this.LJJIIJZLJL = null;
        } else {
            this.LJJIIJZLJL = str12;
        }
        if ((1073741824 & i) == 0) {
            this.LJJIIZ = null;
        } else {
            this.LJJIIZ = num5;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.LJJIIZI = null;
        } else {
            this.LJJIIZI = num6;
        }
        if ((i2 & 1) == 0) {
            this.LJJIJ = null;
        } else {
            this.LJJIJ = commerceInfoStructV2;
        }
        if ((i2 & 2) == 0) {
            this.LJJIJIIJI = null;
        } else {
            this.LJJIJIIJI = bool7;
        }
        if ((i2 & 4) == 0) {
            this.LJJIJIIJIL = null;
        } else {
            this.LJJIJIIJIL = num7;
        }
        if ((i2 & 8) == 0) {
            this.LJJIJIL = null;
        } else {
            this.LJJIJIL = urlModel4;
        }
        if ((i2 & 16) == 0) {
            this.LJJIJL = null;
        } else {
            this.LJJIJL = num8;
        }
        if ((i2 & 32) == 0) {
            this.LJJIJLIJ = null;
        } else {
            this.LJJIJLIJ = bool8;
        }
        if ((i2 & 64) == 0) {
            this.LJJIL = null;
        } else {
            this.LJJIL = num9;
        }
        if ((i2 & 128) == 0) {
            this.LJJIZ = null;
        } else {
            this.LJJIZ = bool9;
        }
        if ((i2 & 256) == 0) {
            this.LJJJ = null;
        } else {
            this.LJJJ = urlModel5;
        }
        if ((i2 & 512) == 0) {
            this.LJJJI = null;
        } else {
            this.LJJJI = list2;
        }
        if ((i2 & 1024) == 0) {
            this.LJJJIL = null;
        } else {
            this.LJJJIL = str13;
        }
        if ((i2 & 2048) == 0) {
            this.LJJJJ = null;
        } else {
            this.LJJJJ = str14;
        }
        if ((i2 & 4096) == 0) {
            this.LJJJJI = null;
        } else {
            this.LJJJJI = str15;
        }
        if ((i2 & 8192) == 0) {
            this.LJJJJIZL = null;
        } else {
            this.LJJJJIZL = avatarDecorationStructV2;
        }
        if ((i2 & 16384) == 0) {
            this.LJJJJJ = null;
        } else {
            this.LJJJJJ = num10;
        }
        if ((i2 & 32768) == 0) {
            this.LJJJJJL = null;
        } else {
            this.LJJJJJL = urlModel6;
        }
        if ((i2 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJJJJL = null;
        } else {
            this.LJJJJL = urlModel7;
        }
        if ((i2 & 131072) == 0) {
            this.LJJJJLI = null;
        } else {
            this.LJJJJLI = urlModel8;
        }
        if ((i2 & 262144) == 0) {
            this.LJJJJLL = null;
        } else {
            this.LJJJJLL = lifeStoryBlockStructV2;
        }
        if ((i2 & 524288) == 0) {
            this.LJJJJZ = null;
        } else {
            this.LJJJJZ = bool10;
        }
        if ((i2 & 1048576) == 0) {
            this.LJJJJZI = null;
        } else {
            this.LJJJJZI = bool11;
        }
        if ((i2 & 2097152) == 0) {
            this.LJJJLIIL = null;
        } else {
            this.LJJJLIIL = bool12;
        }
        if ((i2 & 4194304) == 0) {
            this.LJJJLL = null;
        } else {
            this.LJJJLL = list3;
        }
        if ((i2 & 8388608) == 0) {
            this.LJJJLZIJ = null;
        } else {
            this.LJJJLZIJ = adCoverTitleV2;
        }
        if ((i2 & ViewCompat.MEASURED_STATE_TOO_SMALL) == 0) {
            this.LJJJZ = null;
        } else {
            this.LJJJZ = str16;
        }
        if ((33554432 & i2) == 0) {
            this.LJJL = null;
        } else {
            this.LJJL = liveHonorStructV2;
        }
        if ((67108864 & i2) == 0) {
            this.LJJLI = null;
        } else {
            this.LJJLI = urlModel9;
        }
        if ((134217728 & i2) == 0) {
            this.LJJLIIIIJ = null;
        } else {
            this.LJJLIIIIJ = urlModel10;
        }
        if ((268435456 & i2) == 0) {
            this.LJJLIIIJ = null;
        } else {
            this.LJJLIIIJ = hotsearchSprintStructV2;
        }
        if ((536870912 & i2) == 0) {
            this.LJJLIIIJILLIZJL = null;
        } else {
            this.LJJLIIIJILLIZJL = str17;
        }
        if ((1073741824 & i2) == 0) {
            this.LJJLIIIJJI = null;
        } else {
            this.LJJLIIIJJI = blueVBrandInfoStructV2;
        }
        if ((Integer.MIN_VALUE & i2) == 0) {
            this.LJJLIIIJJIZ = null;
        } else {
            this.LJJLIIIJJIZ = commerceUserStructV2;
        }
        if ((i3 & 1) == 0) {
            this.LJJLIIIJL = null;
        } else {
            this.LJJLIIIJL = list4;
        }
        if ((i3 & 2) == 0) {
            this.LJJLIIIJLJLI = null;
        } else {
            this.LJJLIIIJLJLI = quickShopStructV2;
        }
        if ((i3 & 4) == 0) {
            this.LJJLIIIJLLLLLLLZ = null;
        } else {
            this.LJJLIIIJLLLLLLLZ = str18;
        }
        if ((i3 & 8) == 0) {
            this.LJJLIIJ = null;
        } else {
            this.LJJLIIJ = list5;
        }
        if ((i3 & 16) == 0) {
            this.LJJLIL = null;
        } else {
            this.LJJLIL = str19;
        }
        if ((i3 & 32) == 0) {
            this.LJJLJ = null;
        } else {
            this.LJJLJ = str20;
        }
        if ((i3 & 64) == 0) {
            this.LJJLJLI = null;
        } else {
            this.LJJLJLI = bool13;
        }
        if ((i3 & 128) == 0) {
            this.LJJLL = null;
        } else {
            this.LJJLL = num11;
        }
        if ((i3 & 256) == 0) {
            this.LJJZ = null;
        } else {
            this.LJJZ = num12;
        }
        if ((i3 & 512) == 0) {
            this.LJJZZI = null;
        } else {
            this.LJJZZI = num13;
        }
        if ((i3 & 1024) == 0) {
            this.LJJZZIII = null;
        } else {
            this.LJJZZIII = str21;
        }
        if ((i3 & 2048) == 0) {
            this.LJL = null;
        } else {
            this.LJL = bool14;
        }
        if ((i3 & 4096) == 0) {
            this.LJLI = null;
        } else {
            this.LJLI = num14;
        }
        if ((i3 & 8192) == 0) {
            this.LJLIIIL = null;
        } else {
            this.LJLIIIL = permissionStructV2;
        }
        if ((i3 & 16384) == 0) {
            this.LJLIIL = null;
        } else {
            this.LJLIIL = num15;
        }
        if ((i3 & 32768) == 0) {
            this.LJLIL = null;
        } else {
            this.LJLIL = bool15;
        }
        if ((i3 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJLILLLLZI = null;
        } else {
            this.LJLILLLLZI = bool16;
        }
        if ((i3 & 131072) == 0) {
            this.LJLJI = null;
        } else {
            this.LJLJI = num16;
        }
        if ((i3 & 262144) == 0) {
            this.LJLJJI = null;
        } else {
            this.LJLJJI = num17;
        }
        if ((i3 & 524288) == 0) {
            this.LJLJJL = null;
        } else {
            this.LJLJJL = num18;
        }
        if ((i3 & 1048576) == 0) {
            this.LJLJJLL = null;
        } else {
            this.LJLJJLL = str22;
        }
        if ((i3 & 2097152) == 0) {
            this.LJLJL = null;
        } else {
            this.LJLJL = str23;
        }
        if ((i3 & 4194304) == 0) {
            this.LJLJLJ = null;
        } else {
            this.LJLJLJ = list6;
        }
    }

    public UserBaseStruct() {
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
        this.LJLJI = null;
        this.LJLJJI = null;
        this.LJLJJL = null;
        this.LJLJJLL = null;
        this.LJLJL = null;
        this.LJLJLJ = null;
    }

    static {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        LJLJLLL = new KSerializer[]{null, null, null, null, new ContextualSerializer(orCreateKotlinClass, BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(C0ERS.LIZ), null, null, null, null, null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ArrayListSerializer(new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), c0e83, new KSerializer[0])), null, null, null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, new ArrayListSerializer(new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), c0e83, new KSerializer[0])), null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, new ArrayListSerializer(C0E8U.LIZ), null, null, new ArrayListSerializer(C2394361IhT.LIZ), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(C366480EIh.LIZ)};
    }
}
