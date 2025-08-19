package com.minigame.merge.miniapphost.ubasicbase.stark.common.ipc;

import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;

@RemoteInterface(implementClass = StarkIPCProvider.class)
/* loaded from: classes4.dex */
public interface IStarkIPCProvider extends IpcInterface {
    Boolean checkAppProcessExist(String str);

    Integer getPid();

    Boolean killApp(String str);
}
