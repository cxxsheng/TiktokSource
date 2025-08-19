package com.ss.android.ugc.aweme.lego.component;

import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class LegoResult {
    public long end;
    public long start;
    public long threadID;
    public int type;
    public String threadName = "";
    public String componentName = "";
    public String processName = ProcessUtils.getCurProcessName(Lego.INSTANCE.getContext());

    public final String getComponentName() {
        return this.componentName;
    }

    public final long getEnd() {
        return this.end;
    }

    public final String getProcessName() {
        return this.processName;
    }

    public final long getStart() {
        return this.start;
    }

    public final long getThreadID() {
        return this.threadID;
    }

    public final String getThreadName() {
        return this.threadName;
    }

    public final int getType() {
        return this.type;
    }

    public final void setEnd(long j) {
        this.end = j;
    }

    public final void setProcessName(String str) {
        this.processName = str;
    }

    public final void setStart(long j) {
        this.start = j;
    }

    public final void setThreadID(long j) {
        this.threadID = j;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setComponentName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.componentName = str;
    }

    public final void setThreadName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.threadName = str;
    }
}
