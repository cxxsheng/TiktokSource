package com.bytedance.bdp.app.interactgame.process.ipc.host;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;

@RemoteInterface(implementClass = InteractHostProcessProviderImpl.class)
/* loaded from: classes4.dex */
public interface InteractHostProcessProvider extends IpcInterface {
    void backAppAsync(boolean z, String str, boolean z2, boolean z3, String str2, boolean z4, @Callback IpcBaseCallback<Boolean> ipcBaseCallback);

    void initLocalTestData();

    void logEventV3(String str, String str2);

    void notifyLifecycle(String str, String str2, String str3, int i, Bundle bundle);

    void onMiniAppLifeCycleChange(String str, String str2);

    void restartApp(String str, String str2, String str3);
}
