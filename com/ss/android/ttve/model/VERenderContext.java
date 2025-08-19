package com.ss.android.ttve.model;

import X.C1765120vvP;
import android.opengl.EGLContext;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class VERenderContext {
    public EGLContext eglContext;
    public RenderEnvType envType;

    public enum RenderEnvType {
        VE_RENDER_ENV_OPENGL,
        VE_RENDER_ENV_COUNT
    }

    public RenderEnvType getCurrentEnvType() {
        return this.envType;
    }

    public VERenderContext() {
        this.envType = RenderEnvType.VE_RENDER_ENV_OPENGL;
    }

    public EGLContext getEGLContext() {
        if (this.envType == RenderEnvType.VE_RENDER_ENV_OPENGL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getEGLContext ");
            sb.append(this.eglContext);
            sb.append(", current env type ");
            sb.append(this.envType);
            C1765120vvP.LIZ("VERenderContext", StringBuilderCache.release(sb));
            return this.eglContext;
        }
        return null;
    }
}
