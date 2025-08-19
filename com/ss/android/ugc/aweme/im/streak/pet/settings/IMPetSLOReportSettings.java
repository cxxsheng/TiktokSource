package com.ss.android.ugc.aweme.im.streak.pet.settings;

import X.C963180b3x;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("im_pet_slo_report_settings")
/* loaded from: classes17.dex */
public final class IMPetSLOReportSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final C963180b3x LIZ = new C963180b3x(true, 20, 20, 20, 0.1f, 1.0f);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(717));

    public static C963180b3x LIZ() {
        return (C963180b3x) LIZIZ.getValue();
    }
}
