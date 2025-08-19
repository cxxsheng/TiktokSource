package com.ss.byteaudiokit;

import com.ss.byteaudiokit.type.BAudioKitAACWriterConfig;
import com.ss.byteaudiokit.type.BAudioKitAudioProperty;
import com.ss.byteaudiokit.type.BAudioKitMp4WriterConfig;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioInputStreamConfig;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioStreamPropertyKey;
import com.ss.byteaudiokit.type.stream.BAudioKitInputStreamReport;
import com.ss.byteaudiokit.type.stream.BAudioKitRecordingResult;

/* loaded from: classes49.dex */
public abstract class BAudioKitAudioInputStream {
    public abstract int addAudioProcessor(IBAudioKitAudioStreamProcessor iBAudioKitAudioStreamProcessor, boolean z);

    public abstract int addAudioSink(IBAudioKitAudioStreamSink iBAudioKitAudioStreamSink, boolean z);

    public abstract double getAudioLevelFullRange();

    public abstract BAudioKitAudioProperty getAudioProperty(BAudioKitAudioStreamPropertyKey bAudioKitAudioStreamPropertyKey);

    public abstract boolean getEnableMixingReport();

    public abstract int getGainFactor();

    public abstract BAudioKitInputStreamReport getInputStreamReport();

    public abstract boolean getMute();

    public abstract float[] getSendSpectrumIndication();

    public abstract int getSendVadIndication();

    public abstract int getSyncInfoQueueSize();

    public abstract int init();

    public abstract int release();

    public abstract int removeAudioProcessor(IBAudioKitAudioStreamProcessor iBAudioKitAudioStreamProcessor);

    public abstract int removeAudioSink(IBAudioKitAudioStreamSink iBAudioKitAudioStreamSink);

    public abstract int setAudioProperty(BAudioKitAudioStreamPropertyKey bAudioKitAudioStreamPropertyKey, BAudioKitAudioProperty bAudioKitAudioProperty);

    public abstract int setAudioStreamConfig(BAudioKitAudioInputStreamConfig bAudioKitAudioInputStreamConfig);

    public abstract int setGainFactor(int i);

    public abstract int setMute(boolean z);

    public abstract int setStreamSyncInfo(String str, int i, int i2);

    public abstract int setVolume(int i);

    public abstract int start(IBAudioKitAudioStreamSink iBAudioKitAudioStreamSink, boolean z);

    public abstract int startAACWriter(BAudioKitAACWriterConfig bAudioKitAACWriterConfig);

    public abstract int startMp4Writer(BAudioKitMp4WriterConfig bAudioKitMp4WriterConfig, IBAudioKitAudioRecorderObserver iBAudioKitAudioRecorderObserver);

    public abstract int startMp4WriterWithResult(BAudioKitMp4WriterConfig bAudioKitMp4WriterConfig, IBAudioKitAudioRecorderObserver iBAudioKitAudioRecorderObserver);

    public abstract int stop();

    public abstract int stopAACWriter();

    public abstract int stopMp4Writer();

    public abstract BAudioKitRecordingResult stopMp4WriterWithResult();
}
