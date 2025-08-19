package com.ss.byteaudiokit;

import com.ss.byteaudiokit.type.BAudioKitAACWriterConfig;
import com.ss.byteaudiokit.type.BAudioKitAudioProperty;
import com.ss.byteaudiokit.type.BAudioKitMp4WriterConfig;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioOutputStreamConfig;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioStreamPropertyKey;
import com.ss.byteaudiokit.type.stream.BAudioKitOutputStreamReport;

/* loaded from: classes49.dex */
public abstract class BAudioKitAudioOutputStream {
    public abstract int addAudioProcessor(IBAudioKitAudioStreamProcessor iBAudioKitAudioStreamProcessor);

    public abstract int addAudioSink(IBAudioKitAudioStreamSink iBAudioKitAudioStreamSink, boolean z);

    public abstract BAudioKitAudioProperty getAudioProperty(BAudioKitAudioStreamPropertyKey bAudioKitAudioStreamPropertyKey);

    public abstract int getGainFactor();

    public abstract boolean getMute();

    public abstract BAudioKitOutputStreamReport getOutputStreamReport();

    public abstract int init();

    public abstract int release();

    public abstract int removeAudioProcessor(IBAudioKitAudioStreamProcessor iBAudioKitAudioStreamProcessor);

    public abstract int removeAudioSink(IBAudioKitAudioStreamSink iBAudioKitAudioStreamSink);

    public abstract int setAudioProperty(BAudioKitAudioStreamPropertyKey bAudioKitAudioStreamPropertyKey, BAudioKitAudioProperty bAudioKitAudioProperty);

    public abstract int setAudioStreamConfig(BAudioKitAudioOutputStreamConfig bAudioKitAudioOutputStreamConfig);

    public abstract int setGainFactor(int i);

    public abstract int setMute(boolean z);

    public abstract int setVolume(int i);

    public abstract int setVolume(int i, int i2);

    public abstract int start(IBAudioKitAudioStreamSink iBAudioKitAudioStreamSink, boolean z);

    public abstract int startAACWriter(BAudioKitAACWriterConfig bAudioKitAACWriterConfig);

    public abstract int startMp4Writer(BAudioKitMp4WriterConfig bAudioKitMp4WriterConfig);

    public abstract int stop();

    public abstract int stopAACWriter();

    public abstract int stopMp4Writer();
}
