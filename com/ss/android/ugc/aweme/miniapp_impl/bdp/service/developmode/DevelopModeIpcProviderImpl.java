package com.ss.android.ugc.aweme.miniapp_impl.bdp.service.developmode;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS962S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public final class DevelopModeIpcProviderImpl implements DevelopModeIpcProvider {
    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.service.developmode.DevelopModeIpcProvider
    public void getDevelopAppList(boolean z, IpcBaseCallback<String> ipcCallback) {
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(ipcCallback, "ipcCallback");
        if (z) {
            ServiceManager serviceManager = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
            List<String> bindDevelopAppListCache = ((IOpenPlatformDevelopModeService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(IOpenPlatformDevelopModeService.class))).getBindDevelopAppListCache();
            if (bindDevelopAppListCache != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(bindDevelopAppListCache, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default = null;
            }
            ipcCallback.onResponse(100, null, strJoinToString$default);
            return;
        }
        ServiceManager serviceManager2 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager2, "get(...)");
        ((IOpenPlatformDevelopModeService) ServiceManagerExt.getOrDowngrade(serviceManager2, Reflection.getOrCreateKotlinClass(IOpenPlatformDevelopModeService.class))).getLatestBindDevelopAppList(new ALambdaS895S0100000_11(ipcCallback, (IpcBaseCallback<String>) 91), new ALambdaS962S0100000_25(ipcCallback, (IpcBaseCallback<String>) 16));
    }
}
