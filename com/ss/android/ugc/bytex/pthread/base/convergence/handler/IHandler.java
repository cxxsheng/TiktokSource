package com.ss.android.ugc.bytex.pthread.base.convergence.handler;

import android.os.Looper;
import android.os.Message;

/* loaded from: classes21.dex */
public interface IHandler {

    public static final class DefaultImpls {
        public static boolean sendMessage(IHandler iHandler, Message message) {
            return iHandler.sendMessageDelayed(message, 0L);
        }
    }

    Looper getLooper();

    boolean hasMessages(int i);

    boolean hasMessages(int i, Object obj);

    boolean isCurrentThread();

    Message obtainMessage();

    Message obtainMessage(int i);

    Message obtainMessage(int i, int i2, int i3);

    Message obtainMessage(int i, int i2, int i3, Object obj);

    Message obtainMessage(int i, Object obj);

    boolean post(Runnable runnable);

    boolean postAtFrontOfQueue(Runnable runnable);

    boolean postAtTime(Runnable runnable, long j);

    boolean postAtTime(Runnable runnable, Object obj, long j);

    boolean postDelayed(Runnable runnable, long j);

    boolean postDelayed(Runnable runnable, Object obj, long j);

    void removeCallbacks(Runnable runnable);

    void removeCallbacks(Runnable runnable, Object obj);

    void removeCallbacksAndMessages(Object obj);

    void removeMessages(int i);

    void removeMessages(int i, Object obj);

    boolean sendEmptyMessage(int i);

    boolean sendEmptyMessageAtTime(int i, long j);

    boolean sendEmptyMessageDelayed(int i, long j);

    boolean sendMessage(Message message);

    boolean sendMessageAtFrontOfQueue(Message message);

    boolean sendMessageAtTime(Message message, long j);

    boolean sendMessageDelayed(Message message, long j);
}
