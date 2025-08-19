package com.dragon.reader.lib.model;

import android.os.SystemClock;
import com.dragon.reader.lib.support.framechange.IFrameChange;

/* loaded from: classes43.dex */
public class TaskEndArgs {
    public int status;
    public IFrameChange type;

    public IFrameChange getType() {
        return this.type;
    }

    public TaskEndArgs(IFrameChange iFrameChange, int i) {
        SystemClock.elapsedRealtime();
        this.type = iFrameChange;
        this.status = i;
    }
}
