package com.ss.android.ugc.aweme.poi.service;

import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.bean.LiveLifePitayaPreloadInfo;

/* loaded from: classes36.dex */
public interface IPoiPreloadServer {
    void LIZ(Aweme aweme, String str);

    void LIZIZ(Aweme aweme, String str);

    LiveData<LiveLifePitayaPreloadInfo> LIZJ();

    void LIZLLL(Aweme aweme, LiveLifePitayaPreloadInfo liveLifePitayaPreloadInfo);

    boolean LJ(Aweme aweme, String str);

    void LJFF();
}
