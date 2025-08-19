package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_unsupported_feature_entry")
/* loaded from: classes29.dex */
public final class IMUnsupportedEntrySetting {

    @Group(isDefault = true, value = "默认空, 但多闪加上自身的默认值")
    public static final ArrayList<String> LIZ = DefaultFlavorService.LIZIZ().LJIILIIL();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(538));

    public static boolean LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Iterator it = ((List) LIZIZ.getValue()).iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), key)) {
                return false;
            }
        }
        return true;
    }
}
