package com.ss.android.vesdk;

import com.ss.android.ttve.model.VEFrame;

/* loaded from: classes30.dex */
public final class VERenderCallbackSettings {
    public boolean LIZ;
    public VEFrame.ETEPixelFormat LIZIZ = VEFrame.ETEPixelFormat.TEPixFmt_OpenGL_RGBA8;
    public final ReqFrameStage LIZJ = ReqFrameStage.REQUEST_FRAME_STAGE_SOURCE;

    public enum ReqFrameStage {
        REQUEST_FRAME_STAGE_SOURCE,
        REQUEST_FRAME_STAGE_RENDERED
    }
}
