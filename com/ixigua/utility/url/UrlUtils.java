package com.ixigua.utility.url;

import com.bytedance.common.utility.StringUtils;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes11.dex */
public final class UrlUtils {
    public static final boolean isHttpUrl(String str) {
        if (StringUtils.isEmpty(str) || str == null) {
            return false;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null)) {
            return false;
        }
        return true;
    }
}
