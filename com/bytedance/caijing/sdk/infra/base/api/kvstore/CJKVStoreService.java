package com.bytedance.caijing.sdk.infra.base.api.kvstore;

import android.content.SharedPreferences;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes3.dex */
public interface CJKVStoreService extends ICJService {
    SharedPreferences getSharedPreference(String str, int i);
}
