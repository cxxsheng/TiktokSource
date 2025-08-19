package com.ss.android.ugc.aweme.degrade.experiment;

import X.C1277010jE8;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("aweme_feed_recuser_degrade")
/* loaded from: classes21.dex */
public final class AwemeFeedRecUserDegradeAB {
    public static final Lazy LIZ;

    static {
        new AwemeFeedRecUserDegradeAB();
        LIZ = LazyKt__LazyJVMKt.lazy((AwemeFeedRecUserDegradeAB$isEnabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.degrade.experiment.AwemeFeedRecUserDegradeAB$isEnabled$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return (Boolean) C1277010jE8.LIZ(Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "aweme_feed_recuser_degrade", 31744, false)), Boolean.FALSE);
            }
        });
    }
}
