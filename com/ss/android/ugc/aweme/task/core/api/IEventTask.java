package com.ss.android.ugc.aweme.task.core.api;

import X.C1104920ekZ;
import X.InterfaceC1104900ekX;

/* loaded from: classes19.dex */
public interface IEventTask {
    InterfaceC1104900ekX getMEventDelegate();

    C1104920ekZ getMModel();

    int getMState();

    void pause();

    void setMEventDelegate(InterfaceC1104900ekX interfaceC1104900ekX);

    void setMModel(C1104920ekZ c1104920ekZ);

    void setMState(int i);

    void start();

    void stop();
}
