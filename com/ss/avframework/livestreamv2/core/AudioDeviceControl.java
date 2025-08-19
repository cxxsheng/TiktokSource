package com.ss.avframework.livestreamv2.core;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.AudioTrack;
import com.ss.avframework.livestreamv2.core.IAudioDeviceControl;
import com.ss.avframework.utils.AVLog;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class AudioDeviceControl implements IAudioDeviceControl {
    public AudioDeviceModule mAudioDeviceModule;
    public List<AudioLayer> mLayers = new ArrayList();

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl
    public IAudioDeviceControl.IAudioTrack[] getTracks() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl
    public float getVolume() {
        return 0.0f;
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl
    public void setVolume(float f) {
    }

    public class AudioLayer implements IAudioDeviceControl.IAudioTrack {
        public AudioDeviceModule.AudioRenderSink mAudioRenderSink;
        public int mChannel;
        public final String mName;
        public int mSampleHz;
        public int mTrackId;
        public float mVolumeCoeff = 1.0f;

        @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
        public int getChannel() {
            return this.mChannel;
        }

        @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
        public int getSampleHz() {
            return this.mSampleHz;
        }

        @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
        public float getVolume() {
            return this.mVolumeCoeff;
        }

        @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
        public String name() {
            return this.mName;
        }

        @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
        public void start() {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
            if (audioRenderSink != null) {
                audioRenderSink.start();
            }
        }

        @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
        public void stop() {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
            if (audioRenderSink != null) {
                audioRenderSink.stop();
            }
        }

        @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
        public long getQuirks() {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
            if (audioRenderSink != null) {
                return audioRenderSink.getQuirks();
            }
            return 0L;
        }

        @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
        public boolean isEnableAGC() {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
            if (audioRenderSink != null) {
                return audioRenderSink.isEnableAGC();
            }
            return false;
        }

        @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
        public boolean isMute() {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
            if (audioRenderSink != null) {
                return audioRenderSink.isMute();
            }
            return true;
        }

        @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
        public void dispose() {
            AudioDeviceControl.this.removeTrack(name());
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
            if (audioRenderSink != null) {
                audioRenderSink.release();
                this.mAudioRenderSink = null;
            }
        }

        @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
        public void setAudioTrack(AudioTrack audioTrack) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
            if (audioRenderSink != null) {
                audioRenderSink.setAudioTrack(audioTrack);
            }
        }

        @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
        public void setQuirks(long j) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
            if (audioRenderSink != null) {
                audioRenderSink.setQuirks(j);
            }
        }

        @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
        public double getOption(int i) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
            if (audioRenderSink != null) {
                return audioRenderSink.getOption(i);
            }
            return 0.0d;
        }

        @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
        public boolean setMute(boolean z) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
            if (audioRenderSink != null) {
                audioRenderSink.setMute(z);
                return true;
            }
            return true;
        }

        @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
        public void setVolume(float f) {
            this.mVolumeCoeff = f;
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
            if (audioRenderSink != null) {
                audioRenderSink.setVolume(f);
            }
        }

        @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
        public void enableAGC(boolean z, boolean z2) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
            if (audioRenderSink != null) {
                audioRenderSink.setEnableAGC(z, z2);
            }
        }

        @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
        public void onData(ByteBuffer byteBuffer, int i, long j) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
            if (audioRenderSink != null) {
                audioRenderSink.onData(byteBuffer, i, this.mSampleHz, this.mChannel, j / 1000000);
            }
        }

        @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl.IAudioTrack
        public void onData(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
            if (audioRenderSink != null) {
                audioRenderSink.onData(byteBuffer, i3, i, i2, j / 1000000);
            }
        }

        public AudioLayer(String str, int i, int i2, int i3, AudioDeviceModule.AudioRenderSink audioRenderSink) {
            this.mAudioRenderSink = audioRenderSink;
            this.mName = str;
            this.mTrackId = audioRenderSink.getRenderTrackId();
            this.mSampleHz = i;
            this.mChannel = i2;
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl
    public boolean isEnableAEC() {
        return this.mAudioDeviceModule.isEnableBuiltInAEC();
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl
    public boolean isEnableEcho() {
        return this.mAudioDeviceModule.isEchoMode();
    }

    public void release() {
        synchronized (this.mLayers) {
            while (!this.mLayers.isEmpty()) {
                AudioLayer audioLayerRemove = this.mLayers.remove(0);
                if (audioLayerRemove != null) {
                    audioLayerRemove.dispose();
                }
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl
    public boolean enableAEC(boolean z) throws JSONException {
        this.mAudioDeviceModule.enableBuiltInAEC(z);
        return true;
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl
    public boolean enableEcho(boolean z) {
        this.mAudioDeviceModule.enableEchoMode(z);
        return true;
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl
    public IAudioDeviceControl.IAudioTrack getTrack(String str) {
        return findTrack(str);
    }

    public AudioDeviceControl(AudioDeviceModule audioDeviceModule) {
        this.mAudioDeviceModule = audioDeviceModule;
    }

    private void addTrack(AudioLayer audioLayer) {
        synchronized (this.mLayers) {
            this.mLayers.add(audioLayer);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl
    public void setOriginTriggering(String str) {
        AudioLayer audioLayerFindTrack = findTrack(str);
        if (audioLayerFindTrack != null) {
            this.mAudioDeviceModule.getRenderMixer().setOriginTrackIndex(audioLayerFindTrack.mTrackId);
        }
    }

    private AudioLayer findTrack(String str) {
        synchronized (this.mLayers) {
            for (AudioLayer audioLayer : this.mLayers) {
                if (audioLayer.name().equals(str)) {
                    return audioLayer;
                }
            }
            return null;
        }
    }

    public void removeTrack(String str) {
        synchronized (this.mLayers) {
            Iterator<AudioLayer> it = this.mLayers.iterator();
            while (it.hasNext()) {
                if (it.next().name().equals(str)) {
                    it.remove();
                }
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.IAudioDeviceControl
    public IAudioDeviceControl.IAudioTrack createTrack(String str, int i, int i2, int i3) {
        if (str == null) {
            return null;
        }
        AudioLayer audioLayerFindTrack = findTrack(str);
        if (audioLayerFindTrack != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Audio render with name ");
            sb.append(str);
            sb.append(" already exists");
            AVLog.logKibana(6, "AudioDeviceControl", StringBuilderCache.release(sb), null);
            return audioLayerFindTrack;
        }
        AudioLayer audioLayer = new AudioLayer(str, i, i2, i3, this.mAudioDeviceModule.createRenderSinkV2());
        addTrack(audioLayer);
        return audioLayer;
    }
}
