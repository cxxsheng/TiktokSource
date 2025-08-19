package com.huawei.hms.opendevice;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.aaid.encrypt.PushEncrypter;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.support.log.HMSLog;
import java.util.Map;

/* loaded from: classes3.dex */
public class i extends PushPreferences {
    public Context b;

    public void a() {
        Map<String, ?> all = getAll();
        if (!all.isEmpty() && !all.keySet().isEmpty()) {
            for (String str : all.keySet()) {
                if (!"push_kit_auto_init_enabled".equals(str) && !"_proxy_init".equals(str)) {
                    removeKey(str);
                }
            }
        }
    }

    public static i a(Context context) {
        return new i(context);
    }

    public i(Context context) {
        super(context, "push_client_self_info");
        this.b = context;
    }

    public String b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return a("token_info_v2");
            }
            return a(str);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSecureData");
            sb.append(e.getMessage());
            HMSLog.e("i", StringBuilderCache.release(sb));
            return "";
        }
    }

    public boolean c(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return removeKey("token_info_v2");
            }
            return removeKey(str);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeToken");
            sb.append(e.getMessage());
            HMSLog.e("i", StringBuilderCache.release(sb));
            return false;
        }
    }

    public String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return PushEncrypter.decrypter(this.b, getString(str));
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSecureData");
            sb.append(e.getMessage());
            HMSLog.e("i", StringBuilderCache.release(sb));
            return "";
        }
    }

    public boolean a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return saveString(str, PushEncrypter.encrypter(this.b, str2));
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveSecureData");
            sb.append(e.getMessage());
            HMSLog.e("i", StringBuilderCache.release(sb));
            return false;
        }
    }

    public boolean b(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return a("token_info_v2", str2);
            }
            return a(str, str2);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveSecureData");
            sb.append(e.getMessage());
            HMSLog.e("i", StringBuilderCache.release(sb));
            return false;
        }
    }
}
