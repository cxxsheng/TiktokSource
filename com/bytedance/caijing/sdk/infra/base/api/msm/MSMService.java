package com.bytedance.caijing.sdk.infra.base.api.msm;

import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes35.dex */
public interface MSMService extends ICJService {

    public interface ScenePageNameCallback {
        int getScenePageName();
    }

    int checkMSSDKInstalled();

    int registerScenePageNameCallback(int i, ScenePageNameCallback scenePageNameCallback);

    void report(String str, String str2);
}
