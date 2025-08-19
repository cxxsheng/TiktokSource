package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0EOK;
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
/* loaded from: classes54.dex */
public final class SearchExtraStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJJJJL = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(TextExtraStructV2$$serializer.LIZ), null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};
    public final Long LIZ;
    public final SearchShopStruct LIZIZ;
    public final LiveProductStruct LIZJ;
    public final VideoFooterStruct LIZLLL;
    public final DynamicStruct LJ;
    public final DynamicStruct LJFF;
    public final DynamicStruct LJI;
    public final LogImpressionStruct LJII;
    public final ViewControlStruct LJIIIIZZ;
    public final String LJIIIZ;
    public final PoiInfoStruct LJIIJ;
    public final Boolean LJIIJJI;
    public final Integer LJIIL;
    public final LifeLiveStruct LJIILIIL;
    public final String LJIILJJIL;
    public final List<TextExtraStructV2> LJIILL;
    public final SearchNormalAnchorInfoStruct LJIILLIIL;
    public final RawMapStruct LJIIZILJ;
    public final String LJIJ;
    public final UrlModel LJIJI;
    public final RelatedPoiWords LJIJJ;
    public final String LJIJJLI;
    public final EcomEnterInnerInfoStruct LJIL;
    public final VideoKeySegment LJJ;
    public final String LJJI;
    public final VideoNotesV2 LJJIFFI;
    public final Boolean LJJII;
    public final SearchCardBtmStruct LJJIII;
    public final SearchCardBtmStruct LJJIIJ;
    public final VideoSummaryStruct LJJIIJZLJL;
    public final VideoNotesV2 LJJIIZ;
    public final String LJJIIZI;
    public final VideoAiDesc LJJIJ;
    public final Integer LJJIJIIJI;
    public final VideoPanelPrefix LJJIJIIJIL;
    public final SearchBcmParams LJJIJIL;
    public final RawMapStruct LJJIJL;
    public final SearchLifeRateStrcut LJJIJLIJ;
    public final VideoPanelSuffix LJJIL;
    public final RawMapStruct LJJIZ;
    public final Integer LJJJ;
    public final SuggestInfoStruct LJJJI;
    public final Integer LJJJIL;
    public final ShopExtraStruct LJJJJ;
    public final Boolean LJJJJI;
    public final AiBotAbstractStruct LJJJJIZL;
    public final SearchNormalAnchorInfoStruct LJJJJJ;

    public static final class Companion {
        public final KSerializer<SearchExtraStruct> serializer() {
            return C0EOK.LIZ;
        }
    }

    public SearchExtraStruct() {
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
    }

    public SearchExtraStruct(int i, int i2, Long l, SearchShopStruct searchShopStruct, LiveProductStruct liveProductStruct, VideoFooterStruct videoFooterStruct, DynamicStruct dynamicStruct, DynamicStruct dynamicStruct2, DynamicStruct dynamicStruct3, LogImpressionStruct logImpressionStruct, ViewControlStruct viewControlStruct, String str, PoiInfoStruct poiInfoStruct, Boolean bool, Integer num, LifeLiveStruct lifeLiveStruct, String str2, List list, SearchNormalAnchorInfoStruct searchNormalAnchorInfoStruct, RawMapStruct rawMapStruct, String str3, UrlModel urlModel, RelatedPoiWords relatedPoiWords, String str4, EcomEnterInnerInfoStruct ecomEnterInnerInfoStruct, VideoKeySegment videoKeySegment, String str5, VideoNotesV2 videoNotesV2, Boolean bool2, SearchCardBtmStruct searchCardBtmStruct, SearchCardBtmStruct searchCardBtmStruct2, VideoSummaryStruct videoSummaryStruct, VideoNotesV2 videoNotesV22, String str6, VideoAiDesc videoAiDesc, Integer num2, VideoPanelPrefix videoPanelPrefix, SearchBcmParams searchBcmParams, RawMapStruct rawMapStruct2, SearchLifeRateStrcut searchLifeRateStrcut, VideoPanelSuffix videoPanelSuffix, RawMapStruct rawMapStruct3, Integer num3, SuggestInfoStruct suggestInfoStruct, Integer num4, ShopExtraStruct shopExtraStruct, Boolean bool3, AiBotAbstractStruct aiBotAbstractStruct, SearchNormalAnchorInfoStruct searchNormalAnchorInfoStruct2) {
        if (0 != 0) {
            PluginExceptionsKt.throwArrayMissingFieldException(new int[]{i, i2}, new int[]{0, 0}, C0EOK.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = searchShopStruct;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = liveProductStruct;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = videoFooterStruct;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = dynamicStruct;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = dynamicStruct2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = dynamicStruct3;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = logImpressionStruct;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = viewControlStruct;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = poiInfoStruct;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = bool;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = num;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = lifeLiveStruct;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = str2;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = list;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = searchNormalAnchorInfoStruct;
        }
        if ((131072 & i) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = rawMapStruct;
        }
        if ((262144 & i) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = str3;
        }
        if ((524288 & i) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = urlModel;
        }
        if ((1048576 & i) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = relatedPoiWords;
        }
        if ((2097152 & i) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = str4;
        }
        if ((4194304 & i) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = ecomEnterInnerInfoStruct;
        }
        if ((8388608 & i) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = videoKeySegment;
        }
        if ((16777216 & i) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = str5;
        }
        if ((33554432 & i) == 0) {
            this.LJJIFFI = null;
        } else {
            this.LJJIFFI = videoNotesV2;
        }
        if ((67108864 & i) == 0) {
            this.LJJII = null;
        } else {
            this.LJJII = bool2;
        }
        if ((134217728 & i) == 0) {
            this.LJJIII = null;
        } else {
            this.LJJIII = searchCardBtmStruct;
        }
        if ((268435456 & i) == 0) {
            this.LJJIIJ = null;
        } else {
            this.LJJIIJ = searchCardBtmStruct2;
        }
        if ((536870912 & i) == 0) {
            this.LJJIIJZLJL = null;
        } else {
            this.LJJIIJZLJL = videoSummaryStruct;
        }
        if ((1073741824 & i) == 0) {
            this.LJJIIZ = null;
        } else {
            this.LJJIIZ = videoNotesV22;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.LJJIIZI = null;
        } else {
            this.LJJIIZI = str6;
        }
        if ((i2 & 1) == 0) {
            this.LJJIJ = null;
        } else {
            this.LJJIJ = videoAiDesc;
        }
        if ((i2 & 2) == 0) {
            this.LJJIJIIJI = null;
        } else {
            this.LJJIJIIJI = num2;
        }
        if ((i2 & 4) == 0) {
            this.LJJIJIIJIL = null;
        } else {
            this.LJJIJIIJIL = videoPanelPrefix;
        }
        if ((i2 & 8) == 0) {
            this.LJJIJIL = null;
        } else {
            this.LJJIJIL = searchBcmParams;
        }
        if ((i2 & 16) == 0) {
            this.LJJIJL = null;
        } else {
            this.LJJIJL = rawMapStruct2;
        }
        if ((i2 & 32) == 0) {
            this.LJJIJLIJ = null;
        } else {
            this.LJJIJLIJ = searchLifeRateStrcut;
        }
        if ((i2 & 64) == 0) {
            this.LJJIL = null;
        } else {
            this.LJJIL = videoPanelSuffix;
        }
        if ((i2 & 128) == 0) {
            this.LJJIZ = null;
        } else {
            this.LJJIZ = rawMapStruct3;
        }
        if ((i2 & 256) == 0) {
            this.LJJJ = null;
        } else {
            this.LJJJ = num3;
        }
        if ((i2 & 512) == 0) {
            this.LJJJI = null;
        } else {
            this.LJJJI = suggestInfoStruct;
        }
        if ((i2 & 1024) == 0) {
            this.LJJJIL = null;
        } else {
            this.LJJJIL = num4;
        }
        if ((i2 & 2048) == 0) {
            this.LJJJJ = null;
        } else {
            this.LJJJJ = shopExtraStruct;
        }
        if ((i2 & 4096) == 0) {
            this.LJJJJI = null;
        } else {
            this.LJJJJI = bool3;
        }
        if ((i2 & 8192) == 0) {
            this.LJJJJIZL = null;
        } else {
            this.LJJJJIZL = aiBotAbstractStruct;
        }
        if ((i2 & 16384) == 0) {
            this.LJJJJJ = null;
        } else {
            this.LJJJJJ = searchNormalAnchorInfoStruct2;
        }
    }
}
