package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import X.C08DK;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("life_groupon_feeds_common_setting")
/* loaded from: classes17.dex */
public final class GrouponC2FeedsCommonSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(239));

    public static List LIZ() {
        List<Integer> listLIZIZ;
        C08DK c08dk = (C08DK) LIZ.getValue();
        if (c08dk == null || (listLIZIZ = c08dk.LIZIZ()) == null) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{3, 4});
        }
        return listLIZIZ;
    }
}
