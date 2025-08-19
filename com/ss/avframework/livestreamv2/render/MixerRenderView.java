package com.ss.avframework.livestreamv2.render;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.avframework.livestreamv2.RenderView;
import com.ss.avframework.utils.AVLog;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class MixerRenderView extends RenderView {
    public AsyncContext _async_context;
    public Object mFence;
    public boolean mUpdated;
    public WeakReference<DirectVideoMixer> mVideoMixer;

    @Override // com.ss.avframework.livestreamv2.RenderView, com.ss.avframework.opengl.GLRenderVideoSink, com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        super.release();
    }

    @Override // com.ss.avframework.livestreamv2.RenderView, com.ss.avframework.opengl.GLRenderVideoSink.GLRenderer
    public void onSurfaceCreated() {
        super.onSurfaceCreated();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("surface Create ");
        sb.append(this);
        AVLog.ioi("MixerRenderView", StringBuilderCache.release(sb));
    }

    @Override // com.ss.avframework.livestreamv2.RenderView, com.ss.avframework.opengl.GLRenderVideoSink.GLRenderer
    public void onSurfaceDestroy() {
        super.onSurfaceDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("surface Destroy ");
        sb.append(this);
        AVLog.ioi("MixerRenderView", StringBuilderCache.release(sb));
    }

    @Override // com.ss.avframework.livestreamv2.RenderView, com.ss.avframework.opengl.GLRenderVideoSink.GLRenderer
    public void onSurfaceChanged(int i, int i2) {
        synchronized (this.mFence) {
            super.onSurfaceChanged(i, i2);
            WeakReference<DirectVideoMixer> weakReference = this.mVideoMixer;
            if (weakReference == null) {
                return;
            }
            this.mUpdated = true;
            DirectVideoMixer directVideoMixer = weakReference.get();
            if (directVideoMixer != null) {
                directVideoMixer.updateSize(i, i2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("surface Change(");
            sb.append(i);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(i2);
            sb.append(")");
            sb.append(this);
            AVLog.ioi("MixerRenderView", StringBuilderCache.release(sb));
        }
    }

    public MixerRenderView(View view, DirectVideoMixer directVideoMixer, boolean z, boolean z2, String str) {
        DirectVideoMixer directVideoMixer2;
        int height;
        super(view, null, true, z, z2, str);
        Object obj = new Object();
        this.mFence = obj;
        this.mUpdated = false;
        synchronized (obj) {
            WeakReference<DirectVideoMixer> weakReference = new WeakReference<>(directVideoMixer);
            this.mVideoMixer = weakReference;
            int width = 1;
            if (!this.mUpdated && this.mWindHeight > 1 && this.mWindWidth > 1) {
                DirectVideoMixer directVideoMixer3 = weakReference.get();
                if (directVideoMixer3 != null) {
                    directVideoMixer3.updateSize(this.mWindWidth, this.mWindHeight);
                }
            } else if (z2 && (directVideoMixer2 = weakReference.get()) != null) {
                if (view == null || view.getHeight() <= 1) {
                    height = 2;
                    if (view != null) {
                    }
                    directVideoMixer2.updateSize(width, height);
                } else {
                    height = view.getHeight();
                }
                if (view.getWidth() > 1) {
                    width = view.getWidth();
                }
                directVideoMixer2.updateSize(width, height);
            }
        }
    }
}
