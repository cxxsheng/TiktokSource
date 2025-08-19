package com.ss.android.ugc.aweme.compliance.api.experiments;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@SettingsKey("timing_close_support_aweme_type")
/* loaded from: classes22.dex */
public final class TimingCloseAwemeWhiteSettings {

    @Group(isDefault = true)
    public static final int[] LIZ = {0, 4, NitaOptAB.OPEN_ALL, 128};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(116));
}
