package com.ss.android.ugc.aweme.poi.service;

import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Single;
import java.util.Map;

/* loaded from: classes.dex */
public interface IPoiAnchorCardService {
    Single<Map<String, Object>> closeAnchorCard(@QueryMap Map<String, ? extends Object> map);

    Single<Map<String, Object>> getAnchorCard(@QueryMap Map<String, ? extends Object> map);
}
