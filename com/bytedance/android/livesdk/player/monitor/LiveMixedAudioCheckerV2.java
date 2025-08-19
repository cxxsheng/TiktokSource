package com.bytedance.android.livesdk.player.monitor;

import X.C0ZZQ;
import X.C0ZZR;
import X.C0ZZT;
import X.C0ZZU;
import X.C905480ZXj;
import X.C905720ZYh;
import android.os.Handler;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.monitor.LiveMixedAudioCheckerV2;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveMixedAudioCheckerV2 {
    public static volatile boolean LIZ;
    public static final ConcurrentHashMap<String, C0ZZR> LIZIZ = new ConcurrentHashMap<>();
    public static final Map<String, Integer> LIZJ = new LinkedHashMap();
    public static final CopyOnWriteArraySet<String> LIZLLL = new CopyOnWriteArraySet<>();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(16));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(546));

    public static void LIZIZ() {
        if (!((C0ZZQ) LJFF.getValue()).LIZLLL() || LIZ) {
            return;
        }
        LIZ = true;
        C0ZZT.LIZIZ.add(new C0ZZU() { // from class: X.0ZZP
            @Override // X.C0ZZU
            public final void onPausePlay(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                LiveMixedAudioCheckerV2.LIZLLL.remove(id);
            }

            @Override // X.C0ZZU
            public final void onPlayStop(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                LiveMixedAudioCheckerV2.LIZLLL.remove(id);
            }

            @Override // X.C0ZZU
            public final void onResumePlay(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                LiveMixedAudioCheckerV2.LIZLLL.add(id);
            }

            @Override // X.C0ZZU
            public final void LIZ(String id, boolean z) {
                Intrinsics.checkNotNullParameter(id, "id");
                LiveMixedAudioCheckerV2.LIZLLL.add(id);
                if (!(!LivePlayerService.INSTANCE.getPlayingPlayer$live_player_impl_release().isEmpty())) {
                    return;
                }
                LiveMixedAudioCheckerV2.LIZLLL(2, 300L, null);
            }
        });
        LivePlayerService.INSTANCE.registerPlayerEventObserver(new ILivePlayerEventObserver() { // from class: X.0ZX3
            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onRelease() {
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStallEnd() {
                ILivePlayerEventObserver.DefaultImpls.onStallEnd(this);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStallStart() {
                ILivePlayerEventObserver.DefaultImpls.onStallStart(this);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStreamTrafficOverUsed(ILivePlayerClient iLivePlayerClient) {
                ILivePlayerEventObserver.DefaultImpls.onStreamTrafficOverUsed(this, iLivePlayerClient);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZIZ(State curState) {
                Intrinsics.checkNotNullParameter(curState, "curState");
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZLLL(LivePlayerClient player) {
                Intrinsics.checkNotNullParameter(player, "player");
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZJ(final ILivePlayerClient player) {
                Intrinsics.checkNotNullParameter(player, "player");
                player.addEventListener(new C0ZY7() { // from class: X.0ZZN
                    @Override // X.C0ZY7, X.InterfaceC905580ZXt
                    public final void onRelease() {
                        LiveMixedAudioCheckerV2.LIZIZ.remove(player.identifier());
                    }

                    @Override // X.C0ZY7, X.InterfaceC905580ZXt
                    public final void onStop() {
                        LiveMixedAudioCheckerV2.LIZIZ.remove(player.identifier());
                    }

                    @Override // X.C0ZY7, X.InterfaceC905580ZXt
                    public final void LJ() {
                        C0ZZR c0zzr = LiveMixedAudioCheckerV2.LIZIZ.get(player.identifier());
                        if (c0zzr == null) {
                            return;
                        }
                        c0zzr.LIZ = true;
                    }

                    @Override // X.C0ZY7, X.InterfaceC905580ZXt
                    public final void LJFF() {
                        ConcurrentHashMap<String, C0ZZR> concurrentHashMap = LiveMixedAudioCheckerV2.LIZIZ;
                        C0ZZR c0zzr = concurrentHashMap.get(player.identifier());
                        if (c0zzr == null || !c0zzr.LIZ) {
                            return;
                        }
                        C0ZZR c0zzr2 = concurrentHashMap.get(player.identifier());
                        if (c0zzr2 != null) {
                            c0zzr2.LIZ = false;
                        }
                        boolean z = LiveMixedAudioCheckerV2.LIZ;
                        if (((ArrayList) LiveMixedAudioCheckerV2.LIZ(player.identifier())).isEmpty() && !(!LiveMixedAudioCheckerV2.LIZLLL.isEmpty())) {
                            return;
                        }
                        LiveMixedAudioCheckerV2.LIZLLL(3, 300L, player.identifier());
                    }

                    @Override // X.C0ZY7, X.InterfaceC905580ZXt
                    public final void onPrepare() {
                        ConcurrentHashMap<String, C0ZZR> concurrentHashMap = LiveMixedAudioCheckerV2.LIZIZ;
                        if (concurrentHashMap.get(player.identifier()) == null) {
                            concurrentHashMap.put(player.identifier(), new C0ZZR(player.identifier(), player.isMute()));
                        }
                        ILivePlayerClient iLivePlayerClient = player;
                        Intrinsics.checkNotNull(iLivePlayerClient, "null cannot be cast to non-null type com.bytedance.android.livesdk.player.LivePlayerClient");
                        ITTLivePlayer iTTLivePlayer = ((LivePlayerClient) iLivePlayerClient).getPlayerContext().f2671m;
                        if (iTTLivePlayer != null && Intrinsics.areEqual(iTTLivePlayer.getMute(), Boolean.TRUE)) {
                            return;
                        }
                        boolean z = LiveMixedAudioCheckerV2.LIZ;
                        if (((ArrayList) LiveMixedAudioCheckerV2.LIZ(((LivePlayerClient) player).identifier())).isEmpty() && !(!LiveMixedAudioCheckerV2.LIZLLL.isEmpty())) {
                            return;
                        }
                        LiveMixedAudioCheckerV2.LIZLLL(1, 300L, ((LivePlayerClient) player).identifier());
                    }
                }, false);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LJ(ILivePlayerClient iLivePlayerClient, JSONObject jSONObject) {
                ILivePlayerEventObserver.DefaultImpls.LIZIZ(iLivePlayerClient, jSONObject);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStreamPreparePlay(ILivePlayerClient iLivePlayerClient, LiveRequest liveRequest) {
                ILivePlayerEventObserver.DefaultImpls.onStreamPreparePlay(this, iLivePlayerClient, liveRequest);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZ(State state, String str, C0ZP4 c0zp4) {
                ILivePlayerEventObserver.DefaultImpls.LIZ(state, str, c0zp4);
            }
        });
    }

    public static List LIZ(String str) {
        List<ILivePlayerClient> playingPlayer$live_player_impl_release = LivePlayerService.INSTANCE.getPlayingPlayer$live_player_impl_release();
        ArrayList arrayList = new ArrayList();
        for (Object obj : playingPlayer$live_player_impl_release) {
            ILivePlayerClient iLivePlayerClient = (ILivePlayerClient) obj;
            if (!iLivePlayerClient.isMute() && !Intrinsics.areEqual(iLivePlayerClient.identifier(), str)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static void LIZLLL(final int i, final long j, final String str) {
        ((Handler) LJ.getValue()).postDelayed(new Runnable() { // from class: X.0ZZO
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 339
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0ZZO.run():void");
            }
        }, j);
    }

    public static void LIZJ(ILivePlayerClient iLivePlayerClient, int i, String str, String str2) {
        LivePlayerClient livePlayerClient;
        C905720ZYh livePlayerLogger$live_player_impl_release;
        LivePlayerExceptionLogger livePlayerExceptionLogger;
        C905480ZXj playerContext;
        HashMap map = new HashMap();
        map.put("mixed_audio_trigger", String.valueOf(i));
        map.put("mixed_audio_type", str);
        if (str2 != null) {
            map.put("mixed_video_id", str2);
        }
        boolean z = iLivePlayerClient instanceof LivePlayerClient;
        if (z) {
            LivePlayerClient livePlayerClient2 = (LivePlayerClient) iLivePlayerClient;
            if (livePlayerClient2 != null && (playerContext = livePlayerClient2.getPlayerContext()) != null) {
                playerContext.f2670J = true;
            }
            if (z && (livePlayerClient = (LivePlayerClient) iLivePlayerClient) != null && (livePlayerLogger$live_player_impl_release = livePlayerClient.getLivePlayerLogger$live_player_impl_release()) != null && (livePlayerExceptionLogger = livePlayerLogger$live_player_impl_release.LIZLLL) != null) {
                livePlayerExceptionLogger.LIZLLL("mixed_audio", str, map);
            }
        }
    }
}
