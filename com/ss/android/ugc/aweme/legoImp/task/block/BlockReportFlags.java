package com.ss.android.ugc.aweme.legoImp.task.block;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@SettingsKey("block_report_flags_settings")
/* loaded from: classes21.dex */
public final class BlockReportFlags {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1254));

    public static boolean LIZ(int i) {
        if ((((Number) LIZ.getValue()).intValue() & i) == i) {
            return true;
        }
        return false;
    }
}
