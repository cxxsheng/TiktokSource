package com.bytedance.bdp.app.miniapp.se.business.aweme;

import X.RunnableC489120Izz;
import android.os.Bundle;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;

/* loaded from: classes4.dex */
public class AwemeMainIpcProviderImpl implements AwemeMainIpcProvider {
    @Override // com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeMainIpcProvider
    public void awemeFollow(int i, String str, String str2, IpcBaseCallback<Bundle> ipcBaseCallback) {
        BdpPool.execute(BdpTask.TaskType.LOGIC, new RunnableC489120Izz(i, str, str2, ipcBaseCallback));
    }
}
