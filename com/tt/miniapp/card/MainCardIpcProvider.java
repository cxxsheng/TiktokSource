package com.tt.miniapp.card;

import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.NotDispatched;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;

@RemoteInterface(implementClass = MainCardIpcProviderImpl.class)
/* loaded from: classes4.dex */
public interface MainCardIpcProvider extends IpcInterface {
    @NotDispatched
    void clearAppCardHost(String str);
}
