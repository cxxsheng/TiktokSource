package com.tt.miniapp.offlinezip;

import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import java.util.List;

/* loaded from: classes30.dex */
public class OfflineZipIpcProviderImpl implements OfflineZipIpcProvider {
    @Override // com.tt.miniapp.offlinezip.OfflineZipIpcProvider
    public void checkUpdateOfflineZip(List<String> list, final IpcBaseCallback<Boolean> ipcBaseCallback) {
        if (list != null) {
            OfflineZipManager.INSTANCE.checkUpdateOfflineZipInMainProcess(BdpBaseApp.getApplication(), list, new OnOfflineZipCheckUpdateResultListener() { // from class: com.tt.miniapp.offlinezip.OfflineZipIpcProviderImpl.1
                @Override // com.tt.miniapp.offlinezip.OnOfflineZipCheckUpdateResultListener
                public void onComplete(boolean z) {
                    IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                    if (ipcBaseCallback2 != null) {
                        ipcBaseCallback2.onResponse(100, null, Boolean.valueOf(z));
                    }
                }
            });
        }
    }
}
