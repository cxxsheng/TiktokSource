package com.ss.android.ugc.aweme.notification.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("general_notice_cell_update_list")
/* loaded from: classes13.dex */
public final class GeneralNoticeUpdateOptExperiment {
    public static final GeneralNoticeUpdateOptExperiment LIZ = new GeneralNoticeUpdateOptExperiment();

    @Group(isDefault = true, value = "默认都不更新")
    public static final ArrayList<Integer> LIZIZ = new ArrayList<>();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(780));
}
