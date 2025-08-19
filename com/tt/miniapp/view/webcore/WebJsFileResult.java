package com.tt.miniapp.view.webcore;

import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;

/* loaded from: classes4.dex */
public final class WebJsFileResult {
    public final AbsentValue<ErrorCodeEvent> triggerResult = new AbsentValue<>();
    public final AbsentValue<ErrorCodeEvent> finishResult = new AbsentValue<>();
    public long triggerTimeMillis = -1;
    public long fileLoadedTimeMillis = -1;
    public long fileEvalTimeMillis = -1;
    public long runJsTimeMillis = -1;
    public long finishTimeMillis = -1;

    public final long getFinishTimeMillis() {
        return this.finishTimeMillis;
    }

    public final long getTriggerTimeMillis() {
        return this.triggerTimeMillis;
    }

    public final void setFinishTimeMillis(long j) {
        this.finishTimeMillis = j;
    }

    public final void setTriggerTimeMillis(long j) {
        this.triggerTimeMillis = j;
    }
}
