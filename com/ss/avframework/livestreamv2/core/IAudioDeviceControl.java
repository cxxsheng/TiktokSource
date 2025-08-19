package com.ss.avframework.livestreamv2.core;

import com.ss.avframework.engine.AudioTrack;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public interface IAudioDeviceControl {

    public interface IAudioTrack {
        void dispose();

        void enableAGC(boolean z, boolean z2);

        int getChannel();

        double getOption(int i);

        long getQuirks();

        int getSampleHz();

        float getVolume();

        boolean isEnableAGC();

        boolean isMute();

        String name();

        void onData(ByteBuffer byteBuffer, int i, int i2, int i3, long j);

        void onData(ByteBuffer byteBuffer, int i, long j);

        void setAudioTrack(AudioTrack audioTrack);

        boolean setMute(boolean z);

        void setQuirks(long j);

        void setVolume(float f);

        void start();

        void stop();
    }

    IAudioTrack createTrack(String str, int i, int i2, int i3);

    boolean enableAEC(boolean z);

    boolean enableEcho(boolean z);

    IAudioTrack getTrack(String str);

    IAudioTrack[] getTracks();

    float getVolume();

    boolean isEnableAEC();

    boolean isEnableEcho();

    void setOriginTriggering(String str);

    void setVolume(float f);
}
