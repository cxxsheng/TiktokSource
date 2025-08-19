package com.bytedance.minigame.merge.app.miniapp.core.appinst;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;

@RemoteInterface(implementClass = MiniAppStatusListenerIpcImpl.class)
/* loaded from: classes50.dex */
public interface MiniAppStatusListenerIpc extends IpcInterface {
    void onAppConfigReady(String str, String str2);

    void onAppExit(String str, int i);

    void onAppFallback(String str, String str2);

    void onCustomEvent(String str, String str2, Bundle bundle);

    void onLaunchFinish(String str, int i, String str2, Bundle bundle);

    void onLaunchProgress(String str, int i);

    void onMetaReady(String str, String str2);

    void onScreenStateChange(String str, int i);
}
