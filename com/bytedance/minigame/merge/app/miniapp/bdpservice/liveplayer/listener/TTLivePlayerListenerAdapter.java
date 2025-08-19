package com.bytedance.minigame.merge.app.miniapp.bdpservice.liveplayer.listener;

import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class TTLivePlayerListenerAdapter implements ITTLivePlayerListener {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onCompletion() {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onError(ITTLivePlayer.LiveError errorType) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onFirstFrame(boolean z) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onLivePlayerPrepared() {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onMonitorLog(JSONObject jSONObject) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onPlayStateChanged(ITTLivePlayer.PlayerState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onResolutionDegrade(String str) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onSeiUpdate(String str) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onStallEnd() {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onStallStart() {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onVideoSizeChanged(int i, int i2) {
    }
}
