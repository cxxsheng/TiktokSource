package com.bytedance.dux.antiburn;

/* loaded from: classes14.dex */
public interface IAntiBurn {
    boolean getScreenAntiBurnEnabled();

    void onDetachedFromWindow();

    void setScreenAntiBurnEnabled(boolean z);
}
