package com.bytedance.android.livesdk.log.filter;

import android.text.TextUtils;
import java.util.Map;

/* loaded from: classes34.dex */
public interface IMiddlewareFollowFilter {
    public static final Companion Companion = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        public final void injectFollowSceneParams(Map<String, String> map, String str, String str2, String str3) {
            if (map == null) {
                return;
            }
            if (str != null && !TextUtils.isEmpty(str)) {
                map.put("follow_entrance_page", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                if (str2 == null) {
                    str2 = "";
                }
                map.put("follow_target", str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                if (str3 == null) {
                    str3 = "";
                }
                map.put("is_current_anchor", str3);
            }
        }
    }
}
