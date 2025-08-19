package com.ss.android.ugc.aweme.minigame_impl.merge.bdp.ipc;

import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams;

@RemoteInterface(implementClass = AwemeGameIpcProviderImpl.class)
/* loaded from: classes30.dex */
public interface AwemeGameIpcProvider extends IpcInterface {
    void updateShareDialogInfo(GlobalMicroAppParams.MicroShareInfo microShareInfo);
}
