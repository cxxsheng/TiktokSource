package com.bytedance.im.core.model;

import com.bytedance.im.core.internal.task.ITaskCallback;

/* loaded from: classes54.dex */
public interface ILeakMsgRepairedRangeStore {
    void LLIIZ(String str, ITaskCallback<Boolean> iTaskCallback);

    RangeList get(String str);

    void update(String str, RangeList rangeList);
}
