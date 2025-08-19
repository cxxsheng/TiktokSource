package com.bytedance.sdk.xbridge.cn.storage.utils;

import java.util.Set;

/* loaded from: classes5.dex */
public interface INativeStorage {
    Set<String> getStorageInfo();

    Object getStorageItem(String str, String str2, String str3);

    boolean removeStorageItem(String str);

    boolean setStorageItem(String str, Object obj, Long l, String str2, String str3);
}
