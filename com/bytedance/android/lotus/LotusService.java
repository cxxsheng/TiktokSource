package com.bytedance.android.lotus;

import android.content.Context;

/* loaded from: classes30.dex */
public interface LotusService {
    String getStorageItem(Context context, String str, String str2);

    void removeStorageItem(Context context, String str, String str2);

    void setStorageItem(Context context, String str, String str2, String str3);
}
