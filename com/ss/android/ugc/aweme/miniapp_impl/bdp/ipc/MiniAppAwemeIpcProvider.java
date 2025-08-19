package com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;

@RemoteInterface(implementClass = MiniAppAwemeIpcProviderImpl.class)
/* loaded from: classes19.dex */
public interface MiniAppAwemeIpcProvider extends IpcInterface {
    void checkCanShowDesktopGuide(String str, String str2, @Callback IpcBaseCallback<Boolean> ipcBaseCallback);

    void showDesktopGuide(String str, String str2, String str3, String str4, String str5, String str6, @Callback IpcBaseCallback<Bundle> ipcBaseCallback);
}
