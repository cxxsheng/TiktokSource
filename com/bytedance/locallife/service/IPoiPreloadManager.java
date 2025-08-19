package com.bytedance.locallife.service;

import X.C1903670zWs;
import android.app.Activity;
import com.ss.android.ugc.aweme.poi.bean.PreloadConfig;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public interface IPoiPreloadManager {
    boolean LIZ(PoiBundle poiBundle);

    String LIZIZ(Activity activity, PoiBundle poiBundle, String str);

    JSONObject LIZJ(PoiBundle poiBundle);

    C1903670zWs LIZLLL(String str);

    void LJ(String str);

    String LJFF(Activity activity, PreloadConfig preloadConfig, String str, String str2, boolean z, Map<String, ? extends Object> map, Map<String, String> map2);

    void LJI(PoiBundle poiBundle);

    String LJII(Activity activity, PreloadConfig preloadConfig, PoiBundle poiBundle, String str, boolean z, Map<String, String> map);

    String LJIIIIZZ(PoiBundle poiBundle);
}
