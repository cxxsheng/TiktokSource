package com.ss.android.ugc.aweme.creator.config;

import X.C098S;
import X.C1349450l6y;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("creator_class_config")
/* loaded from: classes22.dex */
public final class CreatorClassSettings {

    @Group(isDefault = true, value = "无配置")
    public static final C1349450l6y LIZ = new C1349450l6y(null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(250));

    public static boolean LIZ(String enterFrom) {
        Boolean boolValueOf;
        List<String> listLIZIZ;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1349450l6y c1349450l6y = (C1349450l6y) LIZIZ.getValue();
        if (c1349450l6y != null && (listLIZIZ = c1349450l6y.LIZIZ()) != null) {
            boolValueOf = Boolean.valueOf(listLIZIZ.contains(enterFrom));
        } else {
            boolValueOf = null;
        }
        return C098S.LIZIZ(boolValueOf);
    }
}
