package com.ss.android.ugc.aweme.ml.api;

import X.C131Z;
import X.C19948512ue;
import X.InterfaceC1095640eVb;
import X.InterfaceC19890612lJ;
import X.InterfaceC19936012sd;
import X.InterfaceC19949812ur;
import android.app.Activity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.ab.ClientAIGlobalDegradeConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;

/* loaded from: classes36.dex */
public interface IMLCommonService {
    void addCommonEventListener(String str, InterfaceC19936012sd interfaceC19936012sd);

    void callNativeSmartServiceMethod(C19948512ue c19948512ue, InterfaceC1095640eVb interfaceC1095640eVb);

    void checkAndInit();

    void checkNotifyAppColdStart();

    InterfaceC19890612lJ getAwemeAdapter();

    InterfaceC19949812ur getC2AwemeAdapter();

    String getDeviceId();

    C131Z getEngineRunner(String str);

    void getNativeSmartFeature(C19948512ue c19948512ue, InterfaceC1095640eVb interfaceC1095640eVb);

    boolean needDegrade(String str, ClientAIGlobalDegradeConfig clientAIGlobalDegradeConfig, SmartSceneConfig smartSceneConfig);

    void onAppBackQuit();

    void onC2FeedScrollDragging(String str, InterfaceC19949812ur interfaceC19949812ur);

    void onC2FeedScrollIdel(Aweme aweme, String str);

    void onFeedPreloadFinish(String str, boolean z);

    void onHomePageResume(String str, boolean z);

    void onHomePageStop(String str, boolean z, boolean z2);

    void onHotDowngradeSwitchChanged(boolean z, int i, int i2);

    void onLoadMoreResultBack(List<? extends Aweme> list, String str);

    void onNotifyCommonEvent(String str, C19948512ue c19948512ue);

    void onPlayFinishFirst(Aweme aweme, String str);

    void onPlayFirstFrame(Aweme aweme, String str);

    void onPlayPause(Aweme aweme, String str, boolean z);

    void onPlayPrepare(Aweme aweme, String str);

    void onPlayPrepare(Aweme aweme, String str, InterfaceC19890612lJ interfaceC19890612lJ);

    void onPlayResume(Aweme aweme, String str);

    void onPlayStop(String str, Aweme aweme, String str2);

    void onPlayStopCallPlayTime(Aweme aweme, long j, String str);

    void onTaskPageVisible(String str, boolean z);

    void onWindowFocusChanged(Activity activity, boolean z);

    void removeCommonEventListener(String str, InterfaceC19936012sd interfaceC19936012sd);

    void setAwemeAdapter(InterfaceC19890612lJ interfaceC19890612lJ, String str);
}
