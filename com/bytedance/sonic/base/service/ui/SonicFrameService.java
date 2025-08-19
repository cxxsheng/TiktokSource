package com.bytedance.sonic.base.service.ui;

import com.bytedance.sonic.base.service.SonicService;

/* loaded from: classes30.dex */
public interface SonicFrameService extends SonicService {

    public interface FrameCallback {
        void doFrame(long j);
    }

    void LIZ(int i);

    void LIZIZ(FrameCallback frameCallback);

    void addFrameCallback(FrameCallback frameCallback);
}
