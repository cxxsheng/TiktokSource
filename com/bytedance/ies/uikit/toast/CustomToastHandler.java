package com.bytedance.ies.uikit.toast;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class CustomToastHandler extends TransmitHandler {
    public static CustomToastHandler mToastHandler;
    public boolean isShowing;
    public final Queue<CustomToast> mQueue;
    public int mQueueLength;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            com_bytedance_ies_uikit_toast_CustomToastHandler_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public void dismiss() {
        CustomToast customToastPeek = this.mQueue.peek();
        if (customToastPeek != null) {
            customToastPeek.dismiss();
        }
    }

    public static synchronized CustomToastHandler getInstance() {
        CustomToastHandler customToastHandler = mToastHandler;
        if (customToastHandler != null) {
            return customToastHandler;
        }
        CustomToastHandler customToastHandler2 = new CustomToastHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(customToastHandler2, "CustomToastHandler_getInstance_mToastHandler");
        CustomToastHandler customToastHandler3 = customToastHandler2;
        mToastHandler = customToastHandler3;
        return customToastHandler3;
    }

    public void showNextToast() {
        CustomToast customToastPeek;
        if (!this.mQueue.isEmpty() && (customToastPeek = this.mQueue.peek()) != null) {
            if (customToastPeek.isToastRelease()) {
                customToastPeek.dismiss();
                this.mQueue.poll();
                showNextToast();
            } else if (!customToastPeek.isShowing()) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 291;
                messageObtain.obj = customToastPeek;
                sendMessage(messageObtain);
            }
        }
    }

    public void setQueueLength(int i) {
        this.mQueueLength = i;
    }

    public CustomToastHandler(Looper looper) {
        super(looper);
        this.mQueueLength = 5;
        this.mQueue = new ConcurrentLinkedQueue();
    }

    public void com_bytedance_ies_uikit_toast_CustomToastHandler_fork_by_async_handleMessage(Message message) {
        CustomToast customToast = (CustomToast) message.obj;
        int i = message.what;
        if (i != 291) {
            if (i != 1110) {
                if (i == 1929) {
                    showNextToast();
                    return;
                }
                return;
            }
            hideToast(customToast);
            return;
        }
        showToast(customToast);
    }

    public void onPause(Context context) {
        for (CustomToast customToast : this.mQueue) {
            if (customToast != null && customToast.getContext() == context) {
                customToast.onPause();
            }
        }
    }

    public void onResume(Context context) {
        for (CustomToast customToast : this.mQueue) {
            if (customToast != null && customToast.getContext() == context) {
                customToast.onResume();
            }
        }
    }

    public void remove(CustomToast customToast) {
        this.mQueue.remove(customToast);
        while (this.mQueue.contains(customToast)) {
            this.mQueue.remove(customToast);
        }
    }

    private void showToast(CustomToast customToast) {
        if (customToast.isShowing()) {
            return;
        }
        customToast.show();
        this.isShowing = true;
        customToast.getShowAnimatorSet().start();
        Message messageObtain = Message.obtain();
        messageObtain.what = 1110;
        messageObtain.obj = customToast;
        sendMessageDelayed(messageObtain, customToast.getDuration());
    }

    public void add(CustomToast customToast) {
        if (!this.mQueue.contains(customToast) && this.mQueue.size() <= this.mQueueLength) {
            this.mQueue.offer(customToast);
            if (!this.isShowing) {
                sendEmptyMessage(1929);
            }
        }
    }

    public void onStop(Context context) {
        QmiHandler.removeMessages2(this, 1929);
        int size = this.mQueue.size();
        for (int i = 0; i < size; i++) {
            CustomToast customToastPoll = this.mQueue.poll();
            if (customToastPoll != null) {
                if (customToastPoll.getContext() == context) {
                    QmiHandler.removeMessages2(this, 1110, customToastPoll);
                    customToastPoll.onStop();
                } else {
                    this.mQueue.add(customToastPoll);
                }
            }
        }
        if (!this.mQueue.isEmpty()) {
            sendEmptyMessage(1929);
        }
        this.isShowing = false;
    }

    public void hideToast(final CustomToast customToast) {
        if (customToast.isShowing() && !customToast.isToastRelease()) {
            if (!this.mQueue.contains(customToast)) {
                this.isShowing = false;
                QmiHandler.removeMessages2(this, 1110);
                sendEmptyMessage(1929);
                return;
            } else {
                AnimatorSet hideAnimatorSet = customToast.getHideAnimatorSet();
                TimonTransmit.android_animation_Animator_addListener(hideAnimatorSet, new Animator.AnimatorListener() { // from class: com.bytedance.ies.uikit.toast.CustomToastHandler.1
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        customToast.setDismissing(true);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        customToast.setDismissing(false);
                        customToast.dismiss();
                        CustomToastHandler customToastHandler = CustomToastHandler.this;
                        customToastHandler.isShowing = false;
                        QmiHandler.removeMessages2(customToastHandler, 1110);
                        CustomToastHandler.this.sendEmptyMessage(1929);
                    }
                });
                hideAnimatorSet.start();
                this.mQueue.poll();
                return;
            }
        }
        customToast.dismiss();
        this.isShowing = false;
        this.mQueue.remove(customToast);
        sendEmptyMessage(1929);
    }
}
