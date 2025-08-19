package com.ss.android.ugc.aweme.im.service.experiment;

import X.C1729140uzN;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_conv_page_perf_opt1_setting")
/* loaded from: classes29.dex */
public final class ImConvPagePerfOpt1Setting {
    public static final ImConvPagePerfOpt1Setting LIZ = new ImConvPagePerfOpt1Setting();

    @Group(isDefault = true)
    public static final C1729140uzN LIZIZ = new C1729140uzN(0, 1, 10, 0, true, 0, true, true, true);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(702));

    public static C1729140uzN LIZ() {
        return (C1729140uzN) LIZJ.getValue();
    }
}
