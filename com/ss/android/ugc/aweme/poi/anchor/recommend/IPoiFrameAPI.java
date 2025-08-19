package com.ss.android.ugc.aweme.poi.anchor.recommend;

import com.ss.android.ugc.aweme.poi.anchor.recommend.model.PoiFrameMediaSourceInfo;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public interface IPoiFrameAPI {
    void LIZ(String str, Map<String, ? extends Object> map);

    void cancelFrameTask(String str);

    void submitFrameTask(String str, boolean z, Map<String, ? extends Object> map, List<PoiFrameMediaSourceInfo> list);
}
