package com.ss.android.ugc.aweme.feed.model;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes12.dex */
public final class HotSpotAidHelper {
    public static final HotSpotAidHelper INSTANCE = new HotSpotAidHelper();

    public static String LIZ(String str, String str2) {
        if (str == null || str2 == null || !TextUtils.equals(str2, "trending_page")) {
            return str;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
        if (listSplit$default.size() <= 1) {
            return str;
        }
        return (String) listSplit$default.get(0);
    }
}
