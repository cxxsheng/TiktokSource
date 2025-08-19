package com.tt.miniapp.audio;

import com.bytedance.bdp.appbase.service.protocol.media.entity.AudioRecorderConfig;
import com.tt.miniapp.audio.base.AudioDataContainer;
import com.tt.miniapp.audio.base.IEncoder;
import com.tt.miniapp.audio.base.IEncoderListener;
import com.tt.miniapp.audio.base.IRecorder;
import com.tt.miniapp.audio.base.IRecorderListener;
import com.tt.miniapp.audio.codec.AudioRecorder;
import com.tt.miniapp.audio.codec.CommonEncoder;
import com.tt.miniapp.audio.codec.M4AEncoder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AudioFactory {
    public static final AudioFactory INSTANCE = new AudioFactory();

    public final IRecorder createRecorder(AudioRecorderConfig config, AudioDataContainer dataContainer, IRecorderListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(dataContainer, "dataContainer");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new AudioRecorder(config, dataContainer, listener);
    }

    public final IEncoder createEncoder(AudioRecorderConfig config, AudioDataContainer dataContainer, String targetPath, IEncoderListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(dataContainer, "dataContainer");
        Intrinsics.checkNotNullParameter(targetPath, "targetPath");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String format = config.getFormat();
        if (Intrinsics.areEqual(format, RecordFormat.AAC.getFormat())) {
            return new M4AEncoder(config, dataContainer, targetPath, listener);
        }
        if (!Intrinsics.areEqual(format, RecordFormat.PCM.getFormat()) && !Intrinsics.areEqual(format, RecordFormat.WAV.getFormat())) {
            return null;
        }
        return new CommonEncoder(config, dataContainer, targetPath, listener);
    }
}
