package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C21003084o;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@SettingsKey("im_check_picture_config")
/* loaded from: classes45.dex */
public final class ImCheckPicSizeSettings {

    @Group(isDefault = true)
    public static final C21003084o LIZ = new C21003084o(ReportExperiment.MASK_REPORT, ReportExperiment.MASK_REPORT);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(581));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(582));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(580));

    public static int LIZ() {
        return ((Number) LIZLLL.getValue()).intValue();
    }

    public static int LIZIZ() {
        return ((Number) LIZJ.getValue()).intValue();
    }
}
