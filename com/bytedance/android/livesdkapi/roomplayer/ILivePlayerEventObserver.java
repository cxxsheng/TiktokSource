package com.bytedance.android.livesdkapi.roomplayer;

import X.C0ZP4;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.State;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface ILivePlayerEventObserver {

    public static final class DefaultImpls {
        public static void LIZ(State curState, String currentResolution, C0ZP4 scene) {
            Intrinsics.checkNotNullParameter(curState, "curState");
            Intrinsics.checkNotNullParameter(currentResolution, "currentResolution");
            Intrinsics.checkNotNullParameter(scene, "scene");
        }

        public static void LIZIZ(ILivePlayerClient player, JSONObject message) {
            Intrinsics.checkNotNullParameter(player, "player");
            Intrinsics.checkNotNullParameter(message, "message");
        }

        public static void onStallEnd(ILivePlayerEventObserver iLivePlayerEventObserver) {
        }

        public static void onStallStart(ILivePlayerEventObserver iLivePlayerEventObserver) {
        }

        public static void onStreamPreparePlay(ILivePlayerEventObserver iLivePlayerEventObserver, ILivePlayerClient player, LiveRequest request) {
            Intrinsics.checkNotNullParameter(player, "player");
            Intrinsics.checkNotNullParameter(request, "request");
        }

        public static void onStreamTrafficOverUsed(ILivePlayerEventObserver iLivePlayerEventObserver, ILivePlayerClient iLivePlayerClient) {
        }
    }

    void LIZ(State state, String str, C0ZP4 c0zp4);

    void LIZIZ(State state);

    void LIZJ(ILivePlayerClient iLivePlayerClient);

    void LIZLLL(LivePlayerClient livePlayerClient);

    void LJ(ILivePlayerClient iLivePlayerClient, JSONObject jSONObject);

    void onRelease();

    void onStallEnd();

    void onStallStart();

    void onStreamPreparePlay(ILivePlayerClient iLivePlayerClient, LiveRequest liveRequest);

    void onStreamTrafficOverUsed(ILivePlayerClient iLivePlayerClient);
}
