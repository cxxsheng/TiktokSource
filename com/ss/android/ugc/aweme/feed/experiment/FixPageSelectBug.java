package com.ss.android.ugc.aweme.feed.experiment;

import X.C0G0D;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ABKey("page_selected_fix")
/* loaded from: classes.dex */
public final class FixPageSelectBug {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FixPageSelectBug$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FixPageSelectBug$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = ABManager.getInstance().getStringValue(true, "page_selected_fix", 31744, "homepage_fresh,close_friends_moment,homepage_square,homepage_familiar");
            if (stringValue == null) {
                return "";
            }
            return stringValue;
        }
    });

    public static boolean LIZ(String eventType) {
        Boolean boolValueOf;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String str = (String) LIZ.getValue();
        if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            boolValueOf = Boolean.valueOf(listSplit$default.contains(eventType));
        } else {
            boolValueOf = null;
        }
        return C0G0D.LIZLLL(boolValueOf);
    }
}
