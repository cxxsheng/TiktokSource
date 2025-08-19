package com.ss.android.ugc.aweme.pad_api.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("pad_media_region_adaption_v2")
/* loaded from: classes22.dex */
public final class PadFeedAllScreenExperimentNew {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(451));

    @JvmStatic
    public static final boolean LIZ() {
        if (IPadCommonServiceDelegate.INSTANCE.isPad() && ((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
