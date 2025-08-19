package com.bytedance.android.livesdk.log;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public interface Mob {

    public static class Extra {
        public final Map<String, String> LIZ = new HashMap();

        public Map<String, String> map() {
            return this.LIZ;
        }

        public static Extra obtain() {
            return new Extra();
        }

        public Extra putAll(Map<String, String> map) {
            if (map != null && !map.isEmpty()) {
                ((HashMap) this.LIZ).putAll(map);
            }
            return this;
        }

        public Extra putAdExtra(JSONObject jSONObject) {
            if (jSONObject == null) {
                return this;
            }
            ((HashMap) this.LIZ).put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            return this;
        }

        public Extra put(String str, String str2) {
            ((HashMap) this.LIZ).put(str, str2);
            return this;
        }

        public Extra put(ILiveLogFilter iLiveLogFilter, String... strArr) {
            if (strArr != null && strArr.length >= 1) {
                for (String str : strArr) {
                    ((HashMap) this.LIZ).put(str, CC.getValue(str, iLiveLogFilter));
                }
            }
            return this;
        }
    }

    /* renamed from: com.bytedance.android.livesdk.log.Mob$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static String getValue(String str, ILiveLogFilter iLiveLogFilter) {
            String str2;
            if (iLiveLogFilter == null || (str2 = iLiveLogFilter.getMap().get(str)) == null) {
                return "";
            }
            return str2;
        }
    }
}
