package com.ss.android.ugc.aweme.im.incentive_chat.api.settings;

import X.C2064307w6;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_incentive_chat_status_config")
/* loaded from: classes45.dex */
public final class ImIncentiveChatStatusConfig {

    @Group(isDefault = true, value = "默认配置")
    public static final Map<String, C2064307w6> LIZ;
    public static final Lazy LIZIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("private_nonactivated", new C2064307w6("未签到"));
        linkedHashMap.put("group_nonactivated", new C2064307w6(null));
        LIZ = linkedHashMap;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(562));
    }

    public static String LIZ(String key) {
        Object obj;
        String str;
        Map map;
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj2 = ((Map) LIZIZ.getValue()).get(key);
        if ((obj2 instanceof Map) && (map = (Map) obj2) != null) {
            obj = map.get("text");
        } else {
            obj = null;
        }
        if ((obj instanceof String) && (str = (String) obj) != null) {
            return str;
        }
        C2064307w6 c2064307w6 = (C2064307w6) ((LinkedHashMap) LIZ).get(key);
        if (c2064307w6 == null) {
            return null;
        }
        return c2064307w6.LIZ();
    }
}
