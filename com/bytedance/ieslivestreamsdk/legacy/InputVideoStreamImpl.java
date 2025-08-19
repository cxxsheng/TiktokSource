package com.bytedance.ieslivestreamsdk.legacy;

import X.C627110Oby;
import X.C627130Oc0;
import X.InterfaceC627340OcL;
import android.os.SystemClock;
import com.bytedance.ieslivestreamsdk.manager.IESScene;
import com.bytedance.live.pipenode.VeLiveVideoFrame;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.RendererCommon;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class InputVideoStreamImpl implements IInputVideoStream {
    public IInputVideoStream createInputVideoStream;
    public final boolean isOrigin;
    public C627130Oc0 linkNode;
    public final LiveCore liveCore;
    public final String name;
    public final C627110Oby pipelineManager;
    public String trackName;
    public final boolean useLiveCore;

    public final String getName() {
        return this.name;
    }

    private final IInputVideoStream getInputVideoStream() {
        if (this.isOrigin) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                return liveCore.getOriginInputVideoStream();
            }
            return null;
        }
        return this.createInputVideoStream;
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public int fps() {
        IInputVideoStream inputVideoStream;
        LiveStreamPrinter.INSTANCE.println("InputVideoStreamImpl.fps()");
        if (!this.useLiveCore || (inputVideoStream = getInputVideoStream()) == null) {
            return -1;
        }
        return inputVideoStream.fps();
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public int getHeight() {
        IInputVideoStream inputVideoStream;
        LiveStreamPrinter.INSTANCE.println("InputVideoStreamImpl.getHeight()");
        if (!this.useLiveCore || (inputVideoStream = getInputVideoStream()) == null) {
            return -1;
        }
        return inputVideoStream.getHeight();
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public VideoMixer.CropRegion getMixerCropRegion() {
        LiveStreamPrinter.INSTANCE.println("InputVideoStreamImpl.getMixerCropRegion()");
        if (this.useLiveCore) {
            IInputVideoStream inputVideoStream = getInputVideoStream();
            if (inputVideoStream != null) {
                return inputVideoStream.getMixerCropRegion();
            }
            return null;
        }
        return new VideoMixer.CropRegion();
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public VideoMixer.VideoMixerDescription getMixerDescription() {
        LiveStreamPrinter.INSTANCE.println("InputVideoStreamImpl.getMixerDescription()");
        if (this.useLiveCore) {
            IInputVideoStream inputVideoStream = getInputVideoStream();
            if (inputVideoStream != null) {
                return inputVideoStream.getMixerDescription();
            }
            return null;
        }
        return new VideoMixer.VideoMixerDescription();
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public int getRealFps() {
        IInputVideoStream inputVideoStream;
        LiveStreamPrinter.INSTANCE.println("InputVideoStreamImpl.getRealFps()");
        if (!this.useLiveCore || (inputVideoStream = getInputVideoStream()) == null) {
            return -1;
        }
        return inputVideoStream.getRealFps();
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public int getWidth() {
        IInputVideoStream inputVideoStream;
        LiveStreamPrinter.INSTANCE.println("InputVideoStreamImpl.getWidth()");
        if (!this.useLiveCore || (inputVideoStream = getInputVideoStream()) == null) {
            return -1;
        }
        return inputVideoStream.getWidth();
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public String name() {
        String strName;
        LiveStreamPrinter.INSTANCE.println("InputVideoStreamImpl.name()");
        if (this.useLiveCore) {
            IInputVideoStream inputVideoStream = getInputVideoStream();
            if (inputVideoStream != null && (strName = inputVideoStream.name()) != null) {
                return strName;
            }
            return "";
        }
        return this.trackName;
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public void release() {
        LiveStreamPrinter.INSTANCE.println("InputVideoStreamImpl.release()");
        if (this.useLiveCore) {
            IInputVideoStream inputVideoStream = getInputVideoStream();
            if (inputVideoStream != null) {
                inputVideoStream.release();
                return;
            }
            return;
        }
        if (this.isOrigin) {
            return;
        }
        this.pipelineManager.LIZ(IESScene.SCREEN_NORMAL);
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public int start() {
        C627130Oc0 c627130Oc0;
        LiveStreamPrinter.INSTANCE.println("InputVideoStreamImpl.start()");
        if (this.useLiveCore) {
            IInputVideoStream inputVideoStream = getInputVideoStream();
            if (inputVideoStream == null) {
                return -1;
            }
            return inputVideoStream.start();
        }
        if (this.isOrigin || (c627130Oc0 = this.linkNode) == null) {
            return -1;
        }
        c627130Oc0.d = true;
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public int stop() {
        C627130Oc0 c627130Oc0;
        LiveStreamPrinter.INSTANCE.println("InputVideoStreamImpl.stop()");
        if (this.useLiveCore) {
            IInputVideoStream inputVideoStream = getInputVideoStream();
            if (inputVideoStream == null) {
                return -1;
            }
            return inputVideoStream.stop();
        }
        if (this.isOrigin || (c627130Oc0 = this.linkNode) == null) {
            return -1;
        }
        c627130Oc0.d = false;
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public void disableDropFrame(boolean z) {
        IInputVideoStream inputVideoStream;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputVideoStreamImpl.disableDropFrame(disable=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (inputVideoStream = getInputVideoStream()) != null) {
            inputVideoStream.disableDropFrame(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public void setInputCropRegion(VideoMixer.CropRegion cropRegion) {
        IInputVideoStream inputVideoStream;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputVideoStreamImpl.setInputCropRegion(cropRegion=");
        sb.append(cropRegion);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (inputVideoStream = getInputVideoStream()) != null) {
            inputVideoStream.setInputCropRegion(cropRegion);
        }
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public void setMixerDescription(VideoMixer.VideoMixerDescription videoMixerDescription) {
        IInputVideoStream inputVideoStream;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputVideoStreamImpl.setMixerDescription(description=");
        sb.append(videoMixerDescription);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (inputVideoStream = getInputVideoStream()) != null) {
            inputVideoStream.setMixerDescription(videoMixerDescription);
        }
    }

    public InputVideoStreamImpl(LiveCore liveCore, boolean z, boolean z2, C627110Oby pipelineManager, String str) {
        IInputVideoStream iInputVideoStreamCreateInputVideoStream;
        Intrinsics.checkNotNullParameter(pipelineManager, "pipelineManager");
        this.liveCore = liveCore;
        this.useLiveCore = z;
        this.isOrigin = z2;
        this.pipelineManager = pipelineManager;
        this.name = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VTrack-");
        sb.append(SystemClock.elapsedRealtimeNanos());
        this.trackName = StringBuilderCache.release(sb);
        if (!z2) {
            if (z) {
                if (liveCore != null) {
                    iInputVideoStreamCreateInputVideoStream = liveCore.createInputVideoStream(str);
                } else {
                    iInputVideoStreamCreateInputVideoStream = null;
                }
                this.createInputVideoStream = iInputVideoStreamCreateInputVideoStream;
                return;
            }
        } else if (z || z2) {
            return;
        }
        pipelineManager.LIZ(IESScene.SCREEN_PK);
        this.linkNode = (C627130Oc0) pipelineManager.LIZIZ(C627130Oc0.class);
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        IInputVideoStream inputVideoStream;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputVideoStreamImpl.pushVideoFrame(buffer=");
        sb.append(byteBuffer);
        sb.append(", width=");
        sb.append(i);
        sb.append(", height=");
        sb.append(i2);
        sb.append(", colorFormat=");
        sb.append(i3);
        sb.append(", timestamp_us=");
        sb.append(j);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (inputVideoStream = getInputVideoStream()) == null) {
            return -1;
        }
        return inputVideoStream.pushVideoFrame(byteBuffer, i, i2, i3, j);
    }

    @Override // com.ss.avframework.livestreamv2.IInputVideoStream
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j) {
        float[] fArrIdentityMatrix = fArr;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputVideoStreamImpl.pushVideoFrame(tex=");
        sb.append(i);
        sb.append(", is_oes=");
        sb.append(z);
        sb.append(", texWidth=");
        sb.append(i2);
        sb.append(", texHeight=");
        sb.append(i3);
        sb.append(", rotation=");
        sb.append(i4);
        sb.append(", texMatrix=");
        sb.append(fArrIdentityMatrix);
        sb.append(", timestamp_us=");
        sb.append(j);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            IInputVideoStream inputVideoStream = getInputVideoStream();
            if (inputVideoStream != null) {
                return inputVideoStream.pushVideoFrame(i, z, i2, i3, i4, fArrIdentityMatrix, j);
            }
            return -1;
        }
        C627130Oc0 c627130Oc0 = this.linkNode;
        if (c627130Oc0 != null && c627130Oc0.d) {
            int[] iArr = {i, 0, 0};
            if (fArrIdentityMatrix == null) {
                fArrIdentityMatrix = RendererCommon.identityMatrix();
            }
            VeLiveVideoFrame veLiveVideoFrameLIZ = VeLiveVideoFrame.LIZ(iArr, z, fArrIdentityMatrix, i2, i3, j, new InterfaceC627340OcL() { // from class: X.0OcP
                @Override // X.InterfaceC627340OcL
                public final void onRelease() {
                }
            });
            c627130Oc0.chainVeLiveFrame(veLiveVideoFrameLIZ, 0);
            veLiveVideoFrameLIZ.release();
        }
        return 0;
    }
}
