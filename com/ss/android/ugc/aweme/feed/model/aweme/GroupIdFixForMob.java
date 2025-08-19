package com.ss.android.ugc.aweme.feed.model.aweme;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("fix_group_id_bug")
/* loaded from: classes2.dex */
public final class GroupIdFixForMob {

    @Group(isDefault = true, value = "线上对照")
    public static final int GROUP_A = 0;

    @Group("实验组1")
    public static final int GROUP_B = 1;
    public static final GroupIdFixForMob INSTANCE = new GroupIdFixForMob();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(239));
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(ReportExperiment.MASK_REPORT));

    public static boolean LIZ() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
