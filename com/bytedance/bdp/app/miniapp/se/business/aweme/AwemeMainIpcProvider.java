package com.bytedance.bdp.app.miniapp.se.business.aweme;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;

@RemoteInterface(implementClass = AwemeMainIpcProviderImpl.class)
/* loaded from: classes4.dex */
public interface AwemeMainIpcProvider extends IpcInterface {
    void awemeFollow(int i, String str, String str2, @Callback IpcBaseCallback<Bundle> ipcBaseCallback);
}
