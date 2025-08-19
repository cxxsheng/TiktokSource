package com.bytedance.android.livesdk.revenue.message;

import X.C1649740svJ;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.gift.model.IGiftExtraListModel;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes27.dex */
public interface IRevUplinkClient {
    Observable LIZ(long j, int i, int i2, int i3);

    Observable<ExtraResponse<IGiftExtraListModel, Extra>> getGiftExtra(Map<String, String> map, Map<String, String> map2);

    Observable<ExtraResponse<C1649740svJ, Extra>> syncPropList(@QueryMap Map<String, String> map);
}
