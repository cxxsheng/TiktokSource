package com.ss.android.ugc.aweme.main.experiment;

import X.C1BT1;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("exit_back_toast_time_adjust_config")
/* loaded from: classes42.dex */
public final class ExitBackToastTimeAdjustConfig {

    @Group(isDefault = true, value = "线上对照")
    public static final C1BT1 LIZ = new C1BT1(0, LivePhotoEditExperiments.DEFAULT, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(369));
}
