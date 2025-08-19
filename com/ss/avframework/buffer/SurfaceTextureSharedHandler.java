package com.ss.avframework.buffer;

import X.InterfaceC627850OdA;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.utils.AVLog;

/* loaded from: classes8.dex */
public final class SurfaceTextureSharedHandler extends SurfaceTextureHelper {
    public static final String LIZIZ = SurfaceTextureSharedHandler.class.getSimpleName();
    public SurfaceInternal LIZ;

    @Override // com.ss.avframework.buffer.SurfaceTextureHelper
    public final void handlerExit() {
    }

    @Override // com.ss.avframework.buffer.SurfaceTextureHelper
    public final void dispose() {
        super.dispose();
        GLThreadManager.get().decrementRef();
    }

    public static class SurfaceInternal extends Surface implements InterfaceC627850OdA {
        public final int a;
        public final int b;
        public SurfaceTextureSharedHandler c;
        public InterfaceC627850OdA d;

        @Override // android.view.Surface
        public final void release() {
            super.release();
            SurfaceTextureSharedHandler surfaceTextureSharedHandler = this.c;
            if (surfaceTextureSharedHandler != null) {
                surfaceTextureSharedHandler.dispose();
                this.c = null;
            }
            String str = SurfaceTextureSharedHandler.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Release surface ");
            sb.append(this);
            sb.append(" with w ");
            sb.append(this.a);
            sb.append(" h ");
            sb.append(this.b);
            AVLog.iow(str, StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC627850OdA
        public final void onTextureFrameAvailable(int i, float[] fArr, long j) {
            InterfaceC627850OdA interfaceC627850OdA = this.d;
            if (interfaceC627850OdA != null) {
                interfaceC627850OdA.onTextureFrameAvailable(i, fArr, j);
            }
            this.c.returnTextureFrame();
        }

        public SurfaceInternal(SurfaceTexture surfaceTexture, SurfaceTextureSharedHandler surfaceTextureSharedHandler, int i, int i2) {
            super(surfaceTexture);
            this.c = surfaceTextureSharedHandler;
            surfaceTextureSharedHandler.startListening(this);
            this.a = i;
            this.b = i2;
        }
    }

    public SurfaceTextureSharedHandler(Handler handler) {
        super(handler, true);
        GLThreadManager.get().addRef();
    }
}
