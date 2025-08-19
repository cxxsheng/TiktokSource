package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_multi_choose_msg_share_single_max_count")
/* loaded from: classes6.dex */
public final class ImMultiChooseMsgShareSingleMaxCountSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(185));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
