package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("ai_effect_back_to_inspire_tab_bugfix")
/* loaded from: classes.dex */
public final class AIEffectBackToInspireTabBugfix {

    @Group("关闭")
    public static final boolean OFF = false;

    @Group(isDefault = true, value = "开启")
    public static final boolean ON = true;
    public static final AIEffectBackToInspireTabBugfix INSTANCE = new AIEffectBackToInspireTabBugfix();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy((AIEffectBackToInspireTabBugfix$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.setting.AIEffectBackToInspireTabBugfix$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ai_effect_back_to_inspire_tab_bugfix", 31744, true));
        }
    });

    @JvmStatic
    public static /* synthetic */ void getEnable$annotations() {
    }

    public static final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
