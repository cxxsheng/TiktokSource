package com.ss.android.ugc.aweme.utils;

import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.keva.Keva;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class FeedBottomCollectKevaUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedBottomCollectKevaUtil$keva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.utils.FeedBottomCollectKevaUtil$keva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("keva_repo_profile_component");
        }
    });
    public static final Set<String> LIZIZ = new LinkedHashSet();

    public static Keva LIZIZ() {
        return (Keva) LIZ.getValue();
    }

    public static boolean LIZ(String str) {
        if (System.currentTimeMillis() - LIZIZ().getLong("feed_bottom_collect_0_show_time", 0L) < 86400000 || LIZJ(str) || LIZJ(str)) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(String str) {
        if (str == null || str.length() == 0) {
            return true;
        }
        Set<String> set = LIZIZ;
        if (set.isEmpty()) {
            String string = LIZIZ().getString("feed_bottom_collect_aid_list", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit$default) {
                if (StringUtilKt.isNotNullOrEmpty((String) obj)) {
                    arrayList.add(obj);
                }
            }
            set.addAll(arrayList);
        }
        return LIZIZ.contains(str);
    }
}
