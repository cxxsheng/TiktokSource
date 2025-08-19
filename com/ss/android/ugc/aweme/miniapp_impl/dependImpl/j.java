package com.ss.android.ugc.aweme.miniapp_impl.dependImpl;

import X.C443340HJx;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.RequestHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import java.net.URI;

/* loaded from: classes3.dex */
public final class j implements RequestHandler {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ Call LIZIZ;

    @Override // com.bytedance.frameworks.baselib.network.http.RequestHandler
    public final void abort() {
        try {
            Call call = this.LIZIZ;
            if (call != null) {
                call.cancel();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.dep1.NetWorkImpl$2", "abort", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.RequestHandler
    public final URI getURI() {
        try {
            return C443340HJx.LIZIZ(this.LIZ);
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.NetWorkImpl$2", "getURI", "java/lang/RuntimeException", ProfileManager.VERSION);
            return null;
        }
    }

    public j(String str, Call call) {
        this.LIZ = str;
        this.LIZIZ = call;
    }
}
