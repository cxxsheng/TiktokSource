package com.ss.android.ugc.aweme.ml.api;

import X.InterfaceC199870132b;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;

/* loaded from: classes36.dex */
public interface ISmartProfilePreloadService {
    void checkAndInit();

    boolean enable();

    SmartOutputData lastResult();

    void notifyProfilePanelInfo(Aweme aweme);

    void preloadRealResult(String str, int i);

    void startSmartPreloadJudge(SmartInputData smartInputData, InterfaceC199870132b interfaceC199870132b);
}
