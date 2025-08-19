package com.bytedance.android.livesdk.player;

import X.C062L;
import X.C1531405sL;
import X.C390501Wy;
import X.C903550ZPy;
import X.C905720ZYh;
import X.HandlerC903730ZQq;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdk.player.utils.PlayerGsonHelper;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.host.ILivePlayerNetwork;
import com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig;
import com.bytedance.android.livesdkapi.model.streamcontrol.StreamControlApi;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.PlayerDelayTimer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class StreamControlManager {
    public final WeakReference<LivePlayerClient> LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public StreamControlManager(LivePlayerClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.LIZ = new WeakReference<>(client);
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        this.LIZIZ = ((PlayerOptimizeConfig) livePlayerService.getConfig(PlayerOptimizeConfig.class)).getCdnDisasterTolerance();
        this.LIZJ = ((PlayerOptimizeConfig) livePlayerService.getConfig(PlayerOptimizeConfig.class)).getOptPullControlMessage();
        this.LIZLLL = ((PlayerOptimizeConfig) livePlayerService.getConfig(PlayerOptimizeConfig.class)).getEnableRemoveResolution();
    }

    public final void LIZIZ(String str, C062L c062l) {
        C905720ZYh livePlayerLogger$live_player_impl_release;
        LivePlayerSpmLogger livePlayerSpmLogger;
        C905720ZYh livePlayerLogger$live_player_impl_release2;
        LivePlayerSpmLogger livePlayerSpmLogger2;
        LivePlayerClient livePlayerClient;
        IRoomEventHub eventHub;
        MutableLiveData<String> afterCdnDisasterToleranceStreamDataString;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (Intrinsics.areEqual("pull", c062l.LIZ)) {
            LivePlayerClient livePlayerClient2 = this.LIZ.get();
            String str2 = null;
            if (livePlayerClient2 != null) {
                Intrinsics.checkNotNull(str);
                livePlayerClient2.setPullControlMessageInfo(str, null);
            }
            try {
                Map map = (Map) PlayerGsonHelper.LIZ().fromJson(c062l.LIZJ, Map.class);
                Intrinsics.checkNotNull(map);
                Object obj = map.get("stream_data");
                if (obj instanceof String) {
                    str2 = (String) obj;
                }
                if (!TextUtils.isEmpty(str2) && (livePlayerClient = this.LIZ.get()) != null && (eventHub = livePlayerClient.getEventHub()) != null && (afterCdnDisasterToleranceStreamDataString = eventHub.getAfterCdnDisasterToleranceStreamDataString()) != null) {
                    afterCdnDisasterToleranceStreamDataString.setValue(str2);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.str15", "pastr1con10me", "java/lang/Exception", ProfileManager.VERSION);
                LivePlayerClient livePlayerClient3 = this.LIZ.get();
                if (livePlayerClient3 != null && (livePlayerLogger$live_player_impl_release2 = livePlayerClient3.getLivePlayerLogger$live_player_impl_release()) != null && (livePlayerSpmLogger2 = livePlayerLogger$live_player_impl_release2.LIZJ) != null) {
                    livePlayerSpmLogger2.logPlayerClient("[StreamControlManager::parseStreamControlMessage]: error parsing", null, true, "");
                    return;
                }
                return;
            }
        }
        LivePlayerClient livePlayerClient4 = this.LIZ.get();
        if (livePlayerClient4 != null && (livePlayerLogger$live_player_impl_release = livePlayerClient4.getLivePlayerLogger$live_player_impl_release()) != null && (livePlayerSpmLogger = livePlayerLogger$live_player_impl_release.LIZJ) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[StreamControlManager::parseStreamControlMessage]: error message type: ");
            sb.append(c062l.LIZ);
            livePlayerSpmLogger.logPlayerClient(StringBuilderCache.release(sb), null, true, "");
        }
    }

    public final void LIZJ(final long j, final long j2, String str) {
        ILivePlayerHostService iLivePlayerHostServiceHostService;
        ILivePlayerNetwork iLivePlayerNetworkLivePlayerNetwork;
        StreamControlApi streamControlApi;
        if (!TextUtils.isEmpty(str) && (iLivePlayerHostServiceHostService = LivePlayer.playerService().hostService()) != null && (iLivePlayerNetworkLivePlayerNetwork = iLivePlayerHostServiceHostService.livePlayerNetwork()) != null && (streamControlApi = (StreamControlApi) iLivePlayerNetworkLivePlayerNetwork.createAPIByClass(StreamControlApi.class)) != null) {
            Intrinsics.checkNotNull(str);
            Call<C390501Wy<C1531405sL>> callRequestStreamControl = streamControlApi.requestStreamControl(j, j2, str);
            if (callRequestStreamControl != null) {
                callRequestStreamControl.enqueue(new Callback<C390501Wy<C1531405sL>>() { // from class: com.bytedance.android.livesdk.player.StreamControlManager$requestStreamControl$1
                    @Override // com.bytedance.retrofit2.Callback
                    public final void onFailure(Call<C390501Wy<C1531405sL>> call, Throwable t2) {
                        C905720ZYh livePlayerLogger$live_player_impl_release;
                        LivePlayerSpmLogger livePlayerSpmLogger;
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(t2, "t");
                        LivePlayerClient livePlayerClient = this.a.LIZ.get();
                        if (livePlayerClient != null && (livePlayerLogger$live_player_impl_release = livePlayerClient.getLivePlayerLogger$live_player_impl_release()) != null && (livePlayerSpmLogger = livePlayerLogger$live_player_impl_release.LIZJ) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("[StreamControlManager::requestStreamControl]: GET StreamControlApi failed, message: ");
                            sb.append(t2.getMessage());
                            livePlayerSpmLogger.logPlayerClient(StringBuilderCache.release(sb), null, true, "");
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(t2);
                    }

                    @Override // com.bytedance.retrofit2.Callback
                    public final void onResponse(Call<C390501Wy<C1531405sL>> call, SsResponse<C390501Wy<C1531405sL>> response) {
                        C905720ZYh livePlayerLogger$live_player_impl_release;
                        LivePlayerSpmLogger livePlayerSpmLogger;
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(response, "response");
                        LivePlayerClient livePlayerClient = this.a.LIZ.get();
                        if (livePlayerClient != null && (livePlayerLogger$live_player_impl_release = livePlayerClient.getLivePlayerLogger$live_player_impl_release()) != null && (livePlayerSpmLogger = livePlayerLogger$live_player_impl_release.LIZJ) != null) {
                            livePlayerSpmLogger.logPlayerClient("[StreamControlManager::requestStreamControl]: GET StreamControlApi success", null, true, "");
                        }
                        final C1531405sL c1531405sL = response.body().LIZIZ;
                        if (c1531405sL != null) {
                            final StreamControlManager streamControlManager = this.a;
                            final long j3 = j;
                            final long j4 = j2;
                            C903550ZPy.LJ(0L, false, false, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.player.StreamControlManager$requestStreamControl$1$onResponse$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    streamControlManager.LIZ(c1531405sL.LIZ(), j3, j4);
                                    return Unit.INSTANCE;
                                }
                            }, 7);
                        }
                    }
                });
            }
        }
    }

    public final void LIZ(final String str, final long j, final long j2) {
        C905720ZYh livePlayerLogger$live_player_impl_release;
        LivePlayerSpmLogger livePlayerSpmLogger;
        C905720ZYh livePlayerLogger$live_player_impl_release2;
        LivePlayerSpmLogger livePlayerSpmLogger2;
        if (this.LIZIZ && !TextUtils.isEmpty(str) && this.LIZ.get() != null) {
            LivePlayerClient livePlayerClient = this.LIZ.get();
            if (livePlayerClient != null && (livePlayerLogger$live_player_impl_release2 = livePlayerClient.getLivePlayerLogger$live_player_impl_release()) != null && (livePlayerSpmLogger2 = livePlayerLogger$live_player_impl_release2.LIZJ) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[StreamControlManager::handleControlMessage]: start ");
                sb.append(str);
                livePlayerSpmLogger2.logPlayerClient(StringBuilderCache.release(sb), null, true, "");
            }
            try {
                final C062L c062l = (C062L) PlayerGsonHelper.LIZ().fromJson(str, C062L.class);
                if (c062l != null) {
                    String str2 = c062l.LIZ;
                    if (!TextUtils.isEmpty(str2) && Intrinsics.areEqual("pull", str2)) {
                        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.livesdk.player.StreamControlManager$handleControlMessage$call$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                if (c062l.LJI > 0) {
                                    long j3 = c062l.LJI;
                                    final StreamControlManager streamControlManager = this;
                                    final String str3 = str;
                                    final long j4 = j;
                                    final long j5 = j2;
                                    PlayerDelayTimer playerDelayTimer = new PlayerDelayTimer(j3, new Runnable() { // from class: X.0ZQp
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            streamControlManager.LIZJ(j4, j5, str3);
                                        }
                                    });
                                    synchronized (playerDelayTimer) {
                                        ((HandlerC903730ZQq) playerDelayTimer.LJ.getValue()).sendMessageDelayed(((HandlerC903730ZQq) playerDelayTimer.LJ.getValue()).obtainMessage(playerDelayTimer.LIZLLL), playerDelayTimer.LIZ);
                                        playerDelayTimer.LIZJ = 2;
                                    }
                                } else {
                                    this.LIZJ(j, j2, str);
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        if (c062l.LIZLLL) {
                            if (this.LIZJ) {
                                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                                if (livePlayerClient2 != null) {
                                    Intrinsics.checkNotNull(str);
                                    livePlayerClient2.setPullControlMessageInfo(str, new ALambdaS245S0300000_22((Function0) function0, (Function0<Unit>) this, (StreamControlManager) c062l, (C062L) 22));
                                    return;
                                }
                                return;
                            }
                            function0.invoke();
                            return;
                        }
                        LIZIZ(str, c062l);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.str15", "hcon10me", "java/lang/Exception", ProfileManager.VERSION);
                LivePlayerClient livePlayerClient3 = this.LIZ.get();
                if (livePlayerClient3 != null && (livePlayerLogger$live_player_impl_release = livePlayerClient3.getLivePlayerLogger$live_player_impl_release()) != null && (livePlayerSpmLogger = livePlayerLogger$live_player_impl_release.LIZJ) != null) {
                    livePlayerSpmLogger.logPlayerClient("[StreamControlManager::handleControlMessage]: error handleControlMessage", null, true, "");
                }
            }
        }
    }
}
