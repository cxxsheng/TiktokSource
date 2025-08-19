package com.ss.byteaudiokit;

import com.ss.byteaudiokit.type.BAudioKitAudioFrame;
import com.ss.byteaudiokit.type.BAudioKitAudioProperty;
import com.ss.byteaudiokit.type.BAudioKitAuxStreamReport;
import com.ss.byteaudiokit.type.BAudioKitMixingWithInputStreamOption;
import com.ss.byteaudiokit.type.BAudioKitReadOptions;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioAuxStreamConfig;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioStreamPropertyKey;
import com.ss.byteaudiokit.type.stream.BAudioKitSingScoringConfig;

/* loaded from: classes49.dex */
public abstract class BAudioKitAudioAuxStream {
    public abstract int addExternalTrack(int i, IBAudioKitAudioTrackSource iBAudioKitAudioTrackSource);

    public abstract int changeSource(int i);

    public abstract BAudioKitAudioProperty getAudioProperty(BAudioKitAudioStreamPropertyKey bAudioKitAudioStreamPropertyKey);

    public abstract BAudioKitAuxStreamReport getAuxStreamReport();

    public abstract int getCurrentPositionsMs();

    public abstract int getDurationMs();

    public abstract float getLastScore();

    public abstract float getTotalScore();

    public abstract int getTrackCount();

    public abstract int init();

    public abstract boolean isPaused();

    public abstract boolean isPlaying();

    public abstract boolean isPrepared();

    public abstract int pause();

    public abstract int prepare();

    public abstract int pushAudioFrame(BAudioKitAudioFrame bAudioKitAudioFrame);

    public abstract int release();

    public abstract int removeAllTracks();

    public abstract int removeExternalTrack(int i);

    public abstract int removeTrackWithId(int i);

    public abstract int resume();

    public abstract int seekTo(int i);

    public abstract int selectTrack(int i);

    public abstract int setAudioProperty(BAudioKitAudioStreamPropertyKey bAudioKitAudioStreamPropertyKey, BAudioKitAudioProperty bAudioKitAudioProperty);

    public abstract int setAudioStreamConfig(BAudioKitAudioAuxStreamConfig bAudioKitAudioAuxStreamConfig);

    public abstract int setAuxFrameObserver(IBAudioKitAuxStreamFrameObserver iBAudioKitAuxStreamFrameObserver);

    public abstract int setDataSourceWithFilePath(String str, BAudioKitReadOptions bAudioKitReadOptions);

    public abstract int setDataSourceWithMemBlock(IBAudioKitAudioStreamSource iBAudioKitAudioStreamSource);

    public abstract int setDataSourceWithPreloadCache(String str, BAudioKitReadOptions bAudioKitReadOptions);

    public abstract int setDualDataSourceWithFilePath(String str, String str2, BAudioKitReadOptions bAudioKitReadOptions);

    public abstract int setMixingOptionWithADMOption(BAudioKitAudioAuxStreamConfig.BAudioKitMixingWithADMOption bAudioKitMixingWithADMOption);

    public abstract int setMixingOptionWithInputStreamOption(BAudioKitMixingWithInputStreamOption bAudioKitMixingWithInputStreamOption);

    public abstract int setVolume(int i);

    public abstract int start();

    public abstract int startSingScoring(BAudioKitSingScoringConfig bAudioKitSingScoringConfig);

    public abstract int stop();

    public abstract int stopSingScoring();
}
