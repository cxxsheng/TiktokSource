package com.bytedance.bdp.appbase.base.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes4.dex */
public interface BdpAppKVService extends IBdpService {
    SharedPreferences getProcessSafeSp(Context context, String str);

    SharedPreferences getSharedPreferences(Context context, String str);
}
