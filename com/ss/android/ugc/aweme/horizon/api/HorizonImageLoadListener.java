package com.ss.android.ugc.aweme.horizon.api;

import X.C1664360tIt;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;

/* loaded from: classes28.dex */
public interface HorizonImageLoadListener {
    void onBlurHashCompleted(C1664360tIt c1664360tIt);

    void onCompleted(HorizonImageLoadParams horizonImageLoadParams);

    void onFailed(HorizonImageLoadParams horizonImageLoadParams);

    void onStarted(int i);
}
