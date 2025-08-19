package com.bytedance.ies.xbridge.base.runtime.depend;

import X.C1506520pCJ;
import X.C648302Yc;
import X.C648402Yd;
import android.app.Application;
import android.content.Context;
import java.util.List;

/* loaded from: classes26.dex */
public interface IHostContextDepend {
    public static final C1506520pCJ Companion = new Object() { // from class: X.0pCJ
    };

    int getAppId();

    String getAppName();

    Application getApplication();

    Context getApplicationContext();

    String getBoeChannel();

    String getChannel();

    String getCurrentTelcomCarrier();

    String getDeviceId();

    String getLanguage();

    String getPPEChannel();

    String getPackageName();

    List<C648402Yd> getSettings(List<C648302Yc> list);

    String getSkinName();

    String getSkinType();

    String getUpdateVersion();

    long getVersionCode();

    String getVersionName();

    boolean isBaseMode();

    boolean isBoeEnable();

    boolean isDebuggable();

    boolean isPPEEnable();

    boolean isTeenMode();
}
