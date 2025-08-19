package com.tt.miniapp.process.bdpipc.host;

import X.InterfaceC494870JMc;
import com.bytedance.bdp.app.miniapp.core.MiniAppTTWebLoadStateManager;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;

/* loaded from: classes4.dex */
public class TTWebViewIpcProviderImpl implements TTWebViewIpcProvider {
    @Override // com.tt.miniapp.process.bdpipc.host.TTWebViewIpcProvider
    public MiniAppTTWebLoadStateManager.State getLoadState() {
        MiniAppTTWebLoadStateManager.LIZ.getClass();
        return MiniAppTTWebLoadStateManager.LIZ();
    }

    @Override // com.tt.miniapp.process.bdpipc.host.TTWebViewIpcProvider
    public void tryDownloadTTWebView(String str, @Callback final IpcBaseCallback<Integer> ipcBaseCallback) {
        MiniAppTTWebLoadStateManager miniAppTTWebLoadStateManager = MiniAppTTWebLoadStateManager.LIZ;
        InterfaceC494870JMc interfaceC494870JMc = new InterfaceC494870JMc() { // from class: com.tt.miniapp.process.bdpipc.host.TTWebViewIpcProviderImpl.1
            @Override // X.InterfaceC494870JMc
            public void onResult(int i, String str2) {
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(i, str2, Integer.valueOf(i));
                }
            }
        };
        miniAppTTWebLoadStateManager.getClass();
        MiniAppTTWebLoadStateManager.LIZIZ(str, interfaceC494870JMc);
    }
}
