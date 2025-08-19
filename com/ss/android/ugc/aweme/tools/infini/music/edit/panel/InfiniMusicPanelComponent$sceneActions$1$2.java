package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import X.C0SH7;
import X.C715660RvV;
import X.C723090SHw;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.music.model.MusicTrimState;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS8S0202000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniMusicPanelComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function4<Boolean, Integer, Integer, C715660RvV, Unit> {
    public InfiniMusicPanelComponent$sceneActions$1$2(Object obj) {
        super(4, obj, InfiniMusicPanelComponent.class, "onMusicCutResult", "onMusicCutResult(ZIILcom/ss/android/ugc/aweme/music/ui/CutResultBundle;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Integer num, Integer num2, C715660RvV c715660RvV) {
        invoke(bool.booleanValue(), num.intValue(), num2.intValue(), c715660RvV);
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, int i, int i2, C715660RvV p3) {
        String str;
        MusicTrimState musicTrimState;
        long startTime;
        int presenterDuration;
        Intrinsics.checkNotNullParameter(p3, "p3");
        InfiniMusicPanelComponent infiniMusicPanelComponent = (InfiniMusicPanelComponent) this.receiver;
        C723090SHw musicInfo = infiniMusicPanelComponent.vd0().getMusicInfo();
        if (musicInfo != null) {
            if (!z) {
                AVMusic music = infiniMusicPanelComponent.B.getEditorData().getAudioData().getMusic();
                if (music != null) {
                    musicTrimState = music.getMusicTrimState();
                } else {
                    musicTrimState = null;
                }
                C0SH7 c0sh7N0 = infiniMusicPanelComponent.N0();
                InfiniMusicPlayInfo infiniMusicPlayInfo = musicInfo.LIZJ;
                if (musicTrimState != null) {
                    startTime = musicTrimState.getStartTime();
                } else {
                    startTime = infiniMusicPanelComponent.L;
                }
                if (musicTrimState != null) {
                    presenterDuration = musicTrimState.getEndTime() - musicTrimState.getStartTime();
                } else {
                    presenterDuration = musicInfo.LIZ.getPresenterDuration();
                }
                c0sh7N0.LJJLIIIJJI(InfiniMusicPlayInfo.copy$default(infiniMusicPlayInfo, startTime, presenterDuration, p3.LIZLLL, false, 0, 24, null));
                infiniMusicPanelComponent.B.getEditorData().getAudioData().getMusicModel().setEnableMusicLoop(p3.LIZLLL);
                CreativeMonitorExperiment.LJII("cancel_music_clip", new ALambdaS8S0202000_17(infiniMusicPanelComponent, i, i2, p3, 1));
                return;
            }
            infiniMusicPanelComponent.N0().LJJLIIIJJI(InfiniMusicPlayInfo.copy$default(musicInfo.LIZJ, i, i2, false, false, 0, 28, null));
            InfiniAudioModel audioData = infiniMusicPanelComponent.B.getEditorData().getAudioData();
            EditMusicModel musicModel = audioData.getMusicModel();
            if (p3.LIZ) {
                str = "lyricsticker";
            } else {
                str = "edit_panel_music";
            }
            musicModel.setEditMusicFrom(str);
            AVMusic music2 = audioData.getMusic();
            if (music2 != null) {
                MusicTrimState musicTrimState2 = p3.LJII;
                if (musicTrimState2 == null) {
                    musicTrimState2 = new MusicTrimState(i, i + i2, 0, 0);
                }
                music2.setMusicTrimState(musicTrimState2);
            }
            CreativeMonitorExperiment.LJII("save_music_clip", new ALambdaS8S0202000_17(infiniMusicPanelComponent, i, i2, p3, 2));
        }
    }
}
