package com.ss.android.ugc.aweme.basicmodule.selectcity.backup;

import X.C1002590c5W;
import android.text.TextUtils;
import com.bytedance.locallife.aweme.groupon.utils.JsonParseUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;

/* loaded from: classes17.dex */
public class CityListCache {
    public static NearbyCities getCacheNode(NearbyPageType nearbyPageType) {
        String string = C1002590c5W.LIZJ(nearbyPageType, "nearby_city_list_cache_repo").getString("nearby_city_list_cache_key", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return (NearbyCities) GsonProtectorUtils.fromJson(JsonParseUtils.LIZ(), string, NearbyCities.class);
    }

    public static void saveCacheNode(NearbyCities nearbyCities, NearbyPageType nearbyPageType) {
        C1002590c5W.LIZJ(nearbyPageType, "nearby_city_list_cache_repo").storeString("nearby_city_list_cache_key", GsonProtectorUtils.toJson(JsonParseUtils.LIZ(), nearbyCities));
    }
}
