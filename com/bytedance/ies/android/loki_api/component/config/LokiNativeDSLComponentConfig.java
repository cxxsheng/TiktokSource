package com.bytedance.ies.android.loki_api.component.config;

/* loaded from: classes40.dex */
public final class LokiNativeDSLComponentConfig {
    public ILokiUGenEventListener LIZ = null;
    public ILokiUGenTrackListener LIZIZ = null;

    public final ILokiUGenEventListener getUgenEventListener() {
        return this.LIZ;
    }

    public final ILokiUGenTrackListener getUgenTrackListener() {
        return this.LIZIZ;
    }
}
