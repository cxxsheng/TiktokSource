package com.bytedance.android.livesdkapi.roomplayer;

import X.C0ZP4;
import X.C0ZP5;
import X.C0ZP6;
import X.C903750ZQs;
import android.content.Context;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdkapi.model.PlayerShareConfig;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "Use LivePlayer.playerService()")
/* loaded from: classes16.dex */
public final class LivePlayerClientPool implements ILivePlayerClientPool {
    public static final LivePlayerClientPool INSTANCE = new LivePlayerClientPool();

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClientPool
    public boolean destroyClient(ILivePlayerClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        LivePlayer.playerService().destroyClient(client);
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClientPool
    public ILivePlayerClient getClient(long j) {
        return getClient(j, 0L, false, false, true);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClientPool
    public boolean isPlaying(PlayerClientScene playerClientScene) {
        C0ZP5 c0zp5LIZ;
        ILivePlayerService iLivePlayerServicePlayerService = LivePlayer.playerService();
        if (playerClientScene != null) {
            C0ZP5 c0zp5 = C0ZP4.LIZ;
            c0zp5LIZ = C0ZP6.LIZ(playerClientScene.getScene());
        } else {
            c0zp5LIZ = null;
        }
        return iLivePlayerServicePlayerService.isPlaying(c0zp5LIZ);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClientPool
    public ILivePlayerClient getClient(long j, long j2) {
        return getClient(j);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClientPool
    public ILivePlayerClient getClient(long j, PlayerClientScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return LivePlayer.playerService().getClientWithIdentifier(String.valueOf(j));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClientPool
    public ILivePlayerClient createClient(long j, PlayerClientType type, PlayerClientScene scene) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        ILivePlayerService iLivePlayerServicePlayerService = LivePlayer.playerService();
        C0ZP5 c0zp5 = C0ZP4.LIZ;
        return iLivePlayerServicePlayerService.createClient(new C903750ZQs(C0ZP6.LIZ(scene.getScene()), String.valueOf(j), type, true, false, false, null, false, 2032));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClientPool
    public AbsLivePlayerView createPlayerView(Context context, long j, PlayerClientType type, PlayerClientScene useScene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(useScene, "useScene");
        boolean lynxSharePlayerAdapter = ((PlayerShareConfig) LivePlayer.playerService().getConfig(PlayerShareConfig.class)).getLynxSharePlayerAdapter();
        C0ZP5 c0zp5 = C0ZP4.LIZ;
        return new LivePlayerView(context, new C903750ZQs(C0ZP6.LIZ(useScene.getScene()), String.valueOf(j), type, lynxSharePlayerAdapter, false, false, null, false, 2032));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClientPool
    public ILivePlayerClient getClient(long j, long j2, boolean z, boolean z2, boolean z3) {
        PlayerClientType playerClientType;
        if (z2) {
            playerClientType = PlayerClientType.FIRST_SHOW;
        } else {
            playerClientType = PlayerClientType.NORMAL;
        }
        return createClient(j, playerClientType, PlayerClientScene.PREVIEW);
    }
}
