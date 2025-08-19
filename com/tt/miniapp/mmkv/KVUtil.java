package com.tt.miniapp.mmkv;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.storage.BdpKVStorageService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class KVUtil {
    public static SharedPreferences getAdRecordSp() {
        return BdpAppKVUtil.getInstance().getProcessSafeSp(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "ad_status_record_sp");
    }

    public static String appendPrefix(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("com.tt.miniapp.shared_prefs_prefix_new_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static SharedPreferences getSharedPreferences(Context context, String str) {
        if (context == null) {
            return new NullPointerSafeSP();
        }
        return ((BdpKVStorageService) BdpManager.getInst().getService(BdpKVStorageService.class)).getKVStorage(context, appendPrefix(str));
    }
}
