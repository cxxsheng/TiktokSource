package com.ss.android.ugc.musicprovider.network;

import X.C2259661DPt;
import X.InterfaceC20148213ll;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.music_legacy.DownloadException;
import com.ss.android.ugc.musicprovider.util.RunOnThreadKt;
import kotlin.jvm.internal.ALambdaS172S1200000_48;
import kotlin.jvm.internal.ALambdaS190S0101000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MainThreadMusicDownloadListener implements InterfaceC20148213ll {
    public final InterfaceC20148213ll LIZ;

    @Override // X.InterfaceC20148213ll
    public final void onCancel() {
        RunOnThreadKt.LIZ(new ALambdaS879S0100000_48(this, 607));
    }

    @Override // X.InterfaceC20148213ll
    public final void onStart() {
        RunOnThreadKt.LIZ(new ALambdaS879S0100000_48(this, 608));
    }

    public MainThreadMusicDownloadListener(C2259661DPt downloadListener) {
        Intrinsics.checkNotNullParameter(downloadListener, "downloadListener");
        this.LIZ = downloadListener;
    }

    @Override // X.InterfaceC20148213ll
    public final void LIZIZ(DownloadException error) {
        Intrinsics.checkNotNullParameter(error, "error");
        RunOnThreadKt.LIZ(new ALambdaS573S0200000_48(this, error, 97));
    }

    @Override // X.InterfaceC20148213ll
    public final void onProgress(int i) {
        RunOnThreadKt.LIZ(new ALambdaS190S0101000_48(this, i, 11));
    }

    @Override // X.InterfaceC20148213ll
    public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
        Intrinsics.checkNotNullParameter(musicFile, "musicFile");
        RunOnThreadKt.LIZ(new ALambdaS172S1200000_48(this, musicFile, musicWaveBean, 8));
    }
}
