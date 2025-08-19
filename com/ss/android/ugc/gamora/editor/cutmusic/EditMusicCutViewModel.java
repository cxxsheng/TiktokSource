package com.ss.android.ugc.gamora.editor.cutmusic;

import X.C693740R2z;
import X.C720990S9u;
import X.InterfaceC720390S7m;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.jvm.internal.ALambdaS0S0020000_17;
import kotlin.jvm.internal.ALambdaS121S0101000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditMusicCutViewModel extends JediViewModel<EditMusicCutState> implements InterfaceC720390S7m {
    public boolean a;
    public VideoPublishEditModel b;

    @Override // X.InterfaceC720390S7m
    public final boolean isShowing() {
        return this.a;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditMusicCutState(null, false, false, null, false, new C693740R2z());
    }

    @Override // X.InterfaceC720390S7m
    public final void of(int i) {
        VideoPublishEditModel videoPublishEditModel = this.b;
        if (videoPublishEditModel != null) {
            videoPublishEditModel.setVideoLength(i);
        }
        withState(new ALambdaS121S0101000_17(this, i, 26));
    }

    @Override // X.InterfaceC720390S7m
    public final void oA0(C720990S9u musicWaveRefreshData) {
        float[] musicWavePointArray;
        Intrinsics.checkNotNullParameter(musicWaveRefreshData, "musicWaveRefreshData");
        AVMusic aVMusic = musicWaveRefreshData.LIZIZ;
        if (aVMusic != null) {
            AVMusicWaveBean aVMusicWaveBean = musicWaveRefreshData.LIZ;
            if (aVMusicWaveBean != null) {
                musicWavePointArray = aVMusicWaveBean.getMusicWavePointArray();
            } else {
                musicWavePointArray = null;
            }
            aVMusic.setMusicWaveData(musicWavePointArray);
        }
        VideoPublishEditModel videoPublishEditModel = this.b;
        if (videoPublishEditModel != null) {
            videoPublishEditModel.mMusicStart = musicWaveRefreshData.LIZJ;
            videoPublishEditModel.getEditMusicModel().setRecommendClip(musicWaveRefreshData.LJFF);
            videoPublishEditModel.getEditMusicModel().setEnableMusicLoop(musicWaveRefreshData.LJ);
            videoPublishEditModel.getEditMusicModel().setEditMusicFrom(musicWaveRefreshData.LJI);
        }
        setState(new ALambdaS901S0100000_17(musicWaveRefreshData, 793));
    }

    @Override // X.InterfaceC720390S7m
    public final void O2(boolean z, boolean z2) {
        setState(new ALambdaS0S0020000_17(z, z2, 0));
        this.a = true;
    }
}
