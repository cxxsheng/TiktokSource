package com.ss.android.ugc.aweme.music.dependencies;

import com.ss.android.ugc.aweme.bridge.IMusicDependService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.music.new_model.AVMusicWaveBean;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes44.dex */
public final class MusicDependServiceImpl implements IMusicDependService {
    public static volatile MusicDependServiceImpl LIZ;

    public static MusicDependServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (MusicDependServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MusicDependServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.bridge.IMusicDependService
    public final int getAudioFileInfo(String audioFile, int[] outInfo) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(audioFile, "audioFile");
        Intrinsics.checkNotNullParameter(outInfo, "outInfo");
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null && (numValueOf = Integer.valueOf(iExternalService.abilityService().veSdkService().getAudioFileInfo(audioFile, outInfo))) != null) {
            return numValueOf.intValue();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.bridge.IMusicDependService
    public final AVMusicWaveBean LIZ(float[] waveData, int i) {
        com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean resampleMusicWaveData;
        Intrinsics.checkNotNullParameter(waveData, "waveData");
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null && (resampleMusicWaveData = iExternalService.abilityService().veSdkService().getResampleMusicWaveData(waveData, 11, i)) != null) {
            AVMusicWaveBean aVMusicWaveBean = new AVMusicWaveBean();
            aVMusicWaveBean.setMusicWavePointArray(resampleMusicWaveData.getMusicWavePointArray());
            aVMusicWaveBean.setMusicPath(resampleMusicWaveData.getMusicPath());
            aVMusicWaveBean.setMusicId(resampleMusicWaveData.getMusicId());
            aVMusicWaveBean.setMusicLength(resampleMusicWaveData.getMusicLength());
            aVMusicWaveBean.setVideoLenght(resampleMusicWaveData.getVideoLenght());
            return aVMusicWaveBean;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.bridge.IMusicDependService
    public final AVMusicWaveBean LIZIZ(int i, String audioFile) {
        com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean musicWaveData;
        Intrinsics.checkNotNullParameter(audioFile, "audioFile");
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null && (musicWaveData = iExternalService.abilityService().veSdkService().getMusicWaveData(audioFile, 11, i)) != null) {
            AVMusicWaveBean aVMusicWaveBean = new AVMusicWaveBean();
            aVMusicWaveBean.setMusicWavePointArray(musicWaveData.getMusicWavePointArray());
            if (StringExtKt.isNotNullOrEmpty(musicWaveData.getMusicPath())) {
                audioFile = musicWaveData.getMusicPath();
            }
            aVMusicWaveBean.setMusicPath(audioFile);
            aVMusicWaveBean.setMusicId(musicWaveData.getMusicId());
            aVMusicWaveBean.setMusicLength(musicWaveData.getMusicLength());
            aVMusicWaveBean.setVideoLenght(musicWaveData.getVideoLenght());
            return aVMusicWaveBean;
        }
        return null;
    }
}
