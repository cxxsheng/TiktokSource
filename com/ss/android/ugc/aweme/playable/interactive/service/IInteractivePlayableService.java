package com.ss.android.ugc.aweme.playable.interactive.service;

import X.C1569430qpm;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public interface IInteractivePlayableService {
    void LIZ(JSONObject jSONObject, Aweme aweme);

    void LIZIZ(Aweme aweme, boolean z);

    void LIZJ(Aweme aweme, String str);

    void LIZLLL(String str, C1569430qpm c1569430qpm);

    DownloadEventConfig LJ(AwemeRawAd awemeRawAd);

    QUIModule LJFF();
}
