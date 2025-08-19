package com.ss.android.ugc.aweme.poi;

import X.C103I;
import com.bytedance.retrofit2.http.FieldMap;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.poi.api.PoiAwemeAddPoiApi;
import com.ss.android.ugc.aweme.poi.bean.PoiAwemeAddPoiResp;
import com.ss.android.ugc.aweme.poi.service.IPoiFeedPatchService;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiFeedPatchService implements IPoiFeedPatchService {
    public static volatile PoiFeedPatchService LIZ;

    public static PoiFeedPatchService LIZ() {
        if (LIZ == null) {
            synchronized (PoiFeedPatchService.class) {
                if (LIZ == null) {
                    LIZ = new PoiFeedPatchService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiFeedPatchService
    public Observable<PoiAwemeAddPoiResp> awemeAddPoi(@FieldMap Map<String, ? extends Object> fieldMap) {
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        PoiAwemeAddPoiApi.LIZ.getClass();
        return C103I.LIZ().awemeAddPoi(fieldMap);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiFeedPatchService
    public final Observable<BaseResponse> poiEventAck(Map<String, ? extends Object> queryMap) {
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        PoiAwemeAddPoiApi.LIZ.getClass();
        return C103I.LIZ().poiEventAck(queryMap);
    }
}
