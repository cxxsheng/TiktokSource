package com.ss.android.ugc.aweme.miniapp_impl.entrance;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginController;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginSelector;
import kotlin.jvm.internal.ALambdaS150S1100000_25;
import kotlin.jvm.internal.ALambdaS235S1100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MiniappPluginIpcProviderImpl implements MiniAppPluginIpcProvider {
    @Override // com.ss.android.ugc.aweme.miniapp_impl.entrance.MiniAppPluginIpcProvider
    public void installPluginOnMainProcess(String pluginPackageName, boolean z, @Callback IpcBaseCallback<Boolean> ipcBaseCallback) {
        Intrinsics.checkNotNullParameter(pluginPackageName, "pluginPackageName");
        MiniAppPluginSelector.LIZ.getClass();
        MiniAppPluginController miniAppPluginControllerLIZJ = MiniAppPluginSelector.LIZJ(pluginPackageName);
        if (miniAppPluginControllerLIZJ == null) {
            if (ipcBaseCallback != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("No plugin named: ");
                sb.append(pluginPackageName);
                sb.append(" found, declare it in MiniAppPluginController first");
                ipcBaseCallback.onResponse(103, StringBuilderCache.release(sb), Boolean.FALSE);
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Try install ");
        sb2.append(pluginPackageName);
        sb2.append(" in main process");
        BdpLogger.i("MiniappPluginIpcProviderImpl", StringBuilderCache.release(sb2));
        miniAppPluginControllerLIZJ.LIZLLL(z, new ALambdaS150S1100000_25(pluginPackageName, (String) ipcBaseCallback, (IpcBaseCallback<Boolean>) 9), new ALambdaS235S1100000_25(pluginPackageName, (String) ipcBaseCallback, (IpcBaseCallback<Boolean>) 1), null);
    }
}
