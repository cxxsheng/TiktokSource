package com.ss.android.ugc.aweme.miniapp.hostmethod;

import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider;
import com.tt.miniapphost.process.HostProcessBridge;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ChangeRelateStateMethod extends BdpHostMethod {
    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public ChangeRelateStateMethod() {
        super("change_relate_state");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final BdpHostMethodResult callSync(BdpHostMethodParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ((MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class)).changeRelateState(params.getParams().optBoolean("is_open"));
        BdpHostMethodResult bdpHostMethodResultBuildOk = buildOk();
        Intrinsics.checkNotNullExpressionValue(bdpHostMethodResultBuildOk, "buildOk(...)");
        return bdpHostMethodResultBuildOk;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final void callAsync(BdpHostMethodParams params, BdpHostMethodCallback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class)).changeRelateState(params.getParams().optBoolean("is_open"));
    }
}
