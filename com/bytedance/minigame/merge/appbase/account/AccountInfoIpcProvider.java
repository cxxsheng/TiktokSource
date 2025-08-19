package com.bytedance.minigame.merge.appbase.account;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;

@RemoteInterface(implementClass = AccountInfoIpcProviderImpl.class)
/* loaded from: classes4.dex */
public interface AccountInfoIpcProvider extends IpcInterface {
    @SyncIpc
    Bundle getUserInfo(String str);
}
