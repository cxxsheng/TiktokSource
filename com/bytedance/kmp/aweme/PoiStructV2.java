package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0E94;
import X.C0EG3;
import X.C0EG5;
import X.C0EGD;
import X.C0EGF;
import X.C0EH1;
import X.C0EHI;
import X.C0EI0;
import X.C0EI1;
import X.C0EI2;
import X.C0EI3;
import X.C0EI4;
import X.C0EI5;
import X.C0EI6;
import X.C0EI7;
import X.C0EIE;
import X.C0EJS;
import X.C0EL5;
import X.C2394211IhE;
import X.C364730EBo;
import X.C365720EFj;
import X.C365940EGf;
import X.C366250EHk;
import X.C366390EHy;
import X.C366400EHz;
import X.C366670EJa;
import X.C958360awB;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongArraySerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class PoiStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LLD;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final ShareStructV2 LJFF;
    public final UrlModel LJI;
    public final UrlModel LJII;
    public final UrlModel LJIIIIZZ;
    public final UrlModel LJIIIZ;
    public final String LJIIJ;
    public final AddressStructV2 LJIIJJI;
    public final Integer LJIIL;
    public final Integer LJIILIIL;
    public final Double LJIILJJIL;
    public final Double LJIILL;
    public final Integer LJIILLIIL;
    public final UrlModel LJIIZILJ;
    public final UrlModel LJIJ;
    public final UrlModel LJIJI;
    public final Integer LJIJJ;
    public final String LJIJJLI;
    public final Double LJIL;
    public final Double LJJ;
    public final String LJJI;
    public final String LJJIFFI;
    public final Boolean LJJII;
    public final String LJJIII;
    public final String LJJIIJ;
    public final String LJJIIJZLJL;
    public final Integer LJJIIZ;
    public final Boolean LJJIIZI;
    public final PoiCardStructV2 LJJIJ;
    public final Integer LJJIJIIJI;
    public final List<String> LJJIJIIJIL;
    public final Integer LJJIJIL;
    public final List<PoiFrontendTypeStructV2> LJJIJL;
    public final PoiBackendTypeStructV2 LJJIJLIJ;
    public final UrlModel LJJIL;
    public final Boolean LJJIZ;
    public final Boolean LJJJ;
    public final String LJJJI;
    public final String LJJJIL;
    public final Boolean LJJJJ;
    public final String LJJJJI;
    public final Boolean LJJJJIZL;
    public final Boolean LJJJJJ;
    public final List<PoiIconServiceType> LJJJJJL;
    public final String LJJJJL;
    public final Integer LJJJJLI;
    public final PoiDouLandlordInfoStruct LJJJJLL;
    public final PoiProductSimpleStruct LJJJJZ;
    public final Integer LJJJJZI;
    public final PoiFavRstInfoStruct LJJJLIIL;
    public final List<String> LJJJLL;
    public final List<PoiDetailItemTagStruct> LJJJLZIJ;
    public final PoiLynxStruct LJJJZ;
    public final NearbyTradingDecisionInfo LJJL;
    public final String LJJLI;
    public final String LJJLIIIIJ;
    public final Integer LJJLIIIJ;
    public final List<Integer> LJJLIIIJILLIZJL;
    public final List<PoiRankEntryStruct> LJJLIIIJJI;
    public final String LJJLIIIJJIZ;
    public final String LJJLIIIJL;
    public final Integer LJJLIIIJLJLI;
    public final Boolean LJJLIIIJLLLLLLLZ;
    public final String LJJLIIJ;
    public final Boolean LJJLIL;
    public final String LJJLJ;
    public final String LJJLJLI;
    public final Integer LJJLL;
    public final Boolean LJJZ;
    public final AnchorPostExtStruct LJJZZI;
    public final Boolean LJJZZIII;
    public final Double LJL;
    public final Double LJLI;
    public final Integer LJLIIIL;
    public final List<FulfillTaskStruct> LJLIIL;
    public final List<PoiSearchTagStruct> LJLIL;
    public final Boolean LJLILLLLZI;
    public final List<ChannelExclusiveStruct> LJLJI;
    public final List<StaturatedTag> LJLJJI;
    public final long[] LJLJJL;
    public final long[] LJLJJLL;
    public final PoiPopupWindow LJLJL;
    public final Boolean LJLJLJ;
    public final PoiScoreInfo LJLJLLL;
    public final List<PoiSearchTagV2Struct> LJLL;
    public final PoiTrackParams LJLLI;
    public final LifeVideoRestrictStruct LJLLILLLL;
    public final String LJLLJ;
    public final String LJLLL;
    public final Boolean LJLLLL;
    public final PoiLifeCommerceInfo LJLLLLLL;
    public final PoiSearhCommissionInfoTagStruct LJLZ;
    public final VirtualPoiTypeStruct LJZ;
    public final Boolean LJZI;
    public final Boolean LJZL;
    public final String LL;

    public static final class Companion {
        public final KSerializer<PoiStructV2> serializer() {
            return C0EI4.LIZ;
        }
    }

    public PoiStructV2(int i, int i2, int i3, int i4, String str, String str2, String str3, Integer num, Integer num2, ShareStructV2 shareStructV2, UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3, UrlModel urlModel4, String str4, AddressStructV2 addressStructV2, Integer num3, Integer num4, Double d, Double d2, Integer num5, UrlModel urlModel5, UrlModel urlModel6, UrlModel urlModel7, Integer num6, String str5, Double d3, Double d4, String str6, String str7, Boolean bool, String str8, String str9, String str10, Integer num7, Boolean bool2, PoiCardStructV2 poiCardStructV2, Integer num8, List list, Integer num9, List list2, PoiBackendTypeStructV2 poiBackendTypeStructV2, UrlModel urlModel8, Boolean bool3, Boolean bool4, String str11, String str12, Boolean bool5, String str13, Boolean bool6, Boolean bool7, List list3, String str14, Integer num10, PoiDouLandlordInfoStruct poiDouLandlordInfoStruct, PoiProductSimpleStruct poiProductSimpleStruct, Integer num11, PoiFavRstInfoStruct poiFavRstInfoStruct, List list4, List list5, PoiLynxStruct poiLynxStruct, NearbyTradingDecisionInfo nearbyTradingDecisionInfo, String str15, String str16, Integer num12, List list6, List list7, String str17, String str18, Integer num13, Boolean bool8, String str19, Boolean bool9, String str20, String str21, Integer num14, Boolean bool10, AnchorPostExtStruct anchorPostExtStruct, Boolean bool11, Double d5, Double d6, Integer num15, List list8, List list9, Boolean bool12, List list10, List list11, long[] jArr, long[] jArr2, PoiPopupWindow poiPopupWindow, Boolean bool13, PoiScoreInfo poiScoreInfo, List list12, PoiTrackParams poiTrackParams, LifeVideoRestrictStruct lifeVideoRestrictStruct, String str22, String str23, Boolean bool14, PoiLifeCommerceInfo poiLifeCommerceInfo, PoiSearhCommissionInfoTagStruct poiSearhCommissionInfoTagStruct, VirtualPoiTypeStruct virtualPoiTypeStruct, Boolean bool15, Boolean bool16, String str24) {
        if (0 != 0) {
            PluginExceptionsKt.throwArrayMissingFieldException(new int[]{i, i2, i3, i4}, new int[]{0, 0, 0, 0}, C0EI4.LIZIZ);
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
            this.LJFF = shareStructV2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = urlModel;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = urlModel2;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = urlModel3;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = urlModel4;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = str4;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = addressStructV2;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = num3;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = num4;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = d;
        }
        if ((i & 32768) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = d2;
        }
        if ((i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = num5;
        }
        if ((i & 131072) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = urlModel5;
        }
        if ((i & 262144) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = urlModel6;
        }
        if ((i & 524288) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = urlModel7;
        }
        if ((i & 1048576) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = num6;
        }
        if ((i & 2097152) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = str5;
        }
        if ((i & 4194304) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = d3;
        }
        if ((i & 8388608) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = d4;
        }
        if ((i & ViewCompat.MEASURED_STATE_TOO_SMALL) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = str6;
        }
        if ((33554432 & i) == 0) {
            this.LJJIFFI = null;
        } else {
            this.LJJIFFI = str7;
        }
        if ((67108864 & i) == 0) {
            this.LJJII = null;
        } else {
            this.LJJII = bool;
        }
        if ((134217728 & i) == 0) {
            this.LJJIII = null;
        } else {
            this.LJJIII = str8;
        }
        if ((268435456 & i) == 0) {
            this.LJJIIJ = null;
        } else {
            this.LJJIIJ = str9;
        }
        if ((536870912 & i) == 0) {
            this.LJJIIJZLJL = null;
        } else {
            this.LJJIIJZLJL = str10;
        }
        if ((1073741824 & i) == 0) {
            this.LJJIIZ = null;
        } else {
            this.LJJIIZ = num7;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.LJJIIZI = null;
        } else {
            this.LJJIIZI = bool2;
        }
        if ((i2 & 1) == 0) {
            this.LJJIJ = null;
        } else {
            this.LJJIJ = poiCardStructV2;
        }
        if ((i2 & 2) == 0) {
            this.LJJIJIIJI = null;
        } else {
            this.LJJIJIIJI = num8;
        }
        if ((i2 & 4) == 0) {
            this.LJJIJIIJIL = null;
        } else {
            this.LJJIJIIJIL = list;
        }
        if ((i2 & 8) == 0) {
            this.LJJIJIL = null;
        } else {
            this.LJJIJIL = num9;
        }
        if ((i2 & 16) == 0) {
            this.LJJIJL = null;
        } else {
            this.LJJIJL = list2;
        }
        if ((i2 & 32) == 0) {
            this.LJJIJLIJ = null;
        } else {
            this.LJJIJLIJ = poiBackendTypeStructV2;
        }
        if ((i2 & 64) == 0) {
            this.LJJIL = null;
        } else {
            this.LJJIL = urlModel8;
        }
        if ((i2 & 128) == 0) {
            this.LJJIZ = null;
        } else {
            this.LJJIZ = bool3;
        }
        if ((i2 & 256) == 0) {
            this.LJJJ = null;
        } else {
            this.LJJJ = bool4;
        }
        if ((i2 & 512) == 0) {
            this.LJJJI = null;
        } else {
            this.LJJJI = str11;
        }
        if ((i2 & 1024) == 0) {
            this.LJJJIL = null;
        } else {
            this.LJJJIL = str12;
        }
        if ((i2 & 2048) == 0) {
            this.LJJJJ = null;
        } else {
            this.LJJJJ = bool5;
        }
        if ((i2 & 4096) == 0) {
            this.LJJJJI = null;
        } else {
            this.LJJJJI = str13;
        }
        if ((i2 & 8192) == 0) {
            this.LJJJJIZL = null;
        } else {
            this.LJJJJIZL = bool6;
        }
        if ((i2 & 16384) == 0) {
            this.LJJJJJ = null;
        } else {
            this.LJJJJJ = bool7;
        }
        if ((i2 & 32768) == 0) {
            this.LJJJJJL = null;
        } else {
            this.LJJJJJL = list3;
        }
        if ((i2 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJJJJL = null;
        } else {
            this.LJJJJL = str14;
        }
        if ((i2 & 131072) == 0) {
            this.LJJJJLI = null;
        } else {
            this.LJJJJLI = num10;
        }
        if ((i2 & 262144) == 0) {
            this.LJJJJLL = null;
        } else {
            this.LJJJJLL = poiDouLandlordInfoStruct;
        }
        if ((i2 & 524288) == 0) {
            this.LJJJJZ = null;
        } else {
            this.LJJJJZ = poiProductSimpleStruct;
        }
        if ((i2 & 1048576) == 0) {
            this.LJJJJZI = null;
        } else {
            this.LJJJJZI = num11;
        }
        if ((i2 & 2097152) == 0) {
            this.LJJJLIIL = null;
        } else {
            this.LJJJLIIL = poiFavRstInfoStruct;
        }
        if ((i2 & 4194304) == 0) {
            this.LJJJLL = null;
        } else {
            this.LJJJLL = list4;
        }
        if ((i2 & 8388608) == 0) {
            this.LJJJLZIJ = null;
        } else {
            this.LJJJLZIJ = list5;
        }
        if ((i2 & ViewCompat.MEASURED_STATE_TOO_SMALL) == 0) {
            this.LJJJZ = null;
        } else {
            this.LJJJZ = poiLynxStruct;
        }
        if ((33554432 & i2) == 0) {
            this.LJJL = null;
        } else {
            this.LJJL = nearbyTradingDecisionInfo;
        }
        if ((67108864 & i2) == 0) {
            this.LJJLI = null;
        } else {
            this.LJJLI = str15;
        }
        if ((134217728 & i2) == 0) {
            this.LJJLIIIIJ = null;
        } else {
            this.LJJLIIIIJ = str16;
        }
        if ((268435456 & i2) == 0) {
            this.LJJLIIIJ = null;
        } else {
            this.LJJLIIIJ = num12;
        }
        if ((536870912 & i2) == 0) {
            this.LJJLIIIJILLIZJL = null;
        } else {
            this.LJJLIIIJILLIZJL = list6;
        }
        if ((1073741824 & i2) == 0) {
            this.LJJLIIIJJI = null;
        } else {
            this.LJJLIIIJJI = list7;
        }
        if ((Integer.MIN_VALUE & i2) == 0) {
            this.LJJLIIIJJIZ = null;
        } else {
            this.LJJLIIIJJIZ = str17;
        }
        if ((i3 & 1) == 0) {
            this.LJJLIIIJL = null;
        } else {
            this.LJJLIIIJL = str18;
        }
        if ((i3 & 2) == 0) {
            this.LJJLIIIJLJLI = null;
        } else {
            this.LJJLIIIJLJLI = num13;
        }
        if ((i3 & 4) == 0) {
            this.LJJLIIIJLLLLLLLZ = null;
        } else {
            this.LJJLIIIJLLLLLLLZ = bool8;
        }
        if ((i3 & 8) == 0) {
            this.LJJLIIJ = null;
        } else {
            this.LJJLIIJ = str19;
        }
        if ((i3 & 16) == 0) {
            this.LJJLIL = null;
        } else {
            this.LJJLIL = bool9;
        }
        if ((i3 & 32) == 0) {
            this.LJJLJ = null;
        } else {
            this.LJJLJ = str20;
        }
        if ((i3 & 64) == 0) {
            this.LJJLJLI = null;
        } else {
            this.LJJLJLI = str21;
        }
        if ((i3 & 128) == 0) {
            this.LJJLL = null;
        } else {
            this.LJJLL = num14;
        }
        if ((i3 & 256) == 0) {
            this.LJJZ = null;
        } else {
            this.LJJZ = bool10;
        }
        if ((i3 & 512) == 0) {
            this.LJJZZI = null;
        } else {
            this.LJJZZI = anchorPostExtStruct;
        }
        if ((i3 & 1024) == 0) {
            this.LJJZZIII = null;
        } else {
            this.LJJZZIII = bool11;
        }
        if ((i3 & 2048) == 0) {
            this.LJL = null;
        } else {
            this.LJL = d5;
        }
        if ((i3 & 4096) == 0) {
            this.LJLI = null;
        } else {
            this.LJLI = d6;
        }
        if ((i3 & 8192) == 0) {
            this.LJLIIIL = null;
        } else {
            this.LJLIIIL = num15;
        }
        if ((i3 & 16384) == 0) {
            this.LJLIIL = null;
        } else {
            this.LJLIIL = list8;
        }
        if ((i3 & 32768) == 0) {
            this.LJLIL = null;
        } else {
            this.LJLIL = list9;
        }
        if ((i3 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJLILLLLZI = null;
        } else {
            this.LJLILLLLZI = bool12;
        }
        if ((i3 & 131072) == 0) {
            this.LJLJI = null;
        } else {
            this.LJLJI = list10;
        }
        if ((i3 & 262144) == 0) {
            this.LJLJJI = null;
        } else {
            this.LJLJJI = list11;
        }
        if ((i3 & 524288) == 0) {
            this.LJLJJL = null;
        } else {
            this.LJLJJL = jArr;
        }
        if ((i3 & 1048576) == 0) {
            this.LJLJJLL = null;
        } else {
            this.LJLJJLL = jArr2;
        }
        if ((i3 & 2097152) == 0) {
            this.LJLJL = null;
        } else {
            this.LJLJL = poiPopupWindow;
        }
        if ((i3 & 4194304) == 0) {
            this.LJLJLJ = null;
        } else {
            this.LJLJLJ = bool13;
        }
        if ((i3 & 8388608) == 0) {
            this.LJLJLLL = null;
        } else {
            this.LJLJLLL = poiScoreInfo;
        }
        if ((i3 & ViewCompat.MEASURED_STATE_TOO_SMALL) == 0) {
            this.LJLL = null;
        } else {
            this.LJLL = list12;
        }
        if ((33554432 & i3) == 0) {
            this.LJLLI = null;
        } else {
            this.LJLLI = poiTrackParams;
        }
        if ((67108864 & i3) == 0) {
            this.LJLLILLLL = null;
        } else {
            this.LJLLILLLL = lifeVideoRestrictStruct;
        }
        if ((134217728 & i3) == 0) {
            this.LJLLJ = null;
        } else {
            this.LJLLJ = str22;
        }
        if ((268435456 & i3) == 0) {
            this.LJLLL = null;
        } else {
            this.LJLLL = str23;
        }
        if ((536870912 & i3) == 0) {
            this.LJLLLL = null;
        } else {
            this.LJLLLL = bool14;
        }
        if ((1073741824 & i3) == 0) {
            this.LJLLLLLL = null;
        } else {
            this.LJLLLLLL = poiLifeCommerceInfo;
        }
        if ((Integer.MIN_VALUE & i3) == 0) {
            this.LJLZ = null;
        } else {
            this.LJLZ = poiSearhCommissionInfoTagStruct;
        }
        if ((i4 & 1) == 0) {
            this.LJZ = null;
        } else {
            this.LJZ = virtualPoiTypeStruct;
        }
        if ((i4 & 2) == 0) {
            this.LJZI = null;
        } else {
            this.LJZI = bool15;
        }
        if ((i4 & 4) == 0) {
            this.LJZL = null;
        } else {
            this.LJZL = bool16;
        }
        if ((i4 & 8) == 0) {
            this.LL = null;
        } else {
            this.LL = str24;
        }
    }

    public PoiStructV2() {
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
        this.LJLJLLL = null;
        this.LJLL = null;
        this.LJLLI = null;
        this.LJLLILLLL = null;
        this.LJLLJ = null;
        this.LJLLL = null;
        this.LJLLLL = null;
        this.LJLLLLLL = null;
        this.LJLZ = null;
        this.LJZ = null;
        this.LJZI = null;
        this.LJZL = null;
        this.LL = null;
    }

    static {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LLD = new KSerializer[]{null, null, null, null, null, null, new ContextualSerializer(orCreateKotlinClass, BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(stringSerializer), null, new ArrayListSerializer(C0EI1.LIZ), null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, null, null, null, null, new ArrayListSerializer(C364730EBo.LIZ), null, null, null, null, null, null, new ArrayListSerializer(stringSerializer), new ArrayListSerializer(C366390EHy.LIZ), null, null, null, null, null, new ArrayListSerializer(IntSerializer.INSTANCE), new ArrayListSerializer(C0EI0.LIZ), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(C366670EJa.LIZ), new ArrayListSerializer(C0EG3.LIZ), null, new ArrayListSerializer(C0EGD.LIZ), new ArrayListSerializer(C0EG5.LIZ), null, null, null, null, null, new ArrayListSerializer(C365940EGf.LIZ), null, null, null, null, null, null, null, null, null, null, null};
    }

    @JvmStatic
    public static final /* synthetic */ void LIZ(PoiStructV2 poiStructV2, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        KSerializer<Object>[] kSerializerArr = LLD;
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 0) || poiStructV2.LIZ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, StringSerializer.INSTANCE, poiStructV2.LIZ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 1) || poiStructV2.LIZIZ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, StringSerializer.INSTANCE, poiStructV2.LIZIZ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 2) || poiStructV2.LIZJ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, StringSerializer.INSTANCE, poiStructV2.LIZJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 3) || poiStructV2.LIZLLL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, IntSerializer.INSTANCE, poiStructV2.LIZLLL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 4) || poiStructV2.LJ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, IntSerializer.INSTANCE, poiStructV2.LJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 5) || poiStructV2.LJFF != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, C2394211IhE.LIZ, poiStructV2.LJFF);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 6) || poiStructV2.LJI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, kSerializerArr[6], poiStructV2.LJI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 7) || poiStructV2.LJII != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 7, kSerializerArr[7], poiStructV2.LJII);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 8) || poiStructV2.LJIIIIZZ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 8, kSerializerArr[8], poiStructV2.LJIIIIZZ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 9) || poiStructV2.LJIIIZ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 9, kSerializerArr[9], poiStructV2.LJIIIZ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 10) || poiStructV2.LJIIJ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 10, StringSerializer.INSTANCE, poiStructV2.LJIIJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 11) || poiStructV2.LJIIJJI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 11, C958360awB.LIZ, poiStructV2.LJIIJJI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 12) || poiStructV2.LJIIL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 12, IntSerializer.INSTANCE, poiStructV2.LJIIL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 13) || poiStructV2.LJIILIIL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 13, IntSerializer.INSTANCE, poiStructV2.LJIILIIL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 14) || poiStructV2.LJIILJJIL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 14, DoubleSerializer.INSTANCE, poiStructV2.LJIILJJIL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 15) || poiStructV2.LJIILL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 15, DoubleSerializer.INSTANCE, poiStructV2.LJIILL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 16) || poiStructV2.LJIILLIIL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 16, IntSerializer.INSTANCE, poiStructV2.LJIILLIIL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 17) || poiStructV2.LJIIZILJ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 17, kSerializerArr[17], poiStructV2.LJIIZILJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 18) || poiStructV2.LJIJ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 18, kSerializerArr[18], poiStructV2.LJIJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 19) || poiStructV2.LJIJI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 19, kSerializerArr[19], poiStructV2.LJIJI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 20) || poiStructV2.LJIJJ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 20, IntSerializer.INSTANCE, poiStructV2.LJIJJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 21) || poiStructV2.LJIJJLI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 21, StringSerializer.INSTANCE, poiStructV2.LJIJJLI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 22) || poiStructV2.LJIL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 22, DoubleSerializer.INSTANCE, poiStructV2.LJIL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 23) || poiStructV2.LJJ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 23, DoubleSerializer.INSTANCE, poiStructV2.LJJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 24) || poiStructV2.LJJI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 24, StringSerializer.INSTANCE, poiStructV2.LJJI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 25) || poiStructV2.LJJIFFI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 25, StringSerializer.INSTANCE, poiStructV2.LJJIFFI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 26) || poiStructV2.LJJII != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 26, BooleanSerializer.INSTANCE, poiStructV2.LJJII);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 27) || poiStructV2.LJJIII != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 27, StringSerializer.INSTANCE, poiStructV2.LJJIII);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 28) || poiStructV2.LJJIIJ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 28, StringSerializer.INSTANCE, poiStructV2.LJJIIJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 29) || poiStructV2.LJJIIJZLJL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 29, StringSerializer.INSTANCE, poiStructV2.LJJIIJZLJL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 30) || poiStructV2.LJJIIZ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 30, IntSerializer.INSTANCE, poiStructV2.LJJIIZ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 31) || poiStructV2.LJJIIZI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 31, BooleanSerializer.INSTANCE, poiStructV2.LJJIIZI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 32) || poiStructV2.LJJIJ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 32, C0EGF.LIZ, poiStructV2.LJJIJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 33) || poiStructV2.LJJIJIIJI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 33, IntSerializer.INSTANCE, poiStructV2.LJJIJIIJI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 34) || poiStructV2.LJJIJIIJIL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 34, kSerializerArr[34], poiStructV2.LJJIJIIJIL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 35) || poiStructV2.LJJIJIL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 35, IntSerializer.INSTANCE, poiStructV2.LJJIJIL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 36) || poiStructV2.LJJIJL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 36, kSerializerArr[36], poiStructV2.LJJIJL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 37) || poiStructV2.LJJIJLIJ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 37, C365720EFj.LIZ, poiStructV2.LJJIJLIJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 38) || poiStructV2.LJJIL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 38, kSerializerArr[38], poiStructV2.LJJIL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 39) || poiStructV2.LJJIZ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 39, BooleanSerializer.INSTANCE, poiStructV2.LJJIZ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 40) || poiStructV2.LJJJ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 40, BooleanSerializer.INSTANCE, poiStructV2.LJJJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 41) || poiStructV2.LJJJI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 41, StringSerializer.INSTANCE, poiStructV2.LJJJI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 42) || poiStructV2.LJJJIL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 42, StringSerializer.INSTANCE, poiStructV2.LJJJIL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 43) || poiStructV2.LJJJJ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 43, BooleanSerializer.INSTANCE, poiStructV2.LJJJJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 44) || poiStructV2.LJJJJI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 44, StringSerializer.INSTANCE, poiStructV2.LJJJJI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 45) || poiStructV2.LJJJJIZL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 45, BooleanSerializer.INSTANCE, poiStructV2.LJJJJIZL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 46) || poiStructV2.LJJJJJ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 46, BooleanSerializer.INSTANCE, poiStructV2.LJJJJJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 47) || poiStructV2.LJJJJJL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 47, kSerializerArr[47], poiStructV2.LJJJJJL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 48) || poiStructV2.LJJJJL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 48, StringSerializer.INSTANCE, poiStructV2.LJJJJL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 49) || poiStructV2.LJJJJLI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 49, IntSerializer.INSTANCE, poiStructV2.LJJJJLI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 50) || poiStructV2.LJJJJLL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 50, C0E94.LIZ, poiStructV2.LJJJJLL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 51) || poiStructV2.LJJJJZ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 51, C0EHI.LIZ, poiStructV2.LJJJJZ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 52) || poiStructV2.LJJJJZI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 52, IntSerializer.INSTANCE, poiStructV2.LJJJJZI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 53) || poiStructV2.LJJJLIIL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 53, C0EJS.LIZ, poiStructV2.LJJJLIIL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 54) || poiStructV2.LJJJLL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 54, kSerializerArr[54], poiStructV2.LJJJLL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 55) || poiStructV2.LJJJLZIJ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 55, kSerializerArr[55], poiStructV2.LJJJLZIJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 56) || poiStructV2.LJJJZ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 56, C0EI2.LIZ, poiStructV2.LJJJZ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 57) || poiStructV2.LJJL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 57, C0EL5.LIZ, poiStructV2.LJJL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 58) || poiStructV2.LJJLI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 58, StringSerializer.INSTANCE, poiStructV2.LJJLI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 59) || poiStructV2.LJJLIIIIJ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 59, StringSerializer.INSTANCE, poiStructV2.LJJLIIIIJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 60) || poiStructV2.LJJLIIIJ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 60, IntSerializer.INSTANCE, poiStructV2.LJJLIIIJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 61) || poiStructV2.LJJLIIIJILLIZJL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 61, kSerializerArr[61], poiStructV2.LJJLIIIJILLIZJL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 62) || poiStructV2.LJJLIIIJJI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 62, kSerializerArr[62], poiStructV2.LJJLIIIJJI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 63) || poiStructV2.LJJLIIIJJIZ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 63, StringSerializer.INSTANCE, poiStructV2.LJJLIIIJJIZ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 64) || poiStructV2.LJJLIIIJL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 64, StringSerializer.INSTANCE, poiStructV2.LJJLIIIJL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 65) || poiStructV2.LJJLIIIJLJLI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 65, IntSerializer.INSTANCE, poiStructV2.LJJLIIIJLJLI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 66) || poiStructV2.LJJLIIIJLLLLLLLZ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 66, BooleanSerializer.INSTANCE, poiStructV2.LJJLIIIJLLLLLLLZ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 67) || poiStructV2.LJJLIIJ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 67, StringSerializer.INSTANCE, poiStructV2.LJJLIIJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 68) || poiStructV2.LJJLIL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 68, BooleanSerializer.INSTANCE, poiStructV2.LJJLIL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 69) || poiStructV2.LJJLJ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 69, StringSerializer.INSTANCE, poiStructV2.LJJLJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 70) || poiStructV2.LJJLJLI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 70, StringSerializer.INSTANCE, poiStructV2.LJJLJLI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 71) || poiStructV2.LJJLL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 71, IntSerializer.INSTANCE, poiStructV2.LJJLL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 72) || poiStructV2.LJJZ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 72, BooleanSerializer.INSTANCE, poiStructV2.LJJZ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 73) || poiStructV2.LJJZZI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 73, C0EI7.LIZ, poiStructV2.LJJZZI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 74) || poiStructV2.LJJZZIII != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 74, BooleanSerializer.INSTANCE, poiStructV2.LJJZZIII);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 75) || poiStructV2.LJL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 75, DoubleSerializer.INSTANCE, poiStructV2.LJL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 76) || poiStructV2.LJLI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 76, DoubleSerializer.INSTANCE, poiStructV2.LJLI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 77) || poiStructV2.LJLIIIL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 77, IntSerializer.INSTANCE, poiStructV2.LJLIIIL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 78) || poiStructV2.LJLIIL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 78, kSerializerArr[78], poiStructV2.LJLIIL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 79) || poiStructV2.LJLIL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 79, kSerializerArr[79], poiStructV2.LJLIL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 80) || poiStructV2.LJLILLLLZI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 80, BooleanSerializer.INSTANCE, poiStructV2.LJLILLLLZI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 81) || poiStructV2.LJLJI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 81, kSerializerArr[81], poiStructV2.LJLJI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 82) || poiStructV2.LJLJJI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 82, kSerializerArr[82], poiStructV2.LJLJJI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 83) || poiStructV2.LJLJJL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 83, LongArraySerializer.INSTANCE, poiStructV2.LJLJJL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 84) || poiStructV2.LJLJJLL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 84, LongArraySerializer.INSTANCE, poiStructV2.LJLJJLL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 85) || poiStructV2.LJLJL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 85, C0EI5.LIZ, poiStructV2.LJLJL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 86) || poiStructV2.LJLJLJ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 86, BooleanSerializer.INSTANCE, poiStructV2.LJLJLJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 87) || poiStructV2.LJLJLLL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 87, C0EIE.LIZ, poiStructV2.LJLJLLL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 88) || poiStructV2.LJLL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 88, kSerializerArr[88], poiStructV2.LJLL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 89) || poiStructV2.LJLLI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 89, C0EI6.LIZ, poiStructV2.LJLLI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 90) || poiStructV2.LJLLILLLL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 90, C366400EHz.LIZ, poiStructV2.LJLLILLLL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 91) || poiStructV2.LJLLJ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 91, StringSerializer.INSTANCE, poiStructV2.LJLLJ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 92) || poiStructV2.LJLLL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 92, StringSerializer.INSTANCE, poiStructV2.LJLLL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 93) || poiStructV2.LJLLLL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 93, BooleanSerializer.INSTANCE, poiStructV2.LJLLLL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 94) || poiStructV2.LJLLLLLL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 94, C366250EHk.LIZ, poiStructV2.LJLLLLLL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 95) || poiStructV2.LJLZ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 95, C0EH1.LIZ, poiStructV2.LJLZ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 96) || poiStructV2.LJZ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 96, C0EI3.LIZ, poiStructV2.LJZ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 97) || poiStructV2.LJZI != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 97, BooleanSerializer.INSTANCE, poiStructV2.LJZI);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 98) || poiStructV2.LJZL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 98, BooleanSerializer.INSTANCE, poiStructV2.LJZL);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 99) || poiStructV2.LL != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 99, StringSerializer.INSTANCE, poiStructV2.LL);
        }
    }
}
