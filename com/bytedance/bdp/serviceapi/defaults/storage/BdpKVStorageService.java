package com.bytedance.bdp.serviceapi.defaults.storage;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes30.dex */
public interface BdpKVStorageService extends IBdpService {
    SharedPreferences getKVStorage(Context context, String str);
}
