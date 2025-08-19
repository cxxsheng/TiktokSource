package com.tt.miniapphost.hostmethod;

import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodManager;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class BdpHostMethodUtils {
    public static BdpHostMethodResult buildHostMethodNotFound() {
        return BdpHostMethodResult.Builder.createFail("host method not found in main process").build();
    }

    public static BdpHostMethodResult buildIpcFailure() {
        return BdpHostMethodResult.Builder.createFail("ipc failure").build();
    }

    public static BdpHostMethodIpcProvider getIpcProvider() {
        return (BdpHostMethodIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(BdpHostMethodIpcProvider.class);
    }

    public static BdpIpcHostMethod getHostMethod(String str) {
        BdpHostMethod hostMethod = BdpHostMethodManager.getInstance().getHostMethod(str);
        if (hostMethod instanceof BdpIpcHostMethod) {
            return (BdpIpcHostMethod) hostMethod;
        }
        return null;
    }

    public static BdpHostMethodResult buildNativeException(Throwable th) {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("native exception");
        if (th != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(", ");
            sb2.append(th.getMessage());
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        return BdpHostMethodResult.Builder.createFail(StringBuilderCache.release(sb)).build();
    }
}
