package com.ss.android.ugc.aweme.poi.anchor.poi;

import X.C1293810jfE;
import com.ss.android.ugc.aweme.poi.api.PoiAnchorCardApi;
import com.ss.android.ugc.aweme.poi.service.IPoiAnchorCardService;
import io.reactivex.Single;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.QueryMap;

/* loaded from: classes21.dex */
public final class PoiAnchorCardService implements IPoiAnchorCardService {
    public static volatile PoiAnchorCardService LIZ;

    public static PoiAnchorCardService LIZ() {
        if (LIZ == null) {
            synchronized (PoiAnchorCardService.class) {
                if (LIZ == null) {
                    LIZ = new PoiAnchorCardService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiAnchorCardService
    public Single<Map<String, Object>> closeAnchorCard(@QueryMap Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        PoiAnchorCardApi.LIZ.getClass();
        return C1293810jfE.LIZ().closePoiAnchorCard(params);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiAnchorCardService
    public Single<Map<String, Object>> getAnchorCard(@QueryMap Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        PoiAnchorCardApi.LIZ.getClass();
        return C1293810jfE.LIZ().getPoiAnchorCard(params);
    }
}
