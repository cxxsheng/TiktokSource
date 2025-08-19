package com.bytedance.env.api;

import X.InterfaceC1223250hpQ;
import android.app.Activity;
import android.content.Context;

/* loaded from: classes20.dex */
public interface EnvManagerApi {
    void addOnEnvConfigChangeListener(InterfaceC1223250hpQ interfaceC1223250hpQ);

    EnvConfig getEnvConfig();

    String getEnvLane();

    int getEnvType();

    GeckoConfig getGeckoConfig();

    void init(Context context);

    void initEnvConfig(EnvConfig envConfig);

    void initGeckoConfig(GeckoConfig geckoConfig);

    boolean isFloatingWindowVisible();

    void openDialog(Activity activity);

    void reboot();

    void removeOnEnvConfigChangeListener(InterfaceC1223250hpQ interfaceC1223250hpQ);

    void setAutoRebootEnable(boolean z);

    void setEnvConfig(int i, String str);

    void setEnvConfig(EnvConfig envConfig);

    void setEnvWindowEnable(boolean z);

    void setFloatingWindowRemovable(boolean z);

    void setFloatingWindowVisible(boolean z);

    void setGeckoConfig(GeckoConfig geckoConfig);
}
