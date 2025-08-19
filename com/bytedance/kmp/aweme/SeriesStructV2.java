package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0ER3;
import X.C0ER4;
import X.C368720EQx;
import androidx.core.view.ViewCompat;
import com.huawei.updatesdk.service.appmgr.bean.a;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SeriesStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJLIIIJILLIZJL;
    public final String LIZ;
    public final String LIZIZ;
    public final UrlModel LIZJ;
    public final UrlModel LIZLLL;
    public final SeriesStatusStructV2 LJ;
    public final SeriesStatsStructV2 LJFF;
    public final String LJI;
    public final UserStructV2 LJII;
    public final String LJIIIIZZ;
    public final ShareStructV2 LJIIIZ;
    public final Integer LJIIJ;
    public final ChargeStrategyStructV2 LJIIJJI;
    public final MixChargeStructV2 LJIIL;
    public final Integer LJIILIIL;
    public final SeriesIcpStructV2 LJIILJJIL;
    public final EntVIPDataStructV2 LJIILL;
    public final String LJIILLIIL;
    public final EntPreAccessDataStructV2 LJIIZILJ;
    public final String LJIJ;
    public final SeriesUIConfigV2 LJIJI;
    public final List<Integer> LJIJJ;
    public final AdSettingInfoV2 LJIJJLI;
    public final long[] LJIL;
    public final ReCreationMatchedStartPlayInfoV2 LJJ;
    public final SeriesBarTagInfoV2 LJJI;
    public final MarketingExposureInfoV2 LJJIFFI;
    public final SeriesAwemeRecommendEntranceStructV2 LJJII;
    public final CustomCoverLabelStructV2 LJJIII;
    public final SeriesCommentTopBarV2 LJJIIJ;
    public final FeedContinuePlayBlockStrategyV2 LJJIIJZLJL;
    public final SeriesLimitFreeConfigV2 LJJIIZ;
    public final List<SeriesContentStructV2> LJJIIZI;
    public final SeriesRightsInfoV2 LJJIJ;
    public final Boolean LJJIJIIJI;
    public final Integer LJJIJIIJIL;
    public final SeriesInteractiveV2 LJJIJIL;
    public final UrlModel LJJIJL;
    public final Integer LJJIJLIJ;
    public final Integer LJJIL;
    public final UrlModel LJJIZ;
    public final SeriesRankInfoStructV2 LJJJ;
    public final List<SeriesPlayerStructV2> LJJJI;
    public final Long LJJJIL;
    public final Long LJJJJ;
    public final long[] LJJJJI;
    public final Integer LJJJJIZL;
    public final DogCardInfoStruct LJJJJJ;
    public final List<SeriesContentStructV2> LJJJJJL;
    public final List<SeriesPlayerStructV2> LJJJJL;
    public final Long LJJJJLI;
    public final String LJJJJLL;
    public final Long LJJJJZ;
    public final Integer LJJJJZI;
    public final Long LJJJLIIL;
    public final Boolean LJJJLL;
    public final int[] LJJJLZIJ;
    public final Long LJJJZ;
    public final UrlModel LJJL;
    public final AwemeStructV2 LJJLI;
    public final ReCreationMatchedWatchedInfo LJJLIIIIJ;
    public final SeriesBillboardInfo LJJLIIIJ;

    public static final class Companion {
        public final KSerializer<SeriesStructV2> serializer() {
            return C368720EQx.LIZ;
        }
    }

    public SeriesStructV2() {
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
    }

    static {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        C0ER3 c0er3 = C0ER3.LIZ;
        C0ER4 c0er4 = C0ER4.LIZ;
        LJJLIIIJILLIZJL = new KSerializer[]{null, null, new ContextualSerializer(orCreateKotlinClass, BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(IntSerializer.INSTANCE), null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(c0er3), null, null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, new ArrayListSerializer(c0er4), null, null, null, null, null, new ArrayListSerializer(c0er3), new ArrayListSerializer(c0er4), null, null, null, null, null, null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null};
    }

    public SeriesStructV2(int i, int i2, String str, String str2, UrlModel urlModel, UrlModel urlModel2, SeriesStatusStructV2 seriesStatusStructV2, SeriesStatsStructV2 seriesStatsStructV2, String str3, UserStructV2 userStructV2, String str4, ShareStructV2 shareStructV2, Integer num, ChargeStrategyStructV2 chargeStrategyStructV2, MixChargeStructV2 mixChargeStructV2, Integer num2, SeriesIcpStructV2 seriesIcpStructV2, EntVIPDataStructV2 entVIPDataStructV2, String str5, EntPreAccessDataStructV2 entPreAccessDataStructV2, String str6, SeriesUIConfigV2 seriesUIConfigV2, List list, AdSettingInfoV2 adSettingInfoV2, long[] jArr, ReCreationMatchedStartPlayInfoV2 reCreationMatchedStartPlayInfoV2, SeriesBarTagInfoV2 seriesBarTagInfoV2, MarketingExposureInfoV2 marketingExposureInfoV2, SeriesAwemeRecommendEntranceStructV2 seriesAwemeRecommendEntranceStructV2, CustomCoverLabelStructV2 customCoverLabelStructV2, SeriesCommentTopBarV2 seriesCommentTopBarV2, FeedContinuePlayBlockStrategyV2 feedContinuePlayBlockStrategyV2, SeriesLimitFreeConfigV2 seriesLimitFreeConfigV2, List list2, SeriesRightsInfoV2 seriesRightsInfoV2, Boolean bool, Integer num3, SeriesInteractiveV2 seriesInteractiveV2, UrlModel urlModel3, Integer num4, Integer num5, UrlModel urlModel4, SeriesRankInfoStructV2 seriesRankInfoStructV2, List list3, Long l, Long l2, long[] jArr2, Integer num6, DogCardInfoStruct dogCardInfoStruct, List list4, List list5, Long l3, String str7, Long l4, Integer num7, Long l5, Boolean bool2, int[] iArr, Long l6, UrlModel urlModel5, AwemeStructV2 awemeStructV2, ReCreationMatchedWatchedInfo reCreationMatchedWatchedInfo, SeriesBillboardInfo seriesBillboardInfo) {
        if (0 != 0) {
            PluginExceptionsKt.throwArrayMissingFieldException(new int[]{i, i2}, new int[]{0, 0}, C368720EQx.LIZIZ);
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
            this.LIZJ = urlModel;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = urlModel2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = seriesStatusStructV2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = seriesStatsStructV2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str3;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = userStructV2;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str4;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = shareStructV2;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = num;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = chargeStrategyStructV2;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = mixChargeStructV2;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = num2;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = seriesIcpStructV2;
        }
        if ((i & 32768) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = entVIPDataStructV2;
        }
        if ((i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = str5;
        }
        if ((i & 131072) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = entPreAccessDataStructV2;
        }
        if ((i & 262144) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = str6;
        }
        if ((i & 524288) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = seriesUIConfigV2;
        }
        if ((i & 1048576) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = list;
        }
        if ((i & 2097152) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = adSettingInfoV2;
        }
        if ((i & 4194304) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = jArr;
        }
        if ((i & 8388608) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = reCreationMatchedStartPlayInfoV2;
        }
        if ((i & ViewCompat.MEASURED_STATE_TOO_SMALL) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = seriesBarTagInfoV2;
        }
        if ((i & a.PARSE_IS_REMOVABLE_PREINSTALLED_APK) == 0) {
            this.LJJIFFI = null;
        } else {
            this.LJJIFFI = marketingExposureInfoV2;
        }
        if ((67108864 & i) == 0) {
            this.LJJII = null;
        } else {
            this.LJJII = seriesAwemeRecommendEntranceStructV2;
        }
        if ((134217728 & i) == 0) {
            this.LJJIII = null;
        } else {
            this.LJJIII = customCoverLabelStructV2;
        }
        if ((268435456 & i) == 0) {
            this.LJJIIJ = null;
        } else {
            this.LJJIIJ = seriesCommentTopBarV2;
        }
        if ((536870912 & i) == 0) {
            this.LJJIIJZLJL = null;
        } else {
            this.LJJIIJZLJL = feedContinuePlayBlockStrategyV2;
        }
        if ((1073741824 & i) == 0) {
            this.LJJIIZ = null;
        } else {
            this.LJJIIZ = seriesLimitFreeConfigV2;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.LJJIIZI = null;
        } else {
            this.LJJIIZI = list2;
        }
        if ((i2 & 1) == 0) {
            this.LJJIJ = null;
        } else {
            this.LJJIJ = seriesRightsInfoV2;
        }
        if ((i2 & 2) == 0) {
            this.LJJIJIIJI = null;
        } else {
            this.LJJIJIIJI = bool;
        }
        if ((i2 & 4) == 0) {
            this.LJJIJIIJIL = null;
        } else {
            this.LJJIJIIJIL = num3;
        }
        if ((i2 & 8) == 0) {
            this.LJJIJIL = null;
        } else {
            this.LJJIJIL = seriesInteractiveV2;
        }
        if ((i2 & 16) == 0) {
            this.LJJIJL = null;
        } else {
            this.LJJIJL = urlModel3;
        }
        if ((i2 & 32) == 0) {
            this.LJJIJLIJ = null;
        } else {
            this.LJJIJLIJ = num4;
        }
        if ((i2 & 64) == 0) {
            this.LJJIL = null;
        } else {
            this.LJJIL = num5;
        }
        if ((i2 & 128) == 0) {
            this.LJJIZ = null;
        } else {
            this.LJJIZ = urlModel4;
        }
        if ((i2 & 256) == 0) {
            this.LJJJ = null;
        } else {
            this.LJJJ = seriesRankInfoStructV2;
        }
        if ((i2 & 512) == 0) {
            this.LJJJI = null;
        } else {
            this.LJJJI = list3;
        }
        if ((i2 & 1024) == 0) {
            this.LJJJIL = null;
        } else {
            this.LJJJIL = l;
        }
        if ((i2 & 2048) == 0) {
            this.LJJJJ = null;
        } else {
            this.LJJJJ = l2;
        }
        if ((i2 & 4096) == 0) {
            this.LJJJJI = null;
        } else {
            this.LJJJJI = jArr2;
        }
        if ((i2 & 8192) == 0) {
            this.LJJJJIZL = null;
        } else {
            this.LJJJJIZL = num6;
        }
        if ((i2 & 16384) == 0) {
            this.LJJJJJ = null;
        } else {
            this.LJJJJJ = dogCardInfoStruct;
        }
        if ((i2 & 32768) == 0) {
            this.LJJJJJL = null;
        } else {
            this.LJJJJJL = list4;
        }
        if ((i2 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJJJJL = null;
        } else {
            this.LJJJJL = list5;
        }
        if ((i2 & 131072) == 0) {
            this.LJJJJLI = null;
        } else {
            this.LJJJJLI = l3;
        }
        if ((i2 & 262144) == 0) {
            this.LJJJJLL = null;
        } else {
            this.LJJJJLL = str7;
        }
        if ((i2 & 524288) == 0) {
            this.LJJJJZ = null;
        } else {
            this.LJJJJZ = l4;
        }
        if ((i2 & 1048576) == 0) {
            this.LJJJJZI = null;
        } else {
            this.LJJJJZI = num7;
        }
        if ((i2 & 2097152) == 0) {
            this.LJJJLIIL = null;
        } else {
            this.LJJJLIIL = l5;
        }
        if ((i2 & 4194304) == 0) {
            this.LJJJLL = null;
        } else {
            this.LJJJLL = bool2;
        }
        if ((i2 & 8388608) == 0) {
            this.LJJJLZIJ = null;
        } else {
            this.LJJJLZIJ = iArr;
        }
        if ((i2 & ViewCompat.MEASURED_STATE_TOO_SMALL) == 0) {
            this.LJJJZ = null;
        } else {
            this.LJJJZ = l6;
        }
        if ((i2 & a.PARSE_IS_REMOVABLE_PREINSTALLED_APK) == 0) {
            this.LJJL = null;
        } else {
            this.LJJL = urlModel5;
        }
        if ((67108864 & i2) == 0) {
            this.LJJLI = null;
        } else {
            this.LJJLI = awemeStructV2;
        }
        if ((134217728 & i2) == 0) {
            this.LJJLIIIIJ = null;
        } else {
            this.LJJLIIIIJ = reCreationMatchedWatchedInfo;
        }
        if ((268435456 & i2) == 0) {
            this.LJJLIIIJ = null;
        } else {
            this.LJJLIIIJ = seriesBillboardInfo;
        }
    }
}
