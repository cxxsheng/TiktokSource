package com.ss.android.ugc.aweme.ml.api;

import X.C03W1;
import X.C131Z;
import X.C19935112sU;
import X.C19948512ue;
import X.InterfaceC1095640eVb;
import X.InterfaceC19890612lJ;
import X.InterfaceC19936012sd;
import X.InterfaceC19949812ur;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.ab.ClientAIGlobalDegradeConfig;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* loaded from: classes36.dex */
public abstract class MLCommonService implements IMLCommonService {
    public static final C19935112sU Companion = new C19935112sU();
    public static final boolean debug = MLConstants.debug;

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void addCommonEventListener(String str, InterfaceC19936012sd interfaceC19936012sd);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void callNativeSmartServiceMethod(C19948512ue c19948512ue, InterfaceC1095640eVb interfaceC1095640eVb);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void checkAndInit();

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void checkNotifyAppColdStart();

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ InterfaceC19890612lJ getAwemeAdapter();

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ InterfaceC19949812ur getC2AwemeAdapter();

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ String getDeviceId();

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ C131Z getEngineRunner(String str);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void getNativeSmartFeature(C19948512ue c19948512ue, InterfaceC1095640eVb interfaceC1095640eVb);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ boolean needDegrade(String str, ClientAIGlobalDegradeConfig clientAIGlobalDegradeConfig, SmartSceneConfig smartSceneConfig);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void onAppBackQuit();

    public abstract /* synthetic */ void onC2FeedScrollDragging(Aweme aweme, String str);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void onC2FeedScrollDragging(String str, InterfaceC19949812ur interfaceC19949812ur);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void onC2FeedScrollIdel(Aweme aweme, String str);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void onFeedPreloadFinish(String str, boolean z);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void onHomePageResume(String str, boolean z);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void onHomePageStop(String str, boolean z, boolean z2);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void onHotDowngradeSwitchChanged(boolean z, int i, int i2);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void onLoadMoreResultBack(List<? extends Aweme> list, String str);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void onNotifyCommonEvent(String str, C19948512ue c19948512ue);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void onPlayFinishFirst(Aweme aweme, String str);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void onPlayFirstFrame(Aweme aweme, String str);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void onPlayPause(Aweme aweme, String str, boolean z);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void onPlayPrepare(Aweme aweme, String str);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void onPlayPrepare(Aweme aweme, String str, InterfaceC19890612lJ interfaceC19890612lJ);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void onPlayResume(Aweme aweme, String str);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void onPlayStop(String str, Aweme aweme, String str2);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void onPlayStopCallPlayTime(Aweme aweme, long j, String str);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void onTaskPageVisible(String str, boolean z);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void removeCommonEventListener(String str, InterfaceC19936012sd interfaceC19936012sd);

    @Override // com.ss.android.ugc.aweme.ml.api.IMLCommonService
    public abstract /* synthetic */ void setAwemeAdapter(InterfaceC19890612lJ interfaceC19890612lJ, String str);

    public abstract /* synthetic */ void setC2AwemeAdapter(InterfaceC19949812ur interfaceC19949812ur, String str);

    public static final boolean getDebug() {
        Companion.getClass();
        return debug;
    }

    @JvmStatic
    public static final IMLCommonService instance() {
        Companion.getClass();
        return C03W1.LIZ;
    }
}
