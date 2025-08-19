package com.bytedance.ieslivestreamsdk.legacy;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.capture.IExternalCameraControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class ExternalCameraControlImpl implements IExternalCameraControl {
    public final LiveCore liveCore;
    public final boolean useLiveCore;

    private final IExternalCameraControl getExternalCameraControl() {
        LiveCore liveCore = this.liveCore;
        if (liveCore != null) {
            return liveCore.getExternalCameraController();
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.capture.IExternalCameraControl
    public void unregisterControl() {
        IExternalCameraControl externalCameraControl;
        LiveStreamPrinter.INSTANCE.println("ExternalCameraControlImpl.unregisterControl()");
        if (this.useLiveCore && (externalCameraControl = getExternalCameraControl()) != null) {
            externalCameraControl.unregisterControl();
        }
    }

    @Override // com.ss.avframework.livestreamv2.capture.IExternalCameraControl
    public void NoticeSetting(JSONObject jSONObject) {
        IExternalCameraControl externalCameraControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExternalCameraControlImpl.NoticeSetting(object=");
        sb.append(jSONObject);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (externalCameraControl = getExternalCameraControl()) != null) {
            externalCameraControl.NoticeSetting(jSONObject);
        }
    }

    @Override // com.ss.avframework.livestreamv2.capture.IExternalCameraControl
    public void registerControl(IExternalCameraControl.ExternalCameraListener externalCameraListener) {
        IExternalCameraControl externalCameraControl;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExternalCameraControlImpl.registerControl(listener=");
        sb.append(externalCameraListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (externalCameraControl = getExternalCameraControl()) != null) {
            externalCameraControl.registerControl(externalCameraListener);
        }
    }

    public ExternalCameraControlImpl(LiveCore liveCore, boolean z) {
        this.liveCore = liveCore;
        this.useLiveCore = z;
    }
}
