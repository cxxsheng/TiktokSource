package com.bytedance.gamecp.cloudgame_impl.provider;

import X.C129G;
import X.C197347123a;
import X.InterfaceC197421125w;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveMultiLinkService;
import com.bytedance.gamecp.cloudgame_impl.CloudGameLaunchCommon;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class RtcConfigProvider extends C129G {
    public Disposable b;

    public final boolean LIZIZ() {
        boolean zLIZJ;
        LiveEnvProvider liveEnvProvider;
        InterfaceC197421125w interfaceC197421125w = this.a;
        if (interfaceC197421125w != null && (liveEnvProvider = (LiveEnvProvider) interfaceC197421125w.LJIJ(LiveEnvProvider.class)) != null) {
            zLIZJ = liveEnvProvider.LIZJ();
        } else {
            zLIZJ = false;
        }
        return !CloudGameLaunchCommon.LJII(zLIZJ);
    }

    @Override // X.C129G, X.C129V
    public final void onRemove() {
        Disposable disposable;
        LiveEnvProvider liveEnvProvider;
        String str;
        super.onRemove();
        Disposable disposable2 = this.b;
        if ((disposable2 == null || !disposable2.isDisposed()) && (disposable = this.b) != null) {
            disposable.dispose();
        }
        InterfaceC197421125w interfaceC197421125w = this.a;
        if (interfaceC197421125w != null && (liveEnvProvider = (LiveEnvProvider) interfaceC197421125w.LJIJ(LiveEnvProvider.class)) != null && (str = liveEnvProvider.d) != null) {
            C197347123a.LIZJ("rtc onAudioRelease");
            ILiveMultiLinkService liveMultiLinkService = HostProxy.getHostService().getLiveService().getLiveMultiLinkService();
            if (liveMultiLinkService != null) {
                liveMultiLinkService.onAudioRelease(str);
            }
        }
    }

    @Override // X.C129G, X.C129V
    public final void LIZ(InterfaceC197421125w runtime) {
        Disposable disposable;
        Disposable disposableOnMultiLinkAudiencePreInitRtc;
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.a = runtime;
        Disposable disposable2 = this.b;
        if ((disposable2 == null || !disposable2.isDisposed()) && (disposable = this.b) != null) {
            disposable.dispose();
        }
        ILiveMultiLinkService liveMultiLinkService = HostProxy.getHostService().getLiveService().getLiveMultiLinkService();
        if (liveMultiLinkService != null) {
            disposableOnMultiLinkAudiencePreInitRtc = liveMultiLinkService.onMultiLinkAudiencePreInitRtc(new RtcConfigProvider$onAttach$1(this));
        } else {
            disposableOnMultiLinkAudiencePreInitRtc = null;
        }
        this.b = disposableOnMultiLinkAudiencePreInitRtc;
    }
}
