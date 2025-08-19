package com.ss.android.ugc.aweme.experiment;

import X.C1672910tWg;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("select_live_data_opt_v2")
/* loaded from: classes28.dex */
public final class FeedSelectLiveDataOptAB {

    @Group(isDefault = true, value = "关闭")
    public static final C1672910tWg LIZ = new C1672910tWg();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(183));

    @JvmStatic
    public static final boolean LIZ() {
        Lazy lazy = LIZIZ;
        if (((C1672910tWg) lazy.getValue()).LIZIZ() > 0) {
            QLiveData.Companion companion = QLiveData.Companion;
            long jLIZIZ = ((C1672910tWg) lazy.getValue()).LIZIZ();
            companion.getClass();
            QLiveData.delayValue = jLIZIZ;
        }
        return ((C1672910tWg) lazy.getValue()).LIZ();
    }
}
