package com.ss.ugc.effectplatform.task;

import O.O;
import X.C1020003s3;
import X.C2314821FcT;
import X.C2315281FdD;
import X.C2315921FeF;
import X.C434680GuN;
import bytekn.foundation.io.file.FileManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.bridge.network.NetResponse;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS986S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class DownloadProviderEffectTask extends BaseTask {
    public final EffectConfig LJIIIZ;
    public final ProviderEffect LJIIJ;
    public final String LJIIJJI;

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJFF() {
        LJIIIIZZ(new ALambdaS881S0100000_50(this, 472));
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LIZLLL() {
        ExceptionResult exceptionResultLJIIIZ;
        int i = this.LJIIIZ.LJIJ;
        String strLIZIZ = C2314821FcT.LIZIZ(this.LJIIJ);
        String strLIZIZ2 = null;
        String str = null;
        for (int i2 = 0; i2 < i && !this.LIZLLL; i2++) {
            try {
                if (C1020003s3.LIZIZ(this.LJIIJ.getPath())) {
                    ProviderEffect providerEffect = this.LJIIJ;
                    new StringBuilder();
                    String str2 = this.LJIIIZ.LJIIIZ;
                    FileManager fileManager = FileManager.LIZ;
                    providerEffect.setPath(O.C(str2, FileManager.LJFF, this.LJIIJ.getId(), ".gif"));
                }
            } catch (Exception e) {
                e = e;
            }
            try {
                exceptionResultLJIIIZ = LJIIIZ(strLIZIZ, this.LJIIJ.getPath());
            } catch (Exception e2) {
                e = e2;
                str = strLIZIZ;
                CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.DownloadProviderEffectTask", "exe", "java/lang/Exception", ProfileManager.VERSION);
                if (i2 == i - 1) {
                    ExceptionResult exceptionResult = new ExceptionResult(e);
                    if (str != null) {
                        strLIZIZ2 = C434680GuN.LIZIZ(str);
                    }
                    exceptionResult.LIZ(str, "", strLIZIZ2);
                    LJIIIIZZ(new ALambdaS575S0200000_50(this, exceptionResult, 93));
                    return;
                }
            }
            if (exceptionResultLJIIIZ == null) {
                LJIIIIZZ(new ALambdaS575S0200000_50(this, this.LJIIJ, 94));
                return;
            } else {
                if (i2 == i - 1) {
                    LJIIIIZZ(new ALambdaS575S0200000_50(this, exceptionResultLJIIIZ, 93));
                    return;
                }
                str = strLIZIZ;
            }
        }
    }

    public final ExceptionResult LJIIIZ(String str, String str2) {
        NetResponse netResponseFetchFromNetwork;
        if (str2 == null) {
            return new ExceptionResult(10014);
        }
        NetRequest netRequest = new NetRequest(str, null, HTTPMethod.GET, null, null, null, null, 250);
        INetworkClient iNetworkClient = this.LJIIIZ.LJIL.LIZ;
        if (iNetworkClient != null && (netResponseFetchFromNetwork = iNetworkClient.fetchFromNetwork(netRequest)) != null && netResponseFetchFromNetwork.LIZ == 200) {
            C2315921FeF c2315921FeF = new C2315921FeF(netResponseFetchFromNetwork.LIZIZ);
            FileManager.LIZ.getClass();
            C2315281FdD.LIZIZ(c2315921FeF, FileManager.LJIIJJI(str2, false), netResponseFetchFromNetwork.LIZJ, new ALambdaS986S0100000_50(this, 23));
            return null;
        }
        return new ExceptionResult(400);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadProviderEffectTask(EffectConfig effectConfig, ProviderEffect effect, String taskFlag) {
        super(taskFlag, null);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        this.LJIIIZ = effectConfig;
        this.LJIIJ = effect;
        this.LJIIJJI = taskFlag;
    }
}
