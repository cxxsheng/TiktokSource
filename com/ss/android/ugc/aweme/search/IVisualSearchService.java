package com.ss.android.ugc.aweme.search;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes52.dex */
public interface IVisualSearchService {
    Class<? extends FragmentActivity> LIZ();

    Observable<HashMap<String, Object>> requestMultiSearchPageData(Context context, Map<String, ? extends Object> map);
}
