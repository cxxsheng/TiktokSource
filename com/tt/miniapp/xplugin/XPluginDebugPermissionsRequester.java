package com.tt.miniapp.xplugin;

import X.C485430Iu2;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.netapi.apt.ecoCore.service.AbsXPluginDebugPermissionsRequester;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class XPluginDebugPermissionsRequester extends AbsXPluginDebugPermissionsRequester {
    @Override // com.bytedance.bdp.netapi.apt.ecoCore.service.AbsXPluginDebugPermissionsRequester
    public String getHeader_XPluginDebugPermissions_XTTENV() {
        return null;
    }

    @Override // com.bytedance.bdp.netapi.apt.ecoCore.service.AbsXPluginDebugPermissionsRequester
    public String getQuery_XPluginDebugPermissions_Uid() {
        String str = ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo("").userId;
        Intrinsics.checkNotNullExpressionValue(str, "getInst().getService(Bdp…a).getUserInfo(\"\").userId");
        return str;
    }

    public final Chain<Boolean> requestDebugPermissions(String pluginAppId) {
        Intrinsics.checkNotNullParameter(pluginAppId, "pluginAppId");
        return requestXPluginDebugPermissions(new C485430Iu2(pluginAppId)).map(AFLambdaS424S0000000_11.get$arr$(231));
    }
}
