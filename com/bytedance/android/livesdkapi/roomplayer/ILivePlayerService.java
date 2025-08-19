package com.bytedance.android.livesdkapi.roomplayer;

import X.C0ZP4;
import X.C0ZX6;
import X.C0ZZU;
import X.C903750ZQs;
import X.InterfaceC1525505rO;
import X.InterfaceC282940AwD;
import X.InterfaceC442770HHs;
import X.InterfaceC902100ZKj;
import X.InterfaceC904500ZTp;
import X.InterfaceC907450Zc4;
import X.InterfaceC908060Zd3;
import android.content.Context;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.view.IRenderView;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Deprecated;

/* loaded from: classes16.dex */
public interface ILivePlayerService {
    List<WeakReference<ILivePlayerClient>> allPlayerClients();

    void checkAudioMixedEvent(ILivePlayerClient iLivePlayerClient, int i);

    ILivePlayerClient createClient(C903750ZQs c903750ZQs);

    @Deprecated(message = "兼容历史业务逻辑, 不推荐直接使用, RenderView的创建应该由LivePlayerView来管理")
    IRenderView createRenderView(Context context, IRenderView.RenderViewType renderViewType);

    void destroyClient(ILivePlayerClient iLivePlayerClient);

    InterfaceC442770HHs dnsOptimizer();

    InterfaceC904500ZTp featureManager();

    int getCacheClientSize();

    @Deprecated(message = "")
    ILivePlayerClient getClientWithIdentifier(String str);

    ILivePlayerClient getClientWithIdentifierIgnoreCreateScene(String str);

    <T> T getConfig(Class<T> cls);

    boolean getInterceptStream();

    InterfaceC1525505rO getLiveStatusErrorView(Context context, C0ZP4 c0zp4);

    InterfaceC902100ZKj getPlayerLiveStatusController(AbsLivePlayerView absLivePlayerView);

    InterfaceC282940AwD getPreloadService();

    List<ILivePlayerClient> getPreviewClientListWithIdentifier(String str);

    ILivePlayerHostService hostService();

    void inject(ILivePlayerHostService iLivePlayerHostService, boolean z);

    boolean isInit();

    boolean isPlaying(C0ZP4 c0zp4);

    void playClientByClientContext(LivePlayerReadOnlyContext livePlayerReadOnlyContext);

    boolean playerStabilityOptEnable();

    void registerLivePlayerFeature(C0ZX6 c0zx6);

    void registerPlayerEventObserver(ILivePlayerEventObserver iLivePlayerEventObserver);

    void removePlayerEventObserver(ILivePlayerEventObserver iLivePlayerEventObserver);

    void setInterceptStream(boolean z);

    List<LivePlayerReadOnlyContext> stopAllWithShownClientContext();

    C0ZZU ttVideoEnginePlayListener();

    boolean updatePlayerIdentifier(ILivePlayerClient iLivePlayerClient, String str);

    InterfaceC908060Zd3 vqosLogger();

    InterfaceC907450Zc4 xlive();
}
