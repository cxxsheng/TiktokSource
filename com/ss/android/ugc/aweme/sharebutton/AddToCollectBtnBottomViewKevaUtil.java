package com.ss.android.ugc.aweme.sharebutton;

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
public final class AddToCollectBtnBottomViewKevaUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AddToCollectBtnBottomViewKevaUtil$keva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.sharebutton.AddToCollectBtnBottomViewKevaUtil$keva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("add_to_collect_bottom_btn_repo");
        }
    });
    public static final Set<String> LIZIZ = new LinkedHashSet();

    public static Keva LIZ() {
        return (Keva) LIZ.getValue();
    }

    public static boolean LIZIZ(String str) {
        if (str == null || str.length() == 0) {
            return true;
        }
        Set<String> set = LIZIZ;
        if (set.isEmpty()) {
            String string = LIZ().getString("feed_bottom_collect_aid_list", "");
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
