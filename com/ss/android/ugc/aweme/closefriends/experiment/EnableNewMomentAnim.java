package com.ss.android.ugc.aweme.closefriends.experiment;

import X.C8284035j;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("enable_new_moment_anim")
/* loaded from: classes24.dex */
public final class EnableNewMomentAnim {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(BuildConfig.VERSION_CODE));

    public static boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue() && C8284035j.LIZ() && !PadCommonServiceImpl.LIZJ().isPad()) {
            return true;
        }
        return false;
    }
}
