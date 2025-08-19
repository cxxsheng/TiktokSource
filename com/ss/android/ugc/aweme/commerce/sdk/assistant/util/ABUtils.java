package com.ss.android.ugc.aweme.commerce.sdk.assistant.util;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.dataplatform.config.SettingPanel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ABUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(731));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(732));

    @SettingPanel("内容滑动速度阻塞因子")
    public static float LIZ() {
        Object objValueOf = Float.valueOf(5.0f);
        try {
            Object obj = ExperimentEntityUtiilKt.setting("commerce_llm_shopping_guide_content_scroll_speed_slow_down_factor", Float.class, objValueOf, Setting.INSTANCE.isSticky());
            if (obj == null) {
                Intrinsics.throwNpe();
            }
            objValueOf = obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.uti.ABUtils", "getCOMMERCE_LLM_SHOPPING_GUIDE_CONTENT_SCROLL_SPEED_SLOW_DOWN_FACTOR", "java/lang/Exception", ProfileManager.VERSION);
        }
        return ((Number) objValueOf).floatValue();
    }
}
