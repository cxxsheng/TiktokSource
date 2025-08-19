package com.ss.android.ugc.aweme.video.util;

import X.C0G0D;
import X.C1252150ia2;
import X.C1291970jcG;
import X.C20049013Px;
import X.C20059413Tx;
import X.C20128513ia;
import X.C20149213lv;
import X.C21629519e6;
import X.C2266331DgS;
import X.C778770Ua0;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.SurfaceSnapShotService;
import com.ss.android.ugc.aweme.video.preload.CacheHelper;
import com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class EventBusinessParamsSupplier implements IEventBusinessParamsSupplier {
    private final void appendInfoWithOutAwemeInfo(HashMap<String, String> map) {
        int i;
        map.put("is_teen_mode", String.valueOf(TeenModeServiceProxy.INSTANCE.isTeenModeON() ? 1 : 0));
        C1252150ia2.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        if (C1252150ia2.LIZ) {
            i = 1;
        } else {
            i = 2;
        }
        map.put("is_new_user", String.valueOf(i));
        map.put("access", C20059413Tx.LIZIZ().getNetworkTypeDetail(C20059413Tx.LIZ.getApplicationContext()));
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier
    public Map<String, String> getVideoPlayBlockInfo(String str, Object obj) {
        boolean zAreEqual;
        HashMap<String, String> commonInfo = getCommonInfo(str, obj);
        ConcurrentHashMap<Integer, String> concurrentHashMap = C778770Ua0.LIZIZ;
        if (!concurrentHashMap.isEmpty()) {
            zAreEqual = Intrinsics.areEqual(concurrentHashMap.get(4), str);
        } else {
            zAreEqual = false;
        }
        commonInfo.put("is_first", C20128513ia.LIZ(zAreEqual));
        commonInfo.put("vpb_internet_speed", String.valueOf(C20049013Px.LIZLLL()));
        SurfaceSnapShotService.INSTANCE.appendInfo(commonInfo, str);
        return commonInfo;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier
    public Map<String, String> getVideoPlayEndInfo(String str, Object obj) {
        boolean zAreEqual;
        HashMap<String, String> commonInfo = getCommonInfo(str, obj);
        C1291970jcG.LIZ.getClass();
        int iLIZJ = C20149213lv.LIZJ();
        if (iLIZJ >= 0) {
            commonInfo.put("vpe_eupf_relay_flag", String.valueOf(iLIZJ));
        }
        ConcurrentHashMap<Integer, String> concurrentHashMap = C778770Ua0.LIZIZ;
        if (!concurrentHashMap.isEmpty()) {
            zAreEqual = Intrinsics.areEqual(concurrentHashMap.remove(6), str);
        } else {
            zAreEqual = false;
        }
        commonInfo.put("is_first", C20128513ia.LIZ(zAreEqual));
        SurfaceSnapShotService.INSTANCE.appendInfo(commonInfo, str);
        return commonInfo;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier
    public Map<String, String> getVideoPlayFail(String str, Object obj) {
        boolean zAreEqual;
        HashMap<String, String> commonInfo = getCommonInfo(str, obj);
        ConcurrentHashMap<Integer, String> concurrentHashMap = C778770Ua0.LIZIZ;
        if (!concurrentHashMap.isEmpty()) {
            zAreEqual = Intrinsics.areEqual(concurrentHashMap.remove(5), str);
        } else {
            zAreEqual = false;
        }
        commonInfo.put("is_first", C20128513ia.LIZ(zAreEqual));
        SurfaceSnapShotService.INSTANCE.appendInfo(commonInfo, str);
        return commonInfo;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier
    public Map<String, String> getVideoPlayQualityInfo(String str, Object obj) {
        boolean zAreEqual;
        HashMap<String, String> commonInfo = getCommonInfo(str, obj);
        C1291970jcG.LIZ.getClass();
        int iLIZJ = C20149213lv.LIZJ();
        if (iLIZJ >= 0) {
            commonInfo.put("vpq_eupf_relay_flag", String.valueOf(iLIZJ));
        }
        ConcurrentHashMap<Integer, String> concurrentHashMap = C778770Ua0.LIZIZ;
        if (!concurrentHashMap.isEmpty()) {
            zAreEqual = Intrinsics.areEqual(concurrentHashMap.remove(3), str);
        } else {
            zAreEqual = false;
        }
        commonInfo.put("is_first", C20128513ia.LIZ(zAreEqual));
        SurfaceSnapShotService.INSTANCE.appendInfo(commonInfo, str);
        return commonInfo;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier
    public Map<String, String> getVideoPlayRequestInfo(String str, Object obj) {
        boolean zAreEqual;
        C778770Ua0.LIZ(str);
        HashMap<String, String> commonInfo = getCommonInfo(str, obj);
        ConcurrentHashMap<Integer, String> concurrentHashMap = C778770Ua0.LIZIZ;
        if (!concurrentHashMap.isEmpty()) {
            zAreEqual = Intrinsics.areEqual(concurrentHashMap.remove(1), str);
            concurrentHashMap.remove(4);
        } else {
            zAreEqual = false;
        }
        commonInfo.put("is_first", C20128513ia.LIZ(zAreEqual));
        SurfaceSnapShotService.INSTANCE.appendInfo(commonInfo, str);
        return commonInfo;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier
    public Map<String, String> getVideoPlayRequestResponseInfo(String str, Object obj) {
        boolean zAreEqual;
        C778770Ua0.LIZ(str);
        HashMap<String, String> commonInfo = getCommonInfo(str, obj);
        commonInfo.put("vrr_internet_speed", String.valueOf(C20049013Px.LIZLLL()));
        ConcurrentHashMap<Integer, String> concurrentHashMap = C778770Ua0.LIZIZ;
        if (!concurrentHashMap.isEmpty()) {
            zAreEqual = Intrinsics.areEqual(concurrentHashMap.remove(2), str);
        } else {
            zAreEqual = false;
        }
        commonInfo.put("is_first", C20128513ia.LIZ(zAreEqual));
        SurfaceSnapShotService.INSTANCE.appendInfo(commonInfo, str);
        return commonInfo;
    }

    private final HashMap<String, String> getCommonInfo(String str, Object obj) {
        String str2;
        String str3;
        HashMap<String, String> map = new HashMap<>();
        appendInfoWithOutAwemeInfo(map);
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        if (awemeById == null && (!(obj instanceof Aweme) || (awemeById = (Aweme) obj) == null)) {
            return map;
        }
        map.put("media_type", String.valueOf(awemeById.mediaType));
        Integer numValueOf = null;
        if (C21629519e6.LJJJLL(awemeById)) {
            map.put("media_type", "42");
            map.put("is_dynamic_content", ProfileManager.VERSION);
            List<ImageUrlStruct> list = awemeById.images;
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            }
            map.put("clip_cnt", String.valueOf(C0G0D.LJI(numValueOf)));
        } else if (C21629519e6.LJJJJZI(awemeById)) {
            map.put("is_dynamic_content", ProfileManager.VERSION);
            map.put("clip_cnt", ProfileManager.VERSION);
        }
        map.put("aweme_type", String.valueOf(awemeById.getAwemeType()));
        map.put("author_user_id", String.valueOf(awemeById.authorUserId));
        if (C2266331DgS.LIZIZ.LJ(awemeById)) {
            FeedEventCardInfo feedEventCardInfo = awemeById.feedEventCardInfo;
            if (feedEventCardInfo == null || (str3 = feedEventCardInfo.businessId) == null) {
                str3 = "";
            }
            map.put("feed_card_business_id", str3);
        }
        boolean z = CacheHelper.LIZ;
        if (str != null && str.length() != 0 && (str2 = CacheHelper.LIZLLL.get(str)) != null) {
            map.put("feed_cache_provider", str2);
        }
        return map;
    }
}
