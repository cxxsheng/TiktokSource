package com.ss.android.ugc.aweme.monitor.commands;

import X.AbstractC2304221F1d;
import X.C2301761EwV;
import X.C2301771EwW;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.monitor.FrequencyType;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS625S0200000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HighLightTargetCommentActionCreator extends AbstractC2304221F1d {
    @Override // X.AbstractC2304221F1d
    public final C2301771EwW LIZ(String key, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new C2301771EwW(key, new C2301761EwV(ImSdkSlowDbOpCostLimitSettings.DEFAULT, FrequencyType.AT_LEAST_ONCE), new ALambdaS625S0200000_50(this, (HighLightTargetCommentActionCreator) map, (HashMap<String, String>) 11));
    }
}
