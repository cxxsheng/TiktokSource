package com.tt.miniapp.offlinezip;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import java.util.List;

@RemoteInterface(implementClass = OfflineZipIpcProviderImpl.class)
/* loaded from: classes30.dex */
public interface OfflineZipIpcProvider extends IpcInterface {
    void checkUpdateOfflineZip(List<String> list, @Callback IpcBaseCallback<Boolean> ipcBaseCallback);
}
