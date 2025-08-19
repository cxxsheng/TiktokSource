package com.bytedance.locallife.aweme.groupon.basic.utils.feed;

import X.C1006140cBF;
import X.C1009520cGh;
import X.C16EO;
import X.C1972707hK;
import X.C787880Uoh;
import X.C882420Ycn;
import X.C980760bWJ;
import X.C984700bcf;
import X.C986890bgC;
import X.InterfaceC980900bWX;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerPageUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorInfoExtra;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes17.dex */
public final class NearbyC2CardMobUtilsOpt {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0180 A[LOOP:0: B:90:0x017a->B:92:0x0180, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r10, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r11, X.C980760bWJ r12, com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.basic.utils.feed.NearbyC2CardMobUtilsOpt.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType, X.0bWJ, com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData, boolean):java.util.Map");
    }

    public static Map LIZIZ(Aweme aweme, NearbyPageType pageType, C980760bWJ c980760bWJ, NearbyC2CardData nearbyC2CardData, boolean z) {
        String code;
        String string;
        String cityCode;
        String strOptString;
        String strOptString2;
        String requestId;
        Integer properWidth;
        Integer properHeight;
        Integer width;
        InterfaceC980900bWX interfaceC980900bWXLIZIZ;
        Map<String, String> mapJe;
        Aweme aweme2;
        Video video;
        UrlModel cover;
        Aweme aweme3;
        Video video2;
        UrlModel cover2;
        PoiStruct poiStruct;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiAnchorInfoExtra poiAnchorInfoExtra;
        String productId;
        Object obj;
        PoiStruct poiStruct2;
        String cityCode2;
        PoiStruct poiStruct3;
        PoiExtJsonStruct poiExtJsonStruct2;
        PoiStruct poiStruct4;
        PoiExtJsonStruct poiExtJsonStruct3;
        PoiStruct poiStruct5;
        AwemeStatistics statistics;
        PoiStruct poiStruct6;
        PoiBackendType poiBackendType;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Map mapLIZ = LIZ(aweme, pageType, c980760bWJ, nearbyC2CardData, z);
        mapLIZ.put("poi_id", C16EO.LJJIFFI(aweme));
        String str = "";
        if (aweme == null || (poiStruct6 = aweme.getPoiStruct()) == null || (poiBackendType = poiStruct6.poiBackendType) == null || (code = poiBackendType.getCode()) == null) {
            code = "";
        }
        mapLIZ.put("poi_backend_type", code);
        mapLIZ.put("group_id", C16EO.LIZIZ(aweme));
        mapLIZ.put("author_id", C16EO.LIZJ(aweme));
        Integer height = null;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            string = Long.valueOf(statistics.getDiggCount()).toString();
        } else {
            string = null;
        }
        mapLIZ.put("like_cnt", string);
        if (aweme == null || (poiStruct5 = aweme.getPoiStruct()) == null || (cityCode = poiStruct5.getCityCode()) == null) {
            cityCode = "";
        }
        mapLIZ.put("poi_city", cityCode);
        if (aweme == null || (poiStruct4 = aweme.getPoiStruct()) == null || (poiExtJsonStruct3 = poiStruct4.poiJsonStruct) == null || (strOptString = poiExtJsonStruct3.getProductBizline()) == null) {
            strOptString = NearbyC2CardMobUtils.LIZIZ(aweme).optString("product_bizline");
        }
        mapLIZ.put("product_bizline", strOptString);
        if (aweme == null || (poiStruct3 = aweme.getPoiStruct()) == null || (poiExtJsonStruct2 = poiStruct3.poiJsonStruct) == null || (strOptString2 = poiExtJsonStruct2.getProductType()) == null) {
            strOptString2 = NearbyC2CardMobUtils.LIZIZ(aweme).optString("product_type");
        }
        mapLIZ.put("product_type", strOptString2);
        mapLIZ.put("life_anchor_poi_combo_id", NearbyC2CardMobUtils.LIZ(aweme).optString("life_anchor_poi_combo_id"));
        mapLIZ.put("life_anchor_type", NearbyC2CardMobUtils.LIZ(aweme).optString("life_anchor_type"));
        String strOptString3 = NearbyC2CardMobUtils.LIZ(aweme).optString("life_anchor_product_id");
        mapLIZ.put("life_anchor_product_id", strOptString3);
        String str2 = "0";
        if (SimpleLocationHelper.Companion.isLocationEnabled()) {
            if (aweme == null || (poiStruct2 = aweme.getPoiStruct()) == null || (cityCode2 = poiStruct2.getCityCode()) == null || !StringsKt__StringsJVMKt.equals(cityCode2, C1006140cBF.LIZJ(), true)) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            mapLIZ.put("poi_device_samecity", obj);
        }
        if (z) {
            mapLIZ.put("life_fresh_action_type", "fresh_inner_feed");
            Aweme aweme4 = NearbyInnerPageUtils.LIZ;
            if (aweme4 != null) {
                mapLIZ.put("initial_item_id", aweme4.getAid());
            }
        }
        mapLIZ.put("is_picture_cut", ProfileManager.VERSION);
        if (C986890bgC.LJ(aweme)) {
            str2 = ProfileManager.VERSION;
        }
        mapLIZ.put("is_bigcard", str2);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        mapLIZ.put("log_pb", c882420Ycn.LIZIZ(requestId));
        if (aweme != null && (poiStruct = aweme.getPoiStruct()) != null && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiAnchorInfoExtra = poiExtJsonStruct.getPoiAnchorInfoExtra()) != null && (productId = poiAnchorInfoExtra.getProductId()) != null) {
            str = productId;
        } else if (strOptString3 != null) {
            str = strOptString3;
        }
        mapLIZ.put("product_id", str);
        StringBuilder sb = StringBuilderCache.get();
        if (nearbyC2CardData != null) {
            properWidth = nearbyC2CardData.getProperWidth();
        } else {
            properWidth = null;
        }
        sb.append(properWidth);
        sb.append(':');
        if (nearbyC2CardData != null) {
            properHeight = nearbyC2CardData.getProperHeight();
        } else {
            properHeight = null;
        }
        sb.append(properHeight);
        mapLIZ.put("curr_picture_scale", StringBuilderCache.release(sb));
        if (aweme != null && !aweme.isLive() && C1009520cGh.LIZ(aweme.getAid())) {
            mapLIZ.put("item_id", aweme.getAid());
        }
        StringBuilder sb2 = StringBuilderCache.get();
        if (nearbyC2CardData != null && (aweme3 = nearbyC2CardData.getAweme()) != null && (video2 = aweme3.getVideo()) != null && (cover2 = video2.getCover()) != null) {
            width = cover2.getWidth();
        } else {
            width = null;
        }
        sb2.append(width);
        sb2.append(':');
        if (nearbyC2CardData != null && (aweme2 = nearbyC2CardData.getAweme()) != null && (video = aweme2.getVideo()) != null && (cover = video.getCover()) != null) {
            height = cover.getHeight();
        }
        sb2.append(height);
        mapLIZ.put("raw_picture_scale", StringBuilderCache.release(sb2));
        LifecycleOwner lifecycleOwnerLIZ = C787880Uoh.LIZ(pageType);
        if (lifecycleOwnerLIZ != null && (interfaceC980900bWXLIZIZ = C984700bcf.LIZIZ.LIZIZ(lifecycleOwnerLIZ)) != null && (mapJe = interfaceC980900bWXLIZIZ.Je()) != null) {
            mapLIZ.putAll(mapJe);
        }
        return mapLIZ;
    }
}
