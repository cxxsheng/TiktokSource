package com.ss.android.ugc.aweme.poi.service;

import android.app.Activity;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import com.ss.android.ugc.aweme.poi.bean.PoiBizCode;
import java.util.Map;

/* loaded from: classes26.dex */
public interface IGoodsDetailService {
    boolean LIZ(PoiBizCode poiBizCode, String str, DetailEnterPage detailEnterPage, Map<String, String> map);

    boolean LIZIZ(PoiBizCode poiBizCode, DetailEnterPage detailEnterPage);

    void LIZJ(PoiBizCode poiBizCode, String str, DetailEnterPage detailEnterPage, Map<String, String> map, boolean z, Map<String, String> map2);

    void LIZLLL(Activity activity, String str, DetailEnterPage detailEnterPage);

    void LJ(Activity activity, String str);
}
