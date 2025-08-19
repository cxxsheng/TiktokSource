package com.ss.android.ugc.aweme.services.coverchoose;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes11.dex */
public interface ICoverChooseService {
    CoverEventInfo getCoverDiagnosisEvent(String str);

    void onDestroy();

    void toOptimizeCover(Context context, Aweme aweme, CoverChooseConfig coverChooseConfig);
}
