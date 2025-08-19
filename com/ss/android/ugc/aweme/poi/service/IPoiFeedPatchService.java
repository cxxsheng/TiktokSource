package com.ss.android.ugc.aweme.poi.service;

import com.bytedance.retrofit2.http.FieldMap;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.poi.bean.PoiAwemeAddPoiResp;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes38.dex */
public interface IPoiFeedPatchService {
    Observable<PoiAwemeAddPoiResp> awemeAddPoi(@FieldMap Map<String, ? extends Object> map);

    Observable<BaseResponse> poiEventAck(@FieldMap Map<String, ? extends Object> map);
}
