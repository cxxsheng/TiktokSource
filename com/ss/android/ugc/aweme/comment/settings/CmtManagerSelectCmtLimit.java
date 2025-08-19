package com.ss.android.ugc.aweme.comment.settings;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.vcloud.vctrace.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@SettingsKey("comment_manager_multi_select_limit")
/* loaded from: classes18.dex */
public final class CmtManagerSelectCmtLimit {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(BuildConfig.VERSION_CODE));

    @JvmStatic
    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
