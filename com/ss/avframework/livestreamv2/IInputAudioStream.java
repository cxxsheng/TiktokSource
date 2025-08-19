package com.ss.avframework.livestreamv2;

import com.ss.avframework.engine.AudioTrack;
import com.ss.avframework.mixer.AudioMixer;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public interface IInputAudioStream {
    AudioTrack getAudioTrack();

    int getChannel();

    AudioMixer.AudioMixerDescription getMixerDescription();

    int getSample();

    String name();

    int pushAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j);

    void release();

    void setMixerDescription(AudioMixer.AudioMixerDescription audioMixerDescription);

    int start();

    int stop();
}
