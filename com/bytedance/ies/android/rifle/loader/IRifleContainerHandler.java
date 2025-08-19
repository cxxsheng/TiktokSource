package com.bytedance.ies.android.rifle.loader;

/* loaded from: classes22.dex */
public interface IRifleContainerHandler {
    String getContainerId();

    void onEvent(String str, Object obj);

    void reload();
}
