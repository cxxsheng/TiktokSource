package com.bytedance.caijing.sdk.infra.base.impl.msm;

import X.InterfaceC442260HFt;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.msm.MSMService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mobsec.metasec.ml.MSManager;
import com.bytedance.mobsec.metasec.ml.MSManagerUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes35.dex */
public final class MSMServiceImpl implements MSMService {
    public MSManager a;

    @Override // com.bytedance.caijing.sdk.infra.base.api.msm.MSMService
    public final int checkMSSDKInstalled() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.mobsec.metasec.ml.MSManagerUtils");
            return 1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.msm.msm1", "chmssdkins3", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.msm.MSMService
    public final int registerScenePageNameCallback(int i, final MSMService.ScenePageNameCallback scenePageNameCallback) {
        return MSManagerUtils.registerScenePageNameCallback(i, new InterfaceC442260HFt() { // from class: com.bytedance.caijing.sdk.infra.base.impl.msm.MSMServiceImpl.registerScenePageNameCallback.1
            @Override // X.InterfaceC442260HFt
            public final int getScenePageName() {
                MSMService.ScenePageNameCallback scenePageNameCallback2 = scenePageNameCallback;
                if (scenePageNameCallback2 != null) {
                    return scenePageNameCallback2.getScenePageName();
                }
                return 0;
            }
        });
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.msm.MSMService
    public final void report(String str, String str2) {
        if (this.a == null) {
            this.a = MSManagerUtils.get(str2);
        }
        MSManager mSManager = this.a;
        if (mSManager != null) {
            mSManager.report(str);
        }
    }
}
