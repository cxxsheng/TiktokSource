package com.bytedance.ies.xbridge.api;

import java.util.Set;

/* loaded from: classes5.dex */
public interface INativeStorage {
    Set<String> getStorageInfo();

    Object getStorageItem(String str);

    boolean removeStorageItem(String str);

    boolean setStorageItem(String str, Object obj);
}
