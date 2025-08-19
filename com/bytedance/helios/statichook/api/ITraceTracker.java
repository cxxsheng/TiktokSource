package com.bytedance.helios.statichook.api;

import java.util.List;

/* loaded from: classes21.dex */
public interface ITraceTracker {
    List<Integer> getInvokeList();

    void pop(int i);

    void push(int i);
}
