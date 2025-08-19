package com.ss.android.ugc.aweme.story.experiment;

import X.C2317371Fga;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

@ABKey("quick_shoot_tab_name")
/* loaded from: classes31.dex */
public final class QuickShootTabNameSettingV2 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(799));

    public static String LIZ() {
        String string;
        String str;
        Lazy lazy = LIZ;
        String str2 = (String) lazy.getValue();
        if (str2 != null && str2.length() != 0) {
            string = (String) lazy.getValue();
            str = "<get-value>(...)";
        } else {
            string = C2317371Fga.LIZ.getString(R.string.__res_0x7f11742e);
            str = "getString(...)";
        }
        Intrinsics.checkNotNullExpressionValue(string, str);
        return string;
    }
}
