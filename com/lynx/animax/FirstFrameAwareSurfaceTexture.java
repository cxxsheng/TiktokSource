package com.lynx.animax;

import X.HandlerC1757320vip;
import X.InterfaceC1768570w0y;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Message;
import android.view.Surface;
import android.view.TextureView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.animax.util.AnimaXLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateOnFrameAvailableListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.TransmitDelegateUtil;
import java.lang.ref.WeakReference;
import org.json.JSONException;

/* loaded from: classes30.dex */
public class FirstFrameAwareSurfaceTexture extends SurfaceTexture implements SurfaceTexture.OnFrameAvailableListener {
    public static final /* synthetic */ int g = 0;
    public DelegateOnFrameAvailableListener _d_p;
    public WeakReference<InterfaceC1768570w0y> a;
    public HandlerC1757320vip b;
    public boolean c;
    public WeakReference<TextureView> d;
    public boolean e;
    public Surface f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.graphics.SurfaceTexture$OnFrameAvailableListener, java.lang.Object] */
    public FirstFrameAwareSurfaceTexture() {
        super(0);
        this.e = true;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FirstFrameAwareSurfaceTexture_<init>_handler");
        super.setOnFrameAvailableListener(TransmitDelegateUtil.setDelegateAndReturn(this, "_d_p", new DelegateOnFrameAvailableListener(this)), transmitHandler);
        this.f = new Surface(this);
    }

    @Override // android.graphics.SurfaceTexture
    public void release() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release with ");
        sb.append(this);
        AnimaXLog.LIZIZ("AnimaXFirstFrameAwareSurfaceTexture", StringBuilderCache.release(sb));
        Surface surface = this.f;
        if (surface != null) {
            surface.release();
            this.f = null;
        }
        super.release();
    }

    @Override // android.graphics.SurfaceTexture
    public final void setOnFrameAvailableListener(SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener) throws JSONException {
        LIZ(onFrameAvailableListener, null);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        InterfaceC1768570w0y interfaceC1768570w0y;
        HandlerC1757320vip handlerC1757320vip = this.b;
        if (handlerC1757320vip != null) {
            Message messageObtainMessage = handlerC1757320vip.obtainMessage(0);
            messageObtainMessage.setAsynchronous(true);
            sendMessage(messageObtainMessage);
        }
        if (!this.c) {
            this.c = true;
            WeakReference<InterfaceC1768570w0y> weakReference = this.a;
            if (weakReference != null) {
                interfaceC1768570w0y = weakReference.get();
            } else {
                interfaceC1768570w0y = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trigger first frame callback with ");
            sb.append(interfaceC1768570w0y);
            AnimaXLog.LIZIZ("AnimaXFirstFrameAwareSurfaceTexture", StringBuilderCache.release(sb));
            if (interfaceC1768570w0y != null) {
                interfaceC1768570w0y.onFirstFrameAvailable();
            }
        }
    }

    @Override // android.graphics.SurfaceTexture
    public final void setOnFrameAvailableListener(SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener, Handler handler) throws JSONException {
        LIZ(onFrameAvailableListener, handler);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
    
        if (r5 != null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final android.graphics.SurfaceTexture.OnFrameAvailableListener r5, android.os.Handler r6) throws org.json.JSONException {
        /*
            r4 = this;
            int r2 = android.os.Build.VERSION.SDK_INT
            r0 = 25
            r1 = 0
            if (r2 < r0) goto L4f
            boolean r0 = r4.e
            if (r0 == 0) goto L4f
            if (r5 == 0) goto L52
            X.0vip r0 = r4.b
            if (r0 == 0) goto L31
            java.lang.ref.WeakReference<android.view.TextureView> r0 = r4.d
            if (r0 == 0) goto L31
            java.lang.Object r3 = r0.get()
            android.view.TextureView r3 = (android.view.TextureView) r3
            if (r3 == 0) goto L31
            Y.ARunnableS371S0100000_35 r2 = new Y.ARunnableS371S0100000_35
            r0 = 25
            r2.<init>(r3, r0)
            android.os.Looper r1 = android.os.Looper.myLooper()
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            if (r1 != r0) goto L4b
            r2.run()
        L31:
            if (r6 == 0) goto L46
            android.os.Looper r0 = r6.getLooper()
        L37:
            X.0vip r1 = new X.0vip
            r1.<init>(r0)
            java.lang.String r0 = "FirstFrameAwareSurfaceTexture_setOnFrameAvailableListenerInternal_mOnFrameAvailableHandler"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r0)
            X.0vip r1 = (X.HandlerC1757320vip) r1
            r4.b = r1
            return
        L46:
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            goto L37
        L4b:
            t.TimonTransmit.android_view_View_post(r3, r2)
            goto L31
        L4f:
            if (r5 == 0) goto L52
            goto L31
        L52:
            r4.b = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.animax.FirstFrameAwareSurfaceTexture.LIZ(android.graphics.SurfaceTexture$OnFrameAvailableListener, android.os.Handler):void");
    }
}
