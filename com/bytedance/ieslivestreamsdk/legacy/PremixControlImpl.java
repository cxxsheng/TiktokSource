package com.bytedance.ieslivestreamsdk.legacy;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.IPreMixControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.VideoMixer;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class PremixControlImpl implements IPreMixControl {
    public final LiveCore liveCore;
    public final boolean useLiveCore;

    private final IPreMixControl getPreMixControl() {
        LiveCore liveCore = this.liveCore;
        if (liveCore != null) {
            return liveCore.getPreMixControl();
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.IPreMixControl
    public int getPreMixOriginVideoTrack() {
        IPreMixControl preMixControl;
        LiveStreamPrinter.INSTANCE.println("PremixControlImpl.getPreMixOriginVideoTrack: 无参数");
        if (!this.useLiveCore || (preMixControl = getPreMixControl()) == null) {
            return -1;
        }
        return preMixControl.getPreMixOriginVideoTrack();
    }

    @Override // com.ss.avframework.livestreamv2.IPreMixControl
    public boolean isEnablePreMix() {
        IPreMixControl preMixControl;
        LiveStreamPrinter.INSTANCE.println("PremixControlImpl.isEnablePreMix: 无参数");
        if (!this.useLiveCore || (preMixControl = getPreMixControl()) == null) {
            return false;
        }
        return preMixControl.isEnablePreMix();
    }

    @Override // com.ss.avframework.livestreamv2.IPreMixControl
    public void release() {
        IPreMixControl preMixControl;
        LiveStreamPrinter.INSTANCE.println("PremixControlImpl.release: 无参数");
        if (this.useLiveCore && (preMixControl = getPreMixControl()) != null) {
            preMixControl.release();
        }
    }

    @Override // com.ss.avframework.livestreamv2.IPreMixControl
    public int createPreMixTrack(VideoMixer.VideoMixerDescription videoMixerDescription) {
        IPreMixControl preMixControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PremixControlImpl.createPreMixTrack: description = ");
        sb.append(videoMixerDescription);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (preMixControl = getPreMixControl()) == null) {
            return -1;
        }
        return preMixControl.createPreMixTrack(videoMixerDescription);
    }

    @Override // com.ss.avframework.livestreamv2.IPreMixControl
    public void enablePreMix(boolean z) {
        IPreMixControl preMixControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PremixControlImpl.enablePreMix: enable = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (preMixControl = getPreMixControl()) != null) {
            preMixControl.enablePreMix(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.IPreMixControl
    public void enablePreMixAlpha(boolean z) {
        IPreMixControl preMixControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PremixControlImpl.enablePreMixAlpha: enableAlpha = ");
        sb.append(z);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (preMixControl = getPreMixControl()) != null) {
            preMixControl.enablePreMixAlpha(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.IPreMixControl
    public void removePreMixTrack(int i) {
        IPreMixControl preMixControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PremixControlImpl.removePreMixTrack: trackId = ");
        sb.append(i);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (preMixControl = getPreMixControl()) != null) {
            preMixControl.removePreMixTrack(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.IPreMixControl
    public void setPreMixOriginVideoTrack(int i) {
        IPreMixControl preMixControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PremixControlImpl.setPreMixOriginVideoTrack: layerId = ");
        sb.append(i);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (preMixControl = getPreMixControl()) != null) {
            preMixControl.setPreMixOriginVideoTrack(i);
        }
    }

    public PremixControlImpl(LiveCore liveCore, boolean z) {
        this.liveCore = liveCore;
        this.useLiveCore = z;
    }

    @Override // com.ss.avframework.livestreamv2.IPreMixControl
    public void updatePreMixTrackDescription(int i, VideoMixer.VideoMixerDescription videoMixerDescription) {
        IPreMixControl preMixControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PremixControlImpl.updatePreMixTrackDescription: trackId = ");
        sb.append(i);
        sb.append(", description = ");
        sb.append(videoMixerDescription);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (preMixControl = getPreMixControl()) != null) {
            preMixControl.updatePreMixTrackDescription(i, videoMixerDescription);
        }
    }

    @Override // com.ss.avframework.livestreamv2.IPreMixControl
    public void pushVideoFrame(int i, int i2, boolean z, int i3, int i4, int i5, float[] fArr, long j) {
        String string;
        IPreMixControl preMixControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PremixControlImpl.pushVideoFrame: trackId = ");
        sb.append(i);
        sb.append(", tex = ");
        sb.append(i2);
        sb.append(", isOes = ");
        sb.append(z);
        sb.append(", width = ");
        sb.append(i3);
        sb.append(", height = ");
        sb.append(i4);
        sb.append(", rotation = ");
        sb.append(i5);
        sb.append(", texMatrix = ");
        if (fArr != null) {
            string = Arrays.toString(fArr);
            Intrinsics.checkNotNullExpressionValue(string, "java.util.Arrays.toString(this)");
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", timestampNs = ");
        sb.append(j);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (preMixControl = getPreMixControl()) != null) {
            preMixControl.pushVideoFrame(i, i2, z, i3, i4, i5, fArr, j);
        }
    }
}
