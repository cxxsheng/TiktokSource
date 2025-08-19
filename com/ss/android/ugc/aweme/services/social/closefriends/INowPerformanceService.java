package com.ss.android.ugc.aweme.services.social.closefriends;

/* loaded from: classes49.dex */
public interface INowPerformanceService {
    boolean canOpenCameraBaseCondition();

    void initVESDK();

    void onEnterForCameraFirstFrame(String str);

    void onEnterForUIFirstFrame(String str);

    void preCreateView();

    void preOpenCamera();
}
