package com.bytedance.bdp.app.interactgame.process.ipc.mini;

import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;

@RemoteInterface(implementClass = InteractChildProcessInnerIpcProviderImpl.class)
/* loaded from: classes4.dex */
public interface InteractChildProcessInnerIpcProvider extends IpcInterface {
    void onCertificateComplete(String str);

    void onPayResult(String str, int i, int i2);

    void preloadSubProcess();

    void runInInteractProcess(String str);
}
