package com.ss.android.ugc.aweme.nearby;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;

/* loaded from: classes20.dex */
public interface INearbyDataProvider {
    String LIZ(Aweme aweme, String str);

    Map<String, String> getDataForSearch(String str);
}
