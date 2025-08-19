package com.bytedance.im.core.utils;

import android.os.Message;

/* loaded from: classes37.dex */
public interface IImHandler {
    boolean hasMessages(int i);

    Message obtainMessage(int i);

    boolean post(Runnable runnable);

    void postDelayed(Runnable runnable, long j);

    void removeCallbacks(Runnable runnable);

    void removeCallbacksAndMessages(Object obj);

    void removeMessages(int i);

    void removeMessages(int i, Object obj);

    void sendMessage(Message message);

    void sendMessageAtFront(Message message);

    void sendMessageDelayed(Message message, long j);
}
