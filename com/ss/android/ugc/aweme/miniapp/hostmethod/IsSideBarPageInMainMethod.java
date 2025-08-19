package com.ss.android.ugc.aweme.miniapp.hostmethod;

import X.C1EWE;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class IsSideBarPageInMainMethod extends BdpIpcHostMethod {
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

    public IsSideBarPageInMainMethod() {
        super("is_sidebar_page_in_main");
    }

    public static JSONObject LIZ(boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            Result.m1866constructorimpl(jSONObject.put("result", z));
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.m.hos4.iss", "gres4", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONObject;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod
    public final void callAsync(JSONObject params, BdpHostMethodCallback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1EWE.LIZIZ(4, "IsSideBarPageInMainMethod", "callAsync ->>>");
        BdpContextService bdpContextService = (BdpContextService) BdpManager.getInst().getService(BdpContextService.class);
        if (bdpContextService != null && bdpContextService.getHostApplication() != null) {
            callback.onResponse(buildOk(LIZ(HostProxy.getHostService().getHostBusiness().isSideBarPageInMain())));
        } else {
            callback.onResponse(buildFail("context is null", LIZ(false)));
        }
    }
}
