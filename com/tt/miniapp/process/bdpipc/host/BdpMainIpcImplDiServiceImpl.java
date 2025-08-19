package com.tt.miniapp.process.bdpipc.host;

import com.tt.miniapp.debug.devtool.BdpDevToolDebugServer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpMainIpcImplDiServiceImpl implements BdpMainIpcImplDiService {
    @Override // com.tt.miniapp.process.bdpipc.host.BdpMainIpcImplDiService
    public void sendToRemoteDevTool(String uniqueId, String str, String str2) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        BdpDevToolDebugServer.INSTANCE.sendToRemoteDevTool(uniqueId, str, str2);
    }
}
