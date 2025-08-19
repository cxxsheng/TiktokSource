package com.ss.android.ugc.bytex.pthread.base.convergence.hook;

import android.os.Handler;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandlerHolder;
import kotlin.jvm.JvmStatic;

/* loaded from: classes21.dex */
public final class HandlerMethodProxy {
    public static final HandlerMethodProxy INSTANCE = new HandlerMethodProxy();

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final boolean hasMessages(Handler handler, int i) {
        return handler instanceof IHandlerHolder ? ((IHandlerHolder) handler).getHandler().hasMessages(i) : handler.hasMessages(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final boolean hasMessages(Handler handler, int i, Object obj) {
        return handler instanceof IHandlerHolder ? ((IHandlerHolder) handler).getHandler().hasMessages(i, obj) : handler.hasMessages(i, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void removeCallbacks(Handler handler, Runnable runnable) {
        if (runnable != null) {
            if (handler instanceof IHandlerHolder) {
                ((IHandlerHolder) handler).getHandler().removeCallbacks(runnable);
            } else {
                handler.removeCallbacks(runnable);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void removeCallbacks(Handler handler, Runnable runnable, Object obj) {
        if (runnable != null) {
            if (handler instanceof IHandlerHolder) {
                ((IHandlerHolder) handler).getHandler().removeCallbacks(runnable, obj);
            } else {
                handler.removeCallbacks(runnable, obj);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void removeCallbacksAndMessages(Handler handler, Object obj) {
        if (handler instanceof IHandlerHolder) {
            ((IHandlerHolder) handler).getHandler().removeCallbacksAndMessages(obj);
        } else {
            handler.removeCallbacksAndMessages(obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void removeMessages(Handler handler, int i) {
        if (handler instanceof IHandlerHolder) {
            ((IHandlerHolder) handler).getHandler().removeMessages(i);
        } else {
            handler.removeMessages(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void removeMessages(Handler handler, int i, Object obj) {
        if (handler instanceof IHandlerHolder) {
            ((IHandlerHolder) handler).getHandler().removeMessages(i, obj);
        } else {
            handler.removeMessages(i, obj);
        }
    }
}
