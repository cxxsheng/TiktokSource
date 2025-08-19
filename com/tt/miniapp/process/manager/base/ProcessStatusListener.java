package com.tt.miniapp.process.manager.base;

import java.util.List;

/* loaded from: classes4.dex */
public interface ProcessStatusListener {
    void onAlive(ProcessMonitor processMonitor);

    void onDied(List<String> list, ProcessMonitor processMonitor);
}
