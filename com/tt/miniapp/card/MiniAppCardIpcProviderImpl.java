package com.tt.miniapp.card;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppCardIpcProviderImpl implements MiniAppCardIpcProvider {
    @Override // com.tt.miniapp.card.MiniAppCardIpcProvider
    public void executeCommand(String appId, String command, Bundle param, @Callback IpcBaseCallback<Bundle> ipcBaseCallback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(param, "param");
        CardCommandHelper.INSTANCE.handleCommandDirectly(appId, command, param, ipcBaseCallback);
    }
}
