package com.lynx.canvas;

import X.HandlerC1757330viq;
import X.InterfaceC1757340vir;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateOnFrameAvailableListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.TransmitDelegateUtil;

/* loaded from: classes30.dex */
public class FirstFrameAwareSurfaceTexture extends SurfaceTexture implements SurfaceTexture.OnFrameAvailableListener {
    public DelegateOnFrameAvailableListener _d_p;
    public InterfaceC1757340vir a;
    public HandlerC1757330viq b;
    public boolean c;

    @Override // android.graphics.SurfaceTexture
    public void release() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release with ");
        sb.append(this);
        KryptonLLog.i("KryptonFirstFrameAwareSurfaceTexture", StringBuilderCache.release(sb));
        super.release();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.graphics.SurfaceTexture$OnFrameAvailableListener, java.lang.Object] */
    public FirstFrameAwareSurfaceTexture() {
        super(0);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FirstFrameAwareSurfaceTexture_setupFirstFrameAvailableListenerInternal_handler");
        super.setOnFrameAvailableListener(TransmitDelegateUtil.setDelegateAndReturn(this, "_d_p", new DelegateOnFrameAvailableListener(this)), transmitHandler);
    }

    @Override // android.graphics.SurfaceTexture
    public final void setOnFrameAvailableListener(SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener) {
        LIZ(onFrameAvailableListener, null);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        HandlerC1757330viq handlerC1757330viq = this.b;
        if (handlerC1757330viq != null) {
            Message messageObtainMessage = handlerC1757330viq.obtainMessage(0);
            messageObtainMessage.setAsynchronous(true);
            sendMessage(messageObtainMessage);
        }
        if (!this.c) {
            this.c = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trigger first frame callback with ");
            sb.append(this.a);
            KryptonLLog.i("KryptonFirstFrameAwareSurfaceTexture", StringBuilderCache.release(sb));
            InterfaceC1757340vir interfaceC1757340vir = this.a;
            if (interfaceC1757340vir != null) {
                ((SurfaceHolder) interfaceC1757340vir).LIZIZ();
            }
        }
    }

    @Override // android.graphics.SurfaceTexture
    public final void setOnFrameAvailableListener(SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener, Handler handler) {
        LIZ(onFrameAvailableListener, handler);
    }

    public final void LIZ(final SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener, Handler handler) {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper;
        if (onFrameAvailableListener != null) {
            if (handler != null) {
                looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = handler.getLooper();
            } else {
                looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            }
            TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0viq
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        onFrameAvailableListener.onFrameAvailable(this.s);
                    } finally {
                        StackCarrier.restore();
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "FirstFrameAwareSurfaceTexture_setOnFrameAvailableListenerInternal_mOnFrameAvailableHandler");
            this.b = (HandlerC1757330viq) transmitHandler;
            return;
        }
        this.b = null;
    }
}
