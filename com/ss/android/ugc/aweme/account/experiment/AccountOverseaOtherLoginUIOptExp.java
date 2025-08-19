package com.ss.android.ugc.aweme.account.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey(preciseExperiment = true, value = "account_sms_panel_oversea_third_layout_list")
/* loaded from: classes9.dex */
public final class AccountOverseaOtherLoginUIOptExp {

    @Group(isDefault = true, value = "默认")
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(48));

    public static boolean LIZ() {
        return !((List) LIZIZ.getValue()).isEmpty();
    }
}
