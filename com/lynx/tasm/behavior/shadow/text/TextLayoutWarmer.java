package com.lynx.tasm.behavior.shadow.text;

import android.graphics.Picture;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Layout;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;

/* loaded from: classes43.dex */
public class TextLayoutWarmer extends TransmitHandlerThread {
    public CallbackRunnable _d_p;
    public volatile Handler mHandler;

    public static class Holder {
        public static TextLayoutWarmer warmer = new TextLayoutWarmer();
    }

    @Override // android.os.HandlerThread
    public void onLooperPrepared() {
        try {
            StackCarrier.replay((IContextGetter) this);
            com_lynx_tasm_behavior_shadow_text_TextLayoutWarmer_fork_by_async_onLooperPrepared();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public static TextLayoutWarmer warmer() {
        return Holder.warmer;
    }

    public TextLayoutWarmer() {
        super("TextLayoutWarmer", 10);
        ThreadMethodProxy.start(this);
    }

    public void com_lynx_tasm_behavior_shadow_text_TextLayoutWarmer_fork_by_async_onLooperPrepared() {
        super.onLooperPrepared();
        WarmerHandler warmerHandler = new WarmerHandler(Looper.myLooper());
        QmiHandler.setName2(warmerHandler, "TextLayoutWarmer_com_lynx_tasm_behavior_shadow_text_TextLayoutWarmer_fork_by_async_onLooperPrepared_mHandler");
        this.mHandler = warmerHandler;
    }

    public static final class WarmerHandler extends TransmitHandler {
        public final Picture mPicture;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_lynx_tasm_behavior_shadow_text_TextLayoutWarmer$WarmerHandler_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public WarmerHandler(Looper looper) {
            Picture picture;
            super(looper);
            try {
                picture = new Picture();
            } catch (RuntimeException unused) {
                picture = null;
            }
            this.mPicture = picture;
        }

        public void com_lynx_tasm_behavior_shadow_text_TextLayoutWarmer$WarmerHandler_fork_by_async_handleMessage(Message message) {
            Layout layout;
            if (this.mPicture == null) {
                return;
            }
            try {
                if (message.what != 0 || (layout = (Layout) ((WeakReference) message.obj).get()) == null) {
                    return;
                }
                layout.draw(this.mPicture.beginRecording(layout.getWidth(), layout.getHeight()));
                this.mPicture.endRecording();
            } catch (Exception unused) {
            }
        }
    }

    public void warmLayout(Layout layout) {
        if (this.mHandler != null) {
            this.mHandler.obtainMessage(0, new WeakReference(layout)).sendToTarget();
        }
    }
}
