package com.ss.android.ugc.aweme.ml.impl.feature_report;

import X.C030G;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@SettingsKey("awareness_feature_report_config")
/* loaded from: classes36.dex */
public final class SmartFeatureReportExperiment {

    @Group(isDefault = true, value = "感知特征上报")
    public static final C030G[] LIZ = {new C030G("pressure", "", false, 0, "static"), new C030G("finger_size", "touch_length", false, 0, "static"), new C030G("slide_speed", "", false, 0, "static"), new C030G("touch_hot_area", "", false, 0, "static"), new C030G("is_crossed_hand", "", false, 0, "static"), new C030G("cl_ai_ohr", "", false, 0, "static"), new C030G("cl_ai_ohr_rct", "", false, 0, "static"), new C030G("cl_ai_ohr_habit", "", false, 0, "static"), new C030G("cl_ai_har_ext", "", false, 0, "static"), new C030G("cl_ai_har_ori", "", false, 0, "static"), new C030G("cl_ai_har_rct", "", false, 0, "static"), new C030G("memory_usage", "memory_usage", true, 0, "static"), new C030G("overall_score", "", false, 0, "static")};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(648));
}
