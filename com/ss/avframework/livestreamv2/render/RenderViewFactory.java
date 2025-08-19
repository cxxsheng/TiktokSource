package com.ss.avframework.livestreamv2.render;

import android.os.Handler;
import android.view.View;
import com.ss.avframework.livestreamv2.RenderView;
import com.ss.avframework.opengl.GLRenderViewWrapper;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.opengl.RenderVideoSink;

/* loaded from: classes8.dex */
public class RenderViewFactory {
    public static RenderVideoSink createRenderVideoSink(String str, View view, Handler handler, DirectVideoMixer directVideoMixer, long j) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if ((j & 256) != 0) {
            long nativeEGLContext = GLThreadManager.getNativeEGLContext();
            if ((j & 512) > 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            return new GLRenderViewWrapper(directVideoMixer, view, nativeEGLContext, z4, str, handler);
        }
        if (directVideoMixer != null) {
            if ((j & 512) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((j & 1024) > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            return new MixerRenderView(view, directVideoMixer, z2, z3, str);
        }
        if ((j & 512) > 0) {
            z = true;
        } else {
            z = false;
        }
        return new RenderView(view, null, true, z, false, str);
    }
}
