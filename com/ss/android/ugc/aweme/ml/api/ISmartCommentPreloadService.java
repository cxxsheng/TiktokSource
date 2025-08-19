package com.ss.android.ugc.aweme.ml.api;

import X.InterfaceC1070580drB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;

/* loaded from: classes18.dex */
public interface ISmartCommentPreloadService {
    void checkAndInit();

    boolean enable();

    boolean isMoreScene(String str);

    SmartOutputData lastResult();

    void notifyCommentPanelInfo(Aweme aweme, boolean z);

    void preloadRealResult(String str, int i);

    void startSmartPreloadJudge(SmartInputData smartInputData, InterfaceC1070580drB interfaceC1070580drB);
}
