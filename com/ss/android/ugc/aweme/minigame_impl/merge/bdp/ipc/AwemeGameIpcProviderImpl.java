package com.ss.android.ugc.aweme.minigame_impl.merge.bdp.ipc;

import X.C1807380x1Z;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameRouterDepend;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameDependServiceImpl;

/* loaded from: classes30.dex */
public final class AwemeGameIpcProviderImpl implements AwemeGameIpcProvider {
    public static final C1807380x1Z Companion = new Object() { // from class: X.0x1Z
    };

    @Override // com.ss.android.ugc.aweme.minigame_impl.merge.bdp.ipc.AwemeGameIpcProvider
    public void updateShareDialogInfo(GlobalMicroAppParams.MicroShareInfo microShareInfo) {
        IMiniGameRouterDepend routerDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getRouterDepend();
        if (routerDepend == null) {
            BdpLogger.e("AwemeGameIpcProviderImpl", "update share dialog info, depend is null");
        } else {
            routerDepend.updateChatMergeImInfo(microShareInfo);
        }
    }
}
