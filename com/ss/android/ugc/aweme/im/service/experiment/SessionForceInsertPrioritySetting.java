package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_force_insert_session_priority")
/* loaded from: classes31.dex */
public final class SessionForceInsertPrioritySetting {

    @Group(isDefault = true, value = "默认值")
    public static final String[] LIZ = {"EnterPriseChange", "MoveNotice", "IncentiveChat", "RecommendGroup"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(754));

    public static int LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int iIndexOf = ArraysKt___ArraysKt.indexOf((String[]) LIZIZ.getValue(), type);
        if (iIndexOf == -1) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return iIndexOf;
    }
}
