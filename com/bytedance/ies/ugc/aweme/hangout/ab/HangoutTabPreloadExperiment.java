package com.bytedance.ies.ugc.aweme.hangout.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("hangout_tab_first_request_preload")
/* loaded from: classes42.dex */
public final class HangoutTabPreloadExperiment {

    @Group(isDefault = true, value = "默认值")
    public static final IEnterTabPredict.SCENE[] LIZ = new IEnterTabPredict.SCENE[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(8));
}
