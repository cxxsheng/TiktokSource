package com.ss.ugc.effectplatform.task;

import X.C0G3E;
import X.C1020003s3;
import X.C2314821FcT;
import X.C2315281FdD;
import X.C2315741Fdx;
import X.C2315921FeF;
import X.C2316701FfV;
import bytekn.foundation.io.file.FileManager;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.bridge.network.NetResponse;
import com.ss.ugc.effectplatform.exception.NetException;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS986S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class DownloadInfoProviderEffectTask extends BaseTask {
    public static final C2315741Fdx LJIIL = new C2315741Fdx();
    public static final C2316701FfV<String, ArrayList<C0G3E>> LJIILIIL = new C2316701FfV<>(false);
    public final EffectConfig LJIIIZ;
    public final ProviderEffect LJIIJ;
    public final String LJIIJJI;

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJFF() {
        LJIIIIZZ(new ALambdaS881S0100000_50(this, 471));
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LIZLLL() {
        String strSubstring;
        C2314821FcT c2314821FcT = C2314821FcT.LIZ;
        ProviderEffect providerEffect = this.LJIIJ;
        c2314821FcT.getClass();
        String strLIZIZ = C2314821FcT.LIZIZ(providerEffect);
        if (StringsKt__StringsKt.isBlank(strLIZIZ)) {
            LJIIIIZZ(new ALambdaS575S0200000_50(this, new ExceptionResult(10015), 91));
            return;
        }
        if (StringsKt__StringsKt.isBlank(this.LJIIJ.getId())) {
            LJIIIIZZ(new ALambdaS575S0200000_50(this, new ExceptionResult(10014), 91));
            return;
        }
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = this.LJIIIZ.LJJJ.LIZ(this.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            C2315741Fdx c2315741Fdx = LJIIL;
            c2315741Fdx.LIZ();
            try {
                C2316701FfV<String, ArrayList<C0G3E>> c2316701FfV = LJIILIIL;
                if (c2316701FfV.containsKey(this.LJIIJ.getId())) {
                    ArrayList arrayList = c2316701FfV.get(this.LJIIJ.getId());
                    if (arrayList != null) {
                        arrayList.add(iEffectPlatformBaseListenerLIZ);
                    }
                    this.LJIIIZ.LJJJ.LIZJ(this.LJIIJJI);
                    return;
                }
                c2316701FfV.put(this.LJIIJ.getId(), new ArrayList<>());
                c2315741Fdx.LIZIZ();
                if (C1020003s3.LIZIZ(this.LJIIJ.getPath())) {
                    int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strLIZIZ, "/", 0, false, 6, (Object) null);
                    int iLastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strLIZIZ, ".", 0, false, 6, (Object) null);
                    int iLastIndexOf$default3 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strLIZIZ, "?", 0, false, 6, (Object) null);
                    if (1 <= iLastIndexOf$default && iLastIndexOf$default < iLastIndexOf$default2) {
                        if (iLastIndexOf$default2 >= iLastIndexOf$default3) {
                            iLastIndexOf$default3 = strLIZIZ.length();
                        }
                        strSubstring = strLIZIZ.substring(iLastIndexOf$default2, iLastIndexOf$default3);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    } else {
                        strSubstring = "";
                    }
                    ProviderEffect providerEffect2 = this.LJIIJ;
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.LJIIIZ.LJIIIZ);
                    FileManager.LIZ.getClass();
                    sb.append(FileManager.LJFF);
                    sb.append(this.LJIIJ.getId());
                    sb.append('_');
                    sb.append(strLIZIZ.hashCode());
                    sb.append(strSubstring);
                    providerEffect2.setPath(sb.toString());
                }
                try {
                    String path = this.LJIIJ.getPath();
                    Intrinsics.checkNotNull(path);
                    ProviderEffect providerEffectLJIIIZ = LJIIIZ(strLIZIZ, path);
                    if (providerEffectLJIIIZ != null) {
                        LJIIIIZZ(new ALambdaS575S0200000_50(this, providerEffectLJIIIZ, 92));
                        return;
                    } else {
                        LJIIIIZZ(new ALambdaS575S0200000_50(this, new ExceptionResult(BuildConfig.VERSION_CODE), 91));
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.DownloadInfoProviderEffectTask", "exe", "java/lang/Exception", ProfileManager.VERSION);
                    LJIIIIZZ(new ALambdaS575S0200000_50(this, new ExceptionResult(e), 91));
                    return;
                }
            } finally {
                c2315741Fdx.LIZIZ();
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.ugc.effectplatform.listener.IDownloadProviderEffectProgressListener");
    }

    public final ProviderEffect LJIIIZ(String str, String str2) throws NetException, IOException {
        NetResponse netResponseFetchFromNetwork;
        FileManager fileManager = FileManager.LIZ;
        String str3 = this.LJIIIZ.LJIIIZ;
        fileManager.getClass();
        if (!FileManager.LIZLLL(str3)) {
            FileManager.LJIIIIZZ(this.LJIIIZ.LJIIIZ);
        }
        String strLIZ = C2315281FdD.LIZ(str2);
        if (strLIZ == null) {
            return null;
        }
        if (FileManager.LIZLLL(strLIZ)) {
            FileManager.LJIILJJIL(strLIZ);
        }
        NetRequest netRequest = new NetRequest(str, null, HTTPMethod.GET, null, null, null, null, 186);
        INetworkClient iNetworkClient = this.LJIIIZ.LJIL.LIZ;
        if (iNetworkClient != null && (netResponseFetchFromNetwork = iNetworkClient.fetchFromNetwork(netRequest)) != null) {
            C2315921FeF c2315921FeF = new C2315921FeF(netResponseFetchFromNetwork.LIZIZ);
            C2315281FdD.LIZIZ(c2315921FeF, FileManager.LJIIJJI(strLIZ, false), netResponseFetchFromNetwork.LIZJ, new ALambdaS986S0100000_50(this, 22));
            c2315921FeF.close();
            C2315281FdD.LJIIIZ(strLIZ, str2, false);
            return this.LJIIJ;
        }
        throw new NetException(-2, "net response returned empty response!");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadInfoProviderEffectTask(EffectConfig effectConfig, ProviderEffect effect, String taskFlag) {
        super(taskFlag, null);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        this.LJIIIZ = effectConfig;
        this.LJIIJ = effect;
        this.LJIIJJI = taskFlag;
    }
}
