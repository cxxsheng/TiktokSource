package com.ss.android.ugc.aweme.live.lynx.impl;

import X.C1G00;
import X.C2321511FnG;
import X.C2329321Fzr;
import X.InterfaceC2321501FnF;
import android.app.Application;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxEnv;
import com.ss.android.ugc.aweme.live.lynx.api.ILiveLocalLifeLynxService;
import com.ss.android.ugc.aweme.live.lynx.impl.LiveLifeNativeModule;
import kotlin.jvm.internal.Intrinsics;
import m.l.lynx.svs.api.ILynxService;
import m.l.lynx.svs.impl.LynxServiceImpl;

/* loaded from: classes47.dex */
public final class LiveLocalLifeLynxServiceImpl implements ILiveLocalLifeLynxService {
    public static volatile LiveLocalLifeLynxServiceImpl LIZ;

    public static LiveLocalLifeLynxServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (LiveLocalLifeLynxServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LiveLocalLifeLynxServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.live.lynx.api.ILiveLocalLifeLynxService
    public final String LIZ() {
        String lynxVersion;
        LynxEnv lynxEnvInst = LynxEnv.inst();
        if (lynxEnvInst == null || (lynxVersion = lynxEnvInst.getLynxVersion()) == null) {
            return "";
        }
        return lynxVersion;
    }

    @Override // com.ss.android.ugc.aweme.live.lynx.api.ILiveLocalLifeLynxService
    public final void registerLynxNativeModule() {
        ILynxService iLynxServiceLIZLLL = LynxServiceImpl.LIZLLL();
        if (!iLynxServiceLIZLLL.LIZ()) {
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            iLynxServiceLIZLLL.LIZIZ(application, new ILynxService.OnLynxInitialized() { // from class: X.1FnO
                @Override // m.l.lynx.svs.api.ILynxService.OnLynxInitialized
                public final void onFailed(Throwable th) {
                }

                @Override // m.l.lynx.svs.api.ILynxService.OnLynxInitialized
                public final void onSuccess() {
                    LynxEnv lynxEnvInst = LynxEnv.inst();
                    if (lynxEnvInst != null) {
                        lynxEnvInst.registerModule("LiveLifeNativeModule", LiveLifeNativeModule.class);
                    }
                }
            });
        } else {
            LynxEnv lynxEnvInst = LynxEnv.inst();
            if (lynxEnvInst == null) {
                return;
            }
            lynxEnvInst.registerModule("LiveLifeNativeModule", LiveLifeNativeModule.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.lynx.api.ILiveLocalLifeLynxService
    public final InterfaceC2321501FnF LIZIZ(C2321511FnG liveLocalLifeLynxViewCallback, String url, Context context, int i) {
        Intrinsics.checkNotNullParameter(liveLocalLifeLynxViewCallback, "liveLocalLifeLynxViewCallback");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (!ABManager.getInstance().getBooleanValue(true, "live_life_lynx_annie_x", 31744, true)) {
                return new C1G00(liveLocalLifeLynxViewCallback, url, context, i);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.LiveLifeLynxAnnieXExperiment", "enableAnnieX", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return new C2329321Fzr(liveLocalLifeLynxViewCallback, url, context, i);
    }
}
