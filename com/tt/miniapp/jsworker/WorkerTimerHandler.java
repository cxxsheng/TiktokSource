package com.tt.miniapp.jsworker;

import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes4.dex */
public class WorkerTimerHandler extends BdpHandler {
    public final JsWorker mJsWorker;
    public Set<Integer> mTimerIdSet;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            com_tt_miniapp_jsworker_WorkerTimerHandler_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public void com_tt_miniapp_jsworker_WorkerTimerHandler_fork_by_async_handleMessage(Message message) {
        super.handleMessage(message);
        int i = message.arg1;
        int i2 = message.arg2;
        int i3 = message.what;
        if (i3 != 1) {
            if (i3 == 2 && this.mTimerIdSet.contains(Integer.valueOf(i))) {
                notifyJsTimerEvent("Interval", i);
                sendMessageDelayed(obtainMessage(2, i, i2), i2);
                return;
            }
            return;
        }
        if (!this.mTimerIdSet.contains(Integer.valueOf(i))) {
            return;
        }
        this.mTimerIdSet.remove(Integer.valueOf(i));
        notifyJsTimerEvent("Timeout", i);
    }

    public WorkerTimerHandler(Looper looper, JsWorker jsWorker) {
        super(looper);
        this.mTimerIdSet = new HashSet();
        this.mJsWorker = jsWorker;
    }

    public void clearTimer(String str, int i) {
        this.mTimerIdSet.remove(Integer.valueOf(i));
    }

    private void notifyJsTimerEvent(final String str, final int i) {
        JsWorker jsWorker = this.mJsWorker;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyJsTimerEvent:");
        sb.append(str);
        jsWorker.runOnJsc(StringBuilderCache.release(sb), new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsworker.WorkerTimerHandler.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public void run(JsScopedContext jsScopedContext) {
                jsScopedContext.push(str);
                jsScopedContext.push(i);
                jsScopedContext.global().callMethod("nativeInvokeTimer", 2);
            }
        });
    }

    public void setTimer(String str, int i, long j) {
        if (TextUtils.equals(str, "Timeout")) {
            this.mTimerIdSet.add(Integer.valueOf(i));
            sendMessageDelayed(obtainMessage(1, i, (int) j), j);
        } else {
            if (!TextUtils.equals(str, "Interval")) {
                return;
            }
            this.mTimerIdSet.add(Integer.valueOf(i));
            sendMessageDelayed(obtainMessage(2, i, (int) j), j);
        }
    }
}
