package com.ss.android.ugc.aweme.im.incentive_chat.api.settings;

import X.C1857130yJo;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("im_incentive_chat_common_config")
/* loaded from: classes31.dex */
public final class ABIncentiveChatCommonExp {

    @Group(isDefault = true, value = "默认")
    public static final C1857130yJo LIZ = new C1857130yJo();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(375));

    public static int[] LIZ() {
        int[] iArrLIZ = ((C1857130yJo) LIZIZ.getValue()).LIZ();
        if (iArrLIZ == null) {
            return CollectionsKt___CollectionsKt.toIntArray(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1}));
        }
        return iArrLIZ;
    }
}
