package com.huawei.agconnect;

import com.huawei.agconnect.core.a.a;

/* loaded from: classes47.dex */
public abstract class AGCInitFinishManager {
    public static final AGCInitFinishManager INSTANCE = new a();

    public interface AGCInitFinishCallback {
        void onFinish();
    }

    public static AGCInitFinishManager getInstance() {
        return INSTANCE;
    }

    public abstract void addAGCInitFinishCallback(AGCInitFinishCallback aGCInitFinishCallback);
}
