package com.ss.cast.plugin.dy.plugin;

import X.C2219421Bmz;

/* loaded from: classes43.dex */
public interface IByteCastPlugin {
    boolean checkInitialized(boolean z);

    boolean checkPluginInstalled(String str);

    String getCurProcessPluginVer(String str);

    void installPlugin(C2219421Bmz c2219421Bmz);

    boolean isPluginLoaded(String str);

    boolean needUpgradePlugin(String str);

    void preload(String str);
}
