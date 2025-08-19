package com.bytedance.ieslivestreamsdk.legacy;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.engine.AudioTrack;
import com.ss.avframework.livestreamv2.IInputAudioStream;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.AudioMixer;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public final class InputAudioStreamImpl implements IInputAudioStream {
    public IInputAudioStream createInputAudioStream;
    public final boolean isOrigin;
    public final LiveCore liveCore;
    public final String name;
    public final boolean useLiveCore;

    public final String getName() {
        return this.name;
    }

    private final IInputAudioStream getInputAudioStream() {
        if (this.isOrigin) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                return liveCore.getOriginInputAudioStream();
            }
            return null;
        }
        return this.createInputAudioStream;
    }

    @Override // com.ss.avframework.livestreamv2.IInputAudioStream
    public AudioTrack getAudioTrack() {
        AudioTrack audioTrack;
        LiveStreamPrinter.INSTANCE.println("InputAudioStreamImpl.getAudioTrack()");
        IInputAudioStream inputAudioStream = getInputAudioStream();
        if (inputAudioStream != null) {
            audioTrack = inputAudioStream.getAudioTrack();
        } else {
            audioTrack = null;
        }
        return new AudioTrackImpl(audioTrack, this.useLiveCore);
    }

    @Override // com.ss.avframework.livestreamv2.IInputAudioStream
    public int getChannel() {
        IInputAudioStream inputAudioStream;
        LiveStreamPrinter.INSTANCE.println("InputAudioStreamImpl.getChannel()");
        if (!this.useLiveCore || (inputAudioStream = getInputAudioStream()) == null) {
            return -1;
        }
        return inputAudioStream.getChannel();
    }

    @Override // com.ss.avframework.livestreamv2.IInputAudioStream
    public AudioMixer.AudioMixerDescription getMixerDescription() {
        IInputAudioStream inputAudioStream;
        LiveStreamPrinter.INSTANCE.println("InputAudioStreamImpl.getMixerDescription()");
        if (!this.useLiveCore || (inputAudioStream = getInputAudioStream()) == null) {
            return null;
        }
        return inputAudioStream.getMixerDescription();
    }

    @Override // com.ss.avframework.livestreamv2.IInputAudioStream
    public int getSample() {
        IInputAudioStream inputAudioStream;
        LiveStreamPrinter.INSTANCE.println("InputAudioStreamImpl.getSample()");
        if (!this.useLiveCore || (inputAudioStream = getInputAudioStream()) == null) {
            return -1;
        }
        return inputAudioStream.getSample();
    }

    @Override // com.ss.avframework.livestreamv2.IInputAudioStream
    public String name() {
        IInputAudioStream inputAudioStream;
        String strName;
        LiveStreamPrinter.INSTANCE.println("InputAudioStreamImpl.name()");
        if (!this.useLiveCore || (inputAudioStream = getInputAudioStream()) == null || (strName = inputAudioStream.name()) == null) {
            return "";
        }
        return strName;
    }

    @Override // com.ss.avframework.livestreamv2.IInputAudioStream
    public void release() {
        IInputAudioStream inputAudioStream;
        LiveStreamPrinter.INSTANCE.println("InputAudioStreamImpl.release()");
        if (this.useLiveCore && (inputAudioStream = getInputAudioStream()) != null) {
            inputAudioStream.release();
        }
    }

    @Override // com.ss.avframework.livestreamv2.IInputAudioStream
    public int start() {
        IInputAudioStream inputAudioStream;
        LiveStreamPrinter.INSTANCE.println("InputAudioStreamImpl.start()");
        if (!this.useLiveCore || (inputAudioStream = getInputAudioStream()) == null) {
            return -1;
        }
        return inputAudioStream.start();
    }

    @Override // com.ss.avframework.livestreamv2.IInputAudioStream
    public int stop() {
        IInputAudioStream inputAudioStream;
        LiveStreamPrinter.INSTANCE.println("InputAudioStreamImpl.stop()");
        if (!this.useLiveCore || (inputAudioStream = getInputAudioStream()) == null) {
            return -1;
        }
        return inputAudioStream.stop();
    }

    @Override // com.ss.avframework.livestreamv2.IInputAudioStream
    public void setMixerDescription(AudioMixer.AudioMixerDescription audioMixerDescription) {
        IInputAudioStream inputAudioStream;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputAudioStreamImpl.setMixerDescription(description=");
        sb.append(audioMixerDescription);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (inputAudioStream = getInputAudioStream()) != null) {
            inputAudioStream.setMixerDescription(audioMixerDescription);
        }
    }

    public InputAudioStreamImpl(LiveCore liveCore, boolean z, boolean z2, String str) {
        IInputAudioStream iInputAudioStreamCreateInputAudioStream;
        this.liveCore = liveCore;
        this.useLiveCore = z;
        this.isOrigin = z2;
        this.name = str;
        if (!z2 && z) {
            if (liveCore != null) {
                iInputAudioStreamCreateInputAudioStream = liveCore.createInputAudioStream(str);
            } else {
                iInputAudioStreamCreateInputAudioStream = null;
            }
            this.createInputAudioStream = iInputAudioStreamCreateInputAudioStream;
        }
    }

    @Override // com.ss.avframework.livestreamv2.IInputAudioStream
    public int pushAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j) {
        IInputAudioStream inputAudioStream;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputAudioStreamImpl.pushAudioFrame(buffer=");
        sb.append(byteBuffer);
        sb.append(", sampleHZ=");
        sb.append(i);
        sb.append(", channel=");
        sb.append(i2);
        sb.append(", bitWidth=");
        sb.append(i3);
        sb.append(", sampleCounts=");
        sb.append(i4);
        sb.append(", timestamp_us=");
        sb.append(j);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (inputAudioStream = getInputAudioStream()) == null) {
            return -1;
        }
        return inputAudioStream.pushAudioFrame(byteBuffer, i, i2, i3, i4, j);
    }
}
