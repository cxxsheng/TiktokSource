package com.tt.miniapp.popup;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapphost.util.TimeMeter;
import java.util.PriorityQueue;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BdpPopupService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public final PriorityQueue<IPopupTask> mQueue;
    public IPopupTask mShowingTask;
    public volatile Boolean mSwitchOn;
    public final OnPopupTaskDismissListener mTaskDismissListener;

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        this.mQueue.clear();
    }

    private final boolean isSwitchOn() {
        Boolean bool = this.mSwitchOn;
        if (bool == null) {
            this.mSwitchOn = Boolean.FALSE;
            return false;
        }
        return bool.booleanValue();
    }

    public final void showTopTask(IPopupTask iPopupTask) {
        if (iPopupTask == null) {
            return;
        }
        iPopupTask.onShow();
        iPopupTask.setFirstShow(false);
        this.mShowingTask = iPopupTask;
    }

    public final void submit(final IPopupTask iPopupTask) {
        if (iPopupTask == null) {
            return;
        }
        if (ThreadUtil.isUIThread()) {
            addInUiThread(iPopupTask);
        } else {
            ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.popup.BdpPopupService.submit.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BdpPopupService.this.addInUiThread(iPopupTask);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BdpPopupService(BdpAppContext ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.mQueue = new PriorityQueue<>();
        BdpPool.runOnAsyncIfMain(new ALambdaS536S0200000_11(ctx, this, 145));
        this.mTaskDismissListener = new OnPopupTaskDismissListener() { // from class: com.tt.miniapp.popup.BdpPopupService.2
            @Override // com.tt.miniapp.popup.OnPopupTaskDismissListener
            public void onTaskDismiss(IPopupTask task) {
                Intrinsics.checkNotNullParameter(task, "task");
                if (Intrinsics.areEqual(BdpPopupService.this.mShowingTask, task)) {
                    BdpPopupService.this.mShowingTask = null;
                }
                IPopupTask iPopupTaskPeek = BdpPopupService.this.mQueue.peek();
                if (Intrinsics.areEqual(iPopupTaskPeek, task)) {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("bdp.popup.service", "onDismiss Poll And Trigger Show:", iPopupTaskPeek);
                    }
                    BdpPopupService.this.mQueue.poll();
                    BdpPopupService.this.showTopTask(BdpPopupService.this.mQueue.peek());
                    return;
                }
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("bdp.popup.service", "onDismiss Remove:", task);
                }
                BdpPopupService.this.mQueue.remove(task);
            }
        };
    }

    public final void addInUiThread(IPopupTask iPopupTask) {
        String str;
        if (!isSwitchOn()) {
            iPopupTask.onShow();
            return;
        }
        iPopupTask.setTimestamp(TimeMeter.currentMillis());
        if (this.mQueue.add(iPopupTask)) {
            iPopupTask.bindServiceListener(this.mTaskDismissListener);
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("bdp.popup.service", "addInUiThread:", iPopupTask);
            }
            IPopupTask iPopupTaskPeek = this.mQueue.peek();
            if (this.mQueue.size() != 1 && !Intrinsics.areEqual(iPopupTaskPeek, iPopupTask)) {
                if (!iPopupTaskPeek.isShowing()) {
                    BdpLogger.e("bdp.popup.service", "addInUiThread Top Not Showing:", iPopupTaskPeek);
                    this.mTaskDismissListener.onTaskDismiss(iPopupTaskPeek);
                    return;
                }
                return;
            }
            IPopupTask iPopupTask2 = this.mShowingTask;
            if (iPopupTask2 != null) {
                iPopupTask2.onHide();
            }
            showTopTask(iPopupTaskPeek);
            if (!DebugUtil.DEBUGLOG) {
                return;
            }
            Object[] objArr = new Object[2];
            objArr[0] = "addInUiThread Trigger Show:";
            if (this.mQueue.size() == 1) {
                str = "showNow";
            } else {
                str = "refresh";
            }
            objArr[1] = str;
            BdpLogger.d("bdp.popup.service", objArr);
        }
    }
}
