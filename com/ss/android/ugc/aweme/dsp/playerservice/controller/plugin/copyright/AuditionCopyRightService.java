package com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.copyright;

import X.C18RH;
import X.C2193281Alv;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2195581Apd;
import X.C2195731Aps;
import X.InterfaceC2194161AnL;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2194751AoI;
import X.InterfaceC2194801AoN;
import X.InterfaceC2197411Asa;
import X.InterfaceC2199061AvF;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class AuditionCopyRightService extends C2195731Aps implements InterfaceC2197411Asa, InterfaceC2199061AvF {
    @Override // X.InterfaceC2199061AvF
    public void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public void onCompletion() {
    }

    @Override // X.InterfaceC2199061AvF
    public void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public void onUnRegister() {
        super.onUnRegister();
        InterfaceC2194161AnL interfaceC2194161AnL = (InterfaceC2194161AnL) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194161AnL != null) {
            interfaceC2194161AnL.LJJJJZ(this);
        }
    }

    @Override // X.InterfaceC2199061AvF
    public void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // X.InterfaceC2199061AvF
    public void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public void onPlaybackStateChanged(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
    }

    @Override // X.InterfaceC2199061AvF
    public void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public void onRegister(String namespace) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        super.onRegister(namespace);
        InterfaceC2194161AnL interfaceC2194161AnL = (InterfaceC2194161AnL) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194161AnL != null) {
            interfaceC2194161AnL.LJJJJI(this);
        }
    }

    @Override // X.InterfaceC2199061AvF
    public void onPlaybackTimeChangedFast(long j) {
        InterfaceC2194661Ao9 interfaceC2194661Ao9;
        InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class);
        C2194581Ao1 current = null;
        if (interfaceC2194751AoI != null) {
            current = interfaceC2194751AoI.getCurrent();
        }
        if ((current instanceof C2194521Anv) && current != null) {
            InterfaceC2194661Ao9 interfaceC2194661Ao92 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
            if (interfaceC2194661Ao92 != null) {
                long duration = interfaceC2194661Ao92.getDuration();
                if (duration > 0 && 100 + j > duration) {
                    return;
                }
            }
            if (j >= 30000 && C2193281Alv.LIZJ(current) && (interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class)) != null) {
                interfaceC2194661Ao9.stop(new C18RH("finished"));
            }
        }
    }
}
