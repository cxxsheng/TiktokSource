package com.ss.android.ugc.aweme.poi;

import X.C1419605aJ;
import X.C160X;
import X.C20795816Jd;
import X.C298130Bfc;
import X.InterfaceC20796016Jf;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.POISearchLynxPlatform;
import com.ss.android.ugc.aweme.poi.search.PoiSearchBottomDialog;
import com.ss.android.ugc.aweme.poi.search.PoiSearchDialog;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public interface IPoiSearchService {

    public enum ResultType {
        RESULT_DEFAULT,
        RESULT_MANUAL
    }

    PoiSearchDialog LIZ(Activity activity, Bundle bundle, C160X c160x);

    void LIZIZ(Context context, C1419605aJ c1419605aJ);

    PoiSearchBottomDialog LIZJ(C298130Bfc c298130Bfc);

    PoiSearchBottomDialog LIZLLL(C298130Bfc c298130Bfc);

    C20795816Jd LJ(Context context, Function1 function1, InterfaceC20796016Jf interfaceC20796016Jf);

    void LJFF(Activity activity, HashMap<String, Object> map, boolean z, String str);

    POISearchLynxPlatform LJI();
}
