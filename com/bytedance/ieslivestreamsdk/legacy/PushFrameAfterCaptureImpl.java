package com.bytedance.ieslivestreamsdk.legacy;

import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.core.IPushFrameAfterCapture;
import com.ss.avframework.livestreamv2.core.LiveCore;

/* loaded from: classes8.dex */
public final class PushFrameAfterCaptureImpl implements IPushFrameAfterCapture {
    public final IPushFrameAfterCapture pushFrameAfterCapture;
    public final boolean useLiveCore;

    @Override // com.ss.avframework.livestreamv2.core.IPushFrameAfterCapture
    public void release() {
        IPushFrameAfterCapture iPushFrameAfterCapture;
        LiveStreamPrinter.INSTANCE.println("PushFrameAfterCaptureImpl.release: 无参数");
        if (this.useLiveCore && (iPushFrameAfterCapture = this.pushFrameAfterCapture) != null) {
            iPushFrameAfterCapture.release();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.IPushFrameAfterCapture
    public void stop() {
        IPushFrameAfterCapture iPushFrameAfterCapture;
        LiveStreamPrinter.INSTANCE.println("PushFrameAfterCaptureImpl.stop: 无参数");
        if (this.useLiveCore && (iPushFrameAfterCapture = this.pushFrameAfterCapture) != null) {
            iPushFrameAfterCapture.stop();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.IPushFrameAfterCapture
    public void toAddSurfaceViewCallback() {
        IPushFrameAfterCapture iPushFrameAfterCapture;
        LiveStreamPrinter.INSTANCE.println("PushFrameAfterCaptureImpl.toAddSurfaceViewCallback: 无参数");
        if (this.useLiveCore && (iPushFrameAfterCapture = this.pushFrameAfterCapture) != null) {
            iPushFrameAfterCapture.toAddSurfaceViewCallback();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.IPushFrameAfterCapture
    public void toRemoveSurfaceViewCallback() {
        IPushFrameAfterCapture iPushFrameAfterCapture;
        LiveStreamPrinter.INSTANCE.println("PushFrameAfterCaptureImpl.toRemoveSurfaceViewCallback: 无参数");
        if (this.useLiveCore && (iPushFrameAfterCapture = this.pushFrameAfterCapture) != null) {
            iPushFrameAfterCapture.toRemoveSurfaceViewCallback();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.IPushFrameAfterCapture
    public void start(Surface surface) {
        IPushFrameAfterCapture iPushFrameAfterCapture;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PushFrameAfterCaptureImpl.start: surface = ");
        sb.append(surface);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (iPushFrameAfterCapture = this.pushFrameAfterCapture) != null) {
            iPushFrameAfterCapture.start(surface);
        }
    }

    public PushFrameAfterCaptureImpl(LiveCore liveCore, boolean z, int i, int i2) {
        IPushFrameAfterCapture iPushFrameAfterCaptureCreatePushFrameAfterCapture;
        this.useLiveCore = z;
        if (liveCore != null) {
            iPushFrameAfterCaptureCreatePushFrameAfterCapture = liveCore.createPushFrameAfterCapture(i, i2);
        } else {
            iPushFrameAfterCaptureCreatePushFrameAfterCapture = null;
        }
        this.pushFrameAfterCapture = iPushFrameAfterCaptureCreatePushFrameAfterCapture;
    }
}
